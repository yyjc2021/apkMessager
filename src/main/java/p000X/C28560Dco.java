package p000X;

/* renamed from: X.Dco, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28560Dco implements InterfaceC44397Kw0 {
    public C40945JZa A00;

    @Override // p000X.InterfaceC44397Kw0
    public C40945JZa BI3() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C28560Dco) && C24750yX.areEqual(this.A00, ((C28560Dco) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CreatedTask(task=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
