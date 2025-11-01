package com.facebook.messaging.business.plugins.adcreation.quickpromotion;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18N;
import p000X.C23A;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C3LW;
import p000X.C48c;
import p000X.EnumC25969CLp;
import p000X.InterfaceC88964Cw;

/* loaded from: classes2.dex */
public final class MessagingAdsQuickPromotionBanner {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public InterfaceC88964Cw A06;

    public static final void A00(MessagingAdsQuickPromotionBanner messagingAdsQuickPromotionBanner) {
        ((C3LW) C273418w.A0D(messagingAdsQuickPromotionBanner.A05)).A01(messagingAdsQuickPromotionBanner.A01, EnumC25969CLp.A02);
        C48c c48cA0A = C273418w.A0A(messagingAdsQuickPromotionBanner.A03);
        C28051Cd c28051Cd = C23A.A0H;
        C24750yX.A0D(c28051Cd);
        C48c c48cPutBoolean = c48cA0A.putBoolean(c28051Cd, true);
        C28051Cd c28051Cd2 = C23A.A0Z;
        C24750yX.A0D(c28051Cd2);
        C18N.A1I(c48cPutBoolean, c28051Cd2, false);
    }
}
