package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class HCV implements Runnable {
    public static final String __redex_internal_original_name = "HomeDrawerFragmentBase$logUpdateContent$1";
    public final /* synthetic */ AbstractC140106h3 A00;
    public final /* synthetic */ List A01;

    public HCV(AbstractC140106h3 abstractC140106h3, List list) {
        this.A00 = abstractC140106h3;
        this.A01 = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C23973BVo c23973BVo;
        AbstractC140106h3 abstractC140106h3 = this.A00;
        GI6 gi6 = abstractC140106h3.A04;
        if (gi6 == null) {
            str = "drawerSurfaceBadgeLogger";
        } else {
            if (abstractC140106h3.A00 != null) {
                List<BRJ> list = this.A01;
                C24750yX.A0G(list, 1);
                for (BRJ brj : list) {
                    C2GH c2ghA00 = GI6.A00(brj);
                    if (c2ghA00 != null && (c23973BVo = (C23973BVo) brj.A04.A00(C23973BVo.A01)) != null) {
                        C2GA.A00(C2GJ.DRAWER, c2ghA00, new C2GP(C2GN.COUNT, c23973BVo.A00), (C2GA) C273418w.A0D(gi6.A00));
                    }
                }
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
