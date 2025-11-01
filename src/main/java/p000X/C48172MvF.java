package p000X;

import android.app.Notification;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.facebook.messaging.notify.wantratesurvey.plugins.groups.contentprovider.GroupsNotificationContentProviderImpl;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.MvF, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48172MvF {
    public Notification A00;
    public FbUserSession A01;
    public C4H2 A02;
    public MessagingNotification A03;
    public GroupsNotificationContentProviderImpl A04;
    public C1YE A05;
    public Object A06;

    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[Catch: Exception -> 0x00a6, all -> 0x00ac, TryCatch #2 {Exception -> 0x00a6, blocks: (B:5:0x0016, B:7:0x001a, B:9:0x0020, B:23:0x0068, B:25:0x0072, B:27:0x007a, B:29:0x0080, B:31:0x0086, B:33:0x0095, B:35:0x009c, B:34:0x009a, B:10:0x0025, B:12:0x002b, B:14:0x002f, B:15:0x0034, B:21:0x0060, B:18:0x003a, B:20:0x005d, B:39:0x00a2, B:40:0x00a5), top: B:54:0x0016, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C48172MvF c48172MvF) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        ThreadKey threadKeyA04;
        Boolean boolBZU;
        if (c48172MvF.A06 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c48172MvF.A05;
            c1ye.A02(AbstractC76793hO.A00(567));
            try {
                try {
                    C4H2 c4h2 = c48172MvF.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.wantratesurvey.plugins.groups.GroupsContentProviderKillswitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC46735MNp.A00;
                        if (i2 != i || (bool = AbstractC46735MNp.A01) == null) {
                            if (AbstractC46735MNp.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.notify.wantratesurvey.groups.GroupsContentProviderKillswitch");
                                try {
                                    try {
                                        FbUserSession fbUserSessionA0K = C18P.A0K();
                                        C272118f.A01(68768);
                                        AbstractC46735MNp.A01 = C18P.A0b(C1CO.A05(fbUserSessionA0K), 2378185746131133504L);
                                        AbstractC46735MNp.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC46735MNp.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        MessagingNotification messagingNotification = c48172MvF.A03;
                        C24750yX.A0G(messagingNotification, 0);
                        if ((messagingNotification instanceof NewMessageNotification) && (threadKeyA04 = ((NewMessageNotification) messagingNotification).A04()) != null && (threadKeyA04.A1L() || threadKeyA04.A11())) {
                            Notification notification = c48172MvF.A00;
                            C24750yX.A0G(notification, 1);
                            GroupsNotificationContentProviderImpl groupsNotificationContentProviderImpl = new GroupsNotificationContentProviderImpl();
                            groupsNotificationContentProviderImpl.A00 = notification;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c48172MvF.A04 = groupsNotificationContentProviderImpl;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c48172MvF.A06 = obj;
                    }
                } catch (Exception e2) {
                    c48172MvF.A06 = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c48172MvF.A06 != C1Y5.A03;
    }
}
