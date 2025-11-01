package p000X;

/* renamed from: X.22c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C463522c extends C0JW implements InterfaceC89114Dn {
    public final Object A00;

    public C463522c(Object obj) {
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC89114Dn
    public /* synthetic */ Object BeV() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C463522c) && C24750yX.areEqual(this.A00, ((C463522c) obj).A00));
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }
}
