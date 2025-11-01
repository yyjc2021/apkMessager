package com.facebook.messaging.montage.notify.plugins.montagemessage.pushdatahandler;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.MontageMessageNotification;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.C126235wo;
import p000X.C126325wx;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C40361pW;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class MontageMessagePushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;

    public final EnumC126405xC A00(FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        C24750yX.A0G(fbUserSession, 1);
        AbstractC272018e.A05(100656);
        if (!C40361pW.A00(fbUserSession)) {
            return EnumC126405xC.A03;
        }
        C273418w.A0G(this.A01);
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        C273418w.A0G(this.A01);
        String strA00 = C126325wx.A00(abstractC38141kx);
        if (abstractC38141kxA0G != null && strA00 != null) {
            String str = pushProperty.A0D;
            EnumC83273tb enumC83273tb = NotificationType.A4W.A00(str) ? EnumC83273tb.A2g : NotificationType.A4V.A00(str) ? EnumC83273tb.A2f : NotificationType.A4X.A00(str) ? EnumC83273tb.A2h : NotificationType.A4Y.A00(str) ? EnumC83273tb.A2i : NotificationType.A4U.A00(str) ? EnumC83273tb.A2e : NotificationType.A4o.A00(str) ? EnumC83273tb.A35 : EnumC83273tb.A3g;
            String strA0L = abstractC38141kxA0G.A0G("mt") == null ? "" : abstractC38141kxA0G.A0G("mt").A0L();
            C24750yX.A0F(strA0L);
            String strA0L2 = abstractC38141kxA0G.A0G("mm") == null ? "" : abstractC38141kxA0G.A0G("mm").A0L();
            C24750yX.A0F(strA0L2);
            String strA0L3 = abstractC38141kxA0G.A0G("ml") == null ? "" : abstractC38141kxA0G.A0G("ml").A0L();
            C24750yX.A0F(strA0L3);
            String strA0L4 = abstractC38141kxA0G.A0G("mra") != null ? abstractC38141kxA0G.A0G("mra").A0L() : "";
            C24750yX.A0F(strA0L4);
            C18P.A1K(strA0L, strA0L2);
            C18O.A1P(strA0L3, 6, strA0L4);
            MontageMessageNotification montageMessageNotification = new MontageMessageNotification(enumC83273tb, pushProperty, strA00);
            montageMessageNotification.A03 = strA0L;
            montageMessageNotification.A00 = strA0L2;
            montageMessageNotification.A02 = strA0L3;
            montageMessageNotification.A01 = strA0L4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int iOrdinal = enumC83273tb.ordinal();
            if (iOrdinal == 27) {
                C126235wo.A00((C126235wo) C273418w.A0D(this.A02)).Blt(fbUserSession, montageMessageNotification);
            } else if (iOrdinal == 28) {
                C126235wo.A00((C126235wo) C273418w.A0D(this.A02)).BmR(montageMessageNotification);
            } else if (iOrdinal == 29) {
                C126235wo.A00((C126235wo) C273418w.A0D(this.A02)).BmT(montageMessageNotification);
            } else if (iOrdinal == 30) {
                C126235wo.A00((C126235wo) C273418w.A0D(this.A02)).BmQ(montageMessageNotification);
            } else if (iOrdinal == 32) {
                C126235wo.A00((C126235wo) C273418w.A0D(this.A02)).BmS(montageMessageNotification);
            }
            return EnumC126405xC.A09;
        }
        return EnumC126405xC.A05;
    }
}
