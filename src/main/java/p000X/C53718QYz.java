package p000X;

/* renamed from: X.QYz */
/* loaded from: classes10.dex */
public final class C53718QYz {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public final boolean A07;
    public final boolean A08;
    public final boolean A09;
    public final boolean A0A;

    public C53718QYz(int i, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A0A = z;
        this.A07 = z2;
        this.A09 = z3;
        this.A08 = z4;
        this.A03 = i;
        this.A02 = i2;
        this.A00 = i3;
        this.A01 = i4;
        this.A06 = i5;
        this.A05 = i6;
        this.A04 = i7;
        if (i <= 1) {
            this.A03 = 815;
        }
        if (i2 <= 1) {
            this.A02 = 1112;
        }
        if (i3 <= 1) {
            this.A00 = 1300588;
        }
        if (i4 <= 1) {
            this.A01 = 30;
        }
        if (i5 <= 1) {
            this.A06 = 815;
        }
        if (i6 <= 1) {
            this.A05 = 1112;
        }
        if (i7 <= 1) {
            this.A04 = 1300588;
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UnifiedUploadMosClientSideFeatures(\n        isTargetHdr=");
        sbA0k.append(this.A0A);
        sbA0k.append(", \n        isPassthroughUpload=");
        sbA0k.append(this.A07);
        sbA0k.append(", \n        isTargetCodecHEVC=");
        sbA0k.append(this.A09);
        sbA0k.append(", \n        isTargetCodecAV1=");
        sbA0k.append(this.A08);
        sbA0k.append(", \n        sourceWidth=");
        sbA0k.append(this.A03);
        sbA0k.append(", \n        sourceHeight=");
        sbA0k.append(this.A02);
        sbA0k.append(", \n        sourceBitrateBps=");
        sbA0k.append(this.A00);
        sbA0k.append(", \n        sourceFrameRate=");
        sbA0k.append(this.A01);
        sbA0k.append(", \n        targetWidth=");
        sbA0k.append(this.A06);
        sbA0k.append(", \n        targetHeight=");
        sbA0k.append(this.A05);
        sbA0k.append(", \n        targetBitrateBps=");
        sbA0k.append(this.A04);
        sbA0k.append(", \n        arClassV2=");
        sbA0k.append(50);
        sbA0k.append(", \n        keyFrameSize=");
        sbA0k.append(15000);
        sbA0k.append(", \n        partialFrameSize=");
        return AbstractC36440HSv.A0h(sbA0k, 1800);
    }

    public C53718QYz() {
        this(815, 1112, 1300588, 30, 815, 1112, 1300588, false, false, false, false);
    }
}
