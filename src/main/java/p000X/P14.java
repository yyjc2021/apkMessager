package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes10.dex */
public final class P14 extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public P1K A0C;
    public Integer A0D;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P14) {
                P14 p14 = (P14) obj;
                if (this.A02 != p14.A02 || this.A00 != p14.A00 || this.A01 != p14.A01 || this.A0D != p14.A0D || !C24750yX.areEqual(this.A0C, p14.A0C) || this.A0A != p14.A0A || this.A09 != p14.A09 || this.A08 != p14.A08 || this.A06 != p14.A06 || this.A05 != p14.A05 || this.A03 != p14.A03 || this.A04 != p14.A04 || this.A0B != p14.A0B || this.A07 != p14.A07) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = ((((this.A02 * 31) + this.A00) * 31) + this.A01) * 31;
        Integer num = this.A0D;
        return ((((((((((((((((AnonymousClass002.A03(this.A0C, (i + (num == null ? 0 : C18Q.A03(num, AbstractC53229Q8c.A00(num)))) * 31) + this.A0A) * 31) + this.A09) * 31) + this.A08) * 31) + this.A06) * 31) + this.A05) * 31) + this.A03) * 31) + this.A04) * 31) + this.A0B) * 31) + this.A07;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SeekStatistics(goodSeekCeilingMs=");
        sbA0k.append(this.A02);
        sbA0k.append(", acceptableSeekCeilingMs=");
        sbA0k.append(this.A00);
        sbA0k.append(", badSeekCeilingMs=");
        sbA0k.append(this.A01);
        sbA0k.append(", reason=");
        Integer num = this.A0D;
        sbA0k.append(num != null ? AbstractC53229Q8c.A00(num) : StrictModeDI.empty);
        sbA0k.append(", timeToSeekBuckets=");
        sbA0k.append(this.A0C);
        sbA0k.append(", timeToSeekTotalMs=");
        sbA0k.append(this.A0A);
        sbA0k.append(", timeToFirstFrameTotalMs=");
        sbA0k.append(this.A09);
        sbA0k.append(", timeToFirstFrameCount=");
        sbA0k.append(this.A08);
        sbA0k.append(", minTimeToFirstFrameMs=");
        sbA0k.append(this.A06);
        sbA0k.append(", maxTimeToRenderFrameTotalMs=");
        sbA0k.append(this.A05);
        sbA0k.append(", maxTimeToRenderFrameCount=");
        sbA0k.append(this.A03);
        sbA0k.append(", maxTimeToRenderFrameMs=");
        sbA0k.append(this.A04);
        sbA0k.append(", totalRenderedFrames=");
        sbA0k.append(this.A0B);
        sbA0k.append(", operationCount=");
        return AbstractC36440HSv.A0h(sbA0k, this.A07);
    }
}
