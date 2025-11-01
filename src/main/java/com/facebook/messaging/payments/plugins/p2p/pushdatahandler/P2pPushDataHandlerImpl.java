package com.facebook.messaging.payments.plugins.p2p.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.PaymentNotification;
import com.facebook.messaging.notify.type.ProductExtras;
import com.facebook.push.constants.PushProperty;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.C03L;
import p000X.C0RG;
import p000X.C126335wy;
import p000X.C1ZI;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C34205GCi;
import p000X.ECH;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126405xC;
import p000X.EnumC32440FKh;
import p000X.EnumC83273tb;
import p000X.MDq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class P2pPushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, C1ZI c1zi, AbstractC38141kx abstractC38141kx) {
        String strA0L;
        AbstractC38141kx abstractC38141kxA0G;
        String strA0L2;
        AbstractC38141kx abstractC38141kxA0G2;
        String strA0L3;
        EnumC32440FKh enumC32440FKh;
        String strA0L4;
        AbstractC93764aE.A13(context, fbUserSession, c1zi);
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A01, abstractC38141kx);
        String strA0w = ECH.A0w(this.A01, abstractC38141kx);
        if (abstractC38141kxA0h != null && strA0w != null) {
            String strA1B = ECK.A1B(context);
            C24750yX.A0C(strA1B);
            AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0h.A0G("t");
            if (abstractC38141kxA0G3 != null && (strA0L = abstractC38141kxA0G3.A0L()) != null && (abstractC38141kxA0G = abstractC38141kxA0h.A0G(MDq.__redex_internal_original_name)) != null && (strA0L2 = abstractC38141kxA0G.A0L()) != null && strA0L2.length() != 0) {
                int i = 0;
                ProductExtras productExtras = null;
                AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0h.A0G("oui");
                String strA0L5 = abstractC38141kxA0G4 != null ? abstractC38141kxA0G4.A0L() : null;
                AbstractC38141kx abstractC38141kxA0G5 = abstractC38141kxA0h.A0G("gti");
                String strA0L6 = abstractC38141kxA0G5 != null ? abstractC38141kxA0G5.A0L() : null;
                if (strA0L.equals("p2pr")) {
                    AbstractC38141kx abstractC38141kxA0G6 = abstractC38141kxA0h.A0G("st");
                    i = (abstractC38141kxA0G6 == null || (strA0L4 = abstractC38141kxA0G6.A0L()) == null || strA0L4.length() == 0 || !new C03L("^\\d+$").A08(strA0L4)) ? 0 : Integer.parseInt(strA0L4);
                    enumC32440FKh = EnumC32440FKh.A03;
                } else if (strA0L.equals("p2pt")) {
                    enumC32440FKh = EnumC32440FKh.A04;
                } else if (strA0L.equals("p2mg") && (abstractC38141kxA0G2 = abstractC38141kxA0h.A0G("deeplink_uri")) != null && (strA0L3 = abstractC38141kxA0G2.A0L()) != null && strA0L3.length() != 0) {
                    Integer num = C0RG.A00;
                    C24750yX.A0G(num, 1);
                    productExtras = new ProductExtras();
                    productExtras.A00 = num;
                    productExtras.A01 = strA0L3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    enumC32440FKh = EnumC32440FKh.A02;
                }
                PaymentNotification paymentNotification = new PaymentNotification(EnumC83273tb.A3V, pushProperty);
                paymentNotification.A05 = strA0L2;
                paymentNotification.A01 = enumC32440FKh;
                paymentNotification.A04 = strA0L5;
                paymentNotification.A06 = strA0L6;
                paymentNotification.A08 = strA1B;
                paymentNotification.A03 = strA0w;
                paymentNotification.A07 = strA0w;
                paymentNotification.A00 = i;
                paymentNotification.A02 = productExtras;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECK.A0a(this.A03).Bmc(paymentNotification);
                return EnumC126405xC.A09;
            }
            ((C34205GCi) C273418w.A0D(this.A02)).A00(fbUserSession, ((C126335wy) AbstractC272018e.A05(100469)).A02(pushProperty), pushProperty, abstractC38141kx.toString());
            ((C34205GCi) C273418w.A0D(this.A02)).A01(pushProperty, "d1_invalid_playload");
            AbstractC93744aC.A1J(c1zi, "Notification dropped (Payment notification. Invalid payload), messageId:", pushProperty.A0A, ", notificationId:", pushProperty.A0C);
        }
        return EnumC126405xC.A05;
    }
}
