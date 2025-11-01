package p000X;

import com.google.common.collect.ImmutableMap;

/* renamed from: X.GgR */
/* loaded from: classes7.dex */
public final class C34850GgR implements HMR {
    public final C35291fi A00 = (C35291fi) C272118f.A01(65723);

    @Override // p000X.HMR
    public void CjL(ImmutableMap immutableMap) {
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        C4GG it = immutableMap.keySet().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!strA0h.equals("fb_uid") && !strA0h.equals("fb_nonce")) {
                c2l6A0v.A0r(strA0h, AbstractC165607oQ.A1A(immutableMap, strA0h));
            }
        }
        C35291fi c35291fi = this.A00;
        if (C30483EPo.A00 == null) {
            synchronized (C30483EPo.class) {
                if (C30483EPo.A00 == null) {
                    C30483EPo.A00 = new C30483EPo(c35291fi);
                }
            }
        }
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30483EPo.A00, "msite_upsell_promo_installed");
        if (abstractC62122riA0G.A0C()) {
            abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "product_foundation");
            abstractC62122riA0G.A04(c2l6A0v, "referrer");
            abstractC62122riA0G.A03();
        }
    }
}
