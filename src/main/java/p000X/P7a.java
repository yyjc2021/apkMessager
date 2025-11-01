package p000X;

/* loaded from: classes10.dex */
public final class P7a extends P7c {
    public final long A00;

    public P7a(long j) {
        super(C0RG.A00, 1);
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof P7a) && this.A00 == ((P7a) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("FullBattery(batteryPercent=", ')', this.A00);
    }

    public P7a() {
        this(100L);
    }
}
