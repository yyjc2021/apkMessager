package p000X;

/* renamed from: X.0Io, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0Io extends AbstractC14600ds {
    public double childSystemTimeS;
    public double childUserTimeS;
    public double systemTimeS;
    public double userTimeS;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C0Io c0Io = (C0Io) obj;
                if (Double.compare(c0Io.systemTimeS, this.systemTimeS) != 0 || Double.compare(c0Io.userTimeS, this.userTimeS) != 0 || Double.compare(c0Io.childSystemTimeS, this.childSystemTimeS) != 0 || Double.compare(c0Io.childUserTimeS, this.childUserTimeS) != 0) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0B, reason: merged with bridge method [inline-methods] */
    public C0Io A08(C0Io c0Io, C0Io c0Io2) {
        if (c0Io2 == null) {
            c0Io2 = new C0Io();
        }
        if (c0Io == null) {
            c0Io2.A0A(this);
            return c0Io2;
        }
        c0Io2.systemTimeS = this.systemTimeS - c0Io.systemTimeS;
        c0Io2.userTimeS = this.userTimeS - c0Io.userTimeS;
        c0Io2.childSystemTimeS = this.childSystemTimeS - c0Io.childSystemTimeS;
        c0Io2.childUserTimeS = this.childUserTimeS - c0Io.childUserTimeS;
        return c0Io2;
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0C, reason: merged with bridge method [inline-methods] */
    public C0Io A09(C0Io c0Io, C0Io c0Io2) {
        if (c0Io2 == null) {
            c0Io2 = new C0Io();
        }
        if (c0Io == null) {
            c0Io2.A0A(this);
            return c0Io2;
        }
        c0Io2.systemTimeS = this.systemTimeS + c0Io.systemTimeS;
        c0Io2.userTimeS = this.userTimeS + c0Io.userTimeS;
        c0Io2.childSystemTimeS = this.childSystemTimeS + c0Io.childSystemTimeS;
        c0Io2.childUserTimeS = this.childUserTimeS + c0Io.childUserTimeS;
        return c0Io2;
    }

    @Override // p000X.AbstractC14600ds
    /* renamed from: A0D, reason: merged with bridge method [inline-methods] */
    public void A0A(C0Io c0Io) {
        this.userTimeS = c0Io.userTimeS;
        this.systemTimeS = c0Io.systemTimeS;
        this.childUserTimeS = c0Io.childUserTimeS;
        this.childSystemTimeS = c0Io.childSystemTimeS;
    }

    public int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.systemTimeS);
        return AnonymousClass002.A02(Double.doubleToLongBits(this.childUserTimeS), AnonymousClass002.A02(Double.doubleToLongBits(this.childSystemTimeS), AnonymousClass002.A02(Double.doubleToLongBits(this.userTimeS), ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31) * 31) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CpuMetrics{userTimeS=");
        sbA0k.append(this.userTimeS);
        sbA0k.append(", systemTimeS=");
        sbA0k.append(this.systemTimeS);
        sbA0k.append(", childUserTimeS=");
        sbA0k.append(this.childUserTimeS);
        sbA0k.append(", childSystemTimeS=");
        sbA0k.append(this.childSystemTimeS);
        return AnonymousClass001.A0f(sbA0k);
    }
}
