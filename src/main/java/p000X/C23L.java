package p000X;

import android.content.ContentResolver;
import android.content.Intent;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.netchecker.NetChecker;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.23L */
/* loaded from: classes2.dex */
public final class C23L implements C4F2 {
    public C23N A00;
    public C23M A01;
    public Optional A02;
    public ScheduledFuture A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C1ZI A0A;

    public C23L() {
        C27801Bb c27801Bb = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65619);
        C27801Bb c27801Bb2 = new C27801Bb(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131205);
        C271818c c271818c = new C271818c(65824);
        C271818c c271818c2 = new C271818c(69482);
        C271818c c271818c3 = new C271818c(16427);
        C271818c c271818c4 = new C271818c(16750);
        this.A07 = c27801Bb;
        this.A06 = c271818c;
        this.A05 = c27801Bb2;
        this.A08 = c271818c2;
        this.A09 = c271818c3;
        this.A04 = c271818c4;
        this.A01 = C23M.A02;
        this.A00 = C23N.A08;
        this.A02 = Absent.INSTANCE;
        this.A0A = ((C1ZH) C272118f.A01(16645)).A00("mqtt_instance");
    }

    public static C23M A00(C23L c23l) {
        int iOrdinal = ((C27U) c23l.A04.get()).A01().ordinal();
        return iOrdinal != 2 ? iOrdinal != 0 ? C23M.A06 : C23M.A04 : C23M.A02;
    }

    public static void A01(C23L c23l, C23N c23n, C23M c23m) {
        c23l.A02 = Optional.m407of(c23l.A01);
        c23l.A01 = c23m;
        c23l.A00 = c23n;
        Intent intent = new Intent("com.facebook.orca.CONNECTIVITY_CHANGED");
        intent.putExtra("com.facebook.orca.NEW_CONNECTION_STATUS", c23m);
        intent.putExtra("com.facebook.orca.CONNECTION_STATUS_SOURCE", c23n);
        ((C49Y) c23l.A07.get()).Cur(intent);
        c23l.A0A.Bet("connection_status_monitor", AbstractC10760Rg.A0x("send connectivity_changed broadcast; current_state=", c23l.A01.name(), "; previous_state=", c23l.A02.isPresent() ? ((C23M) c23l.A02.get()).name() : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID));
    }

    public static void A02(final C23L c23l, final C23N c23n, final C23M c23m) {
        ScheduledFuture scheduledFuture = c23l.A03;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        if (c23l.A01 != C23M.A02) {
            A01(c23l, c23n, c23m);
        } else {
            c23l.A03 = ((ScheduledExecutorService) c23l.A09.get()).schedule(new Runnable() { // from class: X.5ic
                public static final String __redex_internal_original_name = "UnifiedConnectionStatusMonitor$$ExternalSyntheticLambda0";

                @Override // java.lang.Runnable
                public final void run() {
                    C23L.A01(this.A00, c23n, c23m);
                }
            }, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
        }
    }

    @Override // p000X.C4F2
    public C23M AeM(EnumC472825z enumC472825z) {
        C18960nH.A02(C23L.class, "Unsupported API getChannelConnectionState()");
        return this.A01;
    }

    @Override // p000X.C4F2
    public C23M Ag3() {
        return (this.A01 == C23M.A04 && ((NetChecker) this.A08.get()).A0C == EnumC82853sp.A02) ? C23M.A03 : this.A01;
    }

    @Override // p000X.C4F2
    public C23N Ag4() {
        return this.A00;
    }

    @Override // p000X.C4F2
    public void BTJ(FbUserSession fbUserSession) {
        C23M c23m;
        C23N c23n;
        C1Dq c1DqA00 = C1Dq.A00(this.A07.get());
        c1DqA00.A05(new C64262vd(fbUserSession, this, 3), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED");
        c1DqA00.A05(new C64262vd(fbUserSession, this, 4), "com.facebook.push.mqtt.ACTION_CHANNEL_STATE_CHANGED");
        C1Dq.A01(c1DqA00, new C64262vd(fbUserSession, this, 5), "com.facebook.common.netchecker.ACTION_NETCHECK_STATE_CHANGED");
        if (((FbNetworkManager) this.A06.get()).A0R()) {
            C23M c23mA00 = A00(this);
            c23m = C23M.A06;
            if (c23mA00 != c23m) {
                return;
            } else {
                c23n = C23N.A04;
            }
        } else {
            c23m = C23M.A05;
            c23n = C23N.A06;
        }
        A01(this, c23n, c23m);
    }

    @Override // p000X.C4F2
    public boolean BV9() {
        return Settings.Global.getInt((ContentResolver) this.A05.get(), "airplane_mode_on", 0) != 0;
    }

    @Override // p000X.C4F2
    public void CmC(FbUserSession fbUserSession, AnonymousClass458 anonymousClass458, EnumC472825z enumC472825z) {
        C18960nH.A02(C23L.class, "Unsupported API registerChannelConnectionStateListener()");
    }

    @Override // p000X.C4F2
    public void DGr(AnonymousClass458 anonymousClass458, EnumC472825z enumC472825z) {
        C18960nH.A02(C23L.class, "Unsupported API unregisterChannelConnectionStateListener()");
    }

    @Override // p000X.C4F2
    public boolean DLU() {
        return this.A02.isPresent() && this.A02.get() == C23M.A02;
    }

    @Override // p000X.C4F2
    public boolean isConnected() {
        return this.A01 == C23M.A02;
    }
}
