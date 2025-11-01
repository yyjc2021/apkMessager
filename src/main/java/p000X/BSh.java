package p000X;

/* loaded from: classes6.dex */
public final class BSh extends C0JW {

    /* renamed from: $t */
    public final int f1080$t;
    public int A00;
    public int A01;
    public int A02;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BSh(int i) {
        this(0, 0, 0, 0);
        this.f1080$t = i;
        this.f1080$t = 0;
    }

    public boolean equals(Object obj) {
        int i;
        int i2;
        switch (this.f1080$t) {
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSh)) {
                    return false;
                }
                BSh bSh = (BSh) obj;
                if (bSh.f1080$t != 1 || this.A00 != bSh.A00 || this.A02 != bSh.A02) {
                    return false;
                }
                i = this.A01;
                i2 = bSh.A01;
                break;
            case 2:
            default:
                return super.equals(obj);
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof BSh)) {
                    return false;
                }
                BSh bSh2 = (BSh) obj;
                if (bSh2.f1080$t != 3 || this.A00 != bSh2.A00 || this.A01 != bSh2.A01) {
                    return false;
                }
                i = this.A02;
                i2 = bSh2.A02;
                break;
                break;
        }
        return i == i2;
    }

    public int hashCode() {
        int i;
        int i2;
        switch (this.f1080$t) {
            case 1:
                i = ((this.A00 * 31) + this.A02) * 31;
                i2 = this.A01;
                break;
            case 2:
            default:
                return super.hashCode();
            case 3:
                i = ((this.A00 * 31) + this.A01) * 31;
                i2 = this.A02;
                break;
        }
        return i + i2;
    }

    public String toString() {
        if (3 - this.f1080$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SavedState(firstVisiblePosition=");
        sbA0k.append(this.A00);
        sbA0k.append(", offsetX=");
        sbA0k.append(this.A01);
        sbA0k.append(", offsetY=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }

    public BSh(int i, int i2, int i3, int i4) {
        this.f1080$t = i4;
        switch (i4) {
            case 0:
            case 1:
                this.A00 = i;
                this.A02 = i2;
                this.A01 = i3;
                break;
            case 2:
                this.A01 = i;
                this.A02 = i2;
                this.A00 = i3;
                break;
            default:
                this.A00 = i;
                this.A01 = i2;
                this.A02 = i3;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BSh() {
        this(0, 0, 0, 0);
        this.f1080$t = 0;
    }
}
