package p000X;

/* loaded from: classes6.dex */
public final class BVX extends C0JW implements E6Z {

    /* renamed from: $t */
    public final int f1124$t;
    public final String A00;

    public BVX(String str, int i) {
        this.f1124$t = i;
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f1124$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
        }
        if (!(obj instanceof BVX)) {
            return false;
        }
        BVX bvx = (BVX) obj;
        return bvx.f1124$t == i && C24750yX.areEqual(this.A00, bvx.A00);
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }
}
