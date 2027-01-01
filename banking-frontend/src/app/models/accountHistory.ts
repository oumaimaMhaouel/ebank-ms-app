import {AccountOperation} from './accountOperation.model';

export interface AccountHistory {
  id: string;
  balance: number;
  currency: string;
  type: string;
  currentPage: number;
  customerId: number;
  createdAt:Date;
  totalPages: number;
  pageSize: number;
  accountOperationDTOS: AccountOperation[];
}
export enum RequestStatus{
    ERROR=0,SUCCESS=1
}

export interface AccountHistories{
  accounts?: AccountHistory[];
  status:RequestStatus;
  errorMessage?:string;
}
