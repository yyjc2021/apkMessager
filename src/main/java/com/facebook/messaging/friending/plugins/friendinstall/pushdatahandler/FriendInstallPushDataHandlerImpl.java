package com.facebook.messaging.friending.plugins.friendinstall.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.FriendInstallNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.AbstractC93744aC;
import p000X.C126335wy;
import p000X.C1ZH;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C34205GCi;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class FriendInstallPushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        String strA11;
        C24750yX.A0I(context, fbUserSession);
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
        String strA0w = ECH.A0w(this.A01, abstractC38141kx);
        if (abstractC38141kxA0h != null && strA0w != null) {
            String strA1B = ECK.A1B(context);
            C24750yX.A0C(strA1B);
            if (abstractC38141kxA0h.A0d("i_id") && (strA11 = ECG.A11(abstractC38141kxA0h, "i_id")) != null) {
                FriendInstallNotification friendInstallNotification = new FriendInstallNotification(EnumC83273tb.A1g, pushProperty);
                friendInstallNotification.A01 = strA11;
                friendInstallNotification.A03 = strA1B;
                friendInstallNotification.A00 = strA0w;
                friendInstallNotification.A02 = strA0w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECK.A0a(this.A03).BmV(friendInstallNotification);
                return EnumC126405xC.A09;
            }
            ((C34205GCi) C273418w.A0D(this.A02)).A00(fbUserSession, ((C126335wy) AbstractC272018e.A05(100469)).A02(pushProperty), pushProperty, abstractC38141kx.toString());
            ((C34205GCi) C273418w.A0D(this.A02)).A01(pushProperty, "d1_invalid_payload");
            AbstractC93744aC.A1J(((C1ZH) C272118f.A01(16645)).A00("notification_instance"), "Notification dropped (New friend notification. Invalid payload), messageId:", pushProperty.A0A, ", notificationId:", pushProperty.A0C);
        }
        return EnumC126405xC.A05;
    }
}
