package p000X;

/* renamed from: X.0CF */
/* loaded from: classes.dex */
public final class C0CF extends AbstractC14600ds {
    public long activeTimeMs;
    public double powerMah;
    public long wakeUpTimeMs;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0CF c0cf = (C0CF) obj;
                if (Double.compare(c0cf.powerMah, this.powerMah) != 0 || this.activeTimeMs != c0cf.activeTimeMs || this.wakeUpTimeMs != c0cf.wakeUpTimeMs) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0B */
    public C0CF A08(C0CF c0cf, C0CF c0cf2) {
        if (c0cf2 == null) {
            c0cf2 = new C0CF();
        }
        if (c0cf == null) {
            c0cf2.A0A(this);
            return c0cf2;
        }
        c0cf2.powerMah = this.powerMah - c0cf.powerMah;
        c0cf2.activeTimeMs = this.activeTimeMs - c0cf.activeTimeMs;
        c0cf2.wakeUpTimeMs = this.wakeUpTimeMs - c0cf.wakeUpTimeMs;
        return c0cf2;
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0C */
    public C0CF A09(C0CF c0cf, C0CF c0cf2) {
        if (c0cf2 == null) {
            c0cf2 = new C0CF();
        }
        if (c0cf == null) {
            c0cf2.A0A(this);
            return c0cf2;
        }
        c0cf2.powerMah = c0cf.powerMah + this.powerMah;
        c0cf2.activeTimeMs = c0cf.activeTimeMs + this.activeTimeMs;
        c0cf2.wakeUpTimeMs = c0cf.wakeUpTimeMs + this.wakeUpTimeMs;
        return c0cf2;
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0D */
    public void A0A(C0CF c0cf) {
        this.powerMah = c0cf.powerMah;
        this.activeTimeMs = c0cf.activeTimeMs;
        this.wakeUpTimeMs = c0cf.wakeUpTimeMs;
    }

    public int hashCode() {
        return AnonymousClass002.A02(this.wakeUpTimeMs, AnonymousClass002.A01(this.activeTimeMs, AnonymousClass002.A00(Double.doubleToLongBits(this.powerMah))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Consumption{powerMah=");
        sbA0k.append(this.powerMah);
        sbA0k.append(", activeTimeMs=");
        sbA0k.append(this.activeTimeMs);
        sbA0k.append(", wakeUpTimeMs=");
        return AnonymousClass002.A09(sbA0k, this.wakeUpTimeMs);
    }
}
