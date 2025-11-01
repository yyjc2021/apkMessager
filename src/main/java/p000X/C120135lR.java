package p000X;

/* renamed from: X.5lR */
/* loaded from: classes4.dex */
public final class C120135lR {
    public int A00 = 1;

    public final void A00(Object obj) {
        int iHashCode;
        if (obj == null) {
            iHashCode = 0;
        } else {
            if (obj.getClass().isArray()) {
                throw C18N.A0k();
            }
            iHashCode = obj.hashCode();
        }
        this.A00 = (this.A00 * 31) + iHashCode;
    }

    public int hashCode() {
        return this.A00;
    }
}
