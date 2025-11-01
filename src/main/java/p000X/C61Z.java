package p000X;

/* renamed from: X.61Z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C61Z {
    public final Object A00;

    public C61Z(Object obj) {
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C61Z) && C24750yX.areEqual(this.A00, ((C61Z) obj).A00);
        }
        return true;
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }
}
