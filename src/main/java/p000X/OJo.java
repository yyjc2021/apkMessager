package p000X;

import android.webkit.WebResourceResponse;
import java.util.HashMap;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ResponseHandler;

/* loaded from: classes9.dex */
public final class OJo implements ResponseHandler {
    public static final OJo A00 = new OJo();

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) {
        Header contentType;
        Header contentEncoding;
        int statusCode;
        String reasonPhrase;
        HttpEntity entity = httpResponse.getEntity();
        if (entity != null) {
            contentType = entity.getContentType();
            contentEncoding = entity.getContentEncoding();
        } else {
            contentType = null;
            contentEncoding = null;
        }
        StatusLine statusLine = httpResponse.getStatusLine();
        HashMap mapA0w = AnonymousClass001.A0w();
        C09U c09uA00 = C09T.A00(httpResponse.getAllHeaders());
        while (c09uA00.hasNext()) {
            Header header = (Header) c09uA00.next();
            mapA0w.put(header.getName(), header.getValue());
        }
        String value = contentType != null ? contentType.getValue() : null;
        String value2 = contentEncoding != null ? contentEncoding.getValue() : null;
        if (statusLine != null) {
            statusCode = statusLine.getStatusCode();
            reasonPhrase = statusLine.getReasonPhrase();
        } else {
            statusCode = -1;
            reasonPhrase = "";
        }
        return new WebResourceResponse(value, value2, statusCode, reasonPhrase, mapA0w, entity != null ? entity.getContent() : null);
    }
}
