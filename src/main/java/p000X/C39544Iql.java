package p000X;

/* renamed from: X.Iql, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39544Iql extends J14 {
    public boolean A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39544Iql) && this.A00 == ((C39544Iql) obj).A00);
    }

    public int hashCode() {
        return AbstractC56782gY.A02(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0T("AllowMEmuCapture(cameraPermissionGranted=", ')', this.A00);
    }
}
