package com.facebook.messaging.rtc.plugins.tryareffect.pushdatahandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.SparkArTestEffectInCallNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0FA;
import p000X.C0M4;
import p000X.C126325wx;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.ECH;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class TryArEffectPushDataHandlerImpl {
    public final C273418w A00 = AbstractC93764aE.A0F();
    public final C273418w A02 = AbstractC93764aE.A0E();
    public final C273418w A01 = AbstractC93734aB.A0c();

    public final EnumC126405xC A00(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(fbUserSession, 2);
        if (C273418w.A0D(this.A01) != C02P.A0Q) {
            return EnumC126405xC.A07;
        }
        C0M4 c0m4 = this.A00.A00;
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4, abstractC38141kx);
        c0m4.get();
        String strA00 = C126325wx.A00(abstractC38141kx);
        if (strA00 == null || abstractC38141kxA0l == null) {
            return EnumC126405xC.A05;
        }
        String strA0J = C0FA.A0J(abstractC38141kxA0l.A0G("eid"), "");
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0l, "cht", "");
        if (strA0J == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (strA0q == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        SparkArTestEffectInCallNotification sparkArTestEffectInCallNotification = new SparkArTestEffectInCallNotification(EnumC83273tb.A32, pushProperty);
        sparkArTestEffectInCallNotification.A02 = strA00;
        sparkArTestEffectInCallNotification.A01 = strA0J;
        sparkArTestEffectInCallNotification.A00 = strA0q;
        sparkArTestEffectInCallNotification.A03 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ECK.A0a(this.A02).Bmi(sparkArTestEffectInCallNotification);
        sparkArTestEffectInCallNotification.A03 = true;
        return EnumC126405xC.A09;
    }
}
