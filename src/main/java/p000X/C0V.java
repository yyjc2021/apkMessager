package p000X;

/* loaded from: classes6.dex */
public final class C0V extends AbstractC26201CYi {
    public Object A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C0V) && C24750yX.areEqual(this.A00, ((C0V) obj).A00));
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
        sbA0k.append("Success(value=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
