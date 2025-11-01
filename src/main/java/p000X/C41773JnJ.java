package p000X;

/* renamed from: X.JnJ */
/* loaded from: classes8.dex */
public final class C41773JnJ {
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;

    public C41773JnJ(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
        this.A05 = f;
        this.A00 = f2;
        this.A08 = f3;
        this.A06 = f4;
        this.A07 = f5;
        this.A01 = f6;
        this.A03 = f7;
        this.A04 = f8;
        this.A02 = f9;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41773JnJ) {
                C41773JnJ c41773JnJ = (C41773JnJ) obj;
                if (Float.compare(this.A05, c41773JnJ.A05) != 0 || Float.compare(this.A00, c41773JnJ.A00) != 0 || Float.compare(this.A08, c41773JnJ.A08) != 0 || Float.compare(this.A06, c41773JnJ.A06) != 0 || Float.compare(this.A07, c41773JnJ.A07) != 0 || Float.compare(this.A01, c41773JnJ.A01) != 0 || Float.compare(this.A03, c41773JnJ.A03) != 0 || Float.compare(this.A04, c41773JnJ.A04) != 0 || Float.compare(this.A02, c41773JnJ.A02) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A05), this.A00), this.A08), this.A06), this.A07), this.A01), this.A03), this.A04), this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SpeechIndicatorParameters(topRingAlpha=");
        sbA0k.append(this.A05);
        sbA0k.append(", backgroundRingAlpha=");
        sbA0k.append(this.A00);
        sbA0k.append(", topRingRotationAngleDiff=");
        sbA0k.append(this.A08);
        sbA0k.append(", topRingRotationAcceleration=");
        sbA0k.append(this.A06);
        sbA0k.append(", topRingRotationAccelerationFactor=");
        sbA0k.append(this.A07);
        sbA0k.append(", backgroundRingRotationAngleDiff=");
        sbA0k.append(this.A01);
        sbA0k.append(", pulseDiff=");
        sbA0k.append(this.A03);
        sbA0k.append(", ringWaveFactor=");
        sbA0k.append(this.A04);
        sbA0k.append(", gradientOffsetDiff=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }

    public C41773JnJ() {
        this(0.5f, 1.0f, 2.0f, 0.0f, 0.0f, 0.0f, 0.001f, 0.0f, 0.0f);
    }
}
