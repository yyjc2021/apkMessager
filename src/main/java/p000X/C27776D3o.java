package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.D3o */
/* loaded from: classes6.dex */
public final class C27776D3o {
    public static final void A00(Integer num, Integer num2, Integer num3, String str) {
        String str2;
        String str3;
        C18P.A1I(num, num2);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1422));
        int iA03 = C18P.A03(num3);
        Long lA0t = AbstractC22358AkJ.A0t(str);
        if (c62112rgA0A.isSampled()) {
            switch (num2.intValue()) {
                case 0:
                    str2 = "click";
                    break;
                case 1:
                    str2 = "impression";
                    break;
                case 2:
                    str2 = "dismiss";
                    break;
                default:
                    str2 = "retry_click";
                    break;
            }
            AbstractC22352AkD.A1D(c62112rgA0A, str2);
            c62112rgA0A.A7f("content_position", String.valueOf(iA03));
            switch (num.intValue()) {
                case 0:
                    str3 = "messenger_discovery_game_card";
                    break;
                case 1:
                    str3 = "messenger_discovery_grid";
                    break;
                case 2:
                    str3 = "messenger_discovery_error_section";
                    break;
                default:
                    str3 = "composer_button";
                    break;
            }
            c62112rgA0A.A7f(TraceFieldType.ContentType, str3);
            c62112rgA0A.A7f(AbstractC36434HSp.A00(316), null);
            c62112rgA0A.A6X("game_id", lA0t);
            c62112rgA0A.Beo();
        }
    }

    @NeverInline
    public final void A01(FbUserSession fbUserSession, Integer num, Integer num2) {
        AbstractC93764aE.A13(fbUserSession, num, num2);
        A00(num, num2, null, null);
    }
}
