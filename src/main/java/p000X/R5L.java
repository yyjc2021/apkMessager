package p000X;

import com.facebook.cameracore.mediapipeline.services.uicontrol.PickerConfiguration;

/* loaded from: classes10.dex */
public final class R5L implements InterfaceC21880Abz {
    public final PickerConfiguration A00;
    public final Integer A01;
    public final String A02;
    public final boolean A03;

    public R5L(C53476QJa c53476QJa) {
        this.A02 = c53476QJa.A02;
        this.A00 = c53476QJa.A00;
        this.A01 = c53476QJa.A01;
        this.A03 = c53476QJa.A03;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof R5L) {
                R5L r5l = (R5L) obj;
                if (!C24750yX.areEqual(this.A02, r5l.A02) || !C24750yX.areEqual(this.A00, r5l.A00) || !C24750yX.areEqual(this.A01, r5l.A01) || this.A03 != r5l.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A01, C2N6.A04(this.A00, C2N6.A03(this.A02))), this.A03);
    }
}
