import {Component, inject} from '@angular/core';
import {FormsModule} from '@angular/forms';
import {ChatbotService} from '../../services/chatbot';
import {AsyncPipe} from '@angular/common';
import {MarkdownComponent} from 'ngx-markdown';
import {map, Observable} from 'rxjs';
import {LoadingService} from '../../services/loading-service';
import {HttpDownloadProgressEvent, HttpEventType} from '@angular/common/http';

@Component({
  selector: 'app-chat-boot',
  imports: [
    FormsModule,
    AsyncPipe,
    MarkdownComponent
  ],
  templateUrl: './chat-boot.html',
  styleUrl: './chat-boot.css',
})
export class ChatBoot {
  protected query :any;
  protected response$ : Observable<any> | undefined;
  protected loadingservice = inject(LoadingService);
  private chatbotService=inject(ChatbotService);


  protected askAgent() {
    this.response$ = this.chatbotService.getAnswer(this.query).pipe(
      map(event => {
        switch (event.type) {
          case HttpEventType.Sent:
            return {type: 'sent'};
          case HttpEventType.DownloadProgress:
              return {type: 'response', content: (event as HttpDownloadProgressEvent).partialText};
          case HttpEventType.Response:
            return {type: 'response', content: event.body};
          default:
            return {type: 'Other', content: event};
        }

      })
    )
    ;
  }
}
