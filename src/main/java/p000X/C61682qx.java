package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.2qx */
/* loaded from: classes2.dex */
public final class C61682qx implements InterfaceC75743dY {

    /* renamed from: $t */
    public final int f99$t;
    public final long A00;
    public final Object A01;

    public C61682qx(Integer num, int i, long j) {
        this.f99$t = i;
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = j;
    }

    public static C29X A00(C29X c29x, Integer num, int i, long j) {
        return new C29X(c29x, new C61682qx(num, i, j));
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "WIDTH_AUTO";
            case 2:
                return "HEIGHT";
            case 3:
                return "HEIGHT_AUTO";
            case 4:
                return "MIN_WIDTH";
            case 5:
                return "MAX_WIDTH";
            case 6:
                return "MIN_HEIGHT";
            case 7:
                return "MAX_HEIGHT";
            case 8:
                return "PADDING_START";
            case 9:
                return "PADDING_TOP";
            case 10:
                return "PADDING_END";
            case 11:
                return "PADDING_BOTTOM";
            case 12:
                return "PADDING_LEFT";
            case 13:
                return "PADDING_RIGHT";
            case 14:
                return "PADDING_HORIZONTAL";
            case 15:
                return "PADDING_VERTICAL";
            case 16:
                return "PADDING_ALL";
            case 17:
                return "MARGIN_START";
            case 18:
                return "MARGIN_TOP";
            case 19:
                return "MARGIN_END";
            case 20:
                return "MARGIN_BOTTOM";
            case 21:
                return "MARGIN_LEFT";
            case 22:
                return "MARGIN_RIGHT";
            case 23:
                return "MARGIN_HORIZONTAL";
            case 24:
                return "MARGIN_VERTICAL";
            case 25:
                return "MARGIN_ALL";
            default:
                return "WIDTH";
        }
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "POSITION_ALL";
            case 2:
                return "POSITION_START";
            case 3:
                return "POSITION_TOP";
            case 4:
                return "POSITION_END";
            case 5:
                return "POSITION_BOTTOM";
            case 6:
                return "POSITION_LEFT";
            case 7:
                return "POSITION_RIGHT";
            case 8:
                return "POSITION_HORIZONTAL";
            case 9:
                return "POSITION_VERTICAL";
            case 10:
                return "GAP_COLUMN";
            case 11:
                return "GAP_ROW";
            case 12:
                return "GAP_ALL";
            default:
                return "FLEX_BASIS";
        }
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        AnonymousClass277 anonymousClass277;
        AnonymousClass277 anonymousClass2772;
        EnumC681138n enumC681138n;
        AnonymousClass277 anonymousClass2773;
        if (this.f99$t != 0) {
            C24750yX.A0G(c41681s6, 0);
            C24750yX.A0G(anonymousClass205, 1);
            long j = this.A00;
            C41731sB c41731sB = c41681s6.A0E;
            C24750yX.A0C(c41731sB);
            int iA00 = C2H6.A00(c41731sB, j);
            switch (((Number) this.A01).intValue()) {
                case 0:
                    anonymousClass205.A0I(iA00);
                    break;
                case 1:
                    anonymousClass2773 = AnonymousClass277.ALL;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 2:
                    anonymousClass2773 = AnonymousClass277.START;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 3:
                    anonymousClass2773 = AnonymousClass277.TOP;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 4:
                    anonymousClass2773 = AnonymousClass277.END;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 5:
                    anonymousClass2773 = AnonymousClass277.BOTTOM;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 6:
                    anonymousClass2773 = AnonymousClass277.LEFT;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 7:
                    anonymousClass2773 = AnonymousClass277.RIGHT;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 8:
                    anonymousClass2773 = AnonymousClass277.HORIZONTAL;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 9:
                    anonymousClass2773 = AnonymousClass277.VERTICAL;
                    anonymousClass205.A0c(anonymousClass2773, iA00);
                    break;
                case 10:
                    enumC681138n = EnumC681138n.COLUMN;
                    anonymousClass205.A0e(enumC681138n, iA00);
                    break;
                case 11:
                    enumC681138n = EnumC681138n.ROW;
                    anonymousClass205.A0e(enumC681138n, iA00);
                    break;
                case 12:
                    enumC681138n = EnumC681138n.ALL;
                    anonymousClass205.A0e(enumC681138n, iA00);
                    break;
            }
        }
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(anonymousClass205, 1);
        long j2 = this.A00;
        C41731sB c41731sB2 = c41681s6.A0E;
        C24750yX.A0C(c41731sB2);
        int iA002 = C2H6.A00(c41731sB2, j2);
        switch (((Number) this.A01).intValue()) {
            case 0:
                anonymousClass205.A0P(iA002);
                break;
            case 1:
                AnonymousClass205.A00(anonymousClass205).A0V = true;
                break;
            case 2:
                anonymousClass205.A0J(iA002);
                break;
            case 3:
                AnonymousClass205.A00(anonymousClass205).A0U = true;
                break;
            case 4:
                anonymousClass205.A0O(iA002);
                break;
            case 5:
                anonymousClass205.A0M(iA002);
                break;
            case 6:
                anonymousClass205.A0N(iA002);
                break;
            case 7:
                anonymousClass205.A0L(iA002);
                break;
            case 8:
                anonymousClass2772 = AnonymousClass277.START;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 9:
                anonymousClass2772 = AnonymousClass277.TOP;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 10:
                anonymousClass2772 = AnonymousClass277.END;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 11:
                anonymousClass2772 = AnonymousClass277.BOTTOM;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 12:
                anonymousClass2772 = AnonymousClass277.LEFT;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 13:
                anonymousClass2772 = AnonymousClass277.RIGHT;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 14:
                anonymousClass2772 = AnonymousClass277.HORIZONTAL;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 15:
                anonymousClass2772 = AnonymousClass277.VERTICAL;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 16:
                anonymousClass2772 = AnonymousClass277.ALL;
                anonymousClass205.CgP(anonymousClass2772, iA002);
                break;
            case 17:
                anonymousClass277 = AnonymousClass277.START;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
            case 18:
                anonymousClass277 = AnonymousClass277.TOP;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
            case 19:
                anonymousClass277 = AnonymousClass277.END;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
            case 20:
                anonymousClass277 = AnonymousClass277.BOTTOM;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
            case 21:
                anonymousClass277 = AnonymousClass277.LEFT;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
            case 22:
                anonymousClass277 = AnonymousClass277.RIGHT;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
            case 23:
                anonymousClass277 = AnonymousClass277.HORIZONTAL;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
            case 24:
                anonymousClass277 = AnonymousClass277.VERTICAL;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
            case 25:
                anonymousClass277 = AnonymousClass277.ALL;
                anonymousClass205.A0b(anonymousClass277, iA002);
                break;
        }
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f99$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof C61682qx)) {
            return false;
        }
        C61682qx c61682qx = (C61682qx) obj;
        return c61682qx.f99$t == i && this.A01 == c61682qx.A01 && this.A00 == c61682qx.A00;
    }

    public int hashCode() {
        int i = this.f99$t;
        Integer num = (Integer) this.A01;
        return (C18Q.A03(num, i != 0 ? A02(num) : A01(num)) * 31) + C18O.A00(this.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        String strA01;
        int i = this.f99$t;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        if (i != 0) {
            sbA0k.append("FlexboxDimenStyleItem(field=");
            Integer num = (Integer) this.A01;
            strA01 = num != null ? A02(num) : StrictModeDI.empty;
        } else {
            sbA0k.append("CoreDimenStyleItem(field=");
            Integer num2 = (Integer) this.A01;
            if (num2 != null) {
                strA01 = A01(num2);
            }
        }
        sbA0k.append(strA01);
        sbA0k.append(", value=");
        return AnonymousClass001.A0a(C2H6.A04(this.A00), sbA0k);
    }
}
