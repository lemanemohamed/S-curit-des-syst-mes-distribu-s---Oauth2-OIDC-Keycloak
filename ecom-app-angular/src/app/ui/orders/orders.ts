import { Component } from '@angular/core';

@Component({
  selector: 'app-orders',
  standalone: false,
  styleUrl: './orders.css',
  templateUrl: './orders.html',
})
export class Orders implements OnInit{
  public orders : any;

  constructor(private http : HttpClient, private router : Router) {
  }
  ngOnInit() {
    this.http.get("http://localhost:8088/api/orders").subscribe({
      next : orders => {
        this.orders = orders;
      },
      error : err => {
        console.log(err);
      }
    })
  }

  getOrderDetails(o:any) {
    this.router.navigateByUrl("/order-details/"+o.id);
  }
}
