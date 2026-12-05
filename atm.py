
balance = 10000
pin = 1234

print("===== ATM SYSTEM =====")

entered_pin = int(input("Enter your PIN: "))

if entered_pin == pin:

    print("1. Check Balance")
    print("2. Withdraw Cash")

    choice = int(input("Choose an option: "))

    if choice == 1:
        print("Your Balance: Rs.", balance)

    elif choice == 2:
        amount = float(input("Enter withdrawal amount: "))

        if 0 < amount <= balance:
            balance -= amount
            print("Please collect your cash.")
            print("Remaining Balance: Rs.", balance)
        else:
            print("Insufficient balance or invalid amount.")

    else:
        print("Invalid choice.")

else:
    print("Incorrect PIN.")
