package p000X;

import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.41K, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C41K implements ResponseHandler {
    public final C0M4 A00;
    public final Uri A01;
    public final C60212oG A02;
    public final OZF A03;
    public final C60222oI A04;
    public final C41L A05;
    public final InterfaceC162827jS A06;

    public C41K(Uri uri, C60212oG c60212oG, OZF ozf, C60222oI c60222oI, C0M4 c0m4, InterfaceC162827jS interfaceC162827jS) {
        this.A01 = uri;
        this.A06 = interfaceC162827jS;
        this.A05 = interfaceC162827jS instanceof C41L ? (C41L) interfaceC162827jS : null;
        this.A02 = c60212oG;
        this.A00 = c0m4;
        this.A04 = c60222oI;
        this.A03 = ozf;
    }

    @Override // org.apache.http.client.ResponseHandler
    public Object handleResponse(HttpResponse httpResponse) throws IllegalStateException, IOException {
        Integer num = C0RG.A0u;
        String string = this.A01.toString();
        StatusLine statusLine = httpResponse.getStatusLine();
        int statusCode = statusLine.getStatusCode();
        HttpEntity entity = httpResponse.getEntity();
        boolean z = statusCode == 200;
        if (z && entity != null) {
            C60212oG c60212oG = this.A02;
            if (C60212oG.A00(c60212oG)) {
                c60212oG.A06("total_succeed", 1L);
                Number number = (Number) c60212oG.A00.remove(string);
                if (number != null) {
                    int iIntValue = number.intValue();
                    c60212oG.A06(iIntValue != 1 ? iIntValue != 2 ? iIntValue != 3 ? "succeed_on_fourth_onward_try" : "succeed_on_third_try" : "succeed_on_second_try" : "succeed_on_first_try", 1L);
                }
            }
            InputStream content = entity.getContent();
            try {
                return this.A06.BQp(content, num, C60222oI.A00(httpResponse));
            } finally {
                content.close();
            }
        }
        URI uriCreate = URI.create(string);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(uriCreate.getScheme());
        sbA0k.append('_');
        sbA0k.append(uriCreate.getHost());
        sbA0k.append('_');
        sbA0k.append("MediaDownloader (HTTP code)");
        sbA0k.append('_');
        sbA0k.append(statusCode);
        ((C110605Go) this.A00.get()).A00(sbA0k.toString());
        if (z) {
            throw new ClientProtocolException("Missing HTTP entity");
        }
        throw new HttpResponseException(statusCode, statusLine.getReasonPhrase());
    }
}
