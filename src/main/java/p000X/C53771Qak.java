package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.HashMap;

/* renamed from: X.Qak */
/* loaded from: classes10.dex */
public final class C53771Qak {
    public static final Integer A0A = AbstractC22354AkF.A0s();
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final String A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;

    public C53771Qak(C53508QKt c53508QKt) {
        int iMin;
        this.A05 = c53508QKt.A05;
        this.A04 = c53508QKt.A04;
        int i = c53508QKt.A03;
        this.A03 = i;
        this.A06 = c53508QKt.A08;
        Integer num = c53508QKt.A06;
        if (num != null) {
            iMin = num.intValue();
        } else {
            iMin = Math.min((int) (r3 * r2 * 0.07d * i * (c53508QKt.A07 == null ? A0A : r5).intValue()), 10000000);
            double d = c53508QKt.A00;
            if (d > 1.0d) {
                iMin = (int) (iMin * d);
                if (c53508QKt.A02 == 7) {
                    iMin = (int) (iMin * 1.35d);
                }
            }
        }
        this.A00 = iMin;
        this.A07 = c53508QKt.A09;
        this.A08 = c53508QKt.A0A;
        this.A09 = c53508QKt.A0B;
        this.A01 = c53508QKt.A01;
        this.A02 = c53508QKt.A02;
    }

    public HashMap A00() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("profile", this.A06);
        AbstractC44810L6p.A1O("b_frames", mapA0w, this.A07);
        AbstractC44810L6p.A1O("explicitly_set_baseline", mapA0w, this.A08);
        mapA0w.put("size", AbstractC10760Rg.A0B(this.A05, this.A04, "x"));
        AbstractC44810L6p.A1M(TraceFieldType.Bitrate, mapA0w, this.A00);
        AbstractC44810L6p.A1M("framerate", mapA0w, this.A03);
        AbstractC44810L6p.A1M("iFrameIntervalS", mapA0w, 5);
        return mapA0w;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C53771Qak) {
                C53771Qak c53771Qak = (C53771Qak) obj;
                if (this.A05 != c53771Qak.A05 || this.A04 != c53771Qak.A04 || this.A00 != c53771Qak.A00 || this.A03 != c53771Qak.A03 || !this.A06.equals(c53771Qak.A06) || this.A01 != c53771Qak.A01 || this.A02 != c53771Qak.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AnonymousClass001.A04(this.A06, ((((((((this.A05 * 31) + this.A04) * 31) + this.A00) * 31) + this.A03) * 31) + 5) * 31) + 2) * 31) + this.A01) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoEncoderConfig{width=");
        sbA0k.append(this.A05);
        sbA0k.append(", height=");
        sbA0k.append(this.A04);
        sbA0k.append(", bitRate=");
        sbA0k.append(this.A00);
        sbA0k.append(", frameRate=");
        sbA0k.append(this.A03);
        sbA0k.append(", iFrameIntervalS=");
        sbA0k.append(5);
        sbA0k.append(", colorRange=");
        sbA0k.append("COLOR_RANGE_LIMITED");
        sbA0k.append(", colorStandard=");
        int i = this.A01;
        sbA0k.append(i != 1 ? i != 2 ? i != 4 ? i != 6 ? String.valueOf(i) : "COLOR_STANDARD_BT2020" : "COLOR_STANDARD_BT601_NTSC" : "COLOR_STANDARD_BT601_PAL" : "COLOR_STANDARD_BT709");
        sbA0k.append(", colorTransfer=");
        int i2 = this.A02;
        sbA0k.append(i2 != 3 ? i2 != 7 ? String.valueOf(i2) : "COLOR_TRANSFER_HLG" : "COLOR_TRANSFER_SDR_VIDEO");
        sbA0k.append(", profile='");
        AbstractC50866Og1.A1T(sbA0k, this.A06);
        sbA0k.append(", configureBFrames=");
        sbA0k.append(this.A07);
        sbA0k.append(", explicitlySetBaseline=");
        sbA0k.append(this.A08);
        sbA0k.append(", explicitlySetColorEncoding=");
        sbA0k.append(this.A09);
        sbA0k.append(", vendorParameters=");
        sbA0k.append((Object) null);
        sbA0k.append(", codecNames=");
        sbA0k.append(StrictModeDI.empty);
        return AnonymousClass001.A0f(sbA0k);
    }
}
