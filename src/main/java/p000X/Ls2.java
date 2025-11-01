package p000X;

import android.view.View;
import com.facebook.litho.LithoView;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class Ls2 extends LithoView implements OZ1 {
    public String A00;
    public InterfaceC50540OXo A01;

    @Override // p000X.OZ1
    public View BNo() {
        return this;
    }

    @Override // p000X.OZ1
    public void BSW(boolean z) {
    }

    @Override // p000X.OZ1
    public void By5() {
    }

    @Override // p000X.OZ1
    public void C7J() {
    }

    @Override // p000X.OZ1
    public void C7N() {
    }

    @Override // p000X.OZ1
    public void Cwt(InterfaceC50540OXo interfaceC50540OXo) {
        C24750yX.A0G(interfaceC50540OXo, 0);
        this.A01 = interfaceC50540OXo;
    }

    @Override // p000X.OZ1
    public void CzW(boolean z) {
    }

    @Override // p000X.OZ1
    public void D0x(int i) {
    }

    @Override // p000X.OZ1
    public void D18(int i) {
    }

    @Override // p000X.OZ1
    public void D3e(boolean z, boolean z2) {
    }

    @Override // p000X.OZ1
    public void reset() {
        String str = this.A00;
        C195409Jn c195409Jn = new C195409Jn();
        c195409Jn.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A10(c195409Jn);
    }
}
