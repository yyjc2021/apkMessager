package p000X;

import android.content.Context;

/* loaded from: classes9.dex */
public final class Ne3 implements InterfaceC44628Kzm {
    public final /* synthetic */ LGO A00;
    public final /* synthetic */ C49946O5f A01;
    public final /* synthetic */ HTZ A02;

    public Ne3(LGO lgo, C49946O5f c49946O5f, HTZ htz) {
        this.A02 = htz;
        this.A00 = lgo;
        this.A01 = c49946O5f;
    }

    @Override // p000X.InterfaceC44628Kzm
    public final void ASV(Context context, C118825ig c118825ig, Integer num) {
        C24750yX.A0G(context, 0);
        String strA05 = LFN.A05(this.A02);
        Integer num2 = C0RG.A0C;
        LGO lgo = this.A00;
        C49946O5f c49946O5f = this.A01;
        HYD hyd = c49946O5f.A04;
        C24750yX.A0G(lgo, 3);
        C44944LDo c44944LDoA00 = NO5.A00(context);
        if (c44944LDoA00 == null) {
            throw AnonymousClass001.A0P("Cannot push a new Screen without an existing bottom sheet.");
        }
        InterfaceC50568OZd interfaceC50568OZdA01 = NP3.A01(context, lgo, NP3.A00(c44944LDoA00), hyd, c49946O5f, strA05);
        C44935LDd c44935LDd = new C44935LDd(null);
        C24750yX.A0G(C44945LDp.A05, 0);
        c44944LDoA00.A02(interfaceC50568OZdA01, new C44933LDb(C44943LDn.A02(num2), c44935LDd));
    }
}
