export type AccountType = 'CURRENT_TYPE' | 'SAVINGS_TYPE';

export interface Customer {
  id: number;
  name: string;
  email: string;
}

export interface BankAccount {
  id: string;
  createdAt: string;
  balance: number;
  currency: string;
  type: AccountType;
  customerId: number;
  customer: Customer | null;
}
