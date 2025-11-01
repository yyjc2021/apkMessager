package p000X;

/* renamed from: X.CHs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25872CHs extends CQC {
    public Exception A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C25872CHs) && C24750yX.areEqual(this.A00, ((C25872CHs) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Failure(error=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
