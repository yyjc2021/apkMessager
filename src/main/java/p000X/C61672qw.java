package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.2qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61672qw implements InterfaceC75743dY {

    /* renamed from: $t */
    public final int f98$t;
    public final float A00;
    public final Object A01;

    public C61672qw(Integer num, float f, int i) {
        this.f98$t = i;
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = f;
    }

    public static C29X A00(C29X c29x, Integer num, float f, int i) {
        return new C29X(c29x, new C61672qw(num, f, i));
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ROTATION";
            case 2:
                return "ROTATION_X";
            case 3:
                return "ROTATION_Y";
            case 4:
                return "SCALE";
            default:
                return "ALPHA";
        }
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        AnonymousClass277 anonymousClass277;
        AnonymousClass277 anonymousClass2772;
        AnonymousClass277 anonymousClass2773;
        C42051so c42051soA02;
        long j;
        long j2;
        switch (this.f98$t) {
            case 0:
                C24750yX.A0G(anonymousClass205, 1);
                switch (((Number) this.A01).intValue()) {
                    case 0:
                        anonymousClass205.A0D(this.A00);
                        break;
                    case 1:
                        anonymousClass205.A08(this.A00);
                        break;
                    case 2:
                        anonymousClass205.A0C(this.A00);
                        break;
                    case 3:
                        anonymousClass205.A0A(this.A00);
                        break;
                    case 4:
                        anonymousClass205.A0B(this.A00);
                        break;
                    case 5:
                        anonymousClass205.A09(this.A00);
                        break;
                    case 6:
                        anonymousClass2772 = AnonymousClass277.ALL;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 7:
                        anonymousClass2772 = AnonymousClass277.START;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 8:
                        anonymousClass2772 = AnonymousClass277.TOP;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 9:
                        anonymousClass2772 = AnonymousClass277.END;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 10:
                        anonymousClass2772 = AnonymousClass277.BOTTOM;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 11:
                        anonymousClass2772 = AnonymousClass277.LEFT;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 12:
                        anonymousClass2772 = AnonymousClass277.RIGHT;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 13:
                        anonymousClass2772 = AnonymousClass277.HORIZONTAL;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 14:
                        anonymousClass2772 = AnonymousClass277.VERTICAL;
                        anonymousClass205.A0Y(anonymousClass2772, this.A00);
                        break;
                    case 15:
                        anonymousClass277 = AnonymousClass277.ALL;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                    case 16:
                        anonymousClass277 = AnonymousClass277.START;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                    case 17:
                        anonymousClass277 = AnonymousClass277.TOP;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                    case 18:
                        anonymousClass277 = AnonymousClass277.END;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                    case 19:
                        anonymousClass277 = AnonymousClass277.BOTTOM;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                    case 20:
                        anonymousClass277 = AnonymousClass277.LEFT;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                    case 21:
                        anonymousClass277 = AnonymousClass277.RIGHT;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                    case 22:
                        anonymousClass277 = AnonymousClass277.HORIZONTAL;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                    case 23:
                        anonymousClass277 = AnonymousClass277.VERTICAL;
                        anonymousClass205.A0Z(anonymousClass277, this.A00);
                        break;
                }
            case 1:
                C24750yX.A0G(anonymousClass205, 1);
                switch (((Number) this.A01).intValue()) {
                    case 0:
                        anonymousClass205.A04(this.A00);
                        break;
                    case 1:
                        anonymousClass205.A06(this.A00);
                        break;
                    case 2:
                        anonymousClass205.A07(this.A00);
                        break;
                    case 3:
                        anonymousClass205.A05(this.A00);
                        break;
                    case 4:
                        anonymousClass205.A03(this.A00);
                        break;
                    case 5:
                        anonymousClass2773 = AnonymousClass277.ALL;
                        break;
                    case 6:
                        anonymousClass2773 = AnonymousClass277.START;
                        break;
                    case 7:
                        anonymousClass2773 = AnonymousClass277.TOP;
                        break;
                    case 8:
                        anonymousClass2773 = AnonymousClass277.END;
                        break;
                    case 9:
                        anonymousClass2773 = AnonymousClass277.BOTTOM;
                        break;
                    case 10:
                        anonymousClass2773 = AnonymousClass277.LEFT;
                        break;
                    case 11:
                        anonymousClass2773 = AnonymousClass277.RIGHT;
                        break;
                    case 12:
                        anonymousClass2773 = AnonymousClass277.HORIZONTAL;
                        break;
                    case 13:
                        anonymousClass2773 = AnonymousClass277.VERTICAL;
                        break;
                }
                anonymousClass205.A0a(anonymousClass2773, this.A00);
                break;
            default:
                C24750yX.A0G(anonymousClass205, 1);
                int iIntValue = ((Number) this.A01).intValue();
                if (iIntValue == 0) {
                    anonymousClass205.A0E(this.A00);
                    break;
                } else if (iIntValue == 1) {
                    anonymousClass205.A0F(this.A00);
                    break;
                } else {
                    if (iIntValue == 2) {
                        float f = this.A00;
                        anonymousClass205.A0A = true;
                        c42051soA02 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA02.A02 = f;
                        j = c42051soA02.A0H;
                        j2 = 33554432;
                    } else if (iIntValue == 3) {
                        float f2 = this.A00;
                        anonymousClass205.A0A = true;
                        c42051soA02 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA02.A03 = f2;
                        j = c42051soA02.A0H;
                        j2 = 67108864;
                    } else if (iIntValue == 4) {
                        anonymousClass205.A0G(this.A00);
                        break;
                    }
                    c42051soA02.A0H = j | j2;
                    break;
                }
                break;
        }
    }

    public boolean equals(Object obj) {
        if (2 - this.f98$t != 0) {
            return super.equals(obj);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C61672qw)) {
            return false;
        }
        C61672qw c61672qw = (C61672qw) obj;
        return c61672qw.f98$t == 2 && this.A01 == c61672qw.A01 && Float.compare(this.A00, c61672qw.A00) == 0;
    }

    public int hashCode() {
        if (2 - this.f98$t != 0) {
            return super.hashCode();
        }
        Integer num = (Integer) this.A01;
        return (C18Q.A03(num, A01(num)) * 31) + Float.floatToIntBits(this.A00);
    }

    public String toString() {
        if (2 - this.f98$t != 0) {
            return super.toString();
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FloatStyleItem(field=");
        Integer num = (Integer) this.A01;
        sbA0k.append(num != null ? A01(num) : StrictModeDI.empty);
        sbA0k.append(", value=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
