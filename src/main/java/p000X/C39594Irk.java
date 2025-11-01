package p000X;

/* renamed from: X.Irk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39594Irk extends JV2 {
    public final Throwable A00;

    public C39594Irk(Throwable th) {
        this.A00 = th;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39594Irk) && C24750yX.areEqual(this.A00, ((C39594Irk) obj).A00));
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
        sbA0k.append("Failure(throwable=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
