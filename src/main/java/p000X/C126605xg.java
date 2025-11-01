package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.push.constants.PushProperty;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.5xg */
/* loaded from: classes4.dex */
public final class C126605xg {
    public long A00;
    public final Queue A01;
    public final long A02;
    public final C0M4 A03;
    public final C0M4 A04 = C271818c.A00(16429);

    public C126605xg() {
        C273418w c273418wA0b = AbstractC93734aB.A0b();
        this.A03 = AbstractC93744aC.A0H();
        this.A01 = new LinkedList();
        this.A00 = 0L;
        long jA0B = C18N.A0B((InterfaceC88924Cq) C273418w.A0D(c273418wA0b), 36592292434150138L);
        this.A02 = jA0B <= 0 ? 3000L : jA0B;
    }

    public void A00(final FbUserSession fbUserSession, C126595xf c126595xf) {
        final long jA0D = C18P.A0D(this.A03);
        synchronized (this) {
            Queue queue = this.A01;
            C126615xh c126615xh = new C126615xh();
            c126615xh.A01 = c126595xf;
            c126615xh.A00 = jA0D;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            queue.add(c126615xh);
            if (jA0D > this.A00 + 1000) {
                ((ScheduledExecutorService) this.A04.get()).schedule(new Runnable() { // from class: X.5xi
                    public static final String __redex_internal_original_name = "BitmapCallbackTimeoutScheduler$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str;
                        C126615xh c126615xh2;
                        C126605xg c126605xg = this;
                        long j = jA0D;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        synchronized (c126605xg) {
                            while (true) {
                                Queue queue2 = c126605xg.A01;
                                if (queue2.isEmpty() || (c126615xh2 = (C126615xh) queue2.peek()) == null || c126615xh2.A00 > 1000 + j) {
                                    break;
                                }
                                arrayListA0t.add(c126615xh2.A01);
                                queue2.remove();
                            }
                        }
                        Iterator it = arrayListA0t.iterator();
                        while (it.hasNext()) {
                            C126595xf c126595xf2 = (C126595xf) it.next();
                            synchronized (c126595xf2) {
                                if (!c126595xf2.A00) {
                                    c126595xf2.A00 = true;
                                    c126595xf2.A04.Bru();
                                    C82823sl c82823sl = c126595xf2.A02;
                                    MessagingNotification messagingNotification = c126595xf2.A03;
                                    String str2 = null;
                                    c82823sl.A0M(messagingNotification, "bitmap_callback_timeout", null);
                                    PushProperty pushProperty = messagingNotification.A03;
                                    if (pushProperty != null) {
                                        str = pushProperty.A0A;
                                        str2 = pushProperty.A0C;
                                    } else {
                                        str = null;
                                    }
                                    AbstractC93744aC.A1J(c126595xf2.A05, "Notification error (Fetching profile image bitmap time out), messageId:", str, ", notificationId:", str2);
                                }
                            }
                        }
                    }
                }, this.A02, TimeUnit.MILLISECONDS);
                this.A00 = jA0D;
            }
        }
    }
}
