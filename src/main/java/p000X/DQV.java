package p000X;

import android.view.View;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class DQV implements InterfaceC44559Kyf {
    public C41681s6 A00;

    @Override // p000X.InterfaceC44559Kyf
    public /* bridge */ /* synthetic */ String AsA(Object obj) {
        C26157CUn c26157CUn = (C26157CUn) obj;
        C24750yX.A0G(c26157CUn, 0);
        return this.A00.A0P(c26157CUn.A00);
    }

    @Override // p000X.InterfaceC44559Kyf
    public /* bridge */ /* synthetic */ int Auh(Object obj) {
        return 0;
    }

    @Override // p000X.InterfaceC44559Kyf
    public /* bridge */ /* synthetic */ View BNy(View view, Object obj) {
        C26157CUn c26157CUn = (C26157CUn) obj;
        C24750yX.A0G(c26157CUn, 0);
        C41681s6 c41681s6 = this.A00;
        LithoView lithoView = c26157CUn.A02;
        if (lithoView != null) {
            return lithoView;
        }
        LithoView lithoView2 = new LithoView(c41681s6);
        C18P.A11(lithoView2, c26157CUn.A04);
        c26157CUn.A02 = lithoView2;
        return lithoView2;
    }

    @Override // p000X.InterfaceC44559Kyf
    public /* bridge */ /* synthetic */ void CeH(Object obj) {
    }
}
