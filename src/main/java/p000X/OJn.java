package p000X;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ResponseHandler;
import org.apache.http.util.EntityUtils;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OJn implements ResponseHandler {
    public static final OJn A00 = new OJn();

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
        String string;
        HttpEntity entity = httpResponse.getEntity();
        String str = "";
        if (entity != null && (string = EntityUtils.toString(entity, "UTF-8")) != null) {
            str = string;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        for (Header header : httpResponse.getAllHeaders()) {
            sbA0k.append(header.getName());
            sbA0k.append(":");
            sbA0k.append(header.getValue());
            sbA0k.append("\n");
        }
        StatusLine statusLine = httpResponse.getStatusLine();
        int statusCode = statusLine != null ? statusLine.getStatusCode() : 0;
        String string2 = sbA0k.toString();
        MSB msb = new MSB();
        msb.A00 = statusCode;
        msb.A02 = string2;
        msb.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return msb;
    }
}
