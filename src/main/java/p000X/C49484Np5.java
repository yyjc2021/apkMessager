package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.InputStream;
import java.util.HashMap;
import org.apache.http.Header;
import redex.C$StoreFenceHelper;

/* renamed from: X.Np5 */
/* loaded from: classes9.dex */
public final class C49484Np5 implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "UploadRequestPostMethod";
    public final FbUserSession A00;

    public C49484Np5(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        N13 n13 = (N13) obj;
        String str = n13.A06;
        Integer num = C0RG.A01;
        if (str.contains("rupload") && C18N.A1X(C1CO.A08(), 36312737316935290L)) {
            num = C0RG.A00;
        }
        C864640t c864640tA0G = AbstractC44810L6p.A0G();
        ECF.A1P(c864640tA0G, n13.A04);
        c864640tA0G.A0J = n13.A00();
        boolean z = n13.A09;
        c864640tA0G.A0Y = !z;
        c864640tA0G.A0T = z;
        c864640tA0G.A0R = z;
        c864640tA0G.A0N = n13.A08;
        c864640tA0G.A0F = n13.A05;
        c864640tA0G.A06 = C0RG.A00;
        c864640tA0G.A08 = num;
        c864640tA0G.A0C = str;
        c864640tA0G.A0H = n13.A07;
        InputStream inputStream = n13.A03;
        if (inputStream != null) {
            c864640tA0G.A07 = C0RG.A0N;
            C92224Sv c92224Sv = new C92224Sv();
            c92224Sv.A02 = null;
            c92224Sv.A03 = inputStream;
            c92224Sv.A01 = 0;
            c92224Sv.A00 = -1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c864640tA0G.A03 = c92224Sv;
        } else {
            File file = n13.A02;
            if (file != null) {
                c864640tA0G.A07 = C0RG.A0N;
                c864640tA0G.A05(file, n13.A00, n13.A01);
            }
        }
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
