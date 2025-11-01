package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.OpT, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51286OpT extends C0JW {

    /* renamed from: $t */
    public final int f3094$t;
    public int A00;
    public int A01;
    public Object A02;

    public C51286OpT(int i) {
        this.f3094$t = i;
        this.f3094$t = 2;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        this.f3094$t = 2;
        C24750yX.A0G(immutableListM410of, 1);
        this.A02 = immutableListM410of;
        this.A01 = 0;
        this.A00 = -1;
    }

    public static boolean A00(int i, Object obj) {
        return (obj instanceof C51286OpT) && ((C51286OpT) obj).f3094$t == i;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        int i;
        C51286OpT c51286OpT;
        int i2;
        int i3;
        C51286OpT c51286OpT2;
        int i4;
        switch (this.f3094$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                if (A00(i, obj)) {
                    return false;
                }
                c51286OpT = (C51286OpT) obj;
                if (this.A00 != c51286OpT.A00) {
                    return false;
                }
                i2 = this.A01;
                i3 = c51286OpT.A01;
                return i2 == i3 && C24750yX.areEqual(this.A02, c51286OpT.A02);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!A00(1, obj)) {
                    return false;
                }
                c51286OpT = (C51286OpT) obj;
                if (this.A01 != c51286OpT.A01) {
                    return false;
                }
                i2 = this.A00;
                i3 = c51286OpT.A00;
                if (i2 == i3) {
                    return false;
                }
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!A00(2, obj)) {
                    return false;
                }
                c51286OpT2 = (C51286OpT) obj;
                if (!C24750yX.areEqual(this.A02, c51286OpT2.A02)) {
                    return false;
                }
                return this.A01 == c51286OpT2.A01 && this.A00 == c51286OpT2.A00;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!A00(3, obj)) {
                    return false;
                }
                C51286OpT c51286OpT3 = (C51286OpT) obj;
                return this.A01 == c51286OpT3.A01 && this.A00 == c51286OpT3.A00 && this.A02 == c51286OpT3.A02;
            case 4:
                if (this == obj) {
                    return true;
                }
                i4 = 4;
                if (A00(i4, obj)) {
                    return false;
                }
                c51286OpT2 = (C51286OpT) obj;
                if (this.A02 != c51286OpT2.A02) {
                    return false;
                }
                if (this.A01 == c51286OpT2.A01) {
                    return false;
                }
            case 5:
                if (this == obj) {
                    return true;
                }
                i4 = 5;
                if (A00(i4, obj)) {
                }
                break;
            case 6:
                if (this == obj) {
                    return true;
                }
                i = 6;
                if (A00(i, obj)) {
                }
                break;
            case 7:
                if (this == obj) {
                    return true;
                }
                i = 7;
                if (A00(i, obj)) {
                }
                break;
            case 8:
                if (this == obj) {
                    return true;
                }
                i = 8;
                if (A00(i, obj)) {
                }
                break;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        int i;
        int i2;
        int i3;
        Object obj;
        int iHashCode;
        int iA00;
        switch (this.f3094$t) {
            case 0:
                i = this.A00 * 31;
                i2 = this.A01;
                i3 = (i + i2) * 31;
                obj = this.A02;
                return i3 + iHashCode;
            case 1:
            case 3:
                i = this.A01 * 31;
                i2 = this.A00;
                i3 = (i + i2) * 31;
                obj = this.A02;
                return i3 + iHashCode;
            case 2:
                iA00 = this.A02.hashCode();
                i3 = ((iA00 * 31) + this.A01) * 31;
                iHashCode = this.A00;
                return i3 + iHashCode;
            case 4:
                Integer num = (Integer) this.A02;
                iA00 = C18Q.A03(num, AbstractC51330Oqj.A00(num));
                i3 = ((iA00 * 31) + this.A01) * 31;
                iHashCode = this.A00;
                return i3 + iHashCode;
            case 5:
                iA00 = AbstractC190038xI.A00((Integer) this.A02);
                i3 = ((iA00 * 31) + this.A01) * 31;
                iHashCode = this.A00;
                return i3 + iHashCode;
            case 6:
            case 7:
            case 8:
                i3 = ((this.A00 * 31) + this.A01) * 31;
                obj = this.A02;
                iHashCode = obj == null ? 0 : obj.hashCode();
                return i3 + iHashCode;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        String str;
        String str2;
        switch (this.f3094$t) {
            case 5:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("RoundedCornerRenderData(renderType=");
                Number number = (Number) this.A02;
                if (number != null) {
                    switch (number.intValue()) {
                        case 1:
                            str2 = "MASK";
                            break;
                        case 2:
                            str2 = "NONE";
                            break;
                        default:
                            str2 = "OVERLAY";
                            break;
                    }
                } else {
                    str2 = StrictModeDI.empty;
                }
                sbA0k.append(str2);
                sbA0k.append(AbstractC36434HSp.A00(69));
                sbA0k.append(this.A01);
                sbA0k.append(", backgroundColor=");
                sbA0k.append(this.A00);
                return C18P.A0o(sbA0k);
            case 6:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("RowColor(iconColorRes=");
                sbA0k.append(this.A00);
                sbA0k.append(", textColorRes=");
                sbA0k.append(this.A01);
                str = ", titleTextColorRes=";
                sbA0k.append(str);
                sbA0k.append(this.A02);
                return C18P.A0o(sbA0k);
            case 7:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("RowData(iconRes=");
                sbA0k.append(this.A00);
                sbA0k.append(", textRes=");
                sbA0k.append(this.A01);
                str = ", titleTextRes=";
                sbA0k.append(str);
                sbA0k.append(this.A02);
                return C18P.A0o(sbA0k);
            default:
                return super.toString();
        }
    }

    public C51286OpT(ImmutableList immutableList, int i, int i2) {
        this.f3094$t = 2;
        i = (i2 & 4) != 0 ? -1 : i;
        this.f3094$t = 2;
        this.A02 = immutableList;
        this.A01 = 0;
        this.A00 = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C51286OpT(int i, int i2) {
        this((List) C17700kr.A00, i, i2, 1);
        this.f3094$t = 1;
    }

    public C51286OpT(Integer num, int i, int i2, int i3) {
        this.f3094$t = i3;
        C24750yX.A0G(num, 1);
        this.A02 = num;
        this.A01 = i;
        this.A00 = i2;
    }

    public C51286OpT(Object obj, int i, int i2, int i3) {
        this.f3094$t = i3;
        this.A00 = i;
        this.A01 = i2;
        this.A02 = obj;
    }

    public C51286OpT(List list, int i, int i2, int i3) {
        this.f3094$t = i3;
        if (i3 != 0) {
            this.A01 = i;
            this.A00 = i2;
        } else {
            this.A00 = i;
            this.A01 = i2;
        }
        this.A02 = list;
    }

    public C51286OpT(EnumC34131dQ enumC34131dQ, int i, int i2) {
        this.f3094$t = 3;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = enumC34131dQ;
    }
}
