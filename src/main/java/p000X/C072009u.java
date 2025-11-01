package p000X;

/* renamed from: X.09u */
/* loaded from: classes.dex */
public final class C072009u extends C11L {
    public static final C072009u A00 = new C072009u();
    public static final long serialVersionUID = 0;

    @Override // p000X.C11L
    public Object A03() {
        throw AnonymousClass001.A0P("Optional.get() cannot be called on an absent value");
    }

    @Override // p000X.C11L
    public boolean A04() {
        return false;
    }

    @Override // p000X.C11L
    public boolean equals(Object obj) {
        return obj == this;
    }

    @Override // p000X.C11L
    public String toString() {
        return "Optional.absent()";
    }

    @Override // p000X.C11L
    public int hashCode() {
        return 1502476572;
    }
}
