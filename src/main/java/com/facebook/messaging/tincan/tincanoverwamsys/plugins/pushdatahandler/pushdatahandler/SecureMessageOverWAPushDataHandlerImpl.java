package com.facebook.messaging.tincan.tincanoverwamsys.plugins.pushdatahandler.pushdatahandler;

import android.app.ForegroundServiceStartNotAllowedException;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.messaging.analytics.perf.efficiency.connection.MessagingConnectionBlackoutLogger;
import com.facebook.messaging.notify.SimpleMessageNotification;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.push.constants.PushProperty;
import com.facebook.pushlite.model.PushInfraMetaData;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import java.util.HashMap;
import p000X.AbstractC066106z;
import p000X.AbstractC09850Mz;
import p000X.AbstractC10760Rg;
import p000X.AbstractC126385xA;
import p000X.AbstractC23920wa;
import p000X.AbstractC272018e;
import p000X.AbstractC38141kx;
import p000X.AbstractC79203mA;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C02P;
import p000X.C0FA;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C119585kO;
import p000X.C126235wo;
import p000X.C126315ww;
import p000X.C126325wx;
import p000X.C1283362l;
import p000X.C157387Zv;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1C7;
import p000X.C1CL;
import p000X.C1CO;
import p000X.C1GO;
import p000X.C1T1;
import p000X.C1ZH;
import p000X.C1ZI;
import p000X.C22410AlA;
import p000X.C22430AlU;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C37991kY;
import p000X.C469524r;
import p000X.C48263MyF;
import p000X.C4A1;
import p000X.C4BJ;
import p000X.C4FI;
import p000X.C4IW;
import p000X.C54432bj;
import p000X.C57322hW;
import p000X.C5H5;
import p000X.C78743lH;
import p000X.EnumC110885Ia;
import p000X.EnumC126405xC;
import p000X.EnumC83273tb;
import p000X.InterfaceC12540aG;

/* loaded from: classes3.dex */
public final class SecureMessageOverWAPushDataHandlerImpl {
    public static boolean A0L;
    public final C4BJ A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final C1ZI A0F;
    public final FbUserSession A0H;
    public final C1ZH A0K;
    public final C0M4 A0I = new C271918d(100472);
    public final C0M4 A0J = new C271818c(68566);
    public final C0M4 A04 = new C271818c(67118);
    public final C126235wo A0E = (C126235wo) C272118f.A01(98390);
    public final C0M4 A09 = new C271818c(131141);
    public final C0M4 A08 = new C271818c(68933);
    public final C0M4 A0A = new C271818c(68228);
    public final C5H5 A0G = (C5H5) AbstractC272018e.A05(49260);

    public SecureMessageOverWAPushDataHandlerImpl(FbUserSession fbUserSession) {
        C1ZH c1zh = (C1ZH) C272118f.A01(16645);
        this.A0K = c1zh;
        this.A0F = c1zh.A00("notification_instance");
        this.A0D = new C271918d(66266);
        this.A00 = (C4BJ) C272118f.A01(66262);
        this.A01 = new C271818c(65725);
        this.A03 = new C271818c(16518);
        this.A02 = new C271818c(65824);
        this.A07 = new C271818c(148153);
        this.A06 = new C271918d(132484);
        this.A0C = new C271918d(67523);
        this.A05 = new C271818c(67802);
        this.A0B = new C271818c(32976);
        this.A0H = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x021c A[PHI: r2
      0x021c: PHI (r2v17 java.lang.String) = (r2v16 java.lang.String), (r2v22 java.lang.String) binds: [B:205:0x0216, B:207:0x021a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x027c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EnumC126405xC A00(Context context, FbUserSession fbUserSession, PushProperty pushProperty, PushInfraMetaData pushInfraMetaData, AbstractC38141kx abstractC38141kx) {
        boolean z;
        String strA0T;
        String str;
        String str2;
        boolean z2;
        Integer num;
        String strA0b;
        String str3;
        C0M4 c0m4 = this.A0I;
        c0m4.get();
        String strA00 = C126325wx.A00(abstractC38141kx);
        c0m4.get();
        AbstractC38141kx abstractC38141kxA0G = abstractC38141kx.A0G("params");
        ((C54432bj) this.A0J.get()).A00();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313287066196961L)) {
            ((MessagingConnectionBlackoutLogger) this.A04.get()).A0A();
        }
        if (abstractC38141kxA0G != null) {
            if (!AbstractC126385xA.A00()) {
                String strA0J = C0FA.A0J(abstractC38141kx.A0G("target_uid"), null);
                c0m4.get();
                String strA0J2 = C0FA.A0J(abstractC38141kxA0G.A0G("adm_id"), null);
                C0M4 c0m42 = this.A0A;
                c0m42.get();
                if (C469524r.A01(fbUserSession)) {
                    C0M4 c0m43 = this.A0D;
                    z = Objects.equal(c0m43.get(), strA0J2) || Objects.equal(c0m43.get(), strA0J);
                }
                boolean zEqual = Objects.equal(strA0J, this.A0G.A00());
                c0m42.get();
                Boolean boolValueOf = Boolean.valueOf(C469524r.A01(fbUserSession) && !zEqual && z);
                C0M4 c0m44 = this.A08;
                c0m44.get();
                HashMap mapA00 = C126315ww.A00(context);
                if (!boolValueOf.booleanValue()) {
                    strA0J = null;
                }
                if (this.A09.get().equals(C02P.A0D)) {
                    return EnumC126405xC.A07;
                }
                ((C1283362l) C1C7.A04(fbUserSession, 100467)).A00(abstractC38141kx);
                String str4 = pushProperty.A0A;
                String str5 = pushProperty.A0C;
                C1ZI c1zi = this.A0F;
                c1zi.Bet("notif_processing", AbstractC10760Rg.A0x("Process zero payload, messageId:", str4, ", notificationId:", str5));
                C119585kO c119585kO = (C119585kO) C1C7.A04(fbUserSession, 49302);
                EnumC110885Ia enumC110885Ia = pushProperty.A04;
                int iOrdinal = enumC110885Ia.ordinal();
                c119585kO.A00 = (iOrdinal == 6 || iOrdinal == 8) ? C0RG.A01 : iOrdinal != 2 ? C0RG.A00 : C0RG.A0C;
                C57322hW c57322hWA00 = C57322hW.A00(context, fbUserSession);
                try {
                    strA0T = C37991kY.A00().A0T(abstractC38141kxA0G);
                } catch (AbstractC79203mA e) {
                    C18960nH.A0Q("SecureMessageOverWAPushDataHandlerImpl", e, "unable to convert json params to string");
                    strA0T = null;
                }
                boolean z3 = true;
                boolean z4 = true;
                if (strA0J == null) {
                    z4 = false;
                    User userAwz = this.A00.Awz();
                    strA0J = userAwz != null ? userAwz.A17 : null;
                }
                C4IW c4iw = new C4IW((InterfaceC12540aG) this.A03.get(), fbUserSession, (C126315ww) c0m44.get());
                if (A0L || (str3 = AbstractC23920wa.A0D.A0B) == null || !(str3.equals("com.google.android.c2dm.intent.RECEIVE") || str3.equals("com.facebook.rti.fbns.intent.RECEIVE"))) {
                    z3 = false;
                } else {
                    A0L = true;
                }
                String strName = enumC110885Ia.name();
                Integer num2 = pushProperty.A06;
                C0M4 c0m45 = this.A01;
                HashMap mapA002 = C4FI.A00(c4iw, pushInfraMetaData, Boolean.valueOf(((C1GO) c0m45.get()).A0I()), Boolean.valueOf(z3), num2, strA0T, strName, strA0J, mapA00);
                if (mapA002 != null) {
                    z2 = Boolean.parseBoolean((String) mapA002.get("silent_push"));
                    str = (String) mapA002.get("thread_id");
                    str2 = (String) mapA002.get("atid");
                    mapA002.put("viewer_context", AbstractC09850Mz.A01(C1CL.A02(fbUserSession)));
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316229117094861L)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("fake_");
                        strA0b = AnonymousClass001.A0b(AbstractC066106z.A00(), sbA0k);
                    } else {
                        strA0b = null;
                    }
                    if (str2 == null) {
                        str2 = strA0b;
                        if (strA0b != null) {
                            mapA002.put("atid", str2);
                        }
                        String str6 = (String) mapA002.get("wa_push_id");
                        String str7 = (String) mapA002.get("usecase");
                        if ("wakeup_liveness_push".equals(str7)) {
                            str2 = "fake_trace_id";
                        } else {
                            if (str2 != null) {
                            }
                            if (abstractC38141kx.A0G("title") != null) {
                                mapA002.put("fallback_title", abstractC38141kx.A0G("title").A0L());
                            }
                            if (abstractC38141kx.A0G("message") != null) {
                                mapA002.put("fallback_message", abstractC38141kx.A0G("message").A0L());
                            }
                        }
                        ((C4A1) C1C7.A04(fbUserSession, 98567)).A01(pushInfraMetaData, Boolean.valueOf(((C1GO) c0m45.get()).A0I()), num2, str2, strA0b, strName, str, str6, str7, mapA00, z2);
                        if (abstractC38141kx.A0G("title") != null) {
                        }
                        if (abstractC38141kx.A0G("message") != null) {
                        }
                    }
                } else {
                    str = null;
                    str2 = null;
                    z2 = false;
                }
                ((FbNetworkManager) this.A02.get()).A0E();
                if (!z4 || strA0J == null) {
                    this.A0C.get();
                    C24750yX.A0G(fbUserSession, 0);
                    if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36316229116046278L) || (C18N.A1X(C1CO.A08(), 36316229118667736L) && ((((num = pushProperty.A05) == null || num.intValue() != 1) && !((enumC110885Ia == EnumC110885Ia.A06 || enumC110885Ia == EnumC110885Ia.A05) && C18N.A1X(C1CO.A08(), 36316229118733273L))) || z2))) {
                        C1T1 c1t1 = (C1T1) this.A05.get();
                        C1T1.A04(c1t1, new C22410AlA("work_manager", c1t1, 11), 1);
                    } else {
                        try {
                            C1T1 c1t12 = (C1T1) this.A05.get();
                            C1T1.A04(c1t12, new C22410AlA("fg_service", c1t12, 11), 1);
                            if (mapA002 != null && !z2) {
                                ((C78743lH) this.A0B.get()).A00(context);
                                c1zi.Bet("notif_processing", AbstractC10760Rg.A16("Launch foreground service and handle push notification with configs, messageId:", str4, ", notificationId:", str5, ", threadId:", str, ", atid:", str2));
                                c4iw.A00(C0RG.A0Y, (String) mapA002.get("push_notif_id"), (String) mapA002.get("wa_push_id"), null, null);
                            }
                            c57322hWA00.A02(mapA002);
                            return EnumC126405xC.A09;
                        } catch (IllegalStateException e2) {
                            if (Build.VERSION.SDK_INT < 31 || !(e2 instanceof ForegroundServiceStartNotAllowedException)) {
                                throw e2;
                            }
                            boolean zA1X = C18N.A1X(C1CO.A08(), 36316229116701643L);
                            C0M4 c0m46 = this.A05;
                            C1T1 c1t13 = (C1T1) c0m46.get();
                            C1T1.A04(c1t13, new C22430AlU(6, c1t13, zA1X), 1);
                            if (zA1X) {
                                C18960nH.A0Q("SecureMessageOverWAPushDataHandlerImpl", e2, "Foreground Service not allowed. Fallback to work manager");
                                C1T1 c1t14 = (C1T1) c0m46.get();
                                C1T1.A04(c1t14, new C22410AlA("fallback_work_manager", c1t14, 11), 1);
                            } else {
                                C18960nH.A0Q("SecureMessageOverWAPushDataHandlerImpl", e2, "Foreground Service not allowed. ");
                            }
                        }
                    }
                    c1zi.Bet("notif_processing", AbstractC10760Rg.A16("Handle push with work manager, messageId:", str4, ", notificationId:", str5, ", threadId:", str, ", atid:", str2));
                    c57322hWA00.A01(num2, strName, mapA002);
                    return EnumC126405xC.A09;
                }
                this.A07.get();
                if (C18N.A1X(C1CO.A0B(fbUserSession, 0), 36319965738123117L)) {
                    ((C48263MyF) this.A06.get()).A00(context, strA0J, mapA002);
                    return EnumC126405xC.A08;
                }
                if (!C18N.A1X(C1CO.A08(), 36316229117225935L)) {
                    C272118f.A01(100349);
                    NotificationType notificationType = NotificationType.A4U;
                    C157387Zv.A00(AbstractC93724aA.A00(702)).CjK(fbUserSession, pushProperty, abstractC38141kx);
                    return EnumC126405xC.A08;
                }
                return EnumC126405xC.A03;
            }
            if (!TextUtils.isEmpty(strA00) && !C0FA.A0L(abstractC38141kxA0G.A0G("is_silent"), false)) {
                C126235wo.A00(this.A0E).BmB(new SimpleMessageNotification(EnumC83273tb.A3U, pushProperty, strA00));
                return EnumC126405xC.A09;
            }
        }
        return EnumC126405xC.A05;
    }
}
