package p000X;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.OJh, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50270OJh implements ResponseHandler {
    public final File A00;

    public C50270OJh(File file) {
        this.A00 = file;
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws IOException {
        C24750yX.A0G(httpResponse, 0);
        StatusLine statusLine = httpResponse.getStatusLine();
        if (statusLine == null) {
            throw new ClientProtocolException("HTTP response status is null");
        }
        int statusCode = statusLine.getStatusCode();
        if (statusCode != 200) {
            throw new HttpResponseException(statusCode, statusLine.getReasonPhrase());
        }
        HttpEntity entity = httpResponse.getEntity();
        if (entity == null) {
            throw new ClientProtocolException("HTTP entity is null");
        }
        FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(this.A00);
        try {
            entity.writeTo(fileOutputStreamA0b);
            fileOutputStreamA0b.close();
            return null;
        } finally {
        }
    }
}
