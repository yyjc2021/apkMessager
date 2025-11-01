package p000X;

/* renamed from: X.2Fv, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2Fv implements InterfaceC90814Lr {
    public final Class A00;

    public C2Fv(Class cls) {
        C24750yX.A0G(cls, 1);
        this.A00 = cls;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C2Fv) && C24750yX.areEqual(this.A00, ((C2Fv) obj).A00));
    }

    @Override // p000X.InterfaceC90814Lr
    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClassBinderKey(clazz=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
