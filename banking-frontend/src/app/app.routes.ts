import {Routes} from '@angular/router';
import {AdminTemplate} from './admin-template/admin-template';
import {ListAcount} from './list-acount/list-acount';
import {ChatBoot} from './chat-boot/chat-boot';

export const routes: Routes = [

  {path:"admin",component:AdminTemplate,children:[
      {path:"chat-boot",component: ChatBoot},
      {path: "list-accounts", component: ListAcount},
      {path: "", redirectTo: "customers", pathMatch: "full"}
    ]},
  {path: "**", redirectTo: "/admin/list-accounts"}
];
