package p000X;

/* renamed from: X.ItI, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39690ItI extends J1J {
    public Exception A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39690ItI) && C24750yX.areEqual(this.A00, ((C39690ItI) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failed(error=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
