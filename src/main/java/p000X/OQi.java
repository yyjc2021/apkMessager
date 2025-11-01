package p000X;

import java.util.HashMap;
import java.util.Map;
import org.apache.http.Header;
import org.apache.http.client.HttpResponseException;

/* loaded from: classes9.dex */
public final class OQi extends HttpResponseException implements OWK {
    public Throwable mCause;
    public C48021MsE mResponse;

    public static void A00(C867842a c867842a) {
        try {
            c867842a.A03();
        } catch (C79183m8 e) {
            HashMap mapA0w = AnonymousClass001.A0w();
            C4GG it = c867842a.A02.iterator();
            while (it.hasNext()) {
                Header header = (Header) it.next();
                mapA0w.put(header.getName(), header.getValue());
            }
            C48021MsE c48021MsE = new C48021MsE("", c867842a.A00, mapA0w);
            OQi oQi = new OQi(c48021MsE.A00, e.getMessage() != null ? e.getMessage() : "");
            oQi.mResponse = c48021MsE;
            oQi.mCause = e;
            throw oQi;
        }
    }

    @Override // p000X.OWK
    public Map BAo() {
        return this.mResponse.A02;
    }

    @Override // java.lang.Throwable
    public Throwable getCause() {
        return this.mCause;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = this.mCause.getMessage();
        return message == null ? "" : message;
    }
}
