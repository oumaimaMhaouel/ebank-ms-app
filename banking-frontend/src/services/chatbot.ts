import {inject, Injectable} from '@angular/core';
import {environment} from '../app/environments/environment';
import {HttpClient, HttpEvent} from '@angular/common/http';
import {Observable} from 'rxjs';

@Injectable({
  providedIn: 'root',
})
export class ChatbotService {
  private httpClient=inject(HttpClient);
  private backendHost = `${environment.gatewayUrl}${environment.services.aiAgent}`;

  getAnswer(query:string): Observable<HttpEvent<string>>{
    return this.httpClient.get(`${this.backendHost}/chatStream?answer=${query}`,
      {
        responseType: 'text',
        observe: "events",
        reportProgress: true,
      });
  }


}
