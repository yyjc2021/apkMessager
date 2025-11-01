package com.facebook.messaging.notify.plugins.notifications.newmessage.pushdatahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.messaging.accountswitch.model.MessengerAccountType;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.LoggedOutMessageNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.onetrace.OneTraceInfo;
import com.facebook.messaging.push.flags.ServerMessageAlertFlags;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import com.google.common.collect.ImmutableMap;
import java.util.LinkedHashMap;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AbstractC126385xA;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC33241FmH;
import p000X.AbstractC38141kx;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C02P;
import p000X.C05A;
import p000X.C0FA;
import p000X.C101054ni;
import p000X.C126235wo;
import p000X.C126255wq;
import p000X.C126335wy;
import p000X.C126345wz;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1ZH;
import p000X.C1ZI;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2A7;
import p000X.C2J8;
import p000X.C34205GCi;
import p000X.C34226GDj;
import p000X.C469524r;
import p000X.C474826x;
import p000X.C47915MqQ;
import p000X.C49Y;
import p000X.C56H;
import p000X.C57152hC;
import p000X.C5H5;
import p000X.C5QF;
import p000X.C5RE;
import p000X.C79a;
import p000X.C7UP;
import p000X.C82823sl;
import p000X.C90254Jb;
import p000X.ECF;
import p000X.ECH;
import p000X.ECI;
import p000X.ECK;
import p000X.EnumC126355x0;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import p000X.GQM;
import p000X.InterfaceC77103i2;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class NewMessagePushDataHandlerImpl {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C1ZI A0E;
    public C1ZH A0F;
    public C5H5 A0G;

    /* JADX WARN: Removed duplicated region for block: B:196:0x02ba A[Catch: all -> 0x0397, TryCatch #0 {, blocks: (B:174:0x01ac, B:176:0x01fb, B:177:0x0228, B:179:0x0232, B:180:0x0241, B:182:0x0247, B:184:0x024b, B:186:0x025a, B:195:0x02ae, B:188:0x025e, B:190:0x026a, B:192:0x0278, B:194:0x0291, B:196:0x02ba, B:198:0x02d1, B:200:0x02ea, B:201:0x02ee, B:202:0x02f5, B:204:0x031e, B:205:0x032c, B:209:0x035c, B:222:0x0387, B:211:0x0367, B:213:0x036d, B:215:0x0371, B:223:0x038d, B:218:0x037d, B:220:0x0381, B:206:0x0344), top: B:231:0x01ac }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, AbstractC38141kx abstractC38141kx) {
        NewMessageNotification newMessageNotificationA00;
        OneTraceInfo oneTraceInfoA00;
        EnumC126405xC enumC126405xC;
        String str;
        Message messageA08;
        String str2;
        C82823sl c82823slA0K;
        String strA00;
        C18O.A1K(context, 0, fbUserSession);
        C126345wz c126345wzA02 = ((C126335wy) C273418w.A0D(this.A04)).A02(pushProperty);
        AbstractC38141kx abstractC38141kxA0h = ECI.A0h(this.A06, abstractC38141kx);
        String strA0w = ECH.A0w(this.A06, abstractC38141kx);
        if (abstractC38141kxA0h == null) {
            return EnumC126405xC.A05;
        }
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("target_uid"), null);
        C273418w.A0G(this.A06);
        String strA0q = AbstractC93744aC.A0q(abstractC38141kxA0h, "adm_id", null);
        String strA002 = this.A0G.A00();
        C24750yX.A0C(strA002);
        C273418w.A0G(this.A06);
        boolean zAreEqual = C24750yX.areEqual(AbstractC93744aC.A0q(abstractC38141kxA0h, "tvt", null), EnumC126355x0.A03.value);
        C273418w.A0G(this.A0B);
        boolean z = C469524r.A01(fbUserSession) && (C24750yX.areEqual(C273418w.A0D(this.A0D), strA0q) || C24750yX.areEqual(C273418w.A0D(this.A0D), strA0J));
        boolean zAreEqual2 = C24750yX.areEqual(strA0J, strA002);
        C273418w.A0G(this.A0B);
        boolean z2 = C469524r.A01(fbUserSession) && !zAreEqual2 && z;
        if (pushProperty.A0J) {
            String str3 = pushProperty.A0A;
            String str4 = pushProperty.A0C;
            if (strA0w == null || strA0w.length() == 0) {
                ((C34205GCi) C273418w.A0D(this.A07)).A00(fbUserSession, c126345wzA02, pushProperty, abstractC38141kx.toString());
                ((C34205GCi) C273418w.A0D(this.A07)).A01(pushProperty, "d1_invalid_playload");
                AbstractC93744aC.A1J(this.A0E, "Notification dropped (Logged out push. Invalid payload), messageId:", str3, ", notificationId:", str4);
                return EnumC126405xC.A05;
            }
            if (C273418w.A0D(this.A09) != C02P.A0Q) {
                C34226GDj c34226GDjA01 = ((GQM) C273418w.A0D(this.A05)).A01(this.A0G.A00());
                C24750yX.A0C(c34226GDjA01);
                if (c34226GDjA01.A06) {
                    c82823slA0K = AbstractC93744aC.A0K(this.A02);
                    strA00 = "d1_eaten_messenger";
                    C82823sl.A07(c82823slA0K, pushProperty, strA00, null);
                    c126345wzA02.A02(strA00, null);
                    ((C34205GCi) C273418w.A0D(this.A07)).A01(pushProperty, strA00);
                    return EnumC126405xC.A0A;
                }
                String strA1B = ECK.A1B(context);
                C24750yX.A0C(strA1B);
                LoggedOutMessageNotification loggedOutMessageNotification = new LoggedOutMessageNotification(EnumC83273tb.A1l, pushProperty);
                loggedOutMessageNotification.A01 = strA1B;
                loggedOutMessageNotification.A00 = strA0w;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ECK.A0a(this.A0A).Bm8(loggedOutMessageNotification);
                return EnumC126405xC.A09;
            }
            String strA003 = this.A0G.A00();
            C24750yX.A0C(strA003);
            FirstPartySsoSessionInfo firstPartySsoSessionInfoA00 = C47915MqQ.A00(context, (C47915MqQ) C273418w.A0D(this.A0C));
            if (firstPartySsoSessionInfoA00 != null && (str2 = firstPartySsoSessionInfoA00.A08) != null && str2.equals(strA003)) {
                c82823slA0K = AbstractC93744aC.A0K(this.A02);
                strA00 = AbstractC93724aA.A00(1091);
                C82823sl.A07(c82823slA0K, pushProperty, strA00, null);
                c126345wzA02.A02(strA00, null);
                ((C34205GCi) C273418w.A0D(this.A07)).A01(pushProperty, strA00);
                return EnumC126405xC.A0A;
            }
            String strA1B2 = ECK.A1B(context);
            C24750yX.A0C(strA1B2);
            LoggedOutMessageNotification loggedOutMessageNotification2 = new LoggedOutMessageNotification(EnumC83273tb.A1l, pushProperty);
            loggedOutMessageNotification2.A01 = strA1B2;
            loggedOutMessageNotification2.A00 = strA0w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            ECK.A0a(this.A0A).Bm8(loggedOutMessageNotification2);
            return EnumC126405xC.A09;
        }
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "title", null);
        String str5 = null;
        if (z2) {
            str5 = strA0J;
        }
        NotificationType notificationType = NotificationType.A5e;
        String str6 = pushProperty.A0D;
        if (notificationType.A00(str6)) {
            C34205GCi c34205GCi = (C34205GCi) C273418w.A0D(this.A07);
            if (C18N.A1X(C1CO.A08(), 36313287066196961L)) {
                ((MessagingConnectionBlackoutLogger) C273418w.A0D(c34205GCi.A01)).A09();
            }
        }
        MessengerAccountType messengerAccountType = (strA0J == null || !zAreEqual) ? MessengerAccountType.A03 : MessengerAccountType.A08;
        synchronized (this) {
            String str7 = pushProperty.A0A;
            String str8 = pushProperty.A0C;
            C126255wq c126255wq = (C126255wq) AbstractC272018e.A07(context, 98761);
            ((C5RE) C273418w.A0D(this.A01)).A01(pushProperty, AbstractC93724aA.A00(1502), null);
            C1ZI c1zi = this.A0E;
            c1zi.Bet("notif_processing", AbstractC10760Rg.A0x("Process new message notification, messageId:", str7, ", notificationId:", str8));
            ImmutableMap immutableMap = C126255wq.A0A;
            Message messageA04 = c126255wq.A04(fbUserSession, C7UP.A00(pushProperty), abstractC38141kxA0h, strA0w, strA0q2, str5, z2, NotificationType.A1E.A00(str6));
            if (messageA04 == null) {
                ((C34205GCi) C273418w.A0D(this.A07)).A00(fbUserSession, c126345wzA02, pushProperty, abstractC38141kxA0h.toString());
                ((C34205GCi) C273418w.A0D(this.A07)).A01(pushProperty, "d1_invalid_playload");
                c1zi.Bet("notif_processing", AbstractC10760Rg.A0x(AbstractC93724aA.A00(809), str7, ", notificationId:", str8));
                enumC126405xC = EnumC126405xC.A05;
            } else {
                ServerMessageAlertFlags serverMessageAlertFlagsA02 = C126255wq.A02(abstractC38141kxA0h);
                if (C2A7.A0b(messageA04)) {
                    C5QF c5qfA0k = ECF.A0k(messageA04);
                    C57152hC c57152hC = InterfaceC77103i2.A00;
                    C5QF.A00(c5qfA0k, C57152hC.A01);
                    messageA04 = AbstractC93734aB.A0g(c5qfA0k);
                }
                if (!AbstractC126385xA.A00() && ((str = messageA04.A1f) == null || (messageA08 = ((C101054ni) C1C7.A02(null, fbUserSession, 49185)).A08(str)) == null || messageA08.A2C)) {
                    ((C49Y) AbstractC93734aB.A12(context)).Cus(C79a.A00);
                }
                if (((C02P) C273418w.A0D(this.A09)) == C02P.A0Q || ((C474826x) C273418w.A0D(this.A03)).A02()) {
                    ((C56H) C273418w.A0D(this.A08)).A00(fbUserSession, messageA04);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0h.A0G("ai_sub_id");
                    if (abstractC38141kxA0G != null) {
                        ((C2J8) AbstractC272018e.A05(69308)).A0h(fbUserSession);
                        linkedHashMapA10.put("ai_sub_id", abstractC38141kxA0G.A0L());
                        ThreadKey threadKey = messageA04.A0V;
                        linkedHashMapA10.put("MSYS_THREAD_KEY_ID_LONG", String.valueOf(threadKey != null ? AbstractC22356AkH.A0k(threadKey) : null));
                    }
                    boolean zA1T = AbstractC93744aC.A1T(abstractC38141kxA0h, AbstractC93724aA.A00(1163), false);
                    boolean zA1T2 = AbstractC93744aC.A1T(abstractC38141kxA0h, AbstractC93724aA.A00(1109), false);
                    boolean zA1T3 = AbstractC93744aC.A1T(abstractC38141kxA0h, "ctn", false);
                    Map mapA0A = C05A.A0A(linkedHashMapA10);
                    C90254Jb c90254Jb = (C90254Jb) C1C7.A02(null, fbUserSession, 98374);
                    if (str5 != null) {
                        newMessageNotificationA00 = c90254Jb.A00(messengerAccountType, messageA04, serverMessageAlertFlagsA02, pushProperty, null, str5, mapA0A, zA1T, zA1T3, z2, zA1T2);
                    } else {
                        C24750yX.A0G(serverMessageAlertFlagsA02, 2);
                        newMessageNotificationA00 = c90254Jb.A00(messengerAccountType, messageA04, serverMessageAlertFlagsA02, pushProperty, null, null, mapA0A, zA1T, zA1T3, z2, zA1T2);
                    }
                    C126235wo c126235wo = (C126235wo) C273418w.A0D(this.A0A);
                    long j = 2342158877552093508L;
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                    OneTraceInfo oneTraceInfo = null;
                    if ((mobileConfigUnsafeContext.Ac4(2342158877552093508L) || mobileConfigUnsafeContext.Ac4(2342158877552159045L)) && (oneTraceInfoA00 = AbstractC33241FmH.A00(abstractC38141kxA0h)) != null) {
                        String str9 = oneTraceInfoA00.A01;
                        if (str9 == null || str9.length() == 0) {
                            String str10 = oneTraceInfoA00.A02;
                            if (str10 != null && str10.length() != 0) {
                            }
                        } else {
                            j = 2342158877552159045L;
                        }
                        if (mobileConfigUnsafeContext.Ac4(j)) {
                            oneTraceInfo = oneTraceInfoA00;
                        }
                    }
                    c126235wo.A02(fbUserSession, newMessageNotificationA00, oneTraceInfo);
                    enumC126405xC = EnumC126405xC.A09;
                } else {
                    C34226GDj c34226GDjA012 = ((GQM) C273418w.A0D(this.A05)).A01(this.A0G.A00());
                    C24750yX.A0C(c34226GDjA012);
                    if (c34226GDjA012.A05) {
                        C82823sl.A07(AbstractC93744aC.A0K(this.A02), pushProperty, "d1_eaten_messenger", null);
                        c126345wzA02.A02("d1_eaten_messenger", null);
                        ((C34205GCi) C273418w.A0D(this.A07)).A01(pushProperty, "d1_eaten_messenger");
                        enumC126405xC = EnumC126405xC.A0A;
                    }
                }
            }
        }
        return enumC126405xC;
    }
}
