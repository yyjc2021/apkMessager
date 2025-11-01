package p000X;

import android.content.Context;
import com.facebook.games.nativetos.GamingLoginNativeToSFragment;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.D3v */
/* loaded from: classes6.dex */
public final class C27779D3v {
    public static final C27779D3v A00 = new C27779D3v();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00e5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, MJ1 mj1, E9G e9g, E78 e78, C48215Mw4 c48215Mw4, int i) {
        C45907LmD c45907LmD;
        CMS cms;
        String strA0t;
        String strA0t2;
        boolean z;
        GamingLoginNativeToSFragment gamingLoginNativeToSFragment;
        String strA0t3;
        LgY lgYA0w;
        LgY lgYA0w2;
        LgY lgYA0w3;
        AbstractC22361AkM.A0y(2, mj1, e9g, e78);
        if (c48215Mw4 == null || (c45907LmD = c48215Mw4.A0C) == null) {
            return;
        }
        C27614Cyd c27614Cyd = (C27614Cyd) C28231Dh.A01(context, 82423);
        c27614Cyd.A08 = AbstractC93764aE.A0R(c45907LmD, 109264468);
        c27614Cyd.A09 = AbstractC93764aE.A0R(c45907LmD, 109264468);
        String strA0t4 = c45907LmD.A0t(76736969);
        if (strA0t4 == null) {
            strA0t4 = "";
        }
        c27614Cyd.A02 = strA0t4;
        String strValueOf = String.valueOf(c45907LmD.A0h(EnumC25976CLw.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1799476391));
        C24750yX.A0G(strValueOf, 0);
        c27614Cyd.A06 = strValueOf;
        c27614Cyd.A01 = EnumC46568MFv.A04;
        C45869LlY c45869LlYA10 = c45907LmD.A10();
        String strA0l = null;
        if (c45869LlYA10 == null || (lgYA0w3 = c45869LlYA10.A0w()) == null || (cms = (CMS) lgYA0w3.A0g(CMS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE)) == null) {
            C45591LgW c45591LgWA0y = c45907LmD.A0y();
            cms = c45591LgWA0y != null ? (CMS) c45591LgWA0y.A0g(CMS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
        }
        c27614Cyd.A00 = cms;
        C45869LlY c45869LlYA102 = c45907LmD.A10();
        if (c45869LlYA102 == null || (lgYA0w2 = c45869LlYA102.A0w()) == null || (strA0t = lgYA0w2.A0t(-428647082)) == null) {
            C45591LgW c45591LgWA0y2 = c45907LmD.A0y();
            strA0t = c45591LgWA0y2 != null ? c45591LgWA0y2.A0t(-428647082) : null;
        }
        c27614Cyd.A04 = strA0t;
        C45869LlY c45869LlYA103 = c45907LmD.A10();
        if (c45869LlYA103 == null || (lgYA0w = c45869LlYA103.A0w()) == null || (strA0t2 = lgYA0w.A0t(1787287604)) == null) {
            C45591LgW c45591LgWA0y3 = c45907LmD.A0y();
            strA0t2 = c45591LgWA0y3 != null ? c45591LgWA0y3.A0t(1787287604) : null;
        }
        c27614Cyd.A03 = strA0t2;
        C45869LlY c45869LlYA104 = c45907LmD.A10();
        if (c45869LlYA104 == null || (strA0t3 = c45869LlYA104.A0t(132835675)) == null) {
            C45869LlY c45869LlYA105 = c45907LmD.A10();
            if (c45869LlYA105 != null) {
                strA0l = c45869LlYA105.A0l();
            }
        } else {
            strA0l = strA0t3;
        }
        c27614Cyd.A05 = strA0l;
        C1BN.A0A();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36311964216004757L)) {
            z = c45907LmD.getBooleanValue(619055559);
        }
        if (mobileConfigUnsafeContext.Ac4(36311964216135830L)) {
            B4T b4t = new B4T();
            b4t.A09 = c48215Mw4;
            b4t.A00 = mj1;
            b4t.A03 = e9g;
            b4t.A0A = z;
            b4t.A04 = e78;
            gamingLoginNativeToSFragment = b4t;
        } else {
            GamingLoginNativeToSFragment gamingLoginNativeToSFragment2 = new GamingLoginNativeToSFragment();
            gamingLoginNativeToSFragment2.A0E = c48215Mw4;
            gamingLoginNativeToSFragment2.A06 = mj1;
            gamingLoginNativeToSFragment2.A09 = e9g;
            gamingLoginNativeToSFragment2.A0H = z;
            gamingLoginNativeToSFragment2.A0B = e78;
            gamingLoginNativeToSFragment = gamingLoginNativeToSFragment2;
        }
        InterfaceC879547v interfaceC879547v = (InterfaceC879547v) AnonymousClass039.A00(context, InterfaceC879547v.class);
        if (interfaceC879547v != null) {
            C0X0 c0x0BH4 = interfaceC879547v.BH4();
            C24750yX.A0C(c0x0BH4);
            C0A7 c0a7 = new C0A7(c0x0BH4);
            c0a7.A0S(gamingLoginNativeToSFragment, "com.facebook.games.nativetos.fragment", i);
            c0a7.A07();
        }
    }
}
