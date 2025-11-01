package p000X;

/* renamed from: X.ItL, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39693ItL extends CQE {
    public Exception A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39693ItL) && C24750yX.areEqual(this.A00, ((C39693ItL) obj).A00));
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
