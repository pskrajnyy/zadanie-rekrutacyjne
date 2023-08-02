import {Component, OnInit} from '@angular/core';
import {FormBuilder, FormGroup, Validators} from "@angular/forms";
import {AppService} from "./app.service";

@Component({
    selector: 'app-root',
    templateUrl: './app.component.html',
    styleUrls: ['./app.component.scss']
})
export class AppComponent implements OnInit {
    // @ts-ignore
    myForm: FormGroup;
    public formSubmitted = false;
    public response: string = '';
    results!: any[];

    constructor(private formBuilder: FormBuilder, private appService: AppService) {
    }

    get currencyCode() {
        return this.myForm.get('currencyCode')!;
    }

    get requester() {
        return this.myForm.get('requester')!;
    }

    ngOnInit() {
        this.myForm = this.formBuilder.group({
            currencyCode: ['', Validators.required],
            requester: ['', Validators.required]
        });
    }

    onSubmit() {
        this.formSubmitted = true;
        if (this.myForm.valid) {
            this.appService.getExchangeRate(this.currencyCode.value, this.requester.value).subscribe((response: any) => {
                this.response = response;
            });
        }
    }

    getAllRequestInformations() {
        this.appService.getAllRequestInformations().subscribe((response: any) => {
            response.forEach((element: any) => {
                element.date = new Date(element.date).toLocaleString();
            });
            this.results = response;
        });
    }
}
