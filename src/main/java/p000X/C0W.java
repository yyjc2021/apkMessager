package p000X;

/* loaded from: classes6.dex */
public final class C0W extends AbstractC26201CYi {
    public final Throwable A00;

    public C0W(Throwable th) {
        this.A00 = th;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C0W) && C24750yX.areEqual(this.A00, ((C0W) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failure(cause=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
