import { ComponentFixture, TestBed } from '@angular/core/testing';

import { CarburantCrudComponent } from './CarburantCrudComponent';

describe('CarburantCrud', () => {
  let component: CarburantCrudComponent;
  let fixture: ComponentFixture<CarburantCrudComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [CarburantCrudComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(CarburantCrudComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
