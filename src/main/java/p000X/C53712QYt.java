package p000X;

/* renamed from: X.QYt, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53712QYt {
    public double A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public final boolean A08;

    public C53712QYt(double d, int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z) {
        this.A02 = i;
        this.A03 = i2;
        this.A05 = i3;
        this.A04 = i4;
        this.A07 = i5;
        this.A06 = i6;
        this.A00 = d;
        this.A08 = z;
        this.A01 = i7;
        if (i <= 1) {
            this.A02 = 27;
        }
        if (i2 <= 1) {
            this.A03 = 37892454;
        }
        if (i3 <= 1) {
            this.A05 = 965;
        }
        if (i4 <= 1) {
            this.A04 = 8619872;
        }
        if (i6 <= 1) {
            this.A06 = 4720074;
        }
        if (d <= 1.0d) {
            this.A00 = 3.46d;
        }
        if (i7 <= 0) {
            this.A01 = 11784;
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UploadRiskPredictionFeatures(\n        durationSec=");
        sbA0k.append(this.A02);
        sbA0k.append(", \n        originalFileSizeBytes=");
        sbA0k.append(this.A03);
        sbA0k.append(", \n        sourceResolution=");
        sbA0k.append(this.A05);
        sbA0k.append(", \n        sourceBitrateBps=");
        sbA0k.append(this.A04);
        sbA0k.append(", \n        targetBitrateBps=");
        sbA0k.append(this.A06);
        sbA0k.append(", \n        ramSizeGb=");
        sbA0k.append(this.A00);
        sbA0k.append(", \n        isConnectionWiFi=");
        sbA0k.append(this.A08);
        sbA0k.append(", \n        downloadSpeedKbps=");
        return AbstractC36440HSv.A0h(sbA0k, this.A01);
    }

    public C53712QYt() {
        this(3.46d, 27, 37892454, 965, 8619872, 480, 4720074, 11784, false);
    }
}
