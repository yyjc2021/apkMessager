package p000X;

/* loaded from: classes9.dex */
public final class MDn extends MN9 {
    public long A00;

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof MN9) && this.A00 == ((MDn) ((MN9) obj)).A00);
    }

    public final int hashCode() {
        return (-724379968) ^ C18O.A00(this.A00);
    }

    public final String toString() {
        return AbstractC10760Rg.A0X("EventRecord{eventType=3, eventTimestamp=", this.A00, "}");
    }
}
