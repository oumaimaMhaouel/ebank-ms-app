import { ComponentFixture, TestBed } from '@angular/core/testing';

import {ListAcount} from './list-acount';

describe('ListAcount', () => {
  let component: ListAcount;
  let fixture: ComponentFixture<ListAcount>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [ListAcount]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ListAcount);
    component = fixture.componentInstance;
    await fixture.whenStable();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
