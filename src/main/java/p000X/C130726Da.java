package p000X;

/* renamed from: X.6Da, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C130726Da extends C0JW implements InterfaceC118405he {
    public final long A00;

    public C130726Da(long j) {
        this.A00 = j;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C130726Da) && this.A00 == ((C130726Da) obj).A00);
    }

    public int hashCode() {
        long j = this.A00;
        return (int) (j ^ (j >>> 32));
    }

    public String toString() {
        return AbstractC10760Rg.A0S("GenAiDisclosureMetadata(genaiAir131DisclosureSeenTimestampMs=", ')', this.A00);
    }
}
