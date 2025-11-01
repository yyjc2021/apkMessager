package p000X;

/* loaded from: classes6.dex */
public final class C4W extends AbstractC26039CPi {
    public final Object A00;

    public C4W(Object obj) {
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C4W) && C24750yX.areEqual(this.A00, ((C4W) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public C4W() {
        this(null);
    }
}
