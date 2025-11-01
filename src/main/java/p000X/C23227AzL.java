package p000X;

/* renamed from: X.AzL, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23227AzL extends CP8 {
    public final Exception A00;

    public C23227AzL(Exception exc) {
        this.A00 = exc;
    }

    public static C23227AzL A00(Exception exc) {
        return new C23227AzL(exc);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23227AzL) && C24750yX.areEqual(this.A00, ((C23227AzL) obj).A00));
    }

    public int hashCode() {
        Exception exc = this.A00;
        if (exc == null) {
            return 0;
        }
        return exc.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(cause=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C23227AzL() {
        this(null);
    }
}
