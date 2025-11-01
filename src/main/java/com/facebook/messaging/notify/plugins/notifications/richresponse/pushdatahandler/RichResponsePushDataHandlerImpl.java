package com.facebook.messaging.notify.plugins.notifications.richresponse.pushdatahandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.notify.MessengerRichResponseNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.push.constants.PushProperty;
import java.util.LinkedHashMap;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.AbstractC93754aD;
import p000X.C126325wx;
import p000X.C18N;
import p000X.C273418w;
import p000X.C2J8;
import p000X.ECH;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class RichResponsePushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public final EnumC126405xC A00(PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        AbstractC38141kx abstractC38141kxA0G;
        C273418w.A0G(this.A01);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        String strA0w = ECH.A0w(this.A01, abstractC38141kx);
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
        if (strA0r == null || strA0w == null) {
            return EnumC126405xC.A05;
        }
        ThreadKey threadKeyA02 = abstractC38141kxA0h != null ? ((C126325wx) C273418w.A0D(this.A01)).A02(this.A00, abstractC38141kxA0h) : null;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (abstractC38141kxA0h != null && (abstractC38141kxA0G = abstractC38141kxA0h.A0G("ai_sub_id")) != null) {
            ((C2J8) AbstractC272018e.A05(69308)).A0h(this.A00);
            linkedHashMapA10.put("ai_sub_id", abstractC38141kxA0G.A0L());
            linkedHashMapA10.put("MSYS_THREAD_KEY_ID_LONG", String.valueOf(threadKeyA02 != null ? AbstractC22356AkH.A0k(threadKeyA02) : null));
        }
        MessengerRichResponseNotification messengerRichResponseNotification = new MessengerRichResponseNotification(EnumC83273tb.A3E, pushProperty);
        messengerRichResponseNotification.A03 = strA0r;
        messengerRichResponseNotification.A02 = strA0w;
        messengerRichResponseNotification.A00 = threadKeyA02;
        messengerRichResponseNotification.A01 = pushProperty;
        messengerRichResponseNotification.A04 = linkedHashMapA10;
        messengerRichResponseNotification.A05 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ECK.A0a(this.A02).BmB(messengerRichResponseNotification);
        return EnumC126405xC.A09;
    }
}
