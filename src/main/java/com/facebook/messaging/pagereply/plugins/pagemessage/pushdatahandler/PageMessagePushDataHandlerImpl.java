package com.facebook.messaging.pagereply.plugins.pagemessage.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.nativepagereply.plugins.homescreenshortcut.pageeventlistener.BusinessInboxShortcutPageEventListener;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC156137Tz;
import p000X.AbstractC33593FsB;
import p000X.AbstractC38141kx;
import p000X.AbstractC93744aC;
import p000X.C02P;
import p000X.C0CT;
import p000X.C0FA;
import p000X.C1080755n;
import p000X.C110145Ef;
import p000X.C110155Eg;
import p000X.C126235wo;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1GO;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C2AO;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import p000X.MDo;
import p000X.MDq;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class PageMessagePushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    /* JADX WARN: Removed duplicated region for block: B:187:0x016c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        long j;
        int i;
        boolean zA00;
        Boolean bool;
        Object obj;
        boolean zA0V = C24750yX.A0V(context, fbUserSession);
        if (NotificationType.A5q.A00(pushProperty.A0D)) {
            C273418w.A0G(this.A01);
            C1BN.A0A();
            if (!C18N.A1X(C1CO.A08(), 36313570533645685L)) {
                return EnumC126405xC.A03;
            }
        }
        if (C273418w.A0D(this.A03) != C02P.A0Q) {
            return EnumC126405xC.A07;
        }
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A02, abstractC38141kx);
        if (abstractC38141kxA0h != null) {
            String strA0w = ECH.A0w(this.A02, abstractC38141kx);
            String strA0J = C0FA.A0J(abstractC38141kxA0h.A0G("PushNotifID"), null);
            String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0h, "path", null);
            String strA0q2 = AbstractC93744aC.A0q(abstractC38141kxA0h, "s_p", null);
            String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0h, "e", null);
            String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0h, MDq.__redex_internal_original_name, null);
            String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0h, MDo.__redex_internal_original_name, null);
            String strA0q6 = AbstractC93744aC.A0q(abstractC38141kxA0h, "p_n", null);
            String strA0q7 = AbstractC93744aC.A0q(abstractC38141kxA0h, "p_p", null);
            String strA0q8 = AbstractC93744aC.A0q(abstractC38141kxA0h, "a", null);
            String strA0q9 = AbstractC93744aC.A0q(abstractC38141kxA0h, "n", null);
            String strA0q10 = AbstractC93744aC.A0q(abstractC38141kxA0h, "s_n", null);
            if (strA0q9 == null || strA0q9.length() == 0) {
                strA0q9 = strA0J;
            }
            String strA0q11 = AbstractC93744aC.A0q(abstractC38141kxA0h, "d", null);
            String strA0q12 = AbstractC93744aC.A0q(abstractC38141kxA0h, "p_bc", null);
            Integer numA0n = strA0q12 != null ? ECG.A0n(strA0q12) : null;
            if (strA0q5 == null || strA0q5.length() == 0) {
                strA0q5 = strA0q4;
            }
            if (strA0q8 != null && strA0q5 != null && strA0q6 != null && strA0w != null) {
                PageMessageNotification pageMessageNotificationA00 = AbstractC156137Tz.A00(EnumC83273tb.A3Y, pushProperty, numA0n, strA0q9, strA0J, strA0q11, strA0q5, strA0q6, strA0q7, strA0q8, strA0q10, strA0q2, strA0w, strA0q3, strA0q);
                C126235wo c126235wo = (C126235wo) C273418w.A0D(this.A04);
                C24750yX.A0F(pageMessageNotificationA00);
                C126235wo.A00(c126235wo).Bmb(pageMessageNotificationA00);
                C110155Eg c110155Eg = ((C110145Ef) C1Y5.A00("com_facebook_messaging_nativepagereply_plugins_interfaces_pageaccounteventlistenerinterface_PageAccountEventListenerInterfaceSpec", "All", new Object[]{fbUserSession, context})).A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c110155Eg.A05;
                c1ye.A05("messaging.nativepagereply.pageaccounteventlistenerinterface.PageAccountEventListenerInterfaceSpec", "onPageNotificationReceived");
                try {
                    if (c110155Eg.A02 != null) {
                        if (c110155Eg.A02 != C1Y5.A03) {
                        }
                        c1ye.A00();
                        return EnumC126405xC.A09;
                    }
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A02("messaging.nativepagereply.homescreenshortcut.pageeventlistener.BusinessInboxShortcutPageEventListener");
                    try {
                        try {
                            Boolean boolBZU = c110155Eg.A04.BZU("com.facebook.messaging.nativepagereply.plugins.homescreenshortcut.BusinessInboxHomeScreenShortcutKillSwitch");
                            if (boolBZU != null) {
                                zA00 = boolBZU.booleanValue();
                            } else {
                                int i2 = C1Y5.A00;
                                zA00 = (AbstractC33593FsB.A00 != i2 || (bool = AbstractC33593FsB.A01) == null) ? AbstractC33593FsB.A00(c1ye, atomicIntegerA15, i2) : bool.booleanValue();
                            }
                            if (zA00 && ((C2AO) C272118f.A01(66068)).A07()) {
                                FbUserSession fbUserSession2 = c110155Eg.A03;
                                C24750yX.A0G(fbUserSession2, zA0V ? 1 : 0);
                                BusinessInboxShortcutPageEventListener businessInboxShortcutPageEventListener = new BusinessInboxShortcutPageEventListener();
                                businessInboxShortcutPageEventListener.A00 = fbUserSession2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c110155Eg.A00 = businessInboxShortcutPageEventListener;
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c110155Eg.A02 = obj;
                            C18P.A17(c1ye);
                            if (c110155Eg.A02 != C1Y5.A03) {
                                try {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.nativepagereply.homescreenshortcut.pageeventlistener.BusinessInboxShortcutPageEventListener", "onPageNotificationReceived");
                                    try {
                                        BusinessInboxShortcutPageEventListener businessInboxShortcutPageEventListener2 = c110155Eg.A00;
                                        if (numA0n != null) {
                                            if (((C1GO) C272118f.A01(65725)).A0I()) {
                                                ((C1080755n) C272118f.A01(49616)).A05(businessInboxShortcutPageEventListener2.A00, strA0q5, numA0n.intValue());
                                            }
                                        }
                                        C18P.A18(c1ye);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = 820237276;
                                }
                            }
                            c1ye.A00();
                            return EnumC126405xC.A09;
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            i = -1763805368;
                        }
                    } catch (Exception e2) {
                        c110155Eg.A02 = C1Y5.A03;
                        throw e2;
                    }
                    C0CT.A00(j, i);
                    throw th;
                } catch (Throwable th3) {
                    c1ye.A00();
                    throw th3;
                }
            }
        }
        return EnumC126405xC.A05;
    }
}
