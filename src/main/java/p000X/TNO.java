package p000X;

/* loaded from: classes11.dex */
public final class TNO {
    public static final TNO A04 = new TNO(0.0f, 0.0f, 0.0f, 0.0f);
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;

    public TNO(float f, float f2, float f3, float f4) {
        this.A01 = f;
        this.A03 = f2;
        this.A02 = f3;
        this.A00 = f4;
    }

    public final long A00() {
        float f = this.A01;
        float f2 = f + ((this.A02 - f) / 2.0f);
        float f3 = this.A03;
        return AbstractC56226RyZ.A0Q(f2, f3 + ((this.A00 - f3) / 2.0f));
    }

    public final TNO A01(float f, float f2) {
        return new TNO(this.A01 + f, this.A03 + f2, this.A02 + f, this.A00 + f2);
    }

    public final TNO A02(long j) {
        float f = this.A01;
        float fA00 = AbstractC36440HSv.A00(j);
        float f2 = this.A03;
        float fA03 = AbstractC56224RyX.A03(j);
        return new TNO(f + fA00, f2 + fA03, this.A02 + fA00, this.A00 + fA03);
    }

    public final TNO A03(TNO tno) {
        return new TNO(Math.max(this.A01, tno.A01), Math.max(this.A03, tno.A03), Math.min(this.A02, tno.A02), Math.min(this.A00, tno.A00));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof TNO) {
                TNO tno = (TNO) obj;
                if (Float.compare(this.A01, tno.A01) != 0 || Float.compare(this.A03, tno.A03) != 0 || Float.compare(this.A02, tno.A02) != 0 || Float.compare(this.A00, tno.A00) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0B(C18N.A01(C18N.A01(AbstractC36435HSq.A09(this.A01), this.A03), this.A02), this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A17("Rect.fromLTRB(", C4T9.A00(this.A01), ", ", C4T9.A00(this.A03), ", ", C4T9.A00(this.A02), ", ", C4T9.A00(this.A00));
    }
}
