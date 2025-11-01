package p000X;

import com.google.common.base.MoreObjects;

/* renamed from: X.PuE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52835PuE {
    public double A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public Exception A09;
    public Integer A0A;

    public final boolean A00() {
        Integer num = this.A0A;
        return num == C0RG.A00 || num == C0RG.A0C;
    }

    public String toString() {
        String str;
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(C52835PuE.class);
        Integer num = this.A0A;
        switch (num.intValue()) {
            case 1:
                str = "Failed";
                break;
            case 2:
                str = "Skipped";
                break;
            default:
                str = "Success";
                break;
        }
        stringHelper.add("status", str);
        if (num == C0RG.A00) {
            stringHelper.add("sourceWidth", this.A03);
            stringHelper.add("sourceHeight", this.A01);
            stringHelper.add("sourceOrientation", this.A02);
            stringHelper.add("sourceFileSize", this.A07);
            stringHelper.add("targetWidth", this.A06);
            stringHelper.add("targetHeight", this.A04);
        } else {
            if (num != C0RG.A0C) {
                if (num == C0RG.A01) {
                    stringHelper.add(AbstractC93724aA.A00(453), false);
                    stringHelper.add("exception", this.A09);
                }
                return C24750yX.A03(stringHelper);
            }
            stringHelper.add("sourceWidth", this.A03);
            stringHelper.add("sourceHeight", this.A01);
            stringHelper.add("sourceOrientation", this.A02);
            stringHelper.add("sourceFileSize", this.A07);
        }
        stringHelper.add("targetOrientation", 0);
        stringHelper.add("targetFileSize", this.A08);
        stringHelper.add("targetQuality", this.A05);
        stringHelper.add("psnr", this.A00);
        return C24750yX.A03(stringHelper);
    }
}
