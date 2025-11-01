package p000X;

/* renamed from: X.1yX */
/* loaded from: classes2.dex */
public final class C45121yX implements InterfaceC88454Ae {
    public final Class A00;

    public C45121yX(Class cls) {
        this.A00 = cls;
    }

    @Override // p000X.InterfaceC88454Ae
    public Object AjN() {
        return null;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C45121yX) && C24750yX.areEqual(this.A00, ((C45121yX) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ClassBasedTreeProp(clazz=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
