package p000X;

/* loaded from: classes6.dex */
public final class C4U extends AbstractC26039CPi {
    public final Object A00;

    public C4U(Object obj) {
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4U) && C24750yX.areEqual(this.A00, ((C4U) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
