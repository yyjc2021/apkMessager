package p000X;

/* renamed from: X.8mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C184838mg extends AbstractC1927697e {
    public final C80113nm A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C184838mg(C80113nm c80113nm) {
        super("Success");
        C24750yX.A0G(c80113nm, 1);
        this.A00 = c80113nm;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C184838mg) && C24750yX.areEqual(this.A00, ((C184838mg) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
