package p000X;

import com.facebook.http.interfaces.RequestPriority;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.params.HttpClientParams;

/* renamed from: X.NEg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48646NEg {
    public static final ResponseHandler A01 = C50274OJq.A00;
    public final C60192oE A00 = (C60192oE) C272118f.A01(16900);

    public final HttpResponse A00(String str) throws C38Q {
        HttpGet httpGet = new HttpGet(str);
        HttpClientParams.setRedirecting(httpGet.getParams(), false);
        C2q2 c2q2A00 = AbstractC85523yc.A00("CarrierSignalRequestMethod", A01, httpGet);
        c2q2A00.A07 = RequestPriority.INTERACTIVE;
        Object objA01 = this.A00.A01(c2q2A00.A00());
        if (objA01 != null) {
            return (HttpResponse) objA01;
        }
        throw AnonymousClass001.A0O();
    }
}
