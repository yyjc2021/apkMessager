package p000X;

import com.facebook.http.interfaces.RequestPriority;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.params.HttpClientParams;

/* renamed from: X.5F5, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5F5 {
    public static final ResponseHandler A01 = new ResponseHandler() { // from class: X.5F6
        @Override // org.apache.http.client.ResponseHandler
        public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
            return httpResponse;
        }
    };
    public final C60192oE A00 = (C60192oE) C272118f.A01(16900);

    public final HttpResponse A00(String str) throws C38Q {
        HttpGet httpGet = new HttpGet(str);
        httpGet.setHeader("User-Agent", "FB-ZeroBalance");
        HttpClientParams.setRedirecting(httpGet.getParams(), false);
        C2q2 c2q2A00 = AbstractC85523yc.A00("ZeroBalancePingRequestMethod", A01, httpGet);
        c2q2A00.A07 = RequestPriority.INTERACTIVE;
        Object objA01 = this.A00.A01(c2q2A00.A00());
        if (objA01 != null) {
            return (HttpResponse) objA01;
        }
        throw AnonymousClass001.A0O();
    }
}
