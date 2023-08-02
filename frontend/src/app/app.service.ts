import {Injectable} from "@angular/core";
import {HttpClient} from "@angular/common/http";
import {Observable, of, switchMap} from "rxjs";

@Injectable()
export class AppService {
    constructor(private _httpClient: HttpClient) {

    }

    getExchangeRate(currencyCode: string, requester: string): Observable<string> {
        return this._httpClient.post('http://localhost:8080/currencies/get-current-currency-value-command', {
            currencyCode: currencyCode,
            requester: requester
        }).pipe(
            switchMap((response: any) => of(response))
        );
    }

    getAllRequestInformations() {
        return this._httpClient.get('http://localhost:8080/currencies/requests').pipe(
            switchMap((response: any) => of(response))
        );
    }
}
