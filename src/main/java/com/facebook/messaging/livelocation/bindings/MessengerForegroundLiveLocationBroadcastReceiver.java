package com.facebook.messaging.livelocation.bindings;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.Location;
import p000X.AbstractC193689Ce;
import p000X.AbstractC22352AkD;
import p000X.AbstractC47206MeF;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.C0HQ;
import p000X.C0M4;
import p000X.C0NL;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1C7;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C42504KAc;
import p000X.C48031MsQ;
import p000X.C48673NGf;
import p000X.C4UV;
import p000X.ECG;
import p000X.InterfaceC44514Kxw;
import p000X.J00;

/* loaded from: classes8.dex */
public class MessengerForegroundLiveLocationBroadcastReceiver extends AbstractC193689Ce {
    public C0M4 A00;
    public final C0M4 A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public MessengerForegroundLiveLocationBroadcastReceiver() {
        super(AbstractC93724aA.A00(680));
        this.A03 = C271818c.A00(132721);
        this.A01 = AbstractC93744aC.A0G();
        this.A02 = C271818c.A00(115531);
    }

    @Override // p000X.AbstractC193689Ce
    public void A07(Context context, Intent intent, C0NL c0nl, String str) {
        FbUserSession fbUserSessionA0N = AbstractC93754aD.A0N(context);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 132856);
        this.A00 = AbstractC93734aB.A0L(fbUserSessionA0N, 115529);
        try {
            C48673NGf c48673NGfAT4 = ((InterfaceC44514Kxw) c271918dA0J.get()).AT4(intent);
            if (c48673NGfAT4 != null) {
                Location locationA00 = AbstractC47206MeF.A00(c48673NGfAT4);
                ((C42504KAc) ECG.A0t(this.A00)).ACr(fbUserSessionA0N, locationA00);
                PowerManager.WakeLock wakeLock = ((C48031MsQ) this.A03.get()).A00;
                if (!wakeLock.isHeld()) {
                    wakeLock.acquire(10000L);
                    C0HQ.A01(wakeLock, 10000L);
                    ((C42504KAc) C1C7.A04(fbUserSessionA0N, 115529)).ACt(fbUserSessionA0N);
                }
                Intent intentA0E = C18N.A0E(context, LiveLocationForegroundService.class);
                intentA0E.putExtra("LOCATION_DATA_EXTRA_KEY", locationA00);
                intentA0E.putExtra("ACTION_EXTRA_KEY", "ACTION_SEND_UPDATE");
                ((C4UV) this.A02.get()).A00(context, intentA0E, fbUserSessionA0N);
            }
        } catch (J00 e) {
            C18960nH.A0Q("MessengerForegroundLiveLocationBroadcastReceiver", e, "error while mapping location");
        } catch (Exception e2) {
            C18N.A0I(this.A01).softReport("MessengerForegroundLiveLocationBroadcastReceiver", "Could not extract location", e2);
        }
    }
}
