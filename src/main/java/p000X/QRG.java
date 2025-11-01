package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class QRG {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public List A09;
    public C0MK A0A;
    public C0MK A0B;

    public QRG(List list, C0MK c0mk, C0MK c0mk2, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        AbstractC22360AkL.A1P(c0mk, c0mk2);
        this.A07 = f;
        this.A05 = f2;
        this.A06 = f3;
        this.A04 = f4;
        this.A09 = list;
        this.A0B = c0mk;
        this.A0A = c0mk2;
        this.A08 = f5;
        this.A00 = f6;
        this.A03 = f7;
        this.A01 = f8;
        this.A02 = f9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof QRG) {
                QRG qrg = (QRG) obj;
                if (Float.compare(this.A07, qrg.A07) != 0 || Float.compare(this.A05, qrg.A05) != 0 || Float.compare(this.A06, qrg.A06) != 0 || Float.compare(this.A04, qrg.A04) != 0 || !C24750yX.areEqual(this.A09, qrg.A09) || !C24750yX.areEqual(this.A0B, qrg.A0B) || !C24750yX.areEqual(this.A0A, qrg.A0A) || Float.compare(this.A08, qrg.A08) != 0 || Float.compare(this.A00, qrg.A00) != 0 || Float.compare(this.A03, qrg.A03) != 0 || Float.compare(this.A01, qrg.A01) != 0 || Float.compare(this.A02, qrg.A02) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A01(C18N.A01(C18N.A01(C18N.A01(AnonymousClass002.A03(this.A0A, AnonymousClass002.A03(this.A0B, AnonymousClass002.A03(this.A09, C18N.A01(C18N.A01(C18N.A01(Float.floatToIntBits(this.A07) * 31, this.A05), this.A06), this.A04)))), this.A08), this.A00), this.A03), this.A01) + Float.floatToIntBits(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TransitionValues(outerIntensity=");
        sbA0k.append(this.A07);
        sbA0k.append(", innerIntensity=");
        sbA0k.append(this.A05);
        sbA0k.append(", outerBlur=");
        sbA0k.append(this.A06);
        sbA0k.append(", innerBlur=");
        sbA0k.append(this.A04);
        sbA0k.append(", opacity=");
        sbA0k.append(this.A09);
        sbA0k.append(", outerScale=");
        sbA0k.append(this.A0B);
        sbA0k.append(", innerScale=");
        sbA0k.append(this.A0A);
        sbA0k.append(", rotation=");
        sbA0k.append(this.A08);
        sbA0k.append(", containerScale=");
        sbA0k.append(this.A00);
        sbA0k.append(", imageScale=");
        sbA0k.append(this.A03);
        sbA0k.append(", extraScale=");
        sbA0k.append(this.A01);
        sbA0k.append(", extraTranslationY=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
