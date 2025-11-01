package p000X;

import android.content.Context;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.client.ResponseHandler;

/* renamed from: X.OJk */
/* loaded from: classes9.dex */
public final class C50273OJk implements ResponseHandler {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C48683NKe A01;
    public final /* synthetic */ String A02;

    public C50273OJk(Context context, C48683NKe c48683NKe, String str) {
        this.A01 = c48683NKe;
        this.A02 = str;
        this.A00 = context;
    }

    @Override // org.apache.http.client.ResponseHandler
    public /* bridge */ /* synthetic */ Object handleResponse(HttpResponse httpResponse) throws IOException {
        C24750yX.A0G(httpResponse, 0);
        HttpEntity entity = httpResponse.getEntity();
        String lastPathSegment = C0C4.A04(this.A02).getLastPathSegment();
        if (entity != null && lastPathSegment != null) {
            String value = entity.getContentType().getValue();
            if (value != null) {
                int length = lastPathSegment.length() - 1;
                int iA05 = AbstractC18130li.A05(lastPathSegment, '.', length);
                if (iA05 < 0 || iA05 == length) {
                    String strA0c = AnonymousClass001.A0c(value, C53X.A02);
                    if (strA0c == null) {
                        strA0c = C53X.A00.getExtensionFromMimeType(value);
                    }
                    if (strA0c != null) {
                        lastPathSegment = AbstractC10760Rg.A0b(lastPathSegment, strA0c, '.');
                    }
                } else {
                    C24750yX.A0C(lastPathSegment.substring(iA05 + 1));
                }
            }
            try {
                C09370Kj c09370KjA01 = C48683NKe.A01(this.A00, lastPathSegment);
                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(c09370KjA01);
                try {
                    entity.writeTo(fileOutputStreamA0b);
                    fileOutputStreamA0b.close();
                    return c09370KjA01;
                } finally {
                }
            } catch (IOException e) {
                C18960nH.A0J("MediaFileDownloader", "Failed to write downloaded file to disk", e);
                C09370Kj c09370KjA012 = C48683NKe.A01(this.A00, lastPathSegment);
                if (c09370KjA012 != null && c09370KjA012.exists()) {
                    c09370KjA012.delete();
                }
            }
        }
        return null;
    }
}
