package p000X;

import android.content.Context;
import com.facebook.advancedcryptotransport.ACTRegistrationDeviceIdProvider;
import com.facebook.advancedcryptotransport.PlatformStorageProvider;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import com.facebook.msys.mci.AccountSession;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;

/* renamed from: X.1af */
/* loaded from: classes2.dex */
public final class C32781af {
    public static final C32781af $redex_init_class = null;
    public Context A00;
    public C39971oj A01;
    public C4BH A02;
    public final int A03;
    public final C32771ae A04;
    public final C32741ab A05;
    public final C1XD A06;
    public final AccountSession A07;
    public final C4GV A08;
    public volatile boolean A0A = false;
    public volatile boolean A0B = false;
    public final RealtimeSinceBootClock A09 = RealtimeSinceBootClock.A00;

    static {
        C1X5.A00();
    }

    public C32781af(Context context, C32771ae c32771ae, C32741ab c32741ab, C4GV c4gv, C1XD c1xd, AccountSession accountSession, int i) {
        this.A07 = accountSession;
        this.A04 = c32771ae;
        this.A03 = i;
        this.A05 = c32741ab;
        this.A06 = c1xd;
        this.A08 = c4gv;
        synchronized (C32791ag.class) {
            if (C32791ag.A00 == null) {
                C056102c c056102c = new C056102c(context);
                c056102c.A00 = 1;
                C32791ag.A00 = c056102c.A00().A00("AdvancedCryptoTransportPrefs");
            }
        }
        ACTRegistrationDeviceIdProvider.initialize(context);
        PlatformStorageProvider.initialize(context);
        LockBoxStorageManager.initialize(context);
        this.A00 = context;
    }

    public static Integer A00(String str) {
        if (str != null) {
            if (str.equals("Messenger")) {
                return C0RG.A01;
            }
            if (str.equals(AbstractC22351AkC.A00(40))) {
                return C0RG.A0C;
            }
            if (str.equals("Facebook")) {
                return C0RG.A0N;
            }
            C18960nH.A0O("AdvancedCryptoTransport", "unknown platform: %s", str);
        }
        return C0RG.A00;
    }

    public static String A01(String str, HashMap map) {
        if (map.get(str) != null) {
            return map.get(str).toString();
        }
        return null;
    }

    public static void A02(C32781af c32781af) {
        if (c32781af.A01 != null) {
            C18960nH.A0O("AdvancedCryptoTransport", "Failed to register callback -%s", "already registered");
            return;
        }
        C39971oj c39971oj = new C39971oj(c32781af.A08, c32781af.A07);
        c32781af.A01 = c39971oj;
        c39971oj.A01(c32781af.A05.A06);
    }

    public static void A03(C32781af c32781af, C51742Qx c51742Qx, SettableFuture settableFuture) {
        Integer num = c51742Qx.A00;
        if (num == C0RG.A0Y || (num == C0RG.A0j && c51742Qx.A01 == C0RG.A00)) {
            c32781af.A0B = true;
        }
        settableFuture.set(c51742Qx);
    }
}
