// package LSP.Q1;

// abstract class BankAccount {
//     protected double balance;

//     BankAccount(double balance) {
//         this.balance = balance;
//     }

//     public abstract void deposit(double amount);

//     public abstract void withdraw(double amount);

//     public double getBalance() {
//         return balance;
//     }
// }

// class SavingsAccount extends BankAccount {

//     SavingsAccount(double balance) {
//         super(balance);
//     }

//     @Override
//     public void deposit(double amount) {
//         if (amount > 0) {
//             balance += amount;
//             System.out.println("Deposited: " + amount);
//         }
//     }

//     @Override
//     public void withdraw(double amount) {
//         if (amount > 0 && amount <= balance) {
//             balance -= amount;
//             System.out.println("Withdrawn: " + amount);
//         } else {
//             System.out.println("Invalid withdrawal");
//         }
//     }
// }

// class CurrentAccount extends BankAccount {

//     CurrentAccount(double balance) {
//         super(balance);
//     }

//     @Override
//     public void deposit(double amount) {
//         if (amount > 0) {
//             balance += amount;
//             System.out.println("Deposited: " + amount);
//         }
//     }

//     @Override
//     public void withdraw(double amount) {
//         if (amount > 0 && amount <= balance) {
//             balance -= amount;
//             System.out.println("Withdrawn: " + amount);
//         } else {
//             System.out.println("Invalid withdrawal");
//         }
//     }
// }

// class FixedDepositAccount extends BankAccount {

//     FixedDepositAccount(double balance) {
//         super(balance);
//     }

//     @Override
//     public void deposit(double amount) {
//         if (amount > 0) {
//             balance += amount;
//             System.out.println("Deposited: " + amount);
//         }
//     }

//     @Override
//     public void withdraw(double amount) {
//         throw new UnsupportedOperationException(
//             "Withdrawal is not allowed in Fixed Deposit Account"
//         );
//     }
// }

// class TransactionService {

//     public void performDeposit(BankAccount account, double amount) {
//         account.deposit(amount);
//         System.out.println("Deposit transaction logged");
//     }

//     public void performWithdrawal(BankAccount account, double amount) {
//         account.withdraw(amount);
//         System.out.println("Withdrawal transaction logged");
//     }

//     public void displayBalance(BankAccount account) {
//         System.out.println("Balance: " + account.getBalance());
//     }
// }

// public class Main {
//     public static void main(String[] args) {

//         BankAccount savings = new SavingsAccount(5000);
//         BankAccount current = new CurrentAccount(10000);
//         BankAccount fixed = new FixedDepositAccount(20000);

//         TransactionService service = new TransactionService();

//         service.performDeposit(savings, 2000);
//         service.performWithdrawal(savings, 1000);
//         service.displayBalance(savings);

//         service.performWithdrawal(current, 3000);
//         service.displayBalance(current);

//         service.performDeposit(fixed, 5000);
//         service.displayBalance(fixed);

//         // LSP violation
//         service.performWithdrawal(fixed, 1000);
//     }
// }


package LSP.Q1;

abstract class BankAccount {
    private double balance;

    BankAccount(double balance) {
        this.balance = balance;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            this.balance += amount;
            System.out.println("Deposited: " + amount);
            return true;
        }
        return false;
    }

      protected boolean deductBalance(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }
}

abstract class WithdrawableAccount extends BankAccount {

    WithdrawableAccount(double balance) {
        super(balance);
    }

    public boolean withdraw(double amount) {
        return deductBalance(amount);
    }
}

class SavingsAccount extends WithdrawableAccount {
    SavingsAccount(double balance) {
        super(balance);
    }
}

class CurrentAccount extends WithdrawableAccount {
    CurrentAccount(double balance) {
        super(balance);
    }
}

class FixedDepositAccount extends BankAccount {
    FixedDepositAccount(double balance) {
        super(balance);
    }
}

class TransactionLogger {
    public void DepositLogger(boolean val) {
        if (val) {
            System.out.println("Deposit transaction logged");
        }
    }

    public void WithdrawalLogger(boolean val) {
        if (val) {
            System.out.println("Withdrawal transaction logged");
        }
    }
}

class TransactionService {
    TransactionLogger T;

    TransactionService(TransactionLogger T) {
        this.T = T;
    }

    public void performDeposit(BankAccount account, double amount) {
        boolean val = account.deposit(amount);
        T.DepositLogger(val);
    }

    public void performWithdrawal(WithdrawableAccount account, double amount) {
        boolean val = account.withdraw(amount);
        T.WithdrawalLogger(val);
    }

    public void displayBalance(BankAccount account) {
        System.out.println("Balance: " + account.getBalance());
    }
}

public class Main {
    public static void main(String[] args) {
        WithdrawableAccount savings = new SavingsAccount(5000);
        WithdrawableAccount current = new CurrentAccount(10000);
        BankAccount fixed = new FixedDepositAccount(20000);
        TransactionLogger T = new TransactionLogger();
        TransactionService service = new TransactionService(T);

        service.performDeposit(savings, 2000);
        service.performWithdrawal(savings, 1000);
        service.displayBalance(savings);
        service.performWithdrawal(current, 3000);
        service.displayBalance(current);
        service.performDeposit(fixed, 5000);
        service.displayBalance(fixed);
    }
}