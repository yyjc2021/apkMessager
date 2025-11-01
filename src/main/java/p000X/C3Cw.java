package p000X;

import java.util.Map;

/* renamed from: X.3Cw, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3Cw {
    public long A00;
    public long A01;
    public String A02;
    public String A03;
    public Map A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C3Cw) {
                C3Cw c3Cw = (C3Cw) obj;
                if (!C24750yX.areEqual(this.A03, c3Cw.A03) || !C24750yX.areEqual(this.A02, c3Cw.A02) || !C24750yX.areEqual(this.A04, c3Cw.A04) || this.A01 != c3Cw.A01 || this.A00 != c3Cw.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A01, AnonymousClass002.A03(this.A04, AnonymousClass001.A04(this.A02, this.A03.hashCode() * 31)));
        long j = this.A00;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EventData(type=");
        sbA0k.append(this.A03);
        sbA0k.append(", renderStateId=");
        sbA0k.append(this.A02);
        sbA0k.append(", attributes=");
        sbA0k.append(this.A04);
        sbA0k.append(AbstractC22351AkC.A00(9));
        sbA0k.append(this.A01);
        sbA0k.append(", startTime=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
