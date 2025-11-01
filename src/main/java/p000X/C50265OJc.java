package p000X;

import android.net.Uri;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.OJc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50265OJc implements ResponseHandler {
    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
        Header firstHeader;
        String value;
        C24750yX.A0G(httpResponse, 0);
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        Uri uriA04 = null;
        if (300 > statusCode || statusCode >= 400 || (firstHeader = httpResponse.getFirstHeader("Location")) == null || (value = firstHeader.getValue()) == null || value.length() == 0) {
            return null;
        }
        try {
            uriA04 = C0C4.A04(value);
            return uriA04;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return uriA04;
        }
    }
}
