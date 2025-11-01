package p000X;

import android.app.Activity;

/* renamed from: X.1qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC40741qJ {
    public static float A00 = 1.0f;
    public static boolean A01;
    public static C03R A02 = new C03R(-1, -1);
    public static C03R A03;
    public static C03R A04;

    static {
        EnumC40751qK enumC40751qK = EnumC40751qK.A02;
        EnumC40761qL enumC40761qL = EnumC40761qL.A02;
        A03 = new C03R(enumC40751qK, enumC40761qL);
        A04 = new C03R(enumC40751qK, enumC40761qL);
    }

    public static final int A00(int i) {
        return i > 0 ? (int) ((i / A00) + 0.5f) : -((int) (((-i) / A00) + 0.5f));
    }

    public static final EnumC40761qL A01(int i) {
        if (i >= 0) {
            return i < 480 ? EnumC40761qL.A02 : i < 900 ? EnumC40761qL.A04 : EnumC40761qL.A03;
        }
        throw AnonymousClass001.A0L("Height cannot be negative!");
    }

    public static final EnumC40751qK A02(int i) {
        if (i >= 0) {
            return i < 600 ? EnumC40751qK.A02 : i < 840 ? EnumC40751qK.A04 : EnumC40751qK.A03;
        }
        throw AnonymousClass001.A0L("Width cannot be negative!");
    }

    public static final C03R A03(Activity activity) {
        C03R c03rA04 = A04(activity);
        return C18N.A17(A02(A00(AnonymousClass001.A01(c03rA04.first))), A01(A00(AnonymousClass001.A01(c03rA04.second))));
    }

    public static final C03R A04(Activity activity) {
        C40821qR c40821qRAHK = ((AnonymousClass481) C40771qM.A00.invoke(C40791qO.A00)).AHK(activity);
        int iWidth = c40821qRAHK.A00().width();
        int iHeight = c40821qRAHK.A00().height();
        A00 = activity.getResources().getDisplayMetrics().density;
        return new C03R(Integer.valueOf(iWidth), Integer.valueOf(iHeight));
    }

    public static final void A05(Activity activity) {
        C03R c03rA04 = A04(activity);
        A02 = new C03R(c03rA04.first, c03rA04.second);
        A04 = A03;
        A03 = new C03R(A02(A00(((Number) c03rA04.first).intValue())), A01(A00(((Number) c03rA04.second).intValue())));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A06(Activity activity) {
        boolean z = false;
        if (C18N.A1X(C1CO.A0B(C1BN.A04(activity), 0), 36317006504669147L) && C18N.A1X(C1CO.A08(), 36317006507880426L)) {
            EnumC40751qK enumC40751qK = EnumC40751qK.A04;
            EnumC40761qL enumC40761qL = EnumC40761qL.A04;
            C40821qR c40821qRAHK = ((AnonymousClass481) C40771qM.A00.invoke(C40791qO.A00)).AHK(activity);
            int iHeight = c40821qRAHK.A00().height();
            int iA00 = A00(c40821qRAHK.A00().width());
            int iA002 = A00(iHeight);
            EnumC40751qK enumC40751qKA02 = A02(iA00);
            EnumC40761qL enumC40761qLA01 = A01(iA002);
            if (enumC40751qKA02.compareTo(enumC40751qK) >= 0) {
                z = enumC40761qLA01.compareTo(enumC40761qL) >= 0;
                A01 = z;
            }
        }
        return z;
    }
}
