package p000X;

/* renamed from: X.80U */
/* loaded from: classes5.dex */
public final class C80U implements InterfaceC75743dY {
    public final long A00;
    public final Integer A01;

    public C80U(Integer num, long j) {
        C24750yX.A0G(num, 1);
        this.A01 = num;
        this.A00 = j;
    }

    public static C29X A00(C29X c29x, Integer num, long j) {
        return new C29X(c29x, new C80U(num, j));
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "TOUCH_EXPANSION_TOP";
            case 2:
                return "TOUCH_EXPANSION_END";
            case 3:
                return "TOUCH_EXPANSION_BOTTOM";
            case 4:
                return "TOUCH_EXPANSION_LEFT";
            case 5:
                return "TOUCH_EXPANSION_RIGHT";
            case 6:
                return "TOUCH_EXPANSION_HORIZONTAL";
            case 7:
                return "TOUCH_EXPANSION_VERTICAL";
            case 8:
                return "TOUCH_EXPANSION_ALL";
            default:
                return "ELEVATION";
        }
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        AnonymousClass277 anonymousClass277;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(anonymousClass205, 1);
        long j = this.A00;
        C41731sB c41731sB = c41681s6.A0E;
        C24750yX.A0C(c41731sB);
        int iA00 = C2H6.A00(c41731sB, j);
        switch (this.A01.intValue()) {
            case 1:
                anonymousClass277 = AnonymousClass277.TOP;
                break;
            case 2:
                anonymousClass277 = AnonymousClass277.END;
                break;
            case 3:
                anonymousClass277 = AnonymousClass277.BOTTOM;
                break;
            case 4:
                anonymousClass277 = AnonymousClass277.LEFT;
                break;
            case 5:
                anonymousClass277 = AnonymousClass277.RIGHT;
                break;
            case 6:
                anonymousClass277 = AnonymousClass277.HORIZONTAL;
                break;
            case 7:
                anonymousClass277 = AnonymousClass277.VERTICAL;
                break;
            case 8:
                anonymousClass277 = AnonymousClass277.ALL;
                break;
            default:
                anonymousClass205.A0H(iA00);
                return;
        }
        anonymousClass205.A0d(anonymousClass277, iA00);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C80U) {
                C80U c80u = (C80U) obj;
                if (this.A01 != c80u.A01 || this.A00 != c80u.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return (C18Q.A03(num, A01(num)) * 31) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DimenStyleItem(field=");
        sbA0k.append(A01(this.A01));
        sbA0k.append(AnonymousClass000.A00(89));
        return AnonymousClass001.A0a(C2H6.A04(this.A00), sbA0k);
    }
}
