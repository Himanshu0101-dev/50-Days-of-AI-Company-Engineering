# Problem Statement
You are working as a Software Engineer at an e-commerce company. 
Recently, the customer support team reported multiple complaints that some customers did not receive their refunds after order cancellations.
The payment gateway sends a list of successfully processed refunds every day. Your task is to compare this list against the original order records and identify:
Orders that should have been refunded but have no refund record.
Orders whose refunded amount is different from the amount originally paid.
Detecting such issues quickly helps prevent customer dissatisfaction and financial losses.

# Input 
orders = [
    ("ORD1", 500),
    ("ORD2", 700),
    ("ORD3", 300),
    ("ORD4", 900)
]

refunds_processed = [
    ("ORD1", 500),
    ("ORD2", 700),
    ("ORD4", 800)
]

# output
Missing Refunds:
ORD3

# Constraints
1 ≤ Number of orders ≤ 100,000
Order IDs are unique.
Refund records may be missing.
Refund amounts may be incorrect.
Expected Time Complexity: O(N)

Amount Mismatch:
ORD4 -> Paid: 900, Refunded: 800
