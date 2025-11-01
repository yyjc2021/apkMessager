package p000X;

/* loaded from: classes8.dex */
public final class KPG implements InterfaceC44397Kw0 {
    public C40945JZa A00;

    @Override // p000X.InterfaceC44397Kw0
    public C40945JZa BI3() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KPG) && C24750yX.areEqual(this.A00, ((KPG) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CreatingTask(task=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
