package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Cwj */
/* loaded from: classes6.dex */
public final class C27527Cwj {
    public final /* synthetic */ C44101wk A00;
    public final /* synthetic */ Object A01;
    public final /* synthetic */ boolean A02;

    public C27527Cwj(C44101wk c44101wk, Object obj, boolean z) {
        this.A00 = c44101wk;
        this.A01 = obj;
        this.A02 = z;
    }

    public void A00(C27201CqW c27201CqW, Object obj) {
        C44101wk c44101wk = this.A00;
        C89744Gn c89744Gn = c44101wk.A0V() == null ? null : ((C25630Bzi) c44101wk.A0V()).A01;
        if (c27201CqW == null) {
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C24750yX.A0G(immutableListM410of, 1);
            c27201CqW = new C27201CqW(immutableListM410of, null);
        }
        ImmutableList immutableList = c27201CqW.A00;
        if (c89744Gn != null) {
            if (obj == null) {
                obj = "";
            }
            String str = c27201CqW.A01;
            C27319CsZ c27319CsZ = new C27319CsZ();
            c27319CsZ.A04 = true;
            c27319CsZ.A01 = obj;
            c27319CsZ.A03 = null;
            c27319CsZ.A00 = immutableList;
            c27319CsZ.A02 = str;
            c89744Gn.A00(c27319CsZ);
        }
        EnumC46569MFw enumC46569MFw = EnumC46569MFw.IDLE_STATE;
        EnumC36982HgW enumC36982HgW = EnumC36982HgW.UNSET;
        if (c44101wk.A0V() != null) {
            c44101wk.A0S(AbstractC22352AkD.A0U(new Object[]{enumC46569MFw, null, enumC36982HgW, c27201CqW}, 0), "updateState:ContentSearchLoaderSection.updateState");
        }
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, immutableList.isEmpty());
    }
}
