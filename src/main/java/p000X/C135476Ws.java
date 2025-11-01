package p000X;

import java.util.Map;

/* renamed from: X.6Ws */
/* loaded from: classes4.dex */
public final class C135476Ws {
    public final C1SJ A00;
    public final C35291fi A01;

    public C135476Ws() {
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        C1SJ c1sj = (C1SJ) C272118f.A01(16618);
        this.A01 = c35291fi;
        this.A00 = c1sj;
    }

    public static final void A00(C135476Ws c135476Ws, String str, Map map) {
        C35291fi c35291fi = c135476Ws.A01;
        if (C7CR.A00 == null) {
            synchronized (C7CR.class) {
                if (C7CR.A00 == null) {
                    C7CR.A00 = new C7CR(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C7CR.A00.A00.A3q(str);
        if (abstractC62122riA3q.A0C()) {
            abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "mini_app_container");
            abstractC62122riA3q.A0B(map);
            abstractC62122riA3q.A03();
        }
    }
}
