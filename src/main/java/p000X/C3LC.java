package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import java.util.LinkedHashMap;

/* renamed from: X.3LC */
/* loaded from: classes2.dex */
public final class C3LC {
    public static final void A00(FbUserSession fbUserSession, String str) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("destination", str);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "biim_ad_creation_click_persistent_entry_point");
        if (C1CL.A02(fbUserSession).mIsPageContext && c62112rgA0A.isSampled()) {
            C62112rg.A05(c62112rgA0A, fbUserSession);
            c62112rgA0A.A6Z("extra_data", linkedHashMapA10);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(FbUserSession fbUserSession, CLQ clq, EnumC25889CIj enumC25889CIj) {
        C62112rg c62112rgA0A;
        int i;
        InterfaceC12540aG interfaceC12540aGA00;
        String str;
        C24750yX.A0G(fbUserSession, 0);
        switch (clq.ordinal()) {
            case 0:
            case 3:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
                return;
            case 1:
                interfaceC12540aGA00 = AbstractC187008qz.A00();
                str = "biim_ad_creation_qp_cta_click";
                break;
            case 2:
                interfaceC12540aGA00 = AbstractC187008qz.A00();
                str = "biim_ad_creation_click_interstitial_cta";
                break;
            case 4:
                EnumC25889CIj enumC25889CIj2 = EnumC25889CIj.A02;
                InterfaceC12540aG interfaceC12540aGA002 = AbstractC187008qz.A00();
                if (enumC25889CIj == enumC25889CIj2) {
                    c62112rgA0A = C18O.A0A(interfaceC12540aGA002, "biim_ad_creation_click_submenu_create_ad");
                    i = 12;
                } else {
                    c62112rgA0A = C18O.A0A(interfaceC12540aGA002, "biim_ad_creation_click_submenu_manage_ad");
                    i = 13;
                }
                C56332fO c56332fO = new C56332fO(c62112rgA0A, i);
                if (C1CL.A02(fbUserSession).mIsPageContext && C0JZ.A00(c56332fO)) {
                    FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                    c56332fO.A0B("page_id", C18O.A0c(fbUserSessionImpl.A00));
                    c56332fO.A0B("admin_id", C18O.A0c(fbUserSessionImpl.A01));
                    c56332fO.Beo();
                    return;
                }
                return;
            default:
                throw C18N.A16();
        }
        C62112rg c62112rgA0A2 = C18O.A0A(interfaceC12540aGA00, str);
        if (C1CL.A02(fbUserSession).mIsPageContext && c62112rgA0A2.isSampled()) {
            C62112rg.A05(c62112rgA0A2, fbUserSession);
            c62112rgA0A2.Beo();
        }
    }
}
