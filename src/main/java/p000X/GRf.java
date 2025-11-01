package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat$MessagingStyle;
import androidx.core.graphics.drawable.IconCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.notify.CommunityMessagingNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatMentionsAndRepliesNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityChatNotification;
import com.facebook.messaging.communitymessaging.notify.MessengerCommunityDirectInviteNotification;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class GRf {
    public C1Ae A00;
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
    public C1ZI A0C;

    /* JADX WARN: Removed duplicated region for block: B:54:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final NotificationCompat$MessagingStyle A00(C125715vs c125715vs, C125715vs c125715vs2, CommunityMessagingNotification communityMessagingNotification, String str, String str2, String str3, int i) {
        MessengerCommunityChatNotification messengerCommunityChatNotification;
        Message message;
        String str4;
        List listA0u;
        NotificationCompat$MessagingStyle notificationCompat$MessagingStyle;
        AbstractC22360AkL.A1O(str2, str3);
        if (c125715vs2 == null) {
            c125715vs2 = c125715vs;
        }
        NotificationCompat$MessagingStyle notificationCompat$MessagingStyle2 = new NotificationCompat$MessagingStyle(c125715vs2);
        boolean zA03 = A03(communityMessagingNotification);
        if (zA03) {
            StatusBarNotification statusBarNotificationA00 = ((C5RK) C273418w.A0D(this.A0B)).A00(str, i);
            if (statusBarNotificationA00 != null) {
                ENQ enqA03 = ENQ.A03(statusBarNotificationA00.getNotification());
                if (!(enqA03 instanceof NotificationCompat$MessagingStyle) || (notificationCompat$MessagingStyle = (NotificationCompat$MessagingStyle) enqA03) == null) {
                    listA0u = C17700kr.A00;
                } else {
                    List list = notificationCompat$MessagingStyle.A03;
                    C24750yX.A0C(list);
                    listA0u = AbstractC12100Xa.A0u(list, 24);
                }
                Iterator it = listA0u.iterator();
                while (it.hasNext()) {
                    notificationCompat$MessagingStyle2.A0A((C63O) it.next());
                }
            }
        }
        C63O c63o = new C63O(c125715vs, str3, C273418w.A00(this.A02));
        if ((communityMessagingNotification instanceof MessengerCommunityChatNotification) && (messengerCommunityChatNotification = (MessengerCommunityChatNotification) communityMessagingNotification) != null && (message = messengerCommunityChatNotification.A01) != null && (str4 = message.A1f) != null && str4.length() != 0 && zA03) {
            C273418w.A0G(this.A0A);
            c63o.A01.putString("msgId", str4);
        }
        notificationCompat$MessagingStyle2.A01 = str2;
        notificationCompat$MessagingStyle2.A0A(c63o);
        if (zA03) {
            notificationCompat$MessagingStyle2.A00 = AnonymousClass001.A0K();
        }
        return notificationCompat$MessagingStyle2;
    }

    public static final CommunityMessagingLoggerModel A01(CommunityMessagingNotification communityMessagingNotification, String str, Map map) {
        String strA06 = communityMessagingNotification.A06();
        String strA08 = communityMessagingNotification.A08();
        ThreadKey threadKeyA04 = communityMessagingNotification.A04();
        return new CommunityMessagingLoggerModel(null, null, strA06, strA08, threadKeyA04 != null ? C18O.A0g(threadKeyA04) : null, null, str, "messenger", "thread_open", null, null, map);
    }

    public static final CommunityMessagingLoggerModel A02(CommunityMessagingNotification communityMessagingNotification, Map map) {
        String strA06 = communityMessagingNotification.A06();
        String strA08 = communityMessagingNotification.A08();
        ThreadKey threadKeyA04 = communityMessagingNotification.A04();
        return new CommunityMessagingLoggerModel(null, null, strA06, strA08, threadKeyA04 != null ? C18O.A0g(threadKeyA04) : null, null, "notification", "messenger", C18M.A00(342), null, null, map);
    }

    public static final boolean A03(CommunityMessagingNotification communityMessagingNotification) {
        return (communityMessagingNotification instanceof MessengerCommunityChatNotification) && ((MessengerCommunityChatNotification) communityMessagingNotification).A02 == C2A9.A0N;
    }

    public final Bitmap A04(Bitmap bitmap) {
        if (bitmap == null && (bitmap = ((C876846i) C273418w.A0D(this.A09)).A03(EnumC34131dQ.A52, EnumC45771zl.SIZE_32)) == null) {
            return null;
        }
        C273418w.A0G(this.A09);
        CallerContext callerContext = C876846i.A0M;
        return bitmap.copy(bitmap.getConfig(), bitmap.isMutable());
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x008e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x018d A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(Context context, Bitmap bitmap, FbUserSession fbUserSession, CommunityMessagingNotification communityMessagingNotification, String str, Function1 function1, int i) throws Resources.NotFoundException {
        String strA0G;
        String strA0G2;
        String str2;
        C125715vs c125715vs;
        C125715vs c125715vs2;
        String strA0A;
        GRf gRf;
        CommunityMessagingNotification communityMessagingNotification2;
        String str3;
        String str4;
        boolean z;
        boolean z2;
        String strA0A2;
        String str5;
        boolean z3;
        Map mapA0E;
        String strA0r;
        Bitmap bitmap2;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC93764aE.A0k(1, context, str, communityMessagingNotification);
        C5V0 c5v0A02 = ((C100474md) C273418w.A0D(this.A05)).A02(context, fbUserSession, communityMessagingNotification, i);
        String strA0E = communityMessagingNotification.A0E();
        if (strA0E == null || strA0E.length() == 0) {
            strA0G = communityMessagingNotification.A0G();
            strA0G2 = strA0G;
        } else {
            strA0G2 = communityMessagingNotification.A0G();
            strA0G = AbstractC10760Rg.A0k(strA0E, " \u00b7 ", strA0G2);
        }
        String strA0B = communityMessagingNotification.A0B();
        Locale locale = Locale.US;
        C24750yX.A0D(locale);
        String upperCase = strA0B.toUpperCase(locale);
        C24750yX.A0C(upperCase);
        switch (EnumC83273tb.A00(upperCase).ordinal()) {
            case 51:
                if (communityMessagingNotification instanceof MessengerCommunityChatNotification) {
                    MessengerCommunityChatNotification messengerCommunityChatNotification = (MessengerCommunityChatNotification) communityMessagingNotification;
                    if (messengerCommunityChatNotification.A02 == C2A9.A04 && (str2 = messengerCommunityChatNotification.A07) != null && str2.length() != 0) {
                        c5v0A02.A0K(strA0G);
                        c5v0A02.A0J(communityMessagingNotification.A0A());
                    } else if (bitmap != null) {
                        String upperCase2 = communityMessagingNotification.A0B().toUpperCase(locale);
                        C24750yX.A0C(upperCase2);
                        EnumC83273tb enumC83273tbA00 = EnumC83273tb.A00(upperCase2);
                        if ((communityMessagingNotification instanceof MessengerCommunityChatNotification) && enumC83273tbA00 == EnumC83273tb.A20) {
                            MessengerCommunityChatNotification messengerCommunityChatNotification2 = (MessengerCommunityChatNotification) communityMessagingNotification;
                            if (!messengerCommunityChatNotification2.A0I) {
                                C2A9 c2a9 = messengerCommunityChatNotification2.A02;
                                z = true;
                                if (c2a9 == C2A9.A04) {
                                }
                                if (communityMessagingNotification instanceof MessengerCommunityChatMentionsAndRepliesNotification) {
                                    z2 = false;
                                    if (z) {
                                    }
                                }
                            }
                        } else {
                            z = false;
                            if ((communityMessagingNotification instanceof MessengerCommunityChatMentionsAndRepliesNotification) || enumC83273tbA00 != EnumC83273tb.A28) {
                                z2 = false;
                                if (z || z2) {
                                    strA0A2 = communityMessagingNotification.A0A();
                                    if (AbstractC18130li.A0V(strA0A2, ":", false) || C24750yX.areEqual(AbstractC93744aC.A0r(C18N.A0w(AbstractC18130li.A0N(strA0A2, new String[]{":"}, 2), 0)), "")) {
                                        if (communityMessagingNotification.A09() != null && bitmap != null) {
                                            c125715vs = null;
                                            c125715vs2 = new C125715vs(IconCompat.A01(bitmap), AbstractC10760Rg.A0M(strA0G, ' '), null, null, false, false);
                                            strA0A = communityMessagingNotification.A0A();
                                            gRf = this;
                                            communityMessagingNotification2 = communityMessagingNotification;
                                            str3 = str;
                                            str4 = strA0G2;
                                        }
                                        c5v0A02.A0K(strA0G);
                                        c5v0A02.A0J(communityMessagingNotification.A0A());
                                    } else {
                                        List listA0N = AbstractC18130li.A0N(communityMessagingNotification.A0A(), new String[]{":"}, 2);
                                        String strA0w = C18N.A0w(listA0N, 0);
                                        String strA0w2 = C18N.A0w(listA0N, 1);
                                        boolean zA03 = A03(communityMessagingNotification);
                                        String strA0D = communityMessagingNotification.A0D();
                                        if (zA03) {
                                            User user = (User) AbstractC93744aC.A0f(this.A00, 66265);
                                            if (user == null || (str5 = user.A17) == null) {
                                                str5 = ((FbUserSessionImpl) fbUserSession).A00;
                                            }
                                        } else {
                                            str5 = null;
                                        }
                                        if (strA0D == null || strA0D.length() == 0) {
                                            z3 = false;
                                            if (!C18N.A1X(C273418w.A09(this.A06), 36322667272162585L)) {
                                                boolean z4 = C24750yX.areEqual(strA0D, str5);
                                                if (zA03) {
                                                    List listA1F = AbstractC16250gj.A1F(strA0D);
                                                    ArrayList arrayListA1S = AnonymousClass177.A1S(listA1F);
                                                    Iterator it = listA1F.iterator();
                                                    while (it.hasNext()) {
                                                        arrayListA1S.add(C18N.A0a(AnonymousClass001.A0h(it)));
                                                    }
                                                    SettableFuture settableFutureA0f = C18N.A0f();
                                                    ((C876846i) C273418w.A0D(this.A09)).A0B(new GoO(context, this, settableFutureA0f), arrayListA1S, true);
                                                    Object obj = C17700kr.A00;
                                                    try {
                                                        obj = settableFutureA0f.get(3000L, TimeUnit.MILLISECONDS);
                                                    } catch (InterruptedException | RuntimeException | ExecutionException | TimeoutException e) {
                                                        C18960nH.A0R("CommunityMessagingNotificationUtil", e, AbstractC93724aA.A00(660));
                                                        AbstractC93744aC.A0K(this.A03).A0M(communityMessagingNotification, AbstractC93724aA.A00(1399), e.getMessage());
                                                        this.A0C.Bet("notif_processing", AbstractC10760Rg.A1C(AbstractC93724aA.A00(728), e));
                                                    }
                                                    ArrayList arrayListA1S2 = AnonymousClass177.A1S(listA1F);
                                                    int i2 = 0;
                                                    for (Object obj2 : listA1F) {
                                                        int i3 = i2 + 1;
                                                        if (i2 < 0) {
                                                            AbstractC16250gj.A1L();
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        List list = (List) obj;
                                                        IconCompat iconCompatA01 = null;
                                                        if (i2 < list.size() && (bitmap2 = (Bitmap) list.get(i2)) != null) {
                                                            iconCompatA01 = IconCompat.A01(bitmap2);
                                                        }
                                                        AbstractC22356AkH.A1V(obj2, iconCompatA01, arrayListA1S2);
                                                        i2 = i3;
                                                    }
                                                    mapA0E = C05A.A08(arrayListA1S2);
                                                } else {
                                                    mapA0E = C05A.A0E();
                                                }
                                                if (z4) {
                                                    strA0r = context.getString(2132020326);
                                                } else {
                                                    strA0r = AbstractC93744aC.A0r(strA0w);
                                                    if (strA0r == null || strA0r.length() == 0) {
                                                        strA0r = C18N.A0t(context, 2132020327);
                                                    }
                                                }
                                                C24750yX.A0F(strA0r);
                                                String str6 = z3 ? strA0D : null;
                                                IconCompat iconCompat = (IconCompat) mapA0E.get(strA0D);
                                                c125715vs2 = new C125715vs(iconCompat != null ? iconCompat : null, strA0r, str6, null, false, false);
                                                if (str5 != null) {
                                                    String strA0z = AbstractC22353AkE.A0z((User) AbstractC93744aC.A0f(this.A00, 66265));
                                                    C273418w.A0G(this.A06);
                                                    if (C1CO.A0C(36322667272162585L) || strA0z == null || AbstractC18130li.A0Q(strA0z)) {
                                                        strA0z = C18N.A0t(context, 2132020326);
                                                    }
                                                    IconCompat iconCompat2 = (IconCompat) mapA0E.get(str5);
                                                    c125715vs = new C125715vs(iconCompat2 != null ? iconCompat2 : null, strA0z, str5, null, false, false);
                                                } else {
                                                    c125715vs = null;
                                                }
                                                strA0A = AbstractC93744aC.A0r(strA0w2);
                                                gRf = this;
                                                communityMessagingNotification2 = communityMessagingNotification;
                                                str3 = str;
                                                str4 = strA0G;
                                            }
                                        } else {
                                            z3 = true;
                                            if (!zA03) {
                                            }
                                            if (!C18N.A1X(C273418w.A09(this.A06), 36322667272162585L)) {
                                            }
                                        }
                                    }
                                    c5v0A02.A0I(gRf.A00(c125715vs2, c125715vs, communityMessagingNotification2, str3, str4, strA0A, i));
                                }
                            } else {
                                z2 = true;
                                if (!((MessengerCommunityChatMentionsAndRepliesNotification) communityMessagingNotification).A0D) {
                                }
                                if (z) {
                                    strA0A2 = communityMessagingNotification.A0A();
                                    if (AbstractC18130li.A0V(strA0A2, ":", false)) {
                                        if (communityMessagingNotification.A09() != null) {
                                            c125715vs = null;
                                            c125715vs2 = new C125715vs(IconCompat.A01(bitmap), AbstractC10760Rg.A0M(strA0G, ' '), null, null, false, false);
                                            strA0A = communityMessagingNotification.A0A();
                                            gRf = this;
                                            communityMessagingNotification2 = communityMessagingNotification;
                                            str3 = str;
                                            str4 = strA0G2;
                                            c5v0A02.A0I(gRf.A00(c125715vs2, c125715vs, communityMessagingNotification2, str3, str4, strA0A, i));
                                        }
                                        c5v0A02.A0K(strA0G);
                                        c5v0A02.A0J(communityMessagingNotification.A0A());
                                    }
                                }
                            }
                        }
                    }
                }
                C1518078k.A04(c5v0A02, this.A08);
                c5v0A02.A0M(true);
                c5v0A02.A0h = communityMessagingNotification.A0H();
                c5v0A02.A09(C273418w.A00(this.A02));
                c5v0A02.A0g = true;
                function1.invoke(c5v0A02);
                return;
            case 58:
                if (!(communityMessagingNotification instanceof MessengerCommunityDirectInviteNotification) || !((MessengerCommunityDirectInviteNotification) communityMessagingNotification).A08) {
                }
                C1518078k.A04(c5v0A02, this.A08);
                c5v0A02.A0M(true);
                c5v0A02.A0h = communityMessagingNotification.A0H();
                c5v0A02.A09(C273418w.A00(this.A02));
                c5v0A02.A0g = true;
                function1.invoke(c5v0A02);
                return;
            case 59:
            case 69:
            case 82:
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean A06(ThreadKey threadKey) {
        if (threadKey == null) {
            return false;
        }
        Activity activityA0C = ((C1GO) C273418w.A0D(this.A01)).A0C();
        while (activityA0C != 0 && activityA0C.isChild()) {
            activityA0C = activityA0C.getParent();
        }
        return (activityA0C instanceof C4CF) && Objects.equal(((C4CF) activityA0C).Ai0(), threadKey);
    }
}
