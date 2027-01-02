import {BankAccount} from './bankAccount.model';

export enum RequestStatus{
    ERROR=0,SUCCESS=1
}

export interface AccountHistories{
  accounts?: BankAccount[];
  status:RequestStatus;
  errorMessage?:string;
}
