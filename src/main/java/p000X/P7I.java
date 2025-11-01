package p000X;

/* loaded from: classes10.dex */
public final class P7I extends P7b {
    public long A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof P7I) && this.A00 == ((P7I) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("LowBattery(batteryPercent=", ')', this.A00);
    }
}
