import {inject, Injectable} from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import {AccountHistories, AccountHistory} from '../app/models/accountHistory';
import {BankAccount} from '../app/models/bankAccount.model';
import {environment} from '../app/environments/environment';




@Injectable({
  providedIn: 'root',
})
export class AccountsService {
  private backendHost = `${environment.gatewayUrl}${environment.services.account}/bankAccounts`;
  private http=inject(HttpClient);

  accounts$:Observable<AccountHistory[]>=this.http.get<AccountHistory[]>(this.backendHost);


  public getAccount(accountId: string): Observable<BankAccount> {
    return this.http.get<BankAccount>(this.backendHost + accountId);
  }

}
