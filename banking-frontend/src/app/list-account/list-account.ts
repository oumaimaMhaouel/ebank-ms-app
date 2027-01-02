import {Component, inject, OnInit} from '@angular/core';
import {AccountsService} from '../../services/accounts-service';
import {AsyncPipe, DatePipe, DecimalPipe} from '@angular/common';
import {AccountHistories, RequestStatus} from '../models/accountHistory';
import {catchError, map, Observable, of} from 'rxjs';
import {LoadingService} from '../../services/loading-service';

@Component({
  selector: 'app-list-account',
  standalone: true,
  imports: [DecimalPipe, AsyncPipe, DatePipe],
  templateUrl: './list-account.html',
  styleUrl: './list-account.css',
})
export class ListAccount implements OnInit {
  accounts!: Observable<AccountHistories>;

  private accountsService=inject(AccountsService);
  protected loadingservice=inject(LoadingService);
  ngOnInit(): void {
    this.accounts = this.accountsService.accounts$.pipe(
      map(val => ({
        accounts: val,
        status: RequestStatus.SUCCESS
      })),
      catchError(err =>
        of({
          status: RequestStatus.ERROR,
          errorMessage: err.statusText
        })
      )
    );
  }


  protected readonly RequestStatus = RequestStatus;
}

