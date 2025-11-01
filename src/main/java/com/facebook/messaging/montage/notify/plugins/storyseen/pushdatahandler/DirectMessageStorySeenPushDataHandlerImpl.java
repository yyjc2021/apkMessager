package com.facebook.messaging.montage.notify.plugins.storyseen.pushdatahandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.DirectMessageStorySeenNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.C126235wo;
import p000X.C126325wx;
import p000X.C273418w;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class DirectMessageStorySeenPushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public final EnumC126405xC A00(PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C273418w.A0G(this.A01);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        C273418w.A0G(this.A01);
        String strA00 = C126325wx.A00(abstractC38141kx);
        if (abstractC38141kxA0G == null || strA00 == null) {
            return EnumC126405xC.A05;
        }
        DirectMessageStorySeenNotification directMessageStorySeenNotification = new DirectMessageStorySeenNotification(EnumC83273tb.A07, pushProperty);
        directMessageStorySeenNotification.A01 = strA00;
        directMessageStorySeenNotification.A00 = abstractC38141kxA0G;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C126235wo.A00((C126235wo) C273418w.A0D(this.A02)).Bll(directMessageStorySeenNotification);
        return EnumC126405xC.A09;
    }
}
