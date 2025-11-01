package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.util.StringLocaleUtil;
import com.facebook.mqtt.debug.MqttStats;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMN {
    public Context A00;
    public FbUserSession A01;
    public ViewerContext A02;
    public C49Y A03;
    public C0Js A04;
    public HTL A05;
    public HTL A06;
    public HTL A07;
    public HTL A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public MqttStats A0C;
    public C59155TjJ A0D;
    public SLN A0E;
    public C40269J7o A0F;
    public TB0 A0G;
    public C57161ShR A0H;
    public C57188SiK A0I;
    public C58518TKo A0J;
    public C58527TKy A0K;
    public C57189SiL A0L;
    public RealtimeSinceBootClock A0M;
    public C255211o A0N;
    public C255311p A0O;
    public C255811u A0P;
    public InterfaceC257712n A0Q;
    public C13I A0R;
    public C13P A0S;
    public C0C8 A0T;
    public Runnable A0U;
    public Runnable A0V;
    public String A0W;
    public Set A0X;
    public ScheduledFuture A0Y;
    public volatile boolean A0Z;

    public static void A00(TMN tmn) {
        ScheduledFuture scheduledFuture = tmn.A0Y;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
            tmn.A0Y = null;
        }
    }

    public static void A01(TMN tmn) {
        C0C8 c0c8;
        EnumC56718STb enumC56718STb;
        C14F c14f = tmn.A0E.A12;
        if (c14f == null) {
            c0c8 = C0C8.DISCONNECTED;
        } else {
            c0c8 = c14f.A0d;
            if (c0c8 == null) {
                return;
            }
        }
        if (c0c8 != tmn.A0T) {
            tmn.A0T = c0c8;
            tmn.A0O.A01(c0c8.name());
            String str = tmn.A0W;
            long jNow = tmn.A04.now();
            SLN sln = tmn.A0E;
            long j = ((C13J) sln).A01;
            long j2 = ((C13J) sln).A02;
            boolean z = sln.A0k;
            C57322SlL c57322SlL = new C57322SlL();
            c57322SlL.A04 = str;
            c57322SlL.A03 = c0c8;
            c57322SlL.A02 = jNow;
            c57322SlL.A00 = j;
            c57322SlL.A01 = j2;
            c57322SlL.A05 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C57188SiK c57188SiK = tmn.A0I;
            ((C0Js) c57188SiK.A03.get()).now();
            c57322SlL.toString();
            AbstractC63572uI abstractC63572uI = (AbstractC63572uI) c57188SiK.A01.get();
            c57322SlL.toString();
            C58830TdO c58830TdO = new C58830TdO();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC63572uI.A00(c58830TdO);
            synchronized (c57188SiK) {
                long j3 = c57322SlL.A02;
                if (j3 >= c57188SiK.A00) {
                    c57188SiK.A00 = j3;
                    C0C8 c0c82 = c57322SlL.A03;
                    boolean z2 = c57322SlL.A05;
                    if (c0c82 == C0C8.CONNECT_SENT) {
                        c0c82 = C0C8.CONNECTED;
                    }
                    C0C8 c0c83 = c57188SiK.A04;
                    c57188SiK.A04 = c0c82;
                    c57188SiK.A06 = z2;
                    if (c0c82 != c0c83) {
                        int iOrdinal = c0c82.ordinal();
                        if (iOrdinal == 0) {
                            enumC56718STb = EnumC56718STb.A01;
                        } else if (iOrdinal == 2) {
                            enumC56718STb = EnumC56718STb.A00;
                        } else {
                            if (iOrdinal != 3) {
                                throw AnonymousClass001.A0P(StringLocaleUtil.A00(C18M.A00(834), c0c82));
                            }
                            enumC56718STb = EnumC56718STb.A02;
                            if (z2) {
                                enumC56718STb.mClockSkewDetected = true;
                            }
                        }
                        C58527TKy c58527TKy = (C58527TKy) c57188SiK.A02.get();
                        String str2 = c57188SiK.A05;
                        Intent intentA08 = AnonymousClass001.A08("com.facebook.multiusermqtt.ACTION_CHANNEL_STATE_CHANGED");
                        intentA08.putExtra("event", enumC56718STb.value);
                        intentA08.putExtra("user_id", str2);
                        c58527TKy.A01.Cur(intentA08);
                    }
                }
            }
        }
    }

    public String A02() {
        long jElapsedRealtime;
        C14F c14f = this.A0E.A12;
        if (c14f == null || !c14f.A06()) {
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - c14f.A0a;
        }
        C255811u c255811u = this.A0P;
        AnonymousClass126 anonymousClass126A00 = C255811u.A00(c255811u);
        C12A c12aA01 = C255811u.A01(c255811u, jElapsedRealtime);
        AnonymousClass122 anonymousClass122 = (AnonymousClass122) c255811u.A05(AnonymousClass122.class);
        try {
            return AbstractC255611s.A00(c255811u.A06.A00(true), anonymousClass122, (AnonymousClass124) c255811u.A05(AnonymousClass124.class), anonymousClass126A00, null, c12aA01, (C12B) c255811u.A05(C12B.class), (C12C) c255811u.A05(C12C.class), true, false).toString();
        } catch (JSONException e) {
            AbstractC19000nL.A04("MqttHealthStats", "Failed to export MQTT health stats to JSON", e);
            return "";
        }
    }
}
