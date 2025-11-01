package p000X;

/* loaded from: classes11.dex */
public final class TGo {
    public final double A00;
    public final double A01;
    public final double A02;
    public final double A03;
    public final double A04;
    public final double A05;
    public final double A06;

    public TGo(double d, double d2, double d3, double d4, double d5, double d6, double d7) {
        this.A06 = d;
        this.A00 = d2;
        this.A01 = d3;
        this.A02 = d4;
        this.A03 = d5;
        this.A04 = d6;
        this.A05 = d7;
        if (Double.isNaN(d2) || Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d)) {
            throw AnonymousClass001.A0L("Parameters cannot be NaN");
        }
        if (d == -2.0d || d == -3.0d) {
            return;
        }
        if (d5 < 0.0d || d5 > 1.0d) {
            StringBuilder sbA0n = AnonymousClass001.A0n("Parameter d must be in the range [0..1], was ");
            sbA0n.append(d5);
            throw AnonymousClass001.A0L(sbA0n.toString());
        }
        if (d5 == 0.0d && (d2 == 0.0d || d == 0.0d)) {
            throw AnonymousClass001.A0L("Parameter a or g is zero, the transfer function is constant");
        }
        if (d5 >= 1.0d && d4 == 0.0d) {
            throw AnonymousClass001.A0L("Parameter c is zero, the transfer function is constant");
        }
        if ((d2 == 0.0d || d == 0.0d) && d4 == 0.0d) {
            throw AnonymousClass001.A0L("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d4 < 0.0d) {
            throw AnonymousClass001.A0L("The transfer function must be increasing");
        }
        if (d2 < 0.0d || d < 0.0d) {
            throw AnonymousClass001.A0L("The transfer function must be positive or increasing");
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TGo) {
                TGo tGo = (TGo) obj;
                if (Double.compare(this.A06, tGo.A06) != 0 || Double.compare(this.A00, tGo.A00) != 0 || Double.compare(this.A01, tGo.A01) != 0 || Double.compare(this.A02, tGo.A02) != 0 || Double.compare(this.A03, tGo.A03) != 0 || Double.compare(this.A04, tGo.A04) != 0 || Double.compare(this.A05, tGo.A05) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((AbstractC123145qx.A00(this.A06) * 31) + AbstractC123145qx.A00(this.A00)) * 31) + AbstractC123145qx.A00(this.A01)) * 31) + AbstractC123145qx.A00(this.A02)) * 31) + AbstractC123145qx.A00(this.A03)) * 31) + AbstractC123145qx.A00(this.A04)) * 31) + AbstractC123145qx.A00(this.A05);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TransferParameters(gamma=");
        sbA0k.append(this.A06);
        sbA0k.append(", a=");
        sbA0k.append(this.A00);
        sbA0k.append(", b=");
        sbA0k.append(this.A01);
        sbA0k.append(", c=");
        sbA0k.append(this.A02);
        sbA0k.append(", d=");
        sbA0k.append(this.A03);
        sbA0k.append(", e=");
        sbA0k.append(this.A04);
        sbA0k.append(", f=");
        sbA0k.append(this.A05);
        return C18P.A0o(sbA0k);
    }
}
