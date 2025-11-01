package p000X;

/* loaded from: classes11.dex */
public final class S9F extends SZB {
    public Object A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof S9F) && C24750yX.areEqual(this.A00, ((S9F) obj).A00));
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
        sbA0k.append("Success(response=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
