package com.facebook.messaging.business.informationidentify.plugins.implementations.ctahandler;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.messaging.business.common.calltoaction.model.CTAInformationIdentify;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.messaging.business.informationidentify.model.PIISinglePage;
import java.util.ArrayList;
import p000X.AbstractC10200Or;
import p000X.AbstractC165597oP;
import p000X.AbstractC22356AkH;
import p000X.AbstractC38141kx;
import p000X.AbstractC57498Sob;
import p000X.AbstractC88674Bj;
import p000X.AnonymousClass001;
import p000X.C0FA;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2L6;
import p000X.ECH;
import p000X.HT4;
import p000X.InterfaceC22303AjQ;
import p000X.JDT;

/* loaded from: classes7.dex */
public final class MsysInformationIdentifyCTAHandler {
    /* JADX WARN: Multi-variable type inference failed */
    public final void A00(View view, InterfaceC22303AjQ interfaceC22303AjQ) {
        HT4 ht4;
        String strA0t;
        String strA0t2;
        if (interfaceC22303AjQ == 0 || (strA0t = (ht4 = (HT4) interfaceC22303AjQ).A0t(3575610)) == null || (strA0t2 = ht4.A0t(-1184643414)) == null) {
            return;
        }
        Context context = view.getContext();
        Intent intentA0E = C18N.A0E(context, PIIActivity.class);
        intentA0E.putExtra("page_id", strA0t2);
        String strA0t3 = ht4.A0t(-1151218932);
        if (strA0t3 == null) {
            strA0t3 = "";
        }
        String strA0r = AbstractC22356AkH.A0r(ht4, 1852205030);
        ht4.A0t(110371416);
        AbstractC38141kx abstractC38141kxA0m = ECH.A0m(strA0t3);
        C24750yX.A0C(abstractC38141kxA0m);
        AbstractC88674Bj abstractC88674BjA0B = C0FA.A0B(abstractC38141kxA0m, C2L6.class, "firstScreen");
        Iterable<AbstractC38141kx> iterableA0G = C0FA.A0G(abstractC88674BjA0B, "questions");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (AbstractC38141kx abstractC38141kx : iterableA0G) {
            Integer numA00 = AbstractC57498Sob.A00(C0FA.A0I(abstractC38141kx, "format"));
            String strA0I = C0FA.A0I(abstractC38141kx, "id");
            C24750yX.A0G(strA0I, 0);
            String strA0I2 = C0FA.A0I(abstractC38141kx, "length");
            String strA0I3 = C0FA.A0I(abstractC38141kx, "mask");
            String strA0I4 = C0FA.A0I(abstractC38141kx, "placeholder");
            String strA0I5 = C0FA.A0I(abstractC38141kx, "title");
            C24750yX.A0G(strA0I5, 0);
            arrayListA0t.add(new PIIQuestion(numA00, JDT.A00(C0FA.A0I(abstractC38141kx, "type")), strA0I, strA0I2, strA0I3, strA0I4, C0FA.A0I(abstractC38141kx, "subtitle"), strA0I5));
        }
        String strA0I6 = C0FA.A0I(abstractC38141kxA0m, "color");
        String strA0I7 = C0FA.A0I(abstractC38141kxA0m, "currentIndex");
        String strA0I8 = C0FA.A0I(abstractC38141kxA0m, "formId");
        String strA0I9 = C0FA.A0I(abstractC38141kxA0m, "numScreens");
        String strA0I10 = C0FA.A0I(abstractC88674BjA0B, "screen_title");
        C24750yX.A0G(strA0I10, 0);
        intentA0E.putExtra("information_identify", new CTAInformationIdentify(new PIISinglePage(C18N.A0d(arrayListA0t), strA0I10), strA0I6, strA0I7, strA0I8, strA0I9, strA0r));
        intentA0E.putExtra("cta_type", strA0t.equals(AbstractC165597oP.A00(769)) ? "OPEN_BIZ_INBOX_FORM" : "OPEN_DIRECT_SEND_VIEW");
        AbstractC10200Or.A09(context, intentA0E);
    }
}
