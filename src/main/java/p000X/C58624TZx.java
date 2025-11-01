package p000X;

/* renamed from: X.TZx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58624TZx implements U7W {
    public final Object A00;

    public C58624TZx(Object obj) {
        this.A00 = obj;
    }

    @Override // p000X.U7W
    public Object Cl7(UE0 ue0) {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C58624TZx) && C24750yX.areEqual(this.A00, ((C58624TZx) obj).A00));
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
        sbA0k.append("StaticValueHolder(value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
