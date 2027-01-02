import { ComponentFixture, TestBed } from '@angular/core/testing';

import {ListAccount} from './list-account';

describe('ListAccount', () => {
  let component: ListAccount;
  let fixture: ComponentFixture<ListAccount>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListAccount]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ListAccount);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
