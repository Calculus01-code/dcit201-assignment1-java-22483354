
# DCIT 201 – Assignment 1

**Name:** Ofei Alexander Kwasi  
**Student ID:** 22483354  
**Course:** DCIT 201 – Programming I

## Question 1: Encapsulation
Mobile Money Wallet

## Question 2: Inheritance
Transport Fares

### Class Hierarchy

Vehicle
│
├── Trotro
│
├── Taxi
│
└── IntercityBus
    │
    └── VipBus



### Testing the final Method

I attempted to override getRegistrationNumber() in the Taxi class.

**Compiler Error:**

```text
Taxi.java:28: error: getRegistrationNumber() in Taxi cannot
override getRegistrationNumber() in Vehicle

overridden method is final
1 error
```

**Explanation:**

The getRegistrationNumber() method in the Vehicle class
is declared final. This prevents subclasses such as Taxi
from overriding it. The final keyword ensures that all
vehicles use the original method defined in Vehicle,
preserving the intended behaviour of the registration
number getter.


### Program Output

```text
Reg: GR-1234-24 | Capacity: 15 | Route: Madina - Circle
20 km Fare: GHS 21.00

Reg: GW-5678-24 | Capacity: 4 | A/C: Yes
20 km Fare: GHS 48.00

Reg: AS-9012-24 | Capacity: 4 | A/C: No
20 km Fare: GHS 40.00

Reg: GT-3456-24 | Capacity: 45 | Company: STC | Type: Intercity Bus
20 km Fare: GHS 55.00

Reg: GE-7890-24 | Capacity: 35 | Company: VIP Jeoun | Type: Intercity Bus | VIP Wi-Fi: Yes
20 km Fare: GHS 105.00

Bus Reg: GT-3456-24 | Operated by: STC
```
