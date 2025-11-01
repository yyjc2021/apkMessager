package com.facebook.messaging.quicksnap.notify.plugins.quicksnapreaction.notificationdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.quicksnap.notify.MsgrQuicksnapReactionNotification;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC38141kx;
import p000X.AbstractC93754aD;
import p000X.C02P;
import p000X.C126325wx;
import p000X.C18960nH;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C45E;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes4.dex */
public final class MsgrQuicksnapReactionNotificationPushDataHandlerImpl {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:48:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099 A[PHI: r1
      0x0099: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v8 java.lang.String) binds: [B:57:0x0096, B:44:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC126405xC A00(PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        String strA0L;
        String strA0L2;
        AbstractC38141kx abstractC38141kxA0G;
        AbstractC38141kx abstractC38141kxA0G2;
        if (C273418w.A0D(this.A03) != C02P.A0Q) {
            C18960nH.A0E("MsgrQuicksnapReactionNotificationPushDataHandlerImpl", "not handled for app");
            return EnumC126405xC.A07;
        }
        C273418w.A0G(this.A02);
        String strA00 = C126325wx.A00(abstractC38141kx);
        C273418w.A0G(this.A02);
        String strA0r = AbstractC93754aD.A0r(abstractC38141kx, "title");
        C273418w.A0G(this.A02);
        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kx.A0G("params");
        Integer numValueOf = null;
        if (abstractC38141kxA0G3 == null || (abstractC38141kxA0G2 = abstractC38141kxA0G3.A0G("qs_story_id")) == null) {
            strA0L = null;
            if (abstractC38141kxA0G3 == null) {
                strA0L2 = null;
                if (abstractC38141kxA0G3 != null) {
                    abstractC38141kxA0G = abstractC38141kxA0G3.A0G("qs_dismiss");
                    if (abstractC38141kxA0G != null) {
                        numValueOf = Integer.valueOf(abstractC38141kxA0G.A06());
                    }
                }
            }
            if (strA00 != null || strA00.length() == 0) {
                C18960nH.A0E("MsgrQuicksnapReactionNotificationPushDataHandlerImpl", "missing required params");
                return EnumC126405xC.A05;
            }
            if (strA0L == null) {
                strA0L = "";
            }
            MsgrQuicksnapReactionNotification msgrQuicksnapReactionNotification = new MsgrQuicksnapReactionNotification(EnumC83273tb.A3F, pushProperty);
            msgrQuicksnapReactionNotification.A04 = strA0r;
            msgrQuicksnapReactionNotification.A01 = strA00;
            msgrQuicksnapReactionNotification.A03 = strA0L;
            msgrQuicksnapReactionNotification.A02 = strA0L2;
            msgrQuicksnapReactionNotification.A00 = numValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ((C45E) C273318u.A05(this.A00, 66317)).BmB(msgrQuicksnapReactionNotification);
            return EnumC126405xC.A09;
        }
        strA0L = abstractC38141kxA0G2.A0L();
        AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0G3.A0G("qs_agg_id");
        if (abstractC38141kxA0G4 != null) {
            strA0L2 = abstractC38141kxA0G4.A0L();
        }
        abstractC38141kxA0G = abstractC38141kxA0G3.A0G("qs_dismiss");
        if (abstractC38141kxA0G != null) {
        }
        if (strA00 != null) {
        }
        C18960nH.A0E("MsgrQuicksnapReactionNotificationPushDataHandlerImpl", "missing required params");
        return EnumC126405xC.A05;
    }
}
