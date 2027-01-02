import {Routes} from '@angular/router';
import {AdminTemplate} from './admin-template/admin-template';
import {ListAccount} from './list-account/list-account';
import {ChatBot} from './chat-bot/chat-bot';

export const routes: Routes = [

  {path:"admin",component:AdminTemplate,children:[
      {path:"chat-boot",component: ChatBot},
      {path: "list-accounts", component: ListAccount},
      {path: "", redirectTo: "customers", pathMatch: "full"}
    ]},
  {path: "**", redirectTo: "/admin/list-accounts"}
];
