package p000X;

import java.util.Arrays;

/* renamed from: X.Puy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52878Puy {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C52376PmE A04;
    public Runnable A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public float[] A0B;
    public float[] A0C;
    public float[] A0D;
    public float[] A0E;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C52878Puy) {
                C52878Puy c52878Puy = (C52878Puy) obj;
                if (this.A00 != c52878Puy.A00 || this.A01 != c52878Puy.A01 || this.A07 != c52878Puy.A07 || this.A08 != c52878Puy.A08 || this.A09 != c52878Puy.A09 || this.A0A != c52878Puy.A0A || this.A06 != c52878Puy.A06 || this.A03 != c52878Puy.A03 || this.A02 != c52878Puy.A02 || !C24750yX.areEqual(this.A0E, c52878Puy.A0E) || !C24750yX.areEqual(this.A0C, c52878Puy.A0C) || !C24750yX.areEqual(this.A0D, c52878Puy.A0D) || !C24750yX.areEqual(this.A0B, c52878Puy.A0B) || !C24750yX.areEqual(this.A04, c52878Puy.A04) || !C24750yX.areEqual(this.A05, c52878Puy.A05)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = (((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A01(((this.A00 * 31) + this.A01) * 31, this.A07), this.A08), this.A09), this.A0A), this.A06) + this.A03) * 31) + this.A02) * 31;
        float[] fArr = this.A0E;
        int iHashCode = (iA01 + (fArr == null ? 0 : Arrays.hashCode(fArr))) * 31;
        float[] fArr2 = this.A0C;
        int iHashCode2 = (iHashCode + (fArr2 == null ? 0 : Arrays.hashCode(fArr2))) * 31;
        float[] fArr3 = this.A0D;
        int iHashCode3 = (iHashCode2 + (fArr3 == null ? 0 : Arrays.hashCode(fArr3))) * 31;
        float[] fArr4 = this.A0B;
        return ((((iHashCode3 + (fArr4 == null ? 0 : Arrays.hashCode(fArr4))) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A02(this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RenderParameters(colorTransfer=");
        sbA0k.append(this.A00);
        sbA0k.append(", outputColorTransfer=");
        sbA0k.append(this.A01);
        sbA0k.append(", isClearEnabled=");
        sbA0k.append(this.A07);
        sbA0k.append(", isDisplayEnabled=");
        sbA0k.append(this.A08);
        sbA0k.append(", isOpaque=");
        sbA0k.append(this.A09);
        sbA0k.append(", isTransparent=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isBlendEnabled=");
        sbA0k.append(this.A06);
        sbA0k.append(", outputViewportWidth=");
        sbA0k.append(this.A03);
        sbA0k.append(", outputViewportHeight=");
        sbA0k.append(this.A02);
        sbA0k.append(", textureTransformMatrix=");
        sbA0k.append(Arrays.toString(this.A0E));
        sbA0k.append(", cropTransformMatrix=");
        sbA0k.append(Arrays.toString(this.A0C));
        sbA0k.append(", inContentTransformMatrix=");
        sbA0k.append(Arrays.toString(this.A0D));
        sbA0k.append(", contentTransformMatrix=");
        sbA0k.append(Arrays.toString(this.A0B));
        sbA0k.append(", hdrMetadata=");
        sbA0k.append(this.A04);
        sbA0k.append(", backgroundRenderer=");
        return AnonymousClass001.A0a(this.A05, sbA0k);
    }
}
