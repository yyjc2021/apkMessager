package p000X;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.core.app.NotificationCompat$InboxStyle;
import androidx.core.app.NotificationCompat$MessagingStyle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.business.bizrtc.model.PageMessageNotification;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.notifications.constants.push.NotificationType;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.push.constants.PushProperty;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.user.model.UserKey;
import com.google.common.base.Platform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.4Ll */
/* loaded from: classes3.dex */
public final class C90774Ll extends C4J4 implements CallerContextable {
    public static final CallerContext A0J = CallerContext.A08(C90774Ll.class, "pages_public_view");
    public static final String __redex_internal_original_name = "PageMessageNotificationHandler";
    public Context A00;
    public InterfaceC76673fl A01;
    public final C4EB A02;
    public final C0M4 A03;
    public final C0M4 A05;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C0M4 A0A;
    public final C0M4 A0B;
    public final C49Y A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final C0M4 A0H;
    public final C0M4 A06 = new C271918d((InterfaceC76673fl) null, 67054);
    public final C883349q A0I = (C883349q) AbstractC272018e.A09(null, 67146);
    public final C0M4 A04 = new C271818c(32785);

    public C90774Ll(C45U c45u) {
        Context context = (Context) AbstractC272018e.A09(null, 66026);
        this.A00 = context;
        C49Y c49y = (C49Y) C28231Dh.A01(context, 65619);
        this.A0C = c49y;
        this.A0F = new C271918d((InterfaceC76673fl) null, 67056);
        this.A08 = new C271918d((InterfaceC76673fl) null, 131406);
        this.A09 = new C271918d((InterfaceC76673fl) null, 101097);
        this.A0H = new C271818c(66068);
        this.A0G = new C271918d((InterfaceC76673fl) null, 100516);
        this.A0D = new C271818c(99442);
        this.A05 = new C271818c(68774);
        this.A07 = new C27801Bb(this.A00, 131210);
        this.A0E = new C271818c(49272);
        this.A0A = new C271918d((InterfaceC76673fl) null, 100501);
        this.A03 = new C271818c(16422);
        this.A0B = new C271818c(32937);
        this.A01 = c45u.BBz();
        C1Dq c1Dq = new C1Dq((C4DX) c49y);
        c1Dq.A05(new C4NH(this, 1), "com.facebook.orca.ACTION_notification_direct_reply");
        C28301Dr c28301DrA02 = c1Dq.A02();
        this.A02 = c28301DrA02;
        c28301DrA02.Cm1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A00(Context context, Bitmap bitmap, FbUserSession fbUserSession, PageMessageNotification pageMessageNotification, C90774Ll c90774Ll) throws Resources.NotFoundException {
        String string;
        boolean z;
        NotificationCompat$MessagingStyle notificationCompat$MessagingStyle;
        String str;
        String str2;
        String str3;
        String str4;
        String string2 = pageMessageNotification.A0C;
        C0M4 c0m4 = c90774Ll.A0A;
        c0m4.get();
        C24750yX.A0G(context, 1);
        if (string2 == null || string2.length() == 0) {
            string2 = context.getResources().getString(2132026101);
            C24750yX.A0C(string2);
        }
        String str5 = pageMessageNotification.A0B;
        String str6 = pageMessageNotification.A0D;
        NotificationType notificationType = NotificationType.A5q;
        PushProperty pushProperty = ((MessagingNotification) pageMessageNotification).A03;
        boolean zA00 = notificationType.A00(pushProperty == null ? null : pushProperty.A0D);
        String str7 = pageMessageNotification.A05;
        String str8 = pageMessageNotification.A08;
        String str9 = pageMessageNotification.A03;
        c0m4.get();
        C24750yX.A0I(str7, str8);
        ThreadKey threadKeyA0A = AbstractC76803hP.A0A(str8, str7);
        if (zA00) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(threadKeyA0A);
            string = AnonymousClass001.A0e(":PAGE_MISSED_CALL", sbA0k);
        } else {
            string = threadKeyA0A.toString();
        }
        int iA01 = C0DE.A01(context, R.attr._name_removed__res_0x7f040a24, context.getColor(C01872._name_removed__res_0x7f1802a5));
        C883349q c883349q = c90774Ll.A0I;
        Intent intentA00 = ((C34155G9s) C273418w.A0D(c883349q.A00)).A00();
        AbstractC83903v8.A00(intentA00, C0RG.A0u, "EXTRA_SAVED_TAB");
        if (str6 == null || str6.length() == 0) {
            C273418w.A06(c883349q.A01).DBI("PageReplyHandler", "Failed to open threadview from notification clicks due to empty thread uri");
        } else {
            intentA00.putExtra("EXTRA_PAGE_REPLY_URI", str6);
            intentA00.putExtra("EXTRA_PAGE_REPLY_PAGE_ID", str7);
            intentA00.putExtra("EXTRA_PAGE_REPLY_SENDER_ID", str8);
            intentA00.putExtra("EXTRA_PAGE_REPLY_NOTIF_ID", str9);
        }
        PendingIntent pendingIntentA0A = ((C126775xz) C273418w.A0D(c883349q.A02)).A0A(intentA00, pageMessageNotification, string, 10051);
        PendingIntent pendingIntentA0D = ((C126775xz) c90774Ll.A0G.get()).A0D(pageMessageNotification, string, 10051);
        if (!zA00) {
            C0M4 c0m42 = c90774Ll.A08;
            C4VE c4ve = (C4VE) c0m42.get();
            C28051Cd c28051Cd = C4VE.A03;
            C28051Cd c28051CdA00 = AbstractC92484Uj.A00(AbstractC76803hP.A0A(str8, str7));
            C0M4 c0m43 = c4ve.A00.A00;
            int iAtr = ((FbSharedPreferences) c0m43.get()).Atr(c28051CdA00, 0);
            C48c c48cA0U = C18P.A0U(c0m43);
            c48cA0U.Ck8(c28051CdA00, iAtr + 1);
            c48cA0U.commit();
            C4VE c4ve2 = (C4VE) c0m42.get();
            C18O.A1K(str7, 0, str8);
            C28051Cd c28051CdA01 = AbstractC92484Uj.A01(AbstractC76803hP.A0A(str8, str7), C273418w.A0B(c4ve2.A00).Atr(AbstractC92484Uj.A00(AbstractC76803hP.A0A(str8, str7)), 0));
            C48c c48cA0A = C273418w.A0A(c4ve2.A00);
            c48cA0A.CkF(c28051CdA01, str5);
            c48cA0A.commit();
        }
        String str10 = pageMessageNotification.A09;
        if (str10 != null) {
            c90774Ll.A0H.get();
            z = C18N.A1X(C1CO.A0A(fbUserSession), 36310787399353752L);
        }
        C0M4 c0m44 = c90774Ll.A0H;
        c0m44.get();
        c0m44.get();
        String str11 = z ? pageMessageNotification.A06 : string2;
        String str12 = string2;
        if (z) {
            str12 = str10;
        }
        C125715vs c125715vs = new C125715vs(bitmap != null ? IconCompat.A01(bitmap) : null, str12, null, null, false, false);
        String str13 = pageMessageNotification.A05;
        String str14 = pageMessageNotification.A08;
        String str15 = pageMessageNotification.A06;
        C0M4 c0m45 = c90774Ll.A08;
        C4VE c4ve3 = (C4VE) c0m45.get();
        C18O.A1K(str13, 0, str14);
        int iAtr2 = C273418w.A0B(c4ve3.A00).Atr(AbstractC92484Uj.A00(AbstractC76803hP.A0A(str14, str13)), 0);
        int i = 1;
        if (iAtr2 < 1 || AbstractC29281Ij.A0A(str11) || AbstractC29281Ij.A0A(str13) || AbstractC29281Ij.A0A(str15) || AbstractC29281Ij.A0A(str14)) {
            notificationCompat$MessagingStyle = null;
        } else {
            notificationCompat$MessagingStyle = new NotificationCompat$MessagingStyle(new C125715vs(null, str15, null, null, false, false));
            notificationCompat$MessagingStyle.A01 = str11;
            if (zA00) {
                notificationCompat$MessagingStyle.A0A(new C63O(c125715vs, pageMessageNotification.A0B, 0L));
            } else {
                do {
                    C4VE c4ve4 = (C4VE) c0m45.get();
                    C18P.A1I(str13, str14);
                    String strBGH = C273418w.A0B(c4ve4.A00).BGH(AbstractC92484Uj.A01(AbstractC76803hP.A0A(str14, str13), i));
                    if (strBGH == null) {
                        strBGH = "";
                    }
                    notificationCompat$MessagingStyle.A0A(new C63O(c125715vs, strBGH, 0L));
                    i++;
                } while (i <= iAtr2);
            }
        }
        C18O.A1L(fbUserSession, 0, string2);
        C122095oz c122095oz = new C122095oz(context, AnonymousClass001.A0Z(threadKeyA0A, "biim_thread_shortcut_", AnonymousClass001.A0k()));
        C122045os c122045os = c122095oz.A00;
        c122045os.A0C = string2;
        c122045os.A0B = string2;
        c122045os.A0N = true;
        c122045os.A09 = c125715vs.A00;
        Intent intentA07 = C18Q.A07("fb-messenger-secure://app_redirect_account_switch");
        intentA07.putExtra("extra_account_switch_target_uid", pageMessageNotification.A05);
        intentA07.putExtra("extra_account_switch_target_thread_id", pageMessageNotification.A08);
        intentA07.putExtra("extra_account_switch_target_name", pageMessageNotification.A06);
        intentA07.putExtra("extra_account_switch_redirect_source", EEG.A06.sourceName);
        c122045os.A0P = new Intent[]{intentA07};
        c122045os.A0Q = new C125715vs[]{c125715vs};
        C122045os c122045osA00 = c122095oz.A00();
        C24750yX.A0C(c122045osA00);
        if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36323122537975701L)) {
            ArrayList arrayListA02 = C118905io.A02(context);
            int iA00 = C118905io.A00(context);
            if (iA00 != 0) {
                while (arrayListA02.size() >= iA00 && !arrayListA02.isEmpty()) {
                    AbstractC11850Vz.A04(arrayListA02);
                }
                arrayListA02.add(0, c122045osA00);
                List listA04 = C118905io.A04(arrayListA02);
                ArrayList arrayListA0u = AnonymousClass001.A0u(listA04.size());
                Iterator it = listA04.iterator();
                while (it.hasNext()) {
                    arrayListA0u.add(((C122045os) it.next()).A01());
                }
                if (((ShortcutManager) context.getSystemService(ShortcutManager.class)).setDynamicShortcuts(arrayListA0u)) {
                    C118905io.A01(context).A00();
                    C118905io.A01(context).A01(listA04);
                    Iterator it2 = C118905io.A03(context).iterator();
                    if (it2.hasNext()) {
                        it2.next();
                        throw AnonymousClass001.A0R("onAllShortcutsRemoved");
                    }
                }
            }
        } else {
            C118905io.A05(context, c122045osA00);
        }
        C5V0 c5v0A02 = ((C100474md) c90774Ll.A0F.get()).A02(context, fbUserSession, pageMessageNotification, 10051);
        NotificationCompat$MessagingStyle notificationCompat$MessagingStyle2 = notificationCompat$MessagingStyle;
        if (notificationCompat$MessagingStyle == null) {
            C4VE c4ve5 = (C4VE) c0m45.get();
            C18O.A1K(str7, 0, str8);
            int iAtr3 = C273418w.A0B(c4ve5.A00).Atr(AbstractC92484Uj.A00(AbstractC76803hP.A0A(str8, str7)), 0);
            if (iAtr3 < 1 || AbstractC29281Ij.A0A(string2) || AbstractC29281Ij.A0A(str7) || AbstractC29281Ij.A0A(str8)) {
                notificationCompat$MessagingStyle2 = null;
            } else {
                NotificationCompat$InboxStyle notificationCompat$InboxStyle = new NotificationCompat$InboxStyle();
                notificationCompat$InboxStyle.A01 = C1518078k.A02(string2);
                notificationCompat$MessagingStyle2 = notificationCompat$InboxStyle;
                if (!zA00) {
                    int i2 = 1;
                    do {
                        String strBGH2 = C273418w.A0B(((C4VE) c0m45.get()).A00).BGH(AbstractC92484Uj.A01(AbstractC76803hP.A0A(str8, str7), i2));
                        if (strBGH2 == null) {
                            strBGH2 = "";
                        }
                        notificationCompat$InboxStyle.A00.add(C1518078k.A02(strBGH2));
                        i2++;
                    } while (i2 <= iAtr3);
                    notificationCompat$MessagingStyle2 = notificationCompat$InboxStyle;
                    if (iAtr3 > 5) {
                        notificationCompat$InboxStyle.A02 = C1518078k.A02(context.getResources().getQuantityString(R.plurals._name_removed__res_0x7f1200d2, iAtr3 - 5, AnonymousClass001.A1Z(iAtr3 - 5)));
                        notificationCompat$InboxStyle.A03 = true;
                        notificationCompat$MessagingStyle2 = notificationCompat$InboxStyle;
                    }
                } else if (str5 != null) {
                    notificationCompat$InboxStyle.A00.add(C1518078k.A02(str5));
                    notificationCompat$MessagingStyle2 = notificationCompat$InboxStyle;
                }
            }
        }
        c5v0A02.A0I(notificationCompat$MessagingStyle2);
        String str16 = c122045osA00.A0D;
        c5v0A02.A0U = str16;
        if (c5v0A02.A0J == null) {
            C127135yu c127135yu = c122045osA00.A08;
            if (c127135yu != null) {
                c5v0A02.A0J = c127135yu;
            } else if (str16 != null) {
                c127135yu = new C127135yu(str16);
                c5v0A02.A0J = c127135yu;
            }
        }
        if (c5v0A02.A0N == null) {
            c5v0A02.A0K(c122045osA00.A0B);
        }
        if (str11 != null) {
            string2 = str11;
        }
        c5v0A02.A0K(string2);
        c5v0A02.A0J(str5);
        c5v0A02.A0L(str5);
        ((C1518078k) c5v0A02).A01 = iA01;
        ((C1518078k) c5v0A02).A03 = 1;
        c5v0A02.A07(-1);
        c5v0A02.A0A(pendingIntentA0A);
        c5v0A02.A0B(pendingIntentA0D);
        c5v0A02.A0M(true);
        if (bitmap != null) {
            c5v0A02.A0D(bitmap);
        }
        GID gid = (GID) c0m4.get();
        if (((C2AO) C273418w.A0D(gid.A00)).A0D()) {
            c5v0A02.A0G(new C125725vt(GID.A00(context, gid, str7, str8, "com.facebook.orca.notify.ACTION_LIKE"), context.getString(2132024689), C01892.orca_ic_like_action).A01());
        }
        GID gid2 = (GID) c0m4.get();
        if (((C2AO) C273418w.A0D(gid2.A00)).A0D()) {
            C125725vt c125725vt = new C125725vt(GID.A00(context, gid2, str7, str8, C18M.A00(6)), context.getResources().getString(2132029648), C01892.orca_ic_reply_action_big);
            c125725vt.A03(new C125745vv(C18N.A0G(), context.getResources().getString(2132030016), "direct_reply", AnonymousClass001.A0x(), null, 0, true));
            c125725vt.A02 = true;
            c5v0A02.A0G(c125725vt.A01());
        }
        ((AnonymousClass531) c90774Ll.A06.get()).A08(c5v0A02.A06(), pageMessageNotification, string, 10051);
        C5JV c5jv = (C5JV) c90774Ll.A0E.get();
        Long lA00 = C5JV.A00(fbUserSession);
        if (C18N.A1X(C1CO.A08(), 36324806165026722L) || lA00 != null) {
            C0M4 c0m46 = c5jv.A07;
            long jGenerateNewFlowId = ((UserFlowLogger) c0m46.get()).generateNewFlowId(59979859);
            ((UserFlowLogger) c0m46.get()).flowStart(jGenerateNewFlowId, new UserFlowConfig("biim_notification", false));
            if (lA00 != null) {
                ((UserFlowLogger) c0m46.get()).flowAnnotate(jGenerateNewFlowId, "page_id", lA00.longValue());
            }
            UserFlowLogger userFlowLogger = (UserFlowLogger) c0m46.get();
            String str17 = "";
            if (pushProperty == null || (str = pushProperty.A0C) == null) {
                str = "";
            }
            userFlowLogger.flowAnnotate(jGenerateNewFlowId, "notif_id", str);
            UserFlowLogger userFlowLogger2 = (UserFlowLogger) c0m46.get();
            if (pushProperty == null || (str2 = pushProperty.A08) == null) {
                str2 = "";
            }
            userFlowLogger2.flowAnnotate(jGenerateNewFlowId, "delivery_id", str2);
            UserFlowLogger userFlowLogger3 = (UserFlowLogger) c0m46.get();
            if (pushProperty == null || (str3 = pushProperty.A0D) == null) {
                str3 = "";
            }
            userFlowLogger3.flowAnnotate(jGenerateNewFlowId, "notif_type", str3);
            UserFlowLogger userFlowLogger4 = (UserFlowLogger) c0m46.get();
            if (pushProperty != null && (str4 = pushProperty.A0A) != null) {
                str17 = str4;
            }
            userFlowLogger4.flowAnnotate(jGenerateNewFlowId, TraceFieldType.MsgId, str17);
            ((UserFlowLogger) c0m46.get()).flowMarkPoint(jGenerateNewFlowId, "notification_rendered");
            ((UserFlowLogger) c0m46.get()).flowEndSuccess(jGenerateNewFlowId);
        }
    }

    public Integer A07(final Context context, final FbUserSession fbUserSession, final PageMessageNotification pageMessageNotification) {
        C4MI c4miA00;
        if (!((C2AO) this.A0H.get()).A09()) {
            return C0RG.A0j;
        }
        C879747x c879747x = (C879747x) this.A0D.get();
        String str = pageMessageNotification.A02;
        C24750yX.A0G(fbUserSession, 0);
        C879747x.A01(c879747x);
        synchronized (c879747x.A04) {
            c4miA00 = C879747x.A00(c879747x, str);
        }
        if (c4miA00.A02 || c4miA00.A06 || c4miA00.A05 || c4miA00.A04 || c4miA00.A01) {
            return C0RG.A0N;
        }
        c4miA00.A05();
        String str2 = pageMessageNotification.A0A;
        if (Platform.stringIsNullOrEmpty(str2)) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            arrayListA0t.add(UserKey.A01(pageMessageNotification.A08));
            ((Executor) this.A03.get()).execute(new RVI(context, fbUserSession, pageMessageNotification, this, arrayListA0t));
        } else {
            C2CD c2cdA01 = C2CD.A01(str2);
            if (c2cdA01 == null) {
                A00(context, null, fbUserSession, pageMessageNotification, this);
                return C0RG.A01;
            }
            ((C2DT) this.A04.get()).A09(c2cdA01, A0J).DDv(new AbstractC37843Hyi() { // from class: X.4QA
                @Override // p000X.C4JS
                public void A04(C4AG c4ag) throws Resources.NotFoundException {
                    C90774Ll c90774Ll = this;
                    C90774Ll.A00(context, null, fbUserSession, pageMessageNotification, c90774Ll);
                }

                @Override // p000X.AbstractC37843Hyi
                public void A05(Bitmap bitmap) throws Resources.NotFoundException {
                    C90774Ll c90774Ll = this;
                    C90774Ll.A00(context, bitmap, fbUserSession, pageMessageNotification, c90774Ll);
                }
            }, C1E5.A01);
        }
        return C0RG.A0Y;
    }
}
