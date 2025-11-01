package p000X;

/* renamed from: X.Hgu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37005Hgu extends AbstractC36793HdN {
    public final Throwable A00;
    public final LDG A01;

    public C37005Hgu(LDG ldg, Throwable th) {
        super(ldg);
        this.A00 = th;
        this.A01 = ldg;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C37005Hgu) {
                C37005Hgu c37005Hgu = (C37005Hgu) obj;
                if (!C24750yX.areEqual(this.A00, c37005Hgu.A00) || !C24750yX.areEqual(this.A01, c37005Hgu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failure(exception=");
        sbA0k.append(this.A00);
        sbA0k.append(", fetchSummaryData=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
