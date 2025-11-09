import { ComponentFixture, TestBed } from '@angular/core/testing';

import { StationCrudComponent } from './StationCrudComponent';

describe('StationCrud', () => {
  let component: StationCrudComponent;
  let fixture: ComponentFixture<StationCrudComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [StationCrudComponent]
    })
    .compileComponents();

    fixture = TestBed.createComponent(StationCrudComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
