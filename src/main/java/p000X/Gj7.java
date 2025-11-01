package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.common.calltoaction.CallToActionContextParams;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.pagesurface.about.params.PageAboutInputParams;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gj7 implements InterfaceC36336HOl {
    public C49Y A00;
    public C1Ae A01;
    public C273418w A02;
    public C34375GKo A03;

    @Override // p000X.InterfaceC36336HOl
    public C3jX AdM() {
        return C3jX.A0E;
    }

    @Override // p000X.InterfaceC36336HOl
    public boolean BQ4(Context context, FbUserSession fbUserSession, CallToActionContextParams callToActionContextParams, CallToAction callToAction) throws NumberFormatException {
        String strValueOf;
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        I8V i8vBHs;
        C18O.A1L(fbUserSession, 1, callToActionContextParams);
        Message message = callToActionContextParams.A05;
        if (message == null || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (i8vBHs = c118265hNBG0.BHs()) == null) {
            ThreadKey threadKey = callToActionContextParams.A06;
            if (threadKey == null) {
                return false;
            }
            strValueOf = String.valueOf(Long.valueOf(threadKey.A02));
        } else {
            strValueOf = i8vBHs.A0m();
        }
        if (strValueOf == null || strValueOf.length() == 0 || callToActionContextParams.A01 == null) {
            return false;
        }
        if (callToActionContextParams.A03 == EnumC32459FLb.A0P) {
            C35291fi c35291fiA08 = ECH.A08(this.A02);
            if (C30479EPk.A00 == null) {
                synchronized (C30479EPk.class) {
                    if (C30479EPk.A00 == null) {
                        C30479EPk.A00 = new C30479EPk(c35291fiA08);
                    }
                }
            }
            AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30479EPk.A00, "page_about_platform_menu_clicked");
            if (abstractC62122riA0G.A0C()) {
                abstractC62122riA0G.A09("pigeon_reserved_keyword_module", "pages_public_view");
                abstractC62122riA0G.A09("page_id", strValueOf);
                abstractC62122riA0G.A03();
            }
            this.A03.A02(Pi8.A01, C0RG.A01, "bot_menu", null, Long.parseLong(strValueOf));
        }
        ThreadKey threadKey2 = callToActionContextParams.A06;
        PageAboutInputParams pageAboutInputParams = new PageAboutInputParams();
        pageAboutInputParams.A00 = threadKey2;
        pageAboutInputParams.A02 = strValueOf;
        pageAboutInputParams.A01 = "messenger_cta_url";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA08 = AnonymousClass001.A08("open_page_about_extension");
        intentA08.putExtra("page_about_input_params_extra", pageAboutInputParams);
        this.A00.Cur(intentA08);
        return true;
    }
}
