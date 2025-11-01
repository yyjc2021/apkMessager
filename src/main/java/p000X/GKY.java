package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.notify.MessengerStoriesFailedToUploadNotification;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GKY {
    public Context A00;
    public FbUserSession A01;
    public C1GO A02;
    public C48J A03;
    public NetChecker A04;
    public C05E A05;
    public C17980lP A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C36611i3 A0A;
    public C101054ni A0B;
    public C868442g A0C;
    public C45E A0D;
    public HOL A0E;
    public Set A0F;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r6v0 X.GKY) */
    public static synchronized void A00(Message message, GKY gky, C28051Cd c28051Cd, Integer num) {
        synchronized (gky) {
            if (gky.A0F.add(message.A1q)) {
                ((ScheduledExecutorService) gky.A08.get()).schedule(new RunnableC36093HEj(message, gky, c28051Cd, num), 10000L, TimeUnit.MILLISECONDS);
            }
        }
    }

    public static boolean A01(GKY gky, C28051Cd c28051Cd) {
        long jCurrentTimeMillis = System.currentTimeMillis() - C18N.A0Q(gky.A07).AxM(c28051Cd, 0L);
        return jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 3600000;
    }

    public synchronized void A02(final Message message) {
        if (this.A0C.A02(this.A01, message.A0V)) {
            String str = message.A1q;
            if (str != null && this.A0F.add(str)) {
                ((ScheduledExecutorService) this.A08.get()).schedule(new Runnable() { // from class: X.HCw
                    public static final String __redex_internal_original_name = "SendFailureNotifier$$ExternalSyntheticLambda0";

                    @Override // java.lang.Runnable
                    public final void run() {
                        Uri uri;
                        String string;
                        GKY gky = this;
                        Message message2 = message;
                        gky.A09.get();
                        if (C18N.A1X(C1CO.A05(gky.A01), 72341422656985992L)) {
                            String str2 = message2.A1q;
                            if (str2 == null) {
                                C18960nH.A0F("SendFailureNotifier", "offlineThreadingId is null");
                                return;
                            }
                            C4GG it = message2.A18.iterator();
                            MediaResource mediaResourceA0q = it.hasNext() ? AbstractC93734aB.A0q(it) : null;
                            String str3 = "";
                            if (mediaResourceA0q != null && (((uri = mediaResourceA0q.A0F) != null || (mediaResourceA0q.A0R == C5VO.A0G && (uri = mediaResourceA0q.A0G) != null)) && (string = uri.toString()) != null)) {
                                str3 = string;
                            }
                            MessengerStoriesFailedToUploadNotification messengerStoriesFailedToUploadNotification = new MessengerStoriesFailedToUploadNotification(EnumC83273tb.A31, null);
                            messengerStoriesFailedToUploadNotification.A00 = str2;
                            messengerStoriesFailedToUploadNotification.A02 = "";
                            messengerStoriesFailedToUploadNotification.A01 = str3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            gky.A0D.Bml(gky.A01, messengerStoriesFailedToUploadNotification);
                        }
                    }
                }, 10000L, TimeUnit.MILLISECONDS);
            }
        } else {
            this.A03.execute(new RunnableC36055HCx(message, this));
        }
    }
}
