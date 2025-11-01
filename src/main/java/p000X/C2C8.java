package p000X;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;

/* renamed from: X.2C8 */
/* loaded from: classes2.dex */
public class C2C8 {
    public static boolean A0D;
    public static final C2C8 A0E = new C2C8(new C2CA());
    public final int A00;
    public final int A01;
    public final Bitmap.Config A02;
    public final Bitmap.Config A03;
    public final ColorSpace A04;
    public final C5K8 A05;
    public final InterfaceC75693dT A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;

    public C2C8(C2CA c2ca) {
        this.A01 = c2ca.A01;
        this.A00 = c2ca.A00;
        this.A08 = c2ca.A08;
        this.A0B = c2ca.A0C;
        this.A0A = c2ca.A0B;
        this.A07 = c2ca.A07;
        this.A09 = c2ca.A0A;
        this.A03 = c2ca.A03;
        this.A02 = c2ca.A02;
        this.A06 = c2ca.A06;
        this.A05 = c2ca.A05;
        this.A04 = c2ca.A04;
        this.A0C = c2ca.A09;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C2C8 c2c8 = (C2C8) obj;
                if (this.A01 != c2c8.A01 || this.A00 != c2c8.A00 || this.A08 != c2c8.A08 || this.A0B != c2c8.A0B || this.A0A != c2c8.A0A || this.A07 != c2c8.A07 || this.A09 != c2c8.A09 || ((!this.A0C && (this.A03 != c2c8.A03 || this.A02 != c2c8.A02)) || this.A06 != c2c8.A06 || this.A05 != c2c8.A05 || this.A04 != c2c8.A04)) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iOrdinal = (((((((((((this.A01 * 31) + this.A00) * 31) + (this.A08 ? 1 : 0)) * 31) + (this.A0B ? 1 : 0)) * 31) + (this.A0A ? 1 : 0)) * 31) + (this.A07 ? 1 : 0)) * 31) + (this.A09 ? 1 : 0);
        boolean z = this.A0C;
        if (!z) {
            iOrdinal = (iOrdinal * 31) + this.A03.ordinal();
        }
        if (!z) {
            int i = iOrdinal * 31;
            Bitmap.Config config = this.A02;
            iOrdinal = i + (config != null ? config.ordinal() : 0);
        }
        int i2 = iOrdinal * 31;
        InterfaceC75693dT interfaceC75693dT = this.A06;
        int iHashCode = (i2 + (interfaceC75693dT != null ? interfaceC75693dT.hashCode() : 0)) * 31;
        C5K8 c5k8 = this.A05;
        int iHashCode2 = (iHashCode + (c5k8 != null ? c5k8.hashCode() : 0)) * 31;
        ColorSpace colorSpace = this.A04;
        return iHashCode2 + (colorSpace != null ? colorSpace.hashCode() : 0);
    }

    public String toString() {
        C82733sb c82733sbA00 = AbstractC54002ao.A00(this);
        C82733sb.A00(c82733sbA00, String.valueOf(this.A01), "minDecodeIntervalMs");
        C82733sb.A00(c82733sbA00, String.valueOf(this.A00), "maxDimensionPx");
        c82733sbA00.A01("decodePreviewFrame", this.A08);
        c82733sbA00.A01("useLastFrameForPreview", this.A0B);
        c82733sbA00.A01("useEncodedImageForPreview", this.A0A);
        c82733sbA00.A01("decodeAllFrames", this.A07);
        c82733sbA00.A01("forceStaticImage", this.A09);
        C82733sb.A00(c82733sbA00, this.A03.name(), "bitmapConfigName");
        C82733sb.A00(c82733sbA00, this.A02.name(), "animatedBitmapConfigName");
        C82733sb.A00(c82733sbA00, this.A06, "customImageDecoder");
        C82733sb.A00(c82733sbA00, this.A05, "bitmapTransformation");
        C82733sb.A00(c82733sbA00, this.A04, "colorSpace");
        return AbstractC10760Rg.A0k("ImageDecodeOptions{", c82733sbA00.toString(), "}");
    }
}
