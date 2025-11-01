package p000X;

/* loaded from: classes8.dex */
public final class IFG extends C0JW {

    /* renamed from: $t */
    public final int f2246$t;
    public int A00;

    public IFG(int i, int i2) {
        this.f2246$t = i2;
        this.A00 = i;
        switch (i2) {
            case 0:
            case 1:
            case 3:
            case 4:
                return;
            case 2:
            default:
                if (i <= 0) {
                    throw AnonymousClass001.A0L("maxActions must be positive");
                }
                return;
        }
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f2246$t) {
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
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
            case 3:
            default:
                return super.equals(obj);
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                break;
        }
        if (!(obj instanceof IFG)) {
            return false;
        }
        IFG ifg = (IFG) obj;
        return ifg.f2246$t == i && this.A00 == ifg.A00;
    }

    public int hashCode() {
        switch (this.f2246$t) {
            case 0:
            case 1:
            case 2:
            case 4:
                return this.A00;
            case 3:
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        return 1 - this.f2246$t != 0 ? super.toString() : AbstractC36439HSu.A0r("FoldersBadgeInfo(prominentIconBadgeCount=", this.A00);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public IFG(int i) {
        int i2;
        int i3;
        this.f2246$t = i;
        switch (i) {
            case 0:
                this.f2246$t = 0;
                this(0, 0);
                return;
            case 1:
            default:
                i2 = 3;
                this.f2246$t = 3;
                i3 = 0;
                break;
            case 2:
                i2 = 2;
                this.f2246$t = 2;
                i3 = 10;
                break;
        }
        this(i3, i2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFG() {
        this(10, 2);
        this.f2246$t = 2;
    }
}
