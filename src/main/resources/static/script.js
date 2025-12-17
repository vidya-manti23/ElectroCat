document.addEventListener('DOMContentLoaded', function () {
    // ===== Validate input helpers =====
    function isValidName(name) {
        return /^[A-Za-z\s]+$/.test(name.trim());
    }

    function isValidContactNumber(number) {
        return /^\d{10}$/.test(number.trim());
    }

    function isValidMeterNumber(meter) {
        return /^\d+$/.test(meter.trim());
    }

    function isValidAddress(address) {
        return address.trim().length >= 5;
    }

	// ===== Handle customer form submission =====
	const customerForm = document.getElementById('customerForm');
	if (customerForm) {
	    customerForm.addEventListener('submit', function (event) {
	        event.preventDefault();

	        const formData = new FormData(this);
	        const name = formData.get('name');
	        const address = formData.get('address');
	        const contactNumber = formData.get('contactNumber');
	        const meterNumber = formData.get('meterNumber');

	        // Custom validations
	        if (!isValidName(name)) {
	            alert("Name must contain only alphabets.");
	            return;
	        }

	        if (!isValidContactNumber(contactNumber)) {
	            alert("Contact number must be exactly 10 digits.");
	            return;
	        }

	        if (!isValidMeterNumber(meterNumber)) {
	            alert("Meter number must contain only digits and be between 8 and 12 digits long.");
	            return;
	        }

	        if (!isValidAddress(address)) {
	            alert("Address must be valid and at least 5 characters long.");
	            return;
	        }

	        const data = { name, address, contactNumber, meterNumber };

	        fetch('/api/customers', {
	            method: 'POST',
	            headers: {
	                'Content-Type': 'application/json'
	            },
	            body: JSON.stringify(data)
	        })
	            .then(response => {
	                if (response.status === 409) {
	                    return response.text().then(message => alert('Error: ' + message));
	                } else if (response.ok) {
	                    return response.json().then(() => {
	                        alert('Customer added successfully');
	                        customerForm.reset();
	                    });
	                } else {
	                    return response.text().then(message => { throw new Error(message); });
	                }
	            })
	            .catch(error => {
	                console.error('Error:', error);
	                alert('Error adding customer: ' + error.message);
	            });
	    });
	}


    // ===== Handle bill form submission =====
    const billForm = document.getElementById('billForm');
    if (billForm) {
        billForm.addEventListener('submit', function (event) {
            event.preventDefault();

            const formData = new FormData(this);
            const data = {
                date: formData.get('date'),
                meterNumber: formData.get('meterNumber'),
                unitsConsumed: formData.get('unitsConsumed'),
                amount: formData.get('amount')
            };

            fetch('/api/bills', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: JSON.stringify(data)
            })
                .then(response => response.json())
                .then(() => {
                    alert('Bill payment recorded successfully');
                    billForm.reset();
                    document.getElementById('totalCost').value = '';
                })
                .catch(error => {
                    console.error('Error:', error);
                    alert('Error submitting bill: ' + error.message);
                });
        });

        // ===== Auto-calculate total cost =====
        const unitsInput = document.getElementById("unitsConsumed");
        const rateInput = document.getElementById("amount");
        const totalCostInput = document.getElementById("totalCost");

        async function updateTotalCost() {
            const units = parseFloat(unitsInput?.value);
            const rate = parseFloat(rateInput?.value);

            if (!isNaN(units) && !isNaN(rate)) {
                try {
                    const response = await fetch(`/api/bill-amount?unitsConsumed=${units}&ratePerUnit=${rate}`);
                    if (response.ok) {
                        const total = await response.text();
                        totalCostInput.value = parseFloat(total).toFixed(2);
                    } else {
                        totalCostInput.value = '';
                    }
                } catch (error) {
                    console.error("Error fetching total cost:", error);
                    totalCostInput.value = '';
                }
            } else {
                totalCostInput.value = '';
            }
        }

        if (unitsInput && rateInput && totalCostInput) {
            unitsInput.addEventListener("input", updateTotalCost);
            rateInput.addEventListener("input", updateTotalCost);
        }
    }

    // ===== Load bill history =====
    if (document.getElementById('billHistoryTable')) {
        fetch('/api/bills')
            .then(response => response.json())
            .then(bills => {
                const table = document.getElementById('billHistoryTable');
                bills.forEach(bill => {
                    const row = table.insertRow();
                    row.insertCell(0).textContent = bill.date;
                    row.insertCell(1).textContent = bill.meterNumber;
                    row.insertCell(2).textContent = bill.unitsConsumed;
                    row.insertCell(3).textContent = bill.amount;
                    row.insertCell(4).textContent = (bill.unitsConsumed * bill.amount).toFixed(2);
                });
            })
            .catch(error => {
                console.error('Error loading bill history:', error);
            });
    }

    // ===== Load customer details =====
    if (document.getElementById('customerDetailsTable')) {
        fetch('/api/customers')
            .then(response => response.json())
            .then(customers => {
                const table = document.getElementById('customerDetailsTable');
                customers.forEach(customer => {
                    const row = table.insertRow();
                    row.insertCell(0).textContent = customer.id;
                    row.insertCell(1).textContent = customer.name;
                    row.insertCell(2).textContent = customer.address;
                    row.insertCell(3).textContent = customer.contactNumber;
                    row.insertCell(4).textContent = customer.meterNumber;
                });
            })
            .catch(error => {
                console.error('Error loading customers:', error);
            });
    }

    // ===== Handle customer deletion =====
    const deleteCustomerForm = document.getElementById('deleteCustomerForm');
    if (deleteCustomerForm) {
        deleteCustomerForm.addEventListener('submit', function (event) {
            event.preventDefault();

            const formData = new FormData(this);
            const meterNumber = formData.get('meterNumber');

            fetch(`/api/customers/${meterNumber}`, {
                method: 'DELETE',
                headers: {
                    'Content-Type': 'application/json'
                }
            })
                .then(response => {
                    if (response.ok) {
                        alert('Customer deleted successfully');
                        deleteCustomerForm.reset();
                    } else {
                        alert('Error deleting customer');
                    }
                })
                .catch(error => {
                    console.error('Error deleting customer:', error);
                });
        });
    }
});
