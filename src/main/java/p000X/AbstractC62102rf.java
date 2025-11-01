package p000X;

import com.facebook.user.model.UserIdentifier;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.IOException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;

/* renamed from: X.2rf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC62102rf implements InterfaceC76393fF {
    public C61462qZ A00;
    public HttpRequest A01;
    public HttpResponse A02;
    public HttpContext A03;

    @NeverInline
    public static UserIdentifier A02(C0M4 c0m4) {
        return ((C4BJ) c0m4.get()).Awz().A0l;
    }

    public final HttpRequest A03() {
        HttpRequest httpRequest = this.A01;
        if (httpRequest != null) {
            return httpRequest;
        }
        Preconditions.checkNotNull(httpRequest, "Did you forget to call super.beginRequest?");
        throw C0RU.createAndThrow();
    }

    public final HttpResponse A04() {
        return this.A02;
    }

    public final HttpContext A05() {
        HttpRequest httpRequest = this.A01;
        if (httpRequest != null) {
            return this.A03;
        }
        Preconditions.checkNotNull(httpRequest, "Did you forget to call super.beginRequest?");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC76393fF
    public void ABJ(C61462qZ c61462qZ, HttpRequest httpRequest, HttpContext httpContext) {
        this.A01 = httpRequest;
        this.A03 = httpContext;
        if (c61462qZ != null) {
            this.A00 = c61462qZ;
        } else {
            Preconditions.checkNotNull(c61462qZ);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    @Override // p000X.InterfaceC76393fF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void C3T(IOException iOException, String str, HttpRequest httpRequest, HttpResponse httpResponse, HttpContext httpContext) {
        if (iOException != null) {
            HttpRequest httpRequestA03 = this.A01;
            if (httpRequestA03 == null) {
                httpRequestA03 = A03();
            }
            if (httpRequestA03 != httpRequest) {
                Preconditions.checkState(false);
            } else {
                if ((this.A01 != null ? this.A03 : A05()) == httpContext) {
                    HttpResponse httpResponse2 = this.A02;
                    boolean z = httpResponse2 == httpResponse;
                    if (z) {
                        return;
                    } else {
                        Preconditions.checkState(z, "stored %s, passed %s", httpResponse2, httpResponse);
                    }
                }
            }
        } else {
            Preconditions.checkNotNull(iOException);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC76393fF
    public void Ci7(HttpRequest httpRequest, HttpContext httpContext) {
        if (this.A01 == null) {
            A03();
        }
        HttpContext httpContextA05 = this.A01 != null ? this.A03 : A05();
        if (httpContextA05 == null) {
            Preconditions.checkNotNull(httpContextA05);
            throw C0RU.createAndThrow();
        }
        this.A01 = httpRequest;
        this.A03 = httpContext;
    }

    @Override // p000X.InterfaceC76393fF
    public void ClJ(HttpResponse httpResponse, HttpContext httpContext) {
        if (this.A02 == httpResponse) {
            if ((this.A01 != null ? this.A03 : A05()) == httpContext) {
                return;
            }
        }
        Preconditions.checkState(false);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC76393fF
    public void ClK(HttpResponse httpResponse, HttpContext httpContext) {
        this.A02 = httpResponse;
        if ((this.A01 != null ? this.A03 : A05()) == httpContext) {
            return;
        }
        Preconditions.checkState(false);
        throw C0RU.createAndThrow();
    }
}
