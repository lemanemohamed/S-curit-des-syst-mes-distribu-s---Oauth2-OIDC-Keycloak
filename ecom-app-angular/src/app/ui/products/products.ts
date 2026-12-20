import { Component, OnInit } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Component({
  selector: 'app-products',
  standalone: false,
  styleUrl: './products.css',
  templateUrl: './products.html',
})
export class Products implements OnInit {

  public products: any[] = [];

  constructor(private http: HttpClient) {}

  ngOnInit() {
    this.http.get<any[]>('http://localhost:8081/api/products').subscribe({
      next: (data) => {
        console.log('Produits reçus :', data);
        this.products = data;
      },
      error: (err) => {
        console.error('Erreur HTTP :', err);
      }
    });
  }
}
