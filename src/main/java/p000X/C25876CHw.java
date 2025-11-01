package p000X;

/* renamed from: X.CHw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25876CHw extends CQD {
    public final Throwable A00;

    public C25876CHw(Throwable th) {
        this.A00 = th;
    }

    public static C25876CHw A00(HT4 ht4, Object obj, StringBuilder sb) {
        sb.append(obj);
        sb.append(", message ");
        sb.append(ht4.A0p());
        return new C25876CHw(new Throwable(sb.toString()));
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25876CHw) && C24750yX.areEqual(this.A00, ((C25876CHw) obj).A00));
    }

    public int hashCode() {
        Throwable th = this.A00;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failure(cause=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C25876CHw() {
        this(null);
    }
}
