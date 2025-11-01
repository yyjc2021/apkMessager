package p000X;

/* renamed from: X.DZc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28391DZc implements InterfaceC30060E6x {
    public Object A00;

    public boolean equals(Object obj) {
        return (obj instanceof C28391DZc) && C24750yX.areEqual(this.A00, ((C28391DZc) obj).A00);
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        Object obj = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Success(result=");
        return AnonymousClass001.A0a(obj, sbA0k);
    }
}
