package com.facebook.messaging.nativepagereply.plugins.aggregatedreminder.pushdatahandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.PageMessageAggregatedReminderNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC18180ln;
import p000X.AbstractC187008qz;
import p000X.AbstractC22355AkG;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0FA;
import p000X.C0M4;
import p000X.C126325wx;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C30192ECj;
import p000X.C30539ERs;
import p000X.C62112rg;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import p000X.MDo;
import p000X.MDq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PageMessageAggregatedReminderPushDataHandlerImpl {
    public final C273418w A01 = AbstractC93734aB.A0c();
    public final C273418w A00 = AbstractC93764aE.A0F();
    public final C273418w A02 = AbstractC93764aE.A0E();

    public final EnumC126405xC A00(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        Long lA0g;
        C24750yX.A0G(fbUserSession, 1);
        if (C273418w.A0D(this.A01) != C02P.A0Q) {
            return EnumC126405xC.A07;
        }
        C0M4 c0m4 = this.A00.A00;
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4, abstractC38141kx);
        if (abstractC38141kxA0l != null) {
            C30192ECj c30192ECj = (C30192ECj) AbstractC272018e.A05(98564);
            String strA0J = C0FA.A0J(abstractC38141kxA0l.A0G(MDo.__redex_internal_original_name), null);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0l, MDq.__redex_internal_original_name, null);
            if (strA0J != null && (lA0g = AbstractC18180ln.A0g(strA0J)) != null) {
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1658));
                if (c62112rgA0A.isSampled()) {
                    C62112rg.A06(c62112rgA0A, AbstractC93724aA.A00(129));
                    C30539ERs c30539ERs = new C30539ERs();
                    c30539ERs.A07(AbstractC93724aA.A00(1542), C30192ECj.A00(c30192ECj));
                    c62112rgA0A.A7h(c30539ERs, "event_data");
                    c62112rgA0A.A6X("page_id", lA0g);
                    c62112rgA0A.Beo();
                }
            }
            AbstractC272018e.A05(100461);
            AbstractC22355AkG.A12(68092);
            if (!C18N.A1X(C1CO.A08(), 36316327899573272L)) {
                return EnumC126405xC.A03;
            }
            c0m4.get();
            String strA00 = C126325wx.A00(abstractC38141kx);
            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0l, "PushNotifID", null);
            String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0l, "e", null);
            String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0l, "p_n", null);
            String str = pushProperty.A08;
            if (strA00 != null && strA00.length() != 0 && strA0q3 != null && strA0q3.length() != 0 && (((strA0J != null && strA0J.length() != 0) || (strA0q != null && strA0q.length() != 0)) && strA0q4 != null && strA0q4.length() != 0)) {
                if (strA0J == null || strA0J.length() == 0) {
                    strA0J = strA0q;
                    if (strA0q == null) {
                        throw AnonymousClass001.A0O();
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                PageMessageAggregatedReminderNotification pageMessageAggregatedReminderNotification = new PageMessageAggregatedReminderNotification(EnumC83273tb.A3Z, pushProperty);
                pageMessageAggregatedReminderNotification.A00 = strA0q2;
                pageMessageAggregatedReminderNotification.A05 = strA0q3;
                pageMessageAggregatedReminderNotification.A04 = strA00;
                pageMessageAggregatedReminderNotification.A02 = strA0J;
                pageMessageAggregatedReminderNotification.A03 = strA0q4;
                pageMessageAggregatedReminderNotification.A01 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECK.A0a(this.A02).BmB(pageMessageAggregatedReminderNotification);
                return EnumC126405xC.A09;
            }
        }
        return EnumC126405xC.A05;
    }
}
