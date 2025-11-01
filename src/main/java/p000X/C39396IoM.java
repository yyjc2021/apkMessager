package p000X;

/* renamed from: X.IoM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39396IoM extends AbstractC40093J0h {
    public int A00;
    public long A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39396IoM) {
                C39396IoM c39396IoM = (C39396IoM) obj;
                if (this.A00 != c39396IoM.A00 || this.A01 != c39396IoM.A01 || this.A02 != c39396IoM.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(((this.A00 * 31) + ((int) this.A01)) * 31, this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BackgroundColor(startValue=");
        sbA0k.append(0);
        sbA0k.append(", endValue=");
        sbA0k.append(this.A00);
        sbA0k.append(", durationMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", isFixedBehindContent=");
        return AbstractC36440HSv.A0i(sbA0k, this.A02);
    }
}
