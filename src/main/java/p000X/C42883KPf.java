package p000X;

import android.view.View;
import java.util.List;

/* renamed from: X.KPf */
/* loaded from: classes8.dex */
public final class C42883KPf implements InterfaceC44565Kyl {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C39570IrK A01;

    public C42883KPf(View view, C39570IrK c39570IrK) {
        this.A00 = view;
        this.A01 = c39570IrK;
    }

    @Override // p000X.InterfaceC44565Kyl
    public void C2r(C0VV c0vv) {
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CLg(C0VV c0vv) {
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CMu(C0A1 c0a1, List list) {
        C24750yX.A0G(c0a1, 0);
        C08290Eo c08290Eo = c0a1.A00;
        C0PO c0poA0C = c08290Eo.A0C(7);
        C24750yX.A0C(c0poA0C);
        this.A00.setPadding(0, AbstractC36435HSq.A19(this.A01.A0A).A0P ? 0 : c0poA0C.A03, 0, c08290Eo.A0J(8) ? 0 : c0poA0C.A00);
    }

    @Override // p000X.InterfaceC44565Kyl
    public void CVm(C0VM c0vm, C0VV c0vv) {
    }
}
