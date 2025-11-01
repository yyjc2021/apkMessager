package com.facebook.messaging.notify.backgroundaccount.plugins.notify.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0FA;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.ECF;
import p000X.ECI;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import p000X.GB9;
import p000X.HCX;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BackgroundAccountPushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0I(context, fbUserSession);
        if (AbstractC93734aB.A11() != C02P.A0Q) {
            return EnumC126405xC.A07;
        }
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A02, abstractC38141kx);
        if (abstractC38141kxA0h != null) {
            String strA0J = C0FA.A0J(ECF.A13(abstractC38141kx), null);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "message", null);
            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "target_uid", null);
            C273418w.A0G(this.A02);
            String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0h, "a", null);
            C273418w.A0G(this.A02);
            boolean zA0L = C0FA.A0L(abstractC38141kxA0h.A0G("bnsl"), false);
            if (strA0J != null && strA0J.length() != 0 && strA0q != null && strA0q.length() != 0 && strA0q2 != null && strA0q2.length() != 0) {
                BackgroundAccountNotification backgroundAccountNotification = new BackgroundAccountNotification(EnumC83273tb.A01, pushProperty);
                backgroundAccountNotification.A04 = strA0J;
                backgroundAccountNotification.A01 = strA0q;
                backgroundAccountNotification.A03 = strA0q2;
                backgroundAccountNotification.A02 = strA0q3;
                backgroundAccountNotification.A05 = zA0L;
                backgroundAccountNotification.A00 = pushProperty;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                GB9 gb9 = (GB9) C273418w.A0D(this.A01);
                String str = pushProperty.A0D;
                if (str != null) {
                    return gb9.A00(context, fbUserSession, backgroundAccountNotification, new HCX(context, backgroundAccountNotification), str);
                }
                throw AnonymousClass001.A0O();
            }
        }
        return EnumC126405xC.A05;
    }
}
