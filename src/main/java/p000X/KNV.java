package p000X;

/* loaded from: classes8.dex */
public final class KNV implements InterfaceC44177KsL {
    public final InterfaceC44175KsJ A00;
    public final InterfaceC44178KsM A01;
    public final boolean A02;
    public final boolean A03;

    public KNV(InterfaceC44175KsJ interfaceC44175KsJ, InterfaceC44178KsM interfaceC44178KsM, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC44175KsJ, 1);
        this.A00 = interfaceC44175KsJ;
        this.A01 = interfaceC44178KsM;
        this.A02 = z;
        this.A03 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KNV) {
                KNV knv = (KNV) obj;
                if (!C24750yX.areEqual(this.A00, knv.A00) || !C24750yX.areEqual(this.A01, knv.A01) || this.A02 != knv.A02 || this.A03 != knv.A03) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(AnonymousClass002.A03(this.A01, C18N.A06(this.A00)), this.A02), this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LiveCapture(liveCaptureState=");
        sbA0k.append(this.A00);
        sbA0k.append(", detectorState=");
        sbA0k.append(this.A01);
        sbA0k.append(", faceTracked=");
        sbA0k.append(this.A02);
        sbA0k.append(", requestCameraPermission=");
        return AbstractC36440HSv.A0i(sbA0k, this.A03);
    }
}
