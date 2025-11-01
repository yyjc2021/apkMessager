package p000X;

/* renamed from: X.22X, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C22X extends AbstractC63672uT {
    public static final AbstractC63672uT A01 = new C22X(C0Es.A00);
    public final Object A00;

    public C22X(Object obj) {
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C22X) && C24750yX.areEqual(this.A00, ((C22X) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Either.Right(");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
