package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes10.dex */
public final class P1J extends C0JW {

    /* renamed from: $t */
    public final int f3110$t;
    public Object A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final Object A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public P1J(int i) {
        this((P1K) null, (P1K) null, 0, 0, 0, 0, StringTreeSet.OFFSET_BASE_ENCODING);
        this.f3110$t = i;
        if (i != 0) {
        } else {
            this.f3110$t = 0;
            this(new P1K(), C0RG.A00, 0, 0, Integer.MAX_VALUE, 0, 0);
        }
    }

    public boolean equals(Object obj) {
        switch (this.f3110$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof P1J)) {
                    return false;
                }
                P1J p1j = (P1J) obj;
                return p1j.f3110$t == 0 && this.A02 == p1j.A02 && C24750yX.areEqual(this.A00, p1j.A00) && this.A01 == p1j.A01 && this.A05 == p1j.A05 && this.A04 == p1j.A04 && this.A03 == p1j.A03 && this.A06 == p1j.A06;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof P1J)) {
                    return false;
                }
                P1J p1j2 = (P1J) obj;
                return p1j2.f3110$t == 1 && this.A04 == p1j2.A04 && C24750yX.areEqual(this.A00, p1j2.A00) && this.A03 == p1j2.A03 && this.A02 == p1j2.A02 && this.A05 == p1j2.A05 && this.A01 == p1j2.A01 && C24750yX.areEqual(this.A06, p1j2.A06);
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int iA03;
        int iHashCode;
        switch (this.f3110$t) {
            case 0:
                iA03 = (((((((AnonymousClass002.A03(this.A00, this.A02 * 31) + this.A01) * 31) + this.A05) * 31) + this.A04) * 31) + this.A03) * 31;
                Integer num = (Integer) this.A06;
                iHashCode = C18Q.A03(num, AbstractC53228Q8b.A00(num));
                break;
            case 1:
                iA03 = (((((((AnonymousClass002.A03(this.A00, this.A04 * 31) + this.A03) * 31) + this.A02) * 31) + this.A05) * 31) + this.A01) * 31;
                iHashCode = this.A06.hashCode();
                break;
            default:
                return super.hashCode();
        }
        return iA03 + iHashCode;
    }

    public String toString() {
        StringBuilder sbA0k;
        switch (this.f3110$t) {
            case 0:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("SeekSessionMetrics(avgTimeToSeekMs=");
                sbA0k.append(this.A02);
                sbA0k.append(", timeToSeekBuckets=");
                sbA0k.append(this.A00);
                sbA0k.append(", avgTimeToFirstFrameMs=");
                sbA0k.append(this.A01);
                sbA0k.append(", minTimeToFirstFrameMs=");
                sbA0k.append(this.A05);
                sbA0k.append(", maxTimeToRenderFrameMs=");
                sbA0k.append(this.A04);
                sbA0k.append(", fps=");
                sbA0k.append(this.A03);
                sbA0k.append(", fpsBucket=");
                Integer num = (Integer) this.A06;
                sbA0k.append(num != null ? AbstractC53228Q8b.A00(num) : StrictModeDI.empty);
                break;
            case 1:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("SeekSummaryMetrics(avgTimeToSeekMs=");
                sbA0k.append(this.A04);
                sbA0k.append(", timeToSeekBuckets=");
                sbA0k.append(this.A00);
                sbA0k.append(", avgTimeToFirstFrameMs=");
                sbA0k.append(this.A03);
                sbA0k.append(", avgMaxTimeToRenderFrameMs=");
                sbA0k.append(this.A02);
                sbA0k.append(", maxTimeToRenderFrameMs=");
                sbA0k.append(this.A05);
                sbA0k.append(", avgFps=");
                sbA0k.append(this.A01);
                sbA0k.append(", fpsBuckets=");
                sbA0k.append(this.A06);
                break;
            default:
                return super.toString();
        }
        return C18P.A0o(sbA0k);
    }

    public P1J(P1K p1k, P1K p1k2, int i, int i2, int i3, int i4, int i5) {
        this.f3110$t = 1;
        i = (i5 & 1) != 0 ? 0 : i;
        p1k = (i5 & 2) != 0 ? new P1K() : p1k;
        i2 = (i5 & 4) != 0 ? 0 : i2;
        i3 = (i5 & 8) != 0 ? 0 : i3;
        int i6 = (i5 & 32) == 0 ? i4 : 0;
        p1k2 = (i5 & 64) != 0 ? new P1K() : p1k2;
        this.f3110$t = 1;
        C18O.A1P(p1k, 2, p1k2);
        this.A04 = i;
        this.A00 = p1k;
        this.A03 = i2;
        this.A02 = i3;
        this.A05 = 0;
        this.A01 = i6;
        this.A06 = p1k2;
    }

    public P1J(P1K p1k, Integer num, int i, int i2, int i3, int i4, int i5) {
        this.f3110$t = 0;
        C18O.A1P(p1k, 2, num);
        this.A02 = i;
        this.A00 = p1k;
        this.A01 = i2;
        this.A05 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A06 = num;
    }
}
