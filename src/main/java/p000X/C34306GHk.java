package p000X;

/* renamed from: X.GHk */
/* loaded from: classes7.dex */
public final class C34306GHk {
    public final C35291fi A00 = (C35291fi) C272118f.A01(65723);

    public static final void A00(C34306GHk c34306GHk, Long l, String str, String str2, String str3) {
        C2R7 c2r7A0H = ECF.A0H(str);
        c2r7A0H.A0E("pigeon_reserved_keyword_module", "pages_public_view");
        c2r7A0H.A0E("page_id", str2);
        if (l != null) {
            c2r7A0H.A0D("view_profile_duration_ms", l.longValue());
        }
        if (str3 != null) {
            c2r7A0H.A0E(AbstractC165597oP.A00(400), str3);
        }
        C35291fi c35291fi = c34306GHk.A00;
        if (C30480EPl.A00 == null) {
            synchronized (C30480EPl.class) {
                if (C30480EPl.A00 == null) {
                    C30480EPl.A00 = new C30480EPl(c35291fi);
                }
            }
        }
        C30480EPl.A00.A03(c2r7A0H);
    }
}
