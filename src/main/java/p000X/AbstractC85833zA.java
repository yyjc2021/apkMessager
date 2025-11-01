package p000X;

import java.io.InputStream;
import java.util.Map;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.entity.InputStreamEntity;
import org.apache.http.message.BasicHttpResponse;

/* renamed from: X.3zA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC85833zA {
    public static HttpEntity A00(C85823z9 c85823z9, InputStream inputStream) throws NumberFormatException {
        long j;
        Map map = c85823z9.A01;
        String str = (String) map.get("Content-Length");
        if (str != null) {
            try {
                j = Long.parseLong(str);
            } catch (NumberFormatException unused) {
            }
        } else {
            j = -1;
        }
        InputStreamEntity inputStreamEntity = new InputStreamEntity(inputStream, j);
        String str2 = (String) map.get("Content-Encoding");
        if (str2 != null) {
            inputStreamEntity.setContentEncoding(str2);
        }
        String str3 = (String) map.get("Content-Type");
        if (str3 != null) {
            inputStreamEntity.setContentType(str3);
        }
        return inputStreamEntity;
    }

    public static HttpResponse A01(C85823z9 c85823z9) {
        int i = c85823z9.A00;
        String string = (String) AbstractC85843zB.A00.get(i);
        if (string == null) {
            string = Integer.toString(i);
        }
        BasicHttpResponse basicHttpResponse = new BasicHttpResponse(HttpVersion.HTTP_1_1, i, string);
        for (Map.Entry entry : c85823z9.A01.entrySet()) {
            basicHttpResponse.addHeader((String) entry.getKey(), (String) entry.getValue());
        }
        return basicHttpResponse;
    }
}
