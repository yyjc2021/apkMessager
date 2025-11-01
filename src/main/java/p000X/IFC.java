package p000X;

/* loaded from: classes8.dex */
public final class IFC extends C0JW {

    /* renamed from: $t */
    public final int f2244$t;
    public int A00;
    public int A01;

    public IFC(int i, int i2, int i3) {
        this.f2244$t = i3;
        switch (i3) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
                this.A01 = i;
                this.A00 = i2;
                break;
            case 3:
            case 7:
            default:
                this.A00 = i;
                this.A01 = i2;
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        int i2;
        int i3;
        int i4;
        switch (this.f2244$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (obj instanceof IFC) {
                    return false;
                }
                IFC ifc = (IFC) obj;
                if (ifc.f2244$t != i || this.A01 != ifc.A01) {
                    return false;
                }
                i3 = this.A00;
                i4 = ifc.A00;
                return i3 != i4;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (obj instanceof IFC) {
                }
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                if (obj instanceof IFC) {
                }
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i2 = 3;
                if (obj instanceof IFC) {
                    return false;
                }
                IFC ifc2 = (IFC) obj;
                if (ifc2.f2244$t != i2 || this.A00 != ifc2.A00) {
                    return false;
                }
                i3 = this.A01;
                i4 = ifc2.A01;
                if (i3 != i4) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                if (obj instanceof IFC) {
                }
                break;
            case 5:
                if (this == obj) {
                    return true;
                }
                i = 5;
                if (obj instanceof IFC) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (obj instanceof IFC) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i2 = 7;
                if (obj instanceof IFC) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i = 8;
                if (obj instanceof IFC) {
                }
                break;
            case 9:
                if (this == obj) {
                    return true;
                }
                i = 9;
                if (obj instanceof IFC) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int i;
        int i2;
        switch (this.f2244$t) {
            case 0:
            case 1:
            case 2:
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
                i = this.A01 * 31;
                i2 = this.A00;
                break;
            case 3:
            case 7:
                i = this.A00 * 31;
                i2 = this.A01;
                break;
            default:
                return super.hashCode();
        }
        return i + i2;
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        switch (this.f2244$t) {
            case 0:
                sbA0k = AnonymousClass001.A0k();
                str = "Size(width=";
                break;
            case 4:
                sbA0k = AnonymousClass001.A0k();
                str = "GridAspectRatio(width=";
                break;
            case 8:
                sbA0k = AnonymousClass001.A0k();
                str = "ParticipantVideoSize(width=";
                break;
            default:
                return super.toString();
        }
        sbA0k.append(str);
        sbA0k.append(this.A01);
        sbA0k.append(", height=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IFC(int i) {
        this(0, 0, 4);
        this.f2244$t = i;
        this.f2244$t = 4;
    }
}
