package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.push.constants.PushProperty;

/* renamed from: X.5RE */
/* loaded from: classes4.dex */
public final class C5RE {
    public final C273418w A00 = C273318u.A00(82985);
    public final C273418w A01 = C273518x.A00(81927);

    public final void A00(FbUserSession fbUserSession, EnumC110885Ia enumC110885Ia, String str, String str2, String str3, String str4) {
        String strA0b = str;
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36320133240930318L)) {
            C94424bR c94424bR = (C94424bR) C273418w.A0D(this.A00);
            Integer numA00 = C5JR.A00(enumC110885Ia);
            if (str4 != null) {
                strA0b = AbstractC10760Rg.A0b(strA0b, str4, '-');
            }
            C94424bR.A01(c94424bR, "unknown_notif_type", "notif_debug", str2, null, str3, C94424bR.A00(numA00), null, null, null, strA0b);
        }
    }

    public final void A01(PushProperty pushProperty, String str, String str2) {
        EnumC110885Ia enumC110885Ia;
        String str3;
        String str4;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (pushProperty != null) {
            ((C110905Ic) this.A01.A00.get()).A07(pushProperty.A00, str2 != null ? AbstractC10760Rg.A0b(str, str2, ':') : str);
            str3 = pushProperty.A0A;
            str4 = pushProperty.A0C;
            enumC110885Ia = pushProperty.A04;
        } else {
            enumC110885Ia = null;
            str3 = null;
            str4 = null;
        }
        A00(fbUserSessionA06, enumC110885Ia, str, str3, str4, str2);
    }
}
