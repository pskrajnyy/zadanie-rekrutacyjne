import {HttpEvent, HttpHandler, HttpInterceptor, HttpRequest, HttpResponse} from "@angular/common/http";
import {Injectable} from "@angular/core";
import {catchError, Observable, tap} from "rxjs";
import Swal from 'sweetalert2';

@Injectable()
export class ErrorInterceptor implements HttpInterceptor {
    constructor() {
    }

    intercept(request: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
        return next.handle(request).pipe(
            // @ts-ignore
            catchError(err => {
                if (err.error.exceptionType === 'RecordNotFoundException') {
                    Swal.fire({
                        icon: 'error',
                        title: 'Oops...',
                        text: err.error.message,
                    });
                }
            }),
            tap(evt => {
                if (evt instanceof HttpResponse) {

                }
            })
        );
    }
}
