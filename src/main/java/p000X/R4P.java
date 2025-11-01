package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;

/* loaded from: classes10.dex */
public final class R4P implements InterfaceC55906Rs8 {
    public final /* synthetic */ P1p A00;

    public R4P(P1p p1p) {
        this.A00 = p1p;
    }

    @Override // p000X.InterfaceC55906Rs8
    public void CJx(PickerConfiguration pickerConfiguration, String str) {
        if (str != null) {
            P1p p1p = this.A00;
            if (pickerConfiguration != null) {
                C53476QJa c53476QJaA00 = P1p.A00(p1p);
                c53476QJaA00.A02 = str;
                c53476QJaA00.A00 = pickerConfiguration;
                c53476QJaA00.A01 = Integer.valueOf(pickerConfiguration.mSelectedIndex);
                p1p.A0a(new R5L(c53476QJaA00));
            }
        }
    }

    @Override // p000X.InterfaceC55906Rs8
    public void CJy() {
        P1p p1p = this.A00;
        C53476QJa c53476QJaA00 = P1p.A00(p1p);
        c53476QJaA00.A03 = false;
        p1p.A0a(new R5L(c53476QJaA00));
    }

    @Override // p000X.InterfaceC55906Rs8
    public void CJz(int i) {
        P1p p1p = this.A00;
        C53476QJa c53476QJaA00 = P1p.A00(p1p);
        c53476QJaA00.A01 = Integer.valueOf(i);
        p1p.A0a(new R5L(c53476QJaA00));
    }

    @Override // p000X.InterfaceC55906Rs8
    public void CK1() {
        P1p p1p = this.A00;
        C53476QJa c53476QJaA00 = P1p.A00(p1p);
        c53476QJaA00.A03 = AbstractC93754aD.A1U(((C8GR) ((InterfaceC22289Aj9) C273418w.A0D(p1p.A02))).A02, 2);
        p1p.A0a(new R5L(c53476QJaA00));
    }
}
