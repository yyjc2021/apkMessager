package p000X;

/* renamed from: X.DhZ */
/* loaded from: classes6.dex */
public final class RunnableC28836DhZ implements Runnable {
    public static final String __redex_internal_original_name = "ContentSearchLoaderService$1";
    public final /* synthetic */ C27527Cwj A00;
    public final /* synthetic */ C27556CxS A01;
    public final /* synthetic */ Object A02;

    public RunnableC28836DhZ(C27527Cwj c27527Cwj, C27556CxS c27556CxS, Object obj) {
        this.A01 = c27556CxS;
        this.A00 = c27527Cwj;
        this.A02 = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        C44101wk c44101wk;
        boolean z;
        C27527Cwj c27527Cwj;
        C27556CxS c27556CxS = this.A01;
        C27527Cwj c27527Cwj2 = (C27527Cwj) c27556CxS.A06.get();
        if (c27527Cwj2 != null) {
            boolean z2 = c27556CxS.A0A;
            if (z2 && (c27527Cwj = this.A00) != null) {
                c27527Cwj.A00(null, null);
            }
            if (c27556CxS.A04.getAndSet(false)) {
                c44101wk = c27527Cwj2.A00;
                C89744Gn c89744Gn = c44101wk.A0V() == null ? null : ((C25630Bzi) c44101wk.A0V()).A02;
                z = true;
                if (c89744Gn != null) {
                    Object obj = c27527Cwj2.A01;
                    C27064CoF c27064CoF = new C27064CoF();
                    c27064CoF.A00 = obj;
                    c89744Gn.A00(c27064CoF);
                }
                EnumC46569MFw enumC46569MFw = EnumC46569MFw.INITIAL_STATE;
                if (c44101wk.A0V() != null) {
                    c44101wk.A0S(AbstractC22360AkL.A0R(enumC46569MFw), "updateState:ContentSearchLoaderSection.updateLoadingState");
                }
            } else {
                Object obj2 = this.A02;
                boolean z3 = z2 || c27556CxS.A08;
                c44101wk = c27527Cwj2.A00;
                C89744Gn c89744Gn2 = c44101wk.A0V() == null ? null : ((C25630Bzi) c44101wk.A0V()).A02;
                z = false;
                if (c89744Gn2 != null) {
                    C27064CoF c27064CoF2 = new C27064CoF();
                    c27064CoF2.A00 = obj2;
                    c89744Gn2.A00(c27064CoF2);
                }
                EnumC46569MFw enumC46569MFw2 = EnumC46569MFw.DOWNLOADING_STATE;
                if (c44101wk.A0V() != null) {
                    c44101wk.A0S(AbstractC22360AkL.A0R(enumC46569MFw2), "updateState:ContentSearchLoaderSection.updateLoadingState");
                }
                if (c27527Cwj2.A02 || z3) {
                    z = true;
                }
            }
            AbstractC90174Ip.A0L(c44101wk, C0RG.A01, null, z);
        }
    }
}
