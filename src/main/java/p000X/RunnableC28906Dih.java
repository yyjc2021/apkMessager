package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Handler;
import android.os.IBinder;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dih, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28906Dih implements Runnable {
    public static final String __redex_internal_original_name = "InAppNotificationController$createAndDisplay$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ WindowManager A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ ThreadSummary A05;
    public final /* synthetic */ C27355CtJ A06;
    public final /* synthetic */ MessagingNotification A07;
    public final /* synthetic */ MigColorScheme A08;
    public final /* synthetic */ C27179CqA A09;
    public final /* synthetic */ C1ZI A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ String A0C;

    public RunnableC28906Dih(Activity activity, Context context, View view, WindowManager windowManager, FbUserSession fbUserSession, ThreadSummary threadSummary, C27355CtJ c27355CtJ, MessagingNotification messagingNotification, MigColorScheme migColorScheme, C27179CqA c27179CqA, C1ZI c1zi, String str, String str2) {
        this.A06 = c27355CtJ;
        this.A01 = context;
        this.A00 = activity;
        this.A02 = view;
        this.A03 = windowManager;
        this.A0A = c1zi;
        this.A04 = fbUserSession;
        this.A08 = migColorScheme;
        this.A0C = str;
        this.A0B = str2;
        this.A05 = threadSummary;
        this.A07 = messagingNotification;
        this.A09 = c27179CqA;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C78773lK c78773lK;
        C27355CtJ c27355CtJ = this.A06;
        if (c27355CtJ.A00 == null) {
            Context context = this.A01;
            c27355CtJ.A00 = AbstractC22352AkD.A08(context);
            LithoView lithoViewA0N = AbstractC22356AkH.A0N(context);
            c27355CtJ.A01 = lithoViewA0N;
            FrameLayout frameLayout = c27355CtJ.A00;
            if (frameLayout != null) {
                frameLayout.addView(lithoViewA0N, new FrameLayout.LayoutParams(-1, -2));
            }
            Rect rect = new Rect();
            AbstractC22355AkG.A0B(this.A00).getWindowVisibleDisplayFrame(rect);
            IBinder windowToken = this.A02.getWindowToken();
            if (windowToken != null) {
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -2, 0, rect.top, 1002, 8, -3);
                layoutParams.token = windowToken;
                layoutParams.gravity = 51;
                layoutParams.softInputMode = 1;
                layoutParams.setTitle(AbstractC10760Rg.A0Z("InAppNotificationWindow:", Integer.toHexString(c27355CtJ.hashCode())));
                try {
                    this.A03.addView(c27355CtJ.A00, layoutParams);
                } catch (WindowManager.BadTokenException e) {
                    C18960nH.A0H("InAppNotificationController", "Failed to show in-app notification banner", e);
                    this.A0A.Bet("notif_processing", AbstractC10760Rg.A1C("[In-app] Failed to show notification -- encountered BadTokenException, ", e));
                }
            }
        }
        FrameLayout frameLayout2 = c27355CtJ.A00;
        if (frameLayout2 != null) {
            FbUserSession fbUserSession = this.A04;
            MigColorScheme migColorScheme = this.A08;
            String str = this.A0C;
            String str2 = this.A0B;
            ThreadSummary threadSummary = this.A05;
            C1ZI c1zi = this.A0A;
            MessagingNotification messagingNotification = this.A07;
            C27179CqA c27179CqA = this.A09;
            WindowManager windowManager = this.A03;
            Handler handlerA00 = ((C1BC) C273418w.A0D(c27355CtJ.A04)).A00(EnumC275419y.A06, "InAppNotificationController");
            long jA0B = C18N.A0B(AbstractC165617oR.A0Q(c27355CtJ.A05), 72624637095315114L);
            C22552AnX c22552AnX = new C22552AnX(7, frameLayout2, messagingNotification, windowManager, c27355CtJ, c27179CqA, fbUserSession);
            C22472AmC c22472AmCA09 = C22472AmC.A09(windowManager, c27355CtJ, frameLayout2, 8);
            C24793BlW c24793BlW = new C24793BlW();
            c24793BlW.A02 = fbUserSession;
            c24793BlW.A04 = migColorScheme;
            c24793BlW.A07 = str;
            c24793BlW.A06 = str2;
            c24793BlW.A01 = handlerA00;
            c24793BlW.A03 = threadSummary;
            c24793BlW.A05 = c1zi;
            c24793BlW.A00 = jA0B;
            c24793BlW.A08 = c22552AnX;
            c24793BlW.A09 = c22472AmCA09;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LithoView lithoView = c27355CtJ.A01;
            if (lithoView != null) {
                lithoView.A10(c24793BlW);
            }
            if (C273418w.A0B(c27355CtJ.A03).Ac7(C1DM.A3D, true)) {
                C126535xZ c126535xZ = (C126535xZ) C273418w.A0D(c27355CtJ.A06);
                ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
                C126545xa c126545xa = c126535xZ.A04;
                if (c126545xa != null && (c78773lK = c126545xa.A06) != null && c78773lK.A04()) {
                    AudioManager audioManager = c126545xa.A01;
                    if (!audioManager.isMusicActive() && audioManager.getStreamVolume(1) > 0) {
                        Uri uriA00 = c126545xa.A00(threadKey);
                        L8G.A04(c126545xa.A09, uriA00).A08(uriA00, audioManager.getStreamVolume(5) / audioManager.getStreamMaxVolume(5), 5);
                    }
                }
            }
            ((C111525Ku) C273418w.A0D(c27355CtJ.A07)).A02(EnumC111545Kw.NOTIF_DISPLAYED, fbUserSession, messagingNotification, true);
        }
    }
}
