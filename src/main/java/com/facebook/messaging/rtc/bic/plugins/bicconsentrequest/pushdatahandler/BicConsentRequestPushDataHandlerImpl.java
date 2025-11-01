package com.facebook.messaging.rtc.bic.plugins.bicconsentrequest.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.BICConsentRequestNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93754aD;
import p000X.AbstractC93764aE;
import p000X.C0M4;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34205GCi;
import p000X.ECH;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BicConsentRequestPushDataHandlerImpl {
    public final C273418w A00 = AbstractC93764aE.A0F();
    public final C273418w A02 = AbstractC93764aE.A0E();
    public final C273418w A01 = C273318u.A00(100475);

    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0I(context, fbUserSession);
        C0M4 c0m4 = this.A00.A00;
        AbstractC38141kx abstractC38141kxA0l = ECH.A0l(c0m4, abstractC38141kx);
        if (abstractC38141kxA0l != null) {
            C24750yX.A0C(ECK.A1B(context));
            String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "message");
            ThreadKey threadKeyA0N = ECI.A0N(fbUserSession, c0m4, abstractC38141kxA0l);
            if (threadKeyA0N != null && strA0r != null) {
                BICConsentRequestNotification bICConsentRequestNotification = new BICConsentRequestNotification(EnumC83273tb.A03, pushProperty);
                bICConsentRequestNotification.A00 = threadKeyA0N;
                bICConsentRequestNotification.A01 = strA0r;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECK.A0a(this.A02).Blg(fbUserSession, bICConsentRequestNotification);
                return EnumC126405xC.A09;
            }
            ((C34205GCi) C273418w.A0D(this.A01)).A01(pushProperty, "null_payload_bic_consent_notif");
        }
        return EnumC126405xC.A05;
    }
}
