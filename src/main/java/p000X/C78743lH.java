package p000X;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.facebook.acra.asyncbroadcastreceiver.AsyncBroadcastReceiverObserver;
import com.facebook.advancedcryptotransport.api.impl.service.AdvancedCryptoTransportNotificationService;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import com.meta.common.appcontext.AppContext;
import org.json.JSONException;

/* renamed from: X.3lH */
/* loaded from: classes3.dex */
public final class C78743lH {
    public C78883la A00;

    public C78743lH() throws JSONException, NumberFormatException {
        this.A00 = new C78883la(((C40341pU) C272118f.A01(66069)).A0D(((C78753lI) C272118f.A01(68123)).A05(20030)), (NotificationManager) AppContext.A01().getSystemService("notification"), (C78873lZ) C272118f.A01(115532));
    }

    public void A00(Context context) {
        String strA00;
        String strA0W;
        C1BN.A0G(AbstractC272018e.A07(context, 65552));
        final C78883la c78883la = this.A00;
        boolean zA1X = C18N.A1X(C1CO.A08(), 36316229116636106L);
        synchronized (c78883la) {
            c78883la.A02 = zA1X;
        }
        long jA0B = C18N.A0B(C1CO.A08(), 36597704093601868L);
        synchronized (c78883la) {
            c78883la.A00 = jA0B;
        }
        C24750yX.A0G(context, 0);
        synchronized (c78883la) {
            RealtimeSinceBootClock realtimeSinceBootClock = c78883la.A07;
            long jNow = realtimeSinceBootClock.now();
            if (c78883la.A0B == -1 || jNow - c78883la.A0B > LocationComponentOptions.STALE_STATE_DELAY_MS) {
                c78883la.A0B = -1L;
                c78883la.A01 = context;
                Intent intentA0E = C18N.A0E(context, AdvancedCryptoTransportNotificationService.class);
                FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
                NotificationManager notificationManager = c78883la.A04;
                if (notificationManager == null) {
                    C18960nH.A0E(C18M.A00(61), "Trying to start ACT foreground service with null NotificationManager");
                    throw AnonymousClass001.A0P(C0Es.A00.toString());
                }
                NotificationChannel notificationChannel = c78883la.A03;
                if (notificationChannel == null) {
                    C18960nH.A0E(C18M.A00(61), "Trying to start ACT foreground service with null NotificationChannel");
                    throw AnonymousClass001.A0P(C0Es.A00.toString());
                }
                notificationManager.createNotificationChannel(notificationChannel);
                intentA0E.putExtra("channel id string", notificationChannel.getId());
                intentA0E.putExtra(AsyncBroadcastReceiverObserver.RECEIVER, new ResultReceiver() { // from class: com.facebook.advancedcryptotransport.api.impl.service.AdvancedCryptoTransportDefaultNotificationServiceLauncher$launchService$1$receiver$1
                    {
                        super(null);
                    }

                    @Override // android.os.ResultReceiver
                    public void onReceiveResult(int i, Bundle bundle) {
                        if (i != 1 || bundle == null) {
                            return;
                        }
                        c78883la.A09.A0r("reason", bundle.getString("reason"));
                    }
                });
                strA00 = C18M.A00(61);
                C0M4 c0m4 = c78883la.A08.A00;
                C1T1 c1t1 = (C1T1) c0m4.get();
                C24750yX.A0G(fbUserSessionA06, 0);
                C1T1.A04(c1t1, new C22480AmK(c1t1, "securePushStartFgService", 1, 0), 1);
                C1T1 c1t12 = (C1T1) c0m4.get();
                C1T1.A04(c1t12, new C22430AlU(8, c1t12, !c78883la.A02), 1);
                if (c78883la.A02) {
                    C18O.A0M().A0H(context, intentA0E);
                } else {
                    c78883la.A06.A00(intentA0E, context);
                }
                c78883la.A05.removeCallbacks(c78883la.A0A);
                c78883la.A0B = realtimeSinceBootClock.now();
                strA0W = AbstractC10760Rg.A0W("Foreground service started: ", c78883la.A0B);
            } else {
                strA00 = C18M.A00(61);
                strA0W = "Skip service start. Service already running.";
            }
            C18960nH.A0F(strA00, strA0W);
        }
    }
}
