package p000X;

import com.google.common.collect.ImmutableList;
import org.apache.http.NameValuePair;

/* renamed from: X.40w */
/* loaded from: classes3.dex */
public final class C864940w {
    public final C1D3 A00;
    public final InterfaceC12750aj A01;
    public final AnonymousClass067 A02;

    public C864940w() {
        C1D3 c1d3 = (C1D3) C272118f.A01(16469);
        C90884Ma c90884Ma = new C90884Ma(this, 3);
        AnonymousClass067 anonymousClass067 = (AnonymousClass067) C272118f.A01(65734);
        this.A00 = c1d3;
        this.A01 = c90884Ma;
        this.A02 = anonymousClass067;
    }

    public C06T A00(C864740u c864740u) {
        C06T c06tA02 = c864740u.A07;
        if (c06tA02 == null) {
            c06tA02 = this.A02.A02();
            ImmutableList immutableListM410of = c864740u.A0C;
            if (immutableListM410of == null) {
                immutableListM410of = ImmutableList.m410of();
            }
            C4GG it = immutableListM410of.iterator();
            while (it.hasNext()) {
                NameValuePair nameValuePair = (NameValuePair) it.next();
                C06T.A00(c06tA02, nameValuePair.getValue(), nameValuePair.getName());
            }
        }
        C06T.A00(c06tA02, this.A00.A01(), "locale");
        Object obj = this.A01.get();
        if (obj != null) {
            C06T.A00(c06tA02, obj, "client_country_code");
        }
        return c06tA02;
    }
}
