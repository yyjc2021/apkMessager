package com.facebook.messaging.rtc.groupcall.plugins.notify.callupdate.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.groupcall.notify.GroupCallUpdateNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC33256FmW;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0FA;
import p000X.C18M;
import p000X.C273418w;
import p000X.C2L7;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GroupCallUpdatePushDataHandlerImpl {
    public final C273418w A00 = AbstractC93764aE.A0F();
    public final C273418w A02 = AbstractC93764aE.A0E();
    public final C273418w A01 = AbstractC93734aB.A0c();

    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        Long lA01;
        AbstractC93754aD.A1L(context, fbUserSession);
        if (C273418w.A0D(this.A01) != C02P.A0Q) {
            return EnumC126405xC.A07;
        }
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A00, abstractC38141kx);
        if (abstractC38141kxA0h != null) {
            String strA0J = C0FA.A0J(abstractC38141kxA0h.A0G("notif_title"), null);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0h, "notif_content_text", null);
            if (strA0J != null && strA0J.length() != 0 && strA0q != null && strA0q.length() != 0) {
                GroupCallUpdateNotification groupCallUpdateNotification = new GroupCallUpdateNotification(EnumC83273tb.A2Z, pushProperty);
                groupCallUpdateNotification.A04 = strA0J;
                groupCallUpdateNotification.A01 = strA0q;
                groupCallUpdateNotification.A05 = AbstractC33256FmW.A00(AbstractC93744aC.A0q(abstractC38141kxA0h, "speakeasy_notif_type", null));
                groupCallUpdateNotification.A03 = AbstractC93744aC.A0q(abstractC38141kxA0h, AnonymousClass000.A00(293), null);
                groupCallUpdateNotification.A06 = AnonymousClass001.A1P(C0FA.A02(abstractC38141kxA0h.A0G("c_e"), 0), 2);
                ThreadKey threadKeyA0A = null;
                String strA0J2 = C0FA.A0J(abstractC38141kxA0h.A0G("gti"), null);
                if (strA0J2 != null && strA0J2.length() != 0 && (lA01 = C2L7.A01(strA0J2)) != null) {
                    threadKeyA0A = ThreadKey.A0A(lA01.longValue());
                }
                groupCallUpdateNotification.A00 = threadKeyA0A;
                groupCallUpdateNotification.A02 = AbstractC93744aC.A0q(abstractC38141kxA0h, C18M.A00(55), null);
                groupCallUpdateNotification.A07 = false;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECK.A0a(this.A02).Blx(groupCallUpdateNotification);
                return EnumC126405xC.A09;
            }
        }
        return EnumC126405xC.A05;
    }
}
