package com.facebook.messaging.notify.backgroundaccount.plugins.replyreminder.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.backgroundaccount.model.BackgroundAccountReplyReminderNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0FA;
import p000X.C126325wx;
import p000X.C273418w;
import p000X.C5JT;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import p000X.GB9;
import p000X.HCY;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class BackgroundAccountReplyReminderPushDataHandlerImpl {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public final EnumC126405xC A00(PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        if (AbstractC93734aB.A11() != C02P.A0Q) {
            return EnumC126405xC.A07;
        }
        C273418w.A0G(this.A04);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        if (abstractC38141kxA0G != null) {
            C273418w.A0G(this.A04);
            String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
            C273418w.A0G(this.A04);
            String strA00 = C126325wx.A00(abstractC38141kx);
            C273418w.A0G(this.A04);
            String strA0J = C0FA.A0J(abstractC38141kx.A0G("target_uid"), null);
            C273418w.A0G(this.A04);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0G, "a", null);
            ((C5JT) C273418w.A0D(this.A03)).A05(null, strA0q, "background", pushProperty.A0C, null);
            if (strA0r != null && strA0r.length() != 0 && strA00 != null && strA00.length() != 0 && strA0J != null && strA0J.length() != 0 && strA0q != null && strA0q.length() != 0) {
                BackgroundAccountReplyReminderNotification backgroundAccountReplyReminderNotification = new BackgroundAccountReplyReminderNotification(EnumC83273tb.A02, pushProperty);
                backgroundAccountReplyReminderNotification.A05 = strA0r;
                backgroundAccountReplyReminderNotification.A01 = strA00;
                backgroundAccountReplyReminderNotification.A04 = strA0J;
                backgroundAccountReplyReminderNotification.A03 = strA0q;
                backgroundAccountReplyReminderNotification.A00 = pushProperty;
                backgroundAccountReplyReminderNotification.A02 = "background";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                GB9 gb9 = (GB9) C273418w.A0D(this.A02);
                FbUserSession fbUserSession = this.A01;
                Context context = this.A00;
                String str = pushProperty.A0D;
                if (str != null) {
                    return gb9.A00(context, fbUserSession, backgroundAccountReplyReminderNotification, new HCY(backgroundAccountReplyReminderNotification, this), str);
                }
                throw AnonymousClass001.A0O();
            }
        }
        return EnumC126405xC.A05;
    }
}
