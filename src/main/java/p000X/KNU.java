package p000X;

/* loaded from: classes8.dex */
public final class KNU implements InterfaceC44177KsL {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KNU) && this.A00 == ((KNU) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("SwapMeConsent(cameraPermissionGranted=", ')', this.A00);
    }
}
