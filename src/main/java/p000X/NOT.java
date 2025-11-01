package p000X;

import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import com.facebook.browser.lite.ipc.BrowserLiteCallback;
import com.facebook.iabeventlogging.model.IABEvent;
import com.facebook.privacy.zone.policy.ZonePolicy;
import java.util.Map;

/* loaded from: classes9.dex */
public final class NOT {
    public static NOT A06;
    public int A00;
    public ServiceConnection A01;
    public Handler A02;
    public HandlerThread A03;
    public BrowserLiteCallback A04;
    public C22I A05;

    public static synchronized NOT A00() {
        NOT not;
        not = A06;
        if (not == null) {
            not = new NOT();
            A06 = not;
        }
        return not;
    }

    public static void A01(AbstractC47658Mm4 abstractC47658Mm4, NOT not) {
        if (not.A01 != null) {
            not.A02.post(new OAJ(abstractC47658Mm4, not));
        } else {
            NBY.A00("BrowserLiteCallbacker", "Callback service is not available.", C18N.A1Z());
            C18960nH.A0G("BrowserLiteCallbacker", "Callback service is not available.");
        }
    }

    public static void A02(NOT not, String str, int i) {
        A01(new LU6(not, str, i), not);
    }

    public static void A03(NOT not, String str, String str2, int i) {
        A01(new LUB(not, str, str2, i), not);
    }

    public void A04(Bundle bundle, IABEvent iABEvent, ZonePolicy zonePolicy) {
        A01(new LU7(bundle, this, iABEvent, zonePolicy), this);
    }

    public void A05(Bundle bundle, ZonePolicy zonePolicy, String str, Map map) {
        A01(new LUH(bundle, this, zonePolicy, str, map, 1), this);
    }

    public void A06(Bundle bundle, ZonePolicy zonePolicy, String str, Map map) {
        A01(new LUH(bundle, this, zonePolicy, str, map, 0), this);
    }

    public void A07(Bundle bundle, Map map) {
        A01(new LUL(bundle, this, map, 1), this);
    }

    public void A08(String str, String str2, Map map, long j) {
        A01(new LUI(this, str, str2, map, 1, j), this);
    }

    public void A09(String str, String str2, Map map, long j) {
        A01(new LUI(this, str, str2, map, 0, j), this);
    }
}
