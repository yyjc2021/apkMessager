package p000X;

import com.google.common.collect.RegularImmutableMap;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class RH9 implements InterfaceC56105Rw5 {
    public C53717QYy A00;
    public final ArrayList A01 = AnonymousClass001.A0u(1);

    @Override // p000X.InterfaceC56105Rw5
    public /* synthetic */ Map BAo() {
        if (!(this instanceof Pbm)) {
            return Collections.emptyMap();
        }
        HttpURLConnection httpURLConnection = ((Pbm) this).A07;
        if (httpURLConnection == null) {
            return RegularImmutableMap.A03;
        }
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        C51924PNv c51924PNv = new C51924PNv();
        c51924PNv.A00 = headerFields;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51924PNv;
    }
}
