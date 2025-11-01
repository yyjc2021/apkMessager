package p000X;

import android.view.View;

/* renamed from: X.Ndu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48950Ndu implements OXU {
    public final /* synthetic */ LDY A00;
    public final /* synthetic */ LEK A01;
    public final /* synthetic */ boolean A02;

    public C48950Ndu(LDY ldy, LEK lek, boolean z) {
        this.A00 = ldy;
        this.A01 = lek;
        this.A02 = z;
    }

    @Override // p000X.OXU
    public void C20(int i) {
    }

    @Override // p000X.OXU
    public void CLC(View view, int i) {
        LDY ldy = this.A00;
        ldy.requestLayout();
        ldy.invalidate();
    }

    @Override // p000X.OXU
    public void CLH(View view, InterfaceC50439OSs interfaceC50439OSs) {
        LEK lek = this.A01;
        LEH leh = lek.A0A;
        leh.A0A.remove(this);
        if (this.A02) {
            lek.A06 = null;
            leh.A00 = -1;
            leh.A07.A0A(null);
        }
    }
}
