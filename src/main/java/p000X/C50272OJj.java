package p000X;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.StatusLine;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpResponseException;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.OJj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C50272OJj implements ResponseHandler {
    public final File A00;
    public final /* synthetic */ C8k5 A01;

    public C50272OJj(C8k5 c8k5, File file) {
        this.A01 = c8k5;
        this.A00 = file;
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws IOException {
        C24750yX.A0G(httpResponse, 0);
        StatusLine statusLine = httpResponse.getStatusLine();
        if (statusLine == null) {
            throw new HttpResponseException(500, "Missing status line");
        }
        int statusCode = statusLine.getStatusCode();
        HttpEntity entity = httpResponse.getEntity();
        if (statusCode != 200) {
            throw new HttpResponseException(statusCode, statusLine.getReasonPhrase());
        }
        if (entity == null) {
            throw new ClientProtocolException(AbstractC76793hO.A00(317));
        }
        String strA01 = C60222oI.A01(httpResponse);
        BufferedInputStream bufferedInputStream = new BufferedInputStream(entity.getContent());
        try {
            C8k5.A06(this.A01, bufferedInputStream, this.A00, "image/webp".equals(strA01));
            bufferedInputStream.close();
            return null;
        } catch (Throwable th) {
            bufferedInputStream.close();
            throw th;
        }
    }
}
