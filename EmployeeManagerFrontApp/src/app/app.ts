import { Component, OnInit, signal } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { Employee } from './employee';
import { EmployeeService } from './services/employee';
import { HttpErrorResponse } from '@angular/common/http';
import { NgFor } from '@angular/common';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-root',
  imports: [CommonModule, NgFor],
  standalone : true,
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App implements OnInit{

  //it s public because it s gonna handle all the data coming from the back
  //so that means we can access employees inside the html file
  public employees:Employee[] | undefined;

  //so now we inject(call) the service into the app component
  constructor(private employeeService : EmployeeService) {}

  ngOnInit(): void {
    //vu que la fonction getEmloyees donne un Observable
    //ca permet de dire qu une fois que la variable employees est chargee ou que la fonction retoune 
    //tu peux l appeler : 
    
    this.getEmployees;
  }
  public getEmployees(): void {
    this.employeeService.getEmployees().subscribe(
      (response: Employee[]) => {
        this.employees = response;
      },
      (error : HttpErrorResponse) => {
        alert(error.message);
      }
      );
  }

}
