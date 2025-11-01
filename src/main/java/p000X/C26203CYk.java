package p000X;

/* renamed from: X.CYk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26203CYk {
    public C53072Yi A00;

    public boolean equals(Object obj) {
        return (obj instanceof C26203CYk) && C24750yX.areEqual(this.A00, ((C26203CYk) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        C53072Yi c53072Yi = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Token(token=");
        return AnonymousClass001.A0a(c53072Yi, sbA0k);
    }
}
