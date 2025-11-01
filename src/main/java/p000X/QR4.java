package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class QR4 {
    public long A03 = -1;
    public long A00 = -1;
    public long A02 = -1;
    public long A01 = -1;
    public String A05 = "";
    public String A04 = "";

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                QR4 qr4 = (QR4) obj;
                if (this.A03 != qr4.A03 || this.A00 != qr4.A00 || this.A02 != qr4.A02 || this.A01 != qr4.A01 || !C24750yX.areEqual(this.A05, qr4.A05) || !C24750yX.areEqual(this.A04, qr4.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.A03), Long.valueOf(this.A00), Long.valueOf(this.A02), Long.valueOf(this.A01), this.A05, this.A04});
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("startReadTimeUs:");
        sbA0k.append(this.A03);
        sbA0k.append("\nendReadTimeUs:");
        sbA0k.append(this.A00);
        sbA0k.append("\nframeBeforeStartReadTimeUs:");
        sbA0k.append(this.A02);
        sbA0k.append("\nframeAfterEndReadTimeUs:");
        sbA0k.append(this.A01);
        sbA0k.append("\ntrackInfoMap:");
        sbA0k.append(this.A05);
        sbA0k.append("\nexceptions:");
        String strA0e = AnonymousClass001.A0e(this.A04, sbA0k);
        C24750yX.A0C(strA0e);
        return strA0e;
    }
}
