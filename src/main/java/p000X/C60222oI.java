package p000X;

import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;

/* renamed from: X.2oI */
/* loaded from: classes2.dex */
public final class C60222oI {
    public static long A00(HttpResponse httpResponse) {
        Header firstHeader = httpResponse.getFirstHeader("Content-Length");
        if (firstHeader == null) {
            return -1L;
        }
        String value = firstHeader.getValue();
        try {
            if (value != null) {
                return Long.parseLong(value);
            }
            AnonymousClass066.A00(value);
            throw C0RU.createAndThrow();
        } catch (NumberFormatException e) {
            C18960nH.A05(C60222oI.class, "Failure parsing Content-Length header", e);
            return -1L;
        }
    }

    public static String A01(HttpResponse httpResponse) {
        String value;
        HttpEntity entity = httpResponse.getEntity();
        if (entity == null || entity.getContentType() == null) {
            value = null;
        } else {
            value = entity.getContentType().getValue();
            if (value != null) {
                return value;
            }
        }
        Header firstHeader = httpResponse.getFirstHeader("Content-Type");
        return firstHeader != null ? firstHeader.getValue() : value;
    }
}
