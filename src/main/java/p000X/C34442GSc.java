package p000X;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Person;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.service.notification.StatusBarNotification;
import androidx.core.app.NotificationCompat$MessagingStyle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.bubbles.settings.BubblesSettingsManager;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.GSc */
/* loaded from: classes7.dex */
public final class C34442GSc {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final Context A0F;
    public final C1Ae A0G;

    public C34442GSc(C1Ae c1Ae) {
        this.A0G = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A0E = C273318u.A03(interfaceC76673fl, 65552);
        this.A09 = C273318u.A03(interfaceC76673fl, 67054);
        Context contextA09 = ECI.A09(interfaceC76673fl);
        this.A0F = contextA09;
        this.A0A = C27791Ba.A00(contextA09, 131210);
        this.A0C = C273518x.A00(98380);
        this.A01 = C273518x.A00(98381);
        this.A02 = C273518x.A00(98382);
        this.A07 = C273518x.A00(32937);
        this.A04 = C273518x.A00(68123);
        this.A00 = C273518x.A00(100506);
        this.A0D = C273518x.A00(100507);
        this.A03 = C273518x.A00(98885);
        this.A0B = C273318u.A03(interfaceC76673fl, 99300);
        this.A08 = C273518x.A00(66069);
        this.A06 = C273518x.A00(81983);
        this.A05 = C273518x.A00(100476);
    }

    private final NotificationChannel A00(ThreadKey threadKey) {
        return ((C40341pU) C273418w.A0D(this.A08)).A0D(((C78753lI) C273418w.A0D(this.A04)).A05(NewMessageNotification.A0O.A00(threadKey)));
    }

    public final SettableFuture A02(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) throws Resources.NotFoundException {
        SettableFuture settableFutureA0f = C18N.A0f();
        Context applicationContext = context.getApplicationContext();
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C876846i c876846i = (C876846i) C273418w.A0D(this.A07);
        C876846i.A02(fbUserSession, null, threadSummary.A0i, threadSummary, new GoH(applicationContext, fbUserSession, this, threadSummary, interfaceC90164IoA08, settableFutureA0f), c876846i);
        return settableFutureA0f;
    }

    private final void A03(Context context, StatusBarNotification statusBarNotification) {
        int id = statusBarNotification.getId();
        String tag = statusBarNotification.getTag();
        C24750yX.A0C(tag);
        Notification notification = statusBarNotification.getNotification();
        C24750yX.A0C(notification);
        C273418w.A0G(this.A00);
        Notification notification2 = statusBarNotification.getNotification();
        C24750yX.A0C(notification2);
        Notification notificationBuild = Notification.Builder.recoverBuilder(context, notification).setBubbleMetadata(GS3.A00(notification2)).setOnlyAlertOnce(true).build();
        C24750yX.A0C(notificationBuild);
        ECH.A0P(this.A09).A08(notificationBuild, null, tag, id);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ boolean A04(Context context, Bitmap bitmap, FbUserSession fbUserSession, C34442GSc c34442GSc, ThreadSummary threadSummary) throws PackageManager.NameNotFoundException {
        NotificationChannel notificationChannelA00;
        boolean z;
        C63y c63yA02;
        String id;
        String id2;
        NotificationChannel notificationChannelA002;
        String id3;
        NotificationChannel notificationChannel;
        C24750yX.A0G(fbUserSession, 0);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        boolean z2 = threadSummary.A2L;
        if (!z2 || threadSummary.A1Z == null) {
            if (!c34442GSc.A09(threadKeyA0b)) {
                return false;
            }
            notificationChannelA00 = c34442GSc.A00(threadKeyA0b);
            if (notificationChannelA00 != null || (id2 = notificationChannelA00.getId()) == null) {
                z = false;
                Preconditions.checkArgument(z, "Notification Channel should not be null because it was previously checked by canThreadBeOpenedAsBubble", new Object[0]);
                if (!z2 || threadSummary.A1Z == null) {
                    C63w c63w = (C63w) C273418w.A0D(c34442GSc.A01);
                    C24750yX.A0G(context, 1);
                    c63yA02 = C63w.A02(context, bitmap, fbUserSession, c63w, threadSummary, AbstractC10760Rg.A0Z("thread_shortcut_", threadKeyA0b.A0z()));
                    ((ShortcutManager) C273418w.A0D(c34442GSc.A0C)).pushDynamicShortcut(c63yA02.A02);
                } else {
                    c63yA02 = ((C1285563v) C273418w.A0D(c34442GSc.A02)).A00(context, bitmap, fbUserSession, threadSummary);
                    if (c63yA02 == null) {
                        return false;
                    }
                }
                if (notificationChannelA00 != null || (id = notificationChannelA00.getId()) == null) {
                    throw AnonymousClass001.A0P("Notification Channel ID is null or empty");
                }
                GS3 gs3 = (GS3) C273418w.A0D(c34442GSc.A00);
                C24750yX.A0G(context, 1);
                GB6 gb6A03 = GS3.A03(context, bitmap, fbUserSession, gs3, c63yA02);
                if (gb6A03 != null) {
                    int i = gb6A03.A02 | 1;
                    gb6A03.A02 = i;
                    gb6A03.A02 = i | 2;
                    C5VF c5vfA00 = gb6A03.A00();
                    Person personA03 = c63yA02.A01;
                    if (personA03 == null) {
                        personA03 = ((C63w) C273418w.A0D(c34442GSc.A01)).A03(context, bitmap, fbUserSession, threadSummary);
                    }
                    C125715vs c125715vsA01 = AbstractC125775vy.A01(personA03);
                    C1518078k c1518078k = new C1518078k(context, id);
                    c1518078k.A08(((C78773lK) C273418w.A0D(c34442GSc.A06)).A01());
                    NotificationCompat$MessagingStyle notificationCompat$MessagingStyle = new NotificationCompat$MessagingStyle(c125715vsA01);
                    notificationCompat$MessagingStyle.A01 = c125715vsA01.A01;
                    ThreadKey threadKey = c63yA02.A03;
                    if (!threadKey.A1L()) {
                        boolean z3 = threadKey.A1P();
                        notificationCompat$MessagingStyle.A00 = Boolean.valueOf(z3);
                        c1518078k.A0I(notificationCompat$MessagingStyle);
                        c1518078k.A0U = c63yA02.A02.getId();
                        c1518078k.A0H = c5vfA00;
                        Notification notificationA06 = c1518078k.A06();
                        if (notificationA06 != null) {
                            ECH.A0P(c34442GSc.A09).A08(notificationA06, null, threadKeyA0b.A0z(), NewMessageNotification.A0O.A00(threadKeyA0b));
                            threadKeyA0b.A0z();
                            return true;
                        }
                    }
                }
            } else {
                z = true;
                if (id2.length() == 0) {
                }
                Preconditions.checkArgument(z, "Notification Channel should not be null because it was previously checked by canThreadBeOpenedAsBubble", new Object[0]);
                if (z2) {
                    C63w c63w2 = (C63w) C273418w.A0D(c34442GSc.A01);
                    C24750yX.A0G(context, 1);
                    c63yA02 = C63w.A02(context, bitmap, fbUserSession, c63w2, threadSummary, AbstractC10760Rg.A0Z("thread_shortcut_", threadKeyA0b.A0z()));
                    ((ShortcutManager) C273418w.A0D(c34442GSc.A0C)).pushDynamicShortcut(c63yA02.A02);
                    if (notificationChannelA00 != null) {
                    }
                    throw AnonymousClass001.A0P("Notification Channel ID is null or empty");
                }
            }
        } else if (((BubblesSettingsManager) C273418w.A0D(c34442GSc.A03)).A00() == 0) {
            threadKeyA0b.A0z();
        } else {
            ThreadKey threadKeyA00 = C2P5.A00(threadSummary, AbstractC76803hP.A01(fbUserSession));
            if (threadKeyA00 == null || (!((C113995Wk) C273418w.A0D(c34442GSc.A0D)).A03(threadKeyA00) && ((notificationChannelA002 = c34442GSc.A00(threadKeyA00)) == null || (id3 = notificationChannelA002.getId()) == null || id3.length() == 0 || (notificationChannel = ((NotificationManager) C273418w.A0D(c34442GSc.A0A)).getNotificationChannel(notificationChannelA002.getId(), AbstractC10760Rg.A0Z("thread_shortcut_", threadKeyA00.A0z()))) == null || C24750yX.areEqual(notificationChannelA002.getId(), notificationChannel.getId()) || !notificationChannel.canBubble()))) {
            }
            notificationChannelA00 = c34442GSc.A00(threadKeyA0b);
            if (notificationChannelA00 != null) {
                z = false;
                Preconditions.checkArgument(z, "Notification Channel should not be null because it was previously checked by canThreadBeOpenedAsBubble", new Object[0]);
                if (z2) {
                }
            }
        }
        return false;
    }

    public final ListenableFuture A05(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C24750yX.A0G(fbUserSession, 0);
        if (ThreadKey.A0k(threadKey)) {
            threadKey = C2PZ.A00(threadKey);
        }
        StatusBarNotification statusBarNotificationA00 = ((C113995Wk) C273418w.A0D(this.A0D)).A00(threadKey);
        if (statusBarNotificationA00 != null) {
            A03(context, statusBarNotificationA00);
            return AbstractC76803hP.A0E(true);
        }
        Context applicationContext = context.getApplicationContext();
        C113085Ry c113085RyA02 = ((C5Rw) C273418w.A0D(this.A0B)).A02(threadKey);
        c113085RyA02.A02 = true;
        c113085RyA02.A01 = CallerContext.A0B("BubblesPresenter");
        C4E6 c4e6A03 = C4E6.A03(c113085RyA02.A00());
        C24750yX.A0C(c4e6A03);
        EL1 el1 = new EL1(new C22732Aqe(9, fbUserSession, this, applicationContext), 3);
        C26G c26g = C26G.A01;
        C2AC c2acA00 = C2AA.A00(el1, c4e6A03, c26g);
        EL1 el12 = new EL1(HKM.A00, 3);
        FJ1 fj1 = new FJ1();
        fj1.A00 = c2acA00;
        fj1.A01 = Throwable.class;
        fj1.A02 = el12;
        c2acA00.addListener(fj1, new C2AE(fj1, c26g));
        return fj1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0063, code lost:
    
        if (r1 != null) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture A06(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0G(fbUserSession, 0);
        boolean zA1Z = AbstractC22357AkI.A1Z(threadSummary);
        ThreadKey threadKeyA00 = threadSummary.A0i;
        C24750yX.A0C(threadKeyA00);
        if (ThreadKey.A0k(threadKeyA00)) {
            threadKeyA00 = C2PZ.A00(threadKeyA00);
            C2MQ c2mqA0n = ECF.A0n(threadSummary);
            c2mqA0n.A02(threadKeyA00);
            threadSummary = ECF.A0q(c2mqA0n);
        }
        C0M4 c0m4 = this.A0D.A00;
        StatusBarNotification statusBarNotificationA00 = ((C113995Wk) c0m4.get()).A00(threadKeyA00);
        ((C5RE) C273418w.A0D(this.A05)).A00(fbUserSession, null, "tryOpenThreadAsBubble", null, null, threadKeyA00.toString());
        if (statusBarNotificationA00 == null) {
            if (threadSummary.A2L && threadSummary.A1Z != null) {
                ThreadKey threadKeyA002 = C2P5.A00(threadSummary, AbstractC76803hP.A01(fbUserSession));
                if (threadKeyA002 == null) {
                    throw AnonymousClass001.A0O();
                }
                statusBarNotificationA00 = ((C113995Wk) c0m4.get()).A00(threadKeyA002);
            }
            return A02(context, fbUserSession, threadSummary);
        }
        A03(context, statusBarNotificationA00);
        return AbstractC76803hP.A0E(zA1Z);
    }

    public final void A07(ThreadKey threadKey) {
        ECH.A0P(this.A09).A09(threadKey.A0z(), NewMessageNotification.A0O.A00(threadKey));
    }

    public final boolean A08(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadKey threadKey2) {
        C24750yX.A0G(context, 1);
        StatusBarNotification statusBarNotificationA00 = ((C113995Wk) C273418w.A0D(this.A0D)).A00(threadKey2);
        A07(threadKey2);
        if (statusBarNotificationA00 == null) {
            return false;
        }
        int iA00 = NewMessageNotification.A0O.A00(threadKey);
        String strA14 = AbstractC93734aB.A14(threadKey);
        Notification notification = statusBarNotificationA00.getNotification();
        C24750yX.A0C(notification);
        GS3 gs3 = (GS3) C273418w.A0D(this.A00);
        Notification notification2 = statusBarNotificationA00.getNotification();
        C24750yX.A0C(notification2);
        Notification notificationBuild = Notification.Builder.recoverBuilder(context, notification).setBubbleMetadata(gs3.A04(notification2, context, fbUserSession, threadKey)).setOnlyAlertOnce(true).build();
        C24750yX.A0C(notificationBuild);
        ECH.A0P(this.A09).A08(notificationBuild, null, strA14, iA00);
        return true;
    }

    public final boolean A09(ThreadKey threadKey) {
        String id;
        int iA00 = ((BubblesSettingsManager) C273418w.A0D(this.A03)).A00();
        if (iA00 != 0) {
            if (!((C113995Wk) C273418w.A0D(this.A0D)).A03(threadKey)) {
                FbUserSession fbUserSession = C19p.A07;
                AbstractC93754aD.A1E(this.A0E);
                NotificationChannel notificationChannelA00 = A00(threadKey);
                if (notificationChannelA00 == null || (id = notificationChannelA00.getId()) == null || id.length() == 0) {
                    C18960nH.A0O("BubblesPresenter", "Thread %s cannot be opened as bubble because notification channel couldn't be found.", threadKey.A0z());
                    return false;
                }
                NotificationManager notificationManager = (NotificationManager) C273418w.A0D(this.A0A);
                String id2 = notificationChannelA00.getId();
                C24750yX.A0G(threadKey, 0);
                NotificationChannel notificationChannel = notificationManager.getNotificationChannel(id2, AbstractC10760Rg.A0Z("thread_shortcut_", threadKey.A0z()));
                if (notificationChannel != null) {
                }
            }
            threadKey.A0z();
            return true;
        }
        threadKey.A0z();
        return false;
    }
}
