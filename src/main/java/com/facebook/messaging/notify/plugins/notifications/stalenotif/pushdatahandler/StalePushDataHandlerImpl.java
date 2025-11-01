package com.facebook.messaging.notify.plugins.notifications.stalenotif.pushdatahandler;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.StaleNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93744aC;
import p000X.C126235wo;
import p000X.C126325wx;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class StalePushDataHandlerImpl {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;

    public final EnumC126405xC A00(PushProperty pushProperty, AbstractC38141kx abstractC38141kx) throws Resources.NotFoundException {
        C273418w.A0G(this.A02);
        String strA00 = C126325wx.A00(abstractC38141kx);
        if (strA00 == null) {
            return EnumC126405xC.A05;
        }
        String strA0k = AbstractC93744aC.A0k(this.A00.getResources(), 2132018603);
        StaleNotification staleNotification = new StaleNotification(EnumC83273tb.A3c, pushProperty);
        staleNotification.A02 = strA0k;
        staleNotification.A00 = strA00;
        staleNotification.A01 = strA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C126235wo c126235wo = (C126235wo) C273418w.A0D(this.A03);
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 0);
        C126235wo.A00(c126235wo).BmN(fbUserSession, staleNotification);
        return EnumC126405xC.A09;
    }
}
