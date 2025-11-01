package p000X;

import android.net.Uri;
import com.facebook.rsys.appinfo.gen.AppInfo;
import com.facebookpay.offsite.models.message.PaymentDetailChangeTypes$Companion;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HYd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36550HYd extends C0JW {

    /* renamed from: $t */
    public final int f2150$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C36550HYd(AppInfo appInfo, C90z c90z, String str) {
        this.f2150$t = 2;
        C24750yX.A0G(appInfo, 2);
        this.A03 = str;
        this.A00 = appInfo;
        this.A01 = c90z;
        this.A02 = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        C36550HYd c36550HYd;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        switch (this.f2150$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C36550HYd)) {
                    return false;
                }
                c36550HYd = (C36550HYd) obj;
                if (c36550HYd.f2150$t != 0 || !C24750yX.areEqual(this.A02, c36550HYd.A02) || !C24750yX.areEqual(this.A01, c36550HYd.A01)) {
                    return false;
                }
                obj2 = this.A00;
                obj3 = c36550HYd.A00;
                if (C24750yX.areEqual(obj2, obj3)) {
                    return false;
                }
                obj4 = this.A03;
                obj5 = c36550HYd.A03;
                return C24750yX.areEqual(obj4, obj5);
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C36550HYd)) {
                    return false;
                }
                c36550HYd = (C36550HYd) obj;
                if (c36550HYd.f2150$t != 1 || !C24750yX.areEqual(this.A00, c36550HYd.A00) || !C24750yX.areEqual(this.A02, c36550HYd.A02)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c36550HYd.A01;
                if (C24750yX.areEqual(obj2, obj3)) {
                }
                break;
            case 2:
            default:
                return super.equals(obj);
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C36550HYd)) {
                    return false;
                }
                C36550HYd c36550HYd2 = (C36550HYd) obj;
                if (c36550HYd2.f2150$t != 3 || !C24750yX.areEqual(this.A03, c36550HYd2.A03) || this.A00 != c36550HYd2.A00 || !C24750yX.areEqual(this.A02, c36550HYd2.A02)) {
                    return false;
                }
                obj4 = this.A01;
                obj5 = c36550HYd2.A01;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C36550HYd)) {
                    return false;
                }
                C36550HYd c36550HYd3 = (C36550HYd) obj;
                if (c36550HYd3.f2150$t != 4 || !C24750yX.areEqual(this.A03, c36550HYd3.A03) || this.A00 != c36550HYd3.A00 || this.A01 != c36550HYd3.A01) {
                    return false;
                }
                obj4 = this.A02;
                obj5 = c36550HYd3.A02;
                if (C24750yX.areEqual(obj4, obj5)) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA05;
        String str;
        int iA03;
        int iA02;
        switch (this.f2150$t) {
            case 0:
                iA03 = AnonymousClass002.A03(this.A00, (AbstractC93734aB.A03(this.A02) + AnonymousClass001.A00(this.A01)) * 31);
                iA02 = AbstractC93734aB.A04(this.A03);
                return iA03 + iA02;
            case 1:
                iA05 = AnonymousClass002.A03(this.A01, AnonymousClass001.A04(this.A02, C18N.A06(this.A00)));
                str = this.A03;
                return AbstractC93734aB.A05(str, iA05);
            case 2:
            default:
                return super.hashCode();
            case 3:
                iA03 = (AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A03)) + C18P.A05(this.A02)) * 31;
                iA02 = AbstractC93734aB.A02(this.A01);
                return iA03 + iA02;
            case 4:
                int iA032 = AbstractC93734aB.A03(this.A03);
                int iA01 = AnonymousClass001.A01(this.A00);
                int iA052 = AbstractC93754aD.A05(1 != iA01 ? "ADD" : "REMOVE", iA01, iA032);
                int iA012 = AnonymousClass001.A01(this.A01);
                iA05 = AbstractC93754aD.A05(1 != iA012 ? PaymentDetailChangeTypes$Companion.EMAIL : "PHONE", iA012, iA052);
                str = this.A02;
                return AbstractC93734aB.A05(str, iA05);
        }
    }

    public C36550HYd(C22641Ap3 c22641Ap3, String str) {
        this.f2150$t = 0;
        JKm jKm = new JKm();
        jKm.A00 = null;
        String str2 = c22641Ap3 != null ? c22641Ap3.A08 : null;
        this.f2150$t = 0;
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A01 = c22641Ap3;
        this.A00 = jKm;
        this.A03 = str2;
    }

    public C36550HYd(Integer num, Integer num2, String str, String str2) {
        this.f2150$t = 4;
        C18Q.A0W(str, num, num2);
        C24750yX.A0G(str2, 4);
        this.A03 = str;
        this.A00 = num;
        this.A01 = num2;
        this.A02 = str2;
    }

    @NeverInline
    public C36550HYd(Uri uri, Iy5 iy5, String str, String str2) {
        this.f2150$t = 3;
        this.A03 = str;
        this.A00 = iy5;
        this.A02 = str2;
        this.A01 = uri;
    }

    public C36550HYd(InterfaceC187048r6 interfaceC187048r6, C200949g7 c200949g7, String str, String str2) {
        this.f2150$t = 1;
        AbstractC22360AkL.A1O(interfaceC187048r6, str2);
        this.A00 = c200949g7;
        this.A02 = str;
        this.A01 = interfaceC187048r6;
        this.A03 = str2;
    }
}
