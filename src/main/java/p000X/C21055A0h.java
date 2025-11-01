package p000X;

/* renamed from: X.A0h */
/* loaded from: classes5.dex */
public final class C21055A0h {
    public final C273418w A01 = C273518x.A00(65723);
    public final C273418w A00 = AbstractC165607oQ.A0O();

    public static final AbstractC62122ri A00(C21055A0h c21055A0h, String str) {
        C35291fi c35291fi = (C35291fi) C273418w.A0D(c21055A0h.A01);
        if (C9Ab.A00 == null) {
            synchronized (C9Ab.class) {
                if (C9Ab.A00 == null) {
                    C9Ab.A00 = new C9Ab(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA3q = C9Ab.A00.A00.A3q(str);
        if (!abstractC62122riA3q.A0C()) {
            return null;
        }
        abstractC62122riA3q.A09("pigeon_reserved_keyword_module", "tap_button");
        return abstractC62122riA3q;
    }
}
