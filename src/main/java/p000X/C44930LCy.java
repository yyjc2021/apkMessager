package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;
import org.apache.http.Header;

/* renamed from: X.LCy */
/* loaded from: classes9.dex */
public final class C44930LCy implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "ResumableUploadGetMethod";
    public final FbUserSession A00;

    public C44930LCy(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        LCx lCx = (LCx) obj;
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        AbstractC44810L6p.A1F(c864640tA0G, "Resumable-Upload-Get");
        c864640tA0G.A0J = lCx.A00();
        c864640tA0G.A0Y = true;
        c864640tA0G.A0F = lCx.A00;
        c864640tA0G.A06 = C0RG.A00;
        c864640tA0G.A08 = C0RG.A01;
        c864640tA0G.A0C = lCx.A01;
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        OQi.A00(c867842a);
        HashMap mapA0w = AnonymousClass001.A0w();
        C4GG it = c867842a.A02.iterator();
        while (it.hasNext()) {
            Header header = (Header) it.next();
            mapA0w.put(header.getName(), header.getValue());
        }
        return new C48021MsE(c867842a.A02(), c867842a.A00, mapA0w);
    }
}
