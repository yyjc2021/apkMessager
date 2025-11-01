package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class DA3 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final InterfaceC12540aG A00(DA3 da3) {
        return C273418w.A03(da3.A00);
    }

    @NeverInline
    public static C56332fO A01(DA3 da3) {
        return C56332fO.A02(A00(da3));
    }

    @NeverInline
    public static C62112rg A02(DA3 da3) {
        return C1NF.A00((C1NF) A00(da3), C1OD.A02, "gen_ai_studio_msgr_creation_client_event");
    }

    public final void A03(C2ON c2on) {
        C56332fO c56332fOA01 = A01(this);
        if (C0JZ.A00(c56332fOA01)) {
            AbstractC22359AkK.A1E(c2on, c56332fOA01, "msgr_left_nav_creation_entrypoint_shown");
            c56332fOA01.Beo();
        }
    }

    public final void A04(C2ON c2on, String str, String str2) {
        C62112rg c62112rgA02 = A02(this);
        if (c62112rgA02.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA02, "enhanced_creation_back_button_clicked");
            AbstractC22352AkD.A1E(c62112rgA02, C18O.A0x("screen_name", str2));
            AbstractC22363AkO.A18(c2on, c62112rgA02, str);
        }
    }

    public final void A05(C2ON c2on, String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA02 = A02(this);
        if (c62112rgA02.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA02, "creation_preparation_screen_open_thread_success");
            AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(str2));
            AbstractC22356AkH.A17(c2on, c62112rgA02, "session_id", str);
            if (str3 != null) {
                AbstractC22362AkN.A1I(c62112rgA02, str3);
            }
            AbstractC22359AkK.A1G(c62112rgA02);
        }
    }

    public final void A06(C2ON c2on, String str, String str2, String str3, String str4) {
        C62112rg c62112rgA02 = A02(this);
        if (c62112rgA02.isSampled()) {
            LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC22356AkH.A1b("image_prompt", str3, C18N.A17("flow_type", str2)));
            if (str4 != null) {
                linkedHashMapA07.put(AbstractC36434HSp.A00(19), str4);
            }
            AbstractC22361AkM.A15(c2on, c62112rgA02, "enhanced_creation_avatar_screen_edit_image_clicked", str);
            AbstractC22352AkD.A1E(c62112rgA02, linkedHashMapA07);
            AbstractC22359AkK.A1G(c62112rgA02);
        }
    }
}
