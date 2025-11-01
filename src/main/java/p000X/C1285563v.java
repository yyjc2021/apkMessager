package p000X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.os.PersistableBundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.NewMessageNotification;
import java.util.ArrayList;

/* renamed from: X.63v */
/* loaded from: classes4.dex */
public final class C1285563v {
    public final C273418w A01;
    public final C273418w A05;
    public final Context A07;
    public final C273418w A06 = C273518x.A00(98380);
    public final C273418w A00 = C273518x.A00(98381);
    public final C273418w A03 = C273518x.A00(66011);
    public final C273418w A02 = C273518x.A00(68123);
    public final C273418w A04 = C273518x.A00(66069);

    public C1285563v() {
        Context contextA0D = C18N.A0D();
        this.A07 = contextA0D;
        this.A05 = C27791Ba.A00(contextA0D, 131210);
        this.A01 = AbstractC93754aD.A0Q(98378);
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C63y A00(Context context, Bitmap bitmap, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        NotificationChannel notificationChannel;
        C24750yX.A0G(context, 1);
        ThreadKey threadKey = threadSummary.A0i;
        C24750yX.A0C(threadKey);
        C63y c63yA01 = A01(threadKey);
        if (c63yA01 != null) {
            return c63yA01;
        }
        if (threadSummary.A2L && threadSummary.A1Z != null) {
            ThreadKey threadKeyA00 = C2P5.A00(threadSummary, Long.parseLong(((FbUserSessionImpl) C273418w.A05(this.A03)).A02));
            if (threadKeyA00 != null) {
                C63y c63yA012 = A01(threadKeyA00);
                NotificationChannel notificationChannelA0D = ((C40341pU) C273418w.A0D(this.A04)).A0D(((C78753lI) C273418w.A0D(this.A02)).A05(NewMessageNotification.A0O.A00(threadKeyA00)));
                if (notificationChannelA0D != null && notificationChannelA0D.getId() != null) {
                    String id = notificationChannelA0D.getId();
                    C24750yX.A0C(id);
                    if (id.length() != 0 && (notificationChannel = ((NotificationManager) C273418w.A0D(this.A05)).getNotificationChannel(notificationChannelA0D.getId(), AbstractC10760Rg.A0Z("thread_shortcut_", threadKeyA00.A0z()))) != null && !C24750yX.areEqual(notificationChannelA0D.getId(), notificationChannel.getId())) {
                        if (c63yA012 == null) {
                            c63yA012 = ((C63w) C273418w.A0D(this.A00)).A04(context, bitmap, threadKeyA00, ((C1285463t) C273418w.A0D(this.A01)).A00(fbUserSession, threadSummary));
                        }
                        C63w c63w = (C63w) C273418w.A0D(this.A00);
                        String id2 = c63yA012.A02.getId();
                        C24750yX.A0C(id2);
                        C63y c63yA02 = C63w.A02(context, bitmap, fbUserSession, c63w, threadSummary, id2);
                        try {
                            ((ShortcutManager) C273418w.A0D(this.A06)).pushDynamicShortcut(c63yA02.A02);
                            return c63yA02;
                        } catch (SecurityException e) {
                            C18960nH.A0H("BubbleShortcutFinder", "Prevent crash caused by Parallel Apps - T90299451", e);
                        }
                    }
                } else if (c63yA012 != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    arrayListA0t.add(c63yA012.A02.getId());
                    ((ShortcutManager) C273418w.A0D(this.A06)).removeDynamicShortcuts(arrayListA0t);
                }
            } else {
                C18960nH.A0E("BubbleShortcutFinder", "failed to create openThreadKey with cutoverOpenThreadId");
            }
        }
        C63y c63yA022 = C63w.A02(context, bitmap, fbUserSession, (C63w) C273418w.A0D(this.A00), threadSummary, AbstractC10760Rg.A0Z("thread_shortcut_", threadKey.A0z()));
        try {
            ((ShortcutManager) C273418w.A0D(this.A06)).pushDynamicShortcut(c63yA022.A02);
            return c63yA022;
        } catch (SecurityException e2) {
            C18960nH.A0H("BubbleShortcutFinder", "Prevent crash caused by Parallel Apps - T90299451", e2);
            return null;
        }
    }

    public final C63y A01(ThreadKey threadKey) {
        String strA0Z = AbstractC10760Rg.A0Z("thread_shortcut_", threadKey.A0z());
        try {
            for (ShortcutInfo shortcutInfo : ((ShortcutManager) C273418w.A0D(this.A06)).getDynamicShortcuts()) {
                if (C24750yX.areEqual(strA0Z, shortcutInfo.getId())) {
                    C273418w.A0G(this.A00);
                    PersistableBundle extras = shortcutInfo.getExtras();
                    return new C63y(null, shortcutInfo, threadKey, null, extras == null ? 0 : extras.getInt("EXTRA_IMAGE_HASH"));
                }
            }
            return null;
        } catch (RuntimeException e) {
            C18960nH.A0H("BubbleShortcutFinder", "getActiveNotifications failed", e);
            return null;
        }
    }
}
