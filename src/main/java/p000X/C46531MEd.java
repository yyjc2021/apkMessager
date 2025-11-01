package p000X;

/* renamed from: X.MEd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46531MEd extends MNI {
    public MMG A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C46531MEd) && C24750yX.areEqual(this.A00, ((C46531MEd) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AuthenticationFailure(error=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
