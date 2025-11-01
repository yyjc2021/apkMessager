package p000X;

/* renamed from: X.11N, reason: invalid class name */
/* loaded from: classes.dex */
public final class C11N extends C11L {
    public static final long serialVersionUID = 0;
    public Object reference;

    @Override // p000X.C11L
    public Object A03() {
        return this.reference;
    }

    @Override // p000X.C11L
    public boolean A04() {
        return true;
    }

    @Override // p000X.C11L
    public boolean equals(Object obj) {
        if (obj instanceof C11N) {
            return this.reference.equals(((C11N) obj).reference);
        }
        return false;
    }

    @Override // p000X.C11L
    public int hashCode() {
        return this.reference.hashCode() + 1502476572;
    }

    @Override // p000X.C11L
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Optional.of(");
        sbA0k.append(this.reference);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}
