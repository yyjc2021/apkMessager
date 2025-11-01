package p000X;

/* renamed from: X.6E0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6E0 extends AbstractC46712MMs {
    public final Object A00;

    public C6E0(Object obj) {
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C6E0) && C24750yX.areEqual(this.A00, ((C6E0) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
