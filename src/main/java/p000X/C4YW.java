package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import org.apache.http.client.HttpResponseException;

/* renamed from: X.4YW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4YW extends HttpResponseException implements OWK {
    public final Map mResponseHeaders;

    @NeverInline
    public C4YW(String str, Throwable th, Map map, int i) {
        super(i, str == null ? "" : str);
        initCause(th);
        this.mResponseHeaders = map;
    }

    @Override // p000X.OWK
    public Map BAo() {
        return this.mResponseHeaders;
    }
}
