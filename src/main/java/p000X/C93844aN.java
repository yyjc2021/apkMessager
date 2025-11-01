package p000X;

/* renamed from: X.4aN */
/* loaded from: classes4.dex */
public final class C93844aN extends CP8 {
    public final Object A00;

    public C93844aN(Object obj) {
        this.A00 = obj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C93844aN) && C24750yX.areEqual(this.A00, ((C93844aN) obj).A00));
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
        sbA0k.append(AbstractC36434HSp.A00(247));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
