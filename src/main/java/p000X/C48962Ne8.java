package p000X;

import android.content.Context;

/* renamed from: X.Ne8, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48962Ne8 implements InterfaceC44628Kzm {
    public final /* synthetic */ int A00;
    public final /* synthetic */ EnumC36980HgU A01;
    public final /* synthetic */ LGO A02;
    public final /* synthetic */ C49946O5f A03;
    public final /* synthetic */ HTZ A04;
    public final /* synthetic */ InterfaceC50496OVj A05;

    public C48962Ne8(EnumC36980HgU enumC36980HgU, LGO lgo, C49946O5f c49946O5f, HTZ htz, InterfaceC50496OVj interfaceC50496OVj, int i) {
        this.A04 = htz;
        this.A01 = enumC36980HgU;
        this.A00 = i;
        this.A05 = interfaceC50496OVj;
        this.A02 = lgo;
        this.A03 = c49946O5f;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        C24750yX.A0G(context, 0);
        String strA05 = LFN.A05(this.A04);
        EnumC36980HgU enumC36980HgU = this.A01;
        int i = this.A00;
        InterfaceC50496OVj interfaceC50496OVj = this.A05;
        Integer numA00 = AbstractC47455MiP.A00(i);
        LGO lgo = this.A02;
        C49946O5f c49946O5f = this.A03;
        HYD hyd = c49946O5f.A04;
        C24750yX.A0G(lgo, 3);
        C44944LDo c44944LDoA00 = NO5.A00(context);
        if (c44944LDoA00 == null) {
            throw AnonymousClass001.A0P("Cannot push a new Screen without an existing bottom sheet.");
        }
        InterfaceC50568OZd interfaceC50568OZdA01 = NP3.A01(context, lgo, NP3.A00(c44944LDoA00), hyd, c49946O5f, strA05);
        C44935LDd c44935LDd = new C44935LDd(enumC36980HgU);
        C24750yX.A0G(C44945LDp.A05, 0);
        c44944LDoA00.A02(interfaceC50568OZdA01, new C44933LDb(C44943LDn.A01(interfaceC50496OVj, numA00), c44935LDd));
    }
}
