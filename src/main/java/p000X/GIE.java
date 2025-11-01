package p000X;

/* loaded from: classes7.dex */
public final class GIE {
    public final C34375GKo A00;
    public final C35291fi A01;

    public GIE() {
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        C34375GKo c34375GKo = (C34375GKo) C272118f.A01(100825);
        this.A01 = c35291fi;
        this.A00 = c34375GKo;
    }

    public static final void A00(C118265hN c118265hN, GIE gie, String str, String str2) {
        I8V i8vBHs;
        C2R7 c2r7A0H = ECF.A0H(str);
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "pages_public_view");
        String strA0m = null;
        if (c118265hN != null && (i8vBHs = c118265hN.BHs()) != null) {
            strA0m = i8vBHs.A0m();
        }
        c2r7A0H.A0E("page_id", strA0m);
        if (str2 != null) {
            c2r7A0H.A0E("url", str2);
        }
        C35291fi c35291fi = gie.A01;
        if (C30481EPm.A00 == null) {
            synchronized (C30481EPm.class) {
                if (C30481EPm.A00 == null) {
                    C30481EPm.A00 = new C30481EPm(c35291fi);
                }
            }
        }
        C30481EPm.A00.A03(c2r7A0H);
    }
}
