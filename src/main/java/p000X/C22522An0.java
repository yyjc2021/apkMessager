package p000X;

/* renamed from: X.An0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22522An0 {
    public final C169547w8 A00;
    public final String A01;

    public C22522An0(C169547w8 c169547w8, String str) {
        this.A01 = str;
        this.A00 = c169547w8;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C22522An0)) {
                C22522An0 c22522An0 = (C22522An0) obj;
                if (C24750yX.areEqual(this.A01, c22522An0.A01)) {
                    C169547w8 c169547w8 = this.A00;
                    C169547w8 c169547w82 = c22522An0.A00;
                    if (c169547w8 != null) {
                        if (!c169547w8.equals(c169547w82)) {
                        }
                    } else if (c169547w82 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A06(this, this.A01, this.A00);
    }
}
