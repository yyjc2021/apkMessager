package com.facebook.analytics;

import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.Set;
import p000X.AbstractC56222fA;
import p000X.AbstractC93744aC;
import p000X.C056302e;
import p000X.C06F;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C271818c;
import p000X.C28051Cd;
import p000X.C2R7;
import p000X.C48c;
import p000X.InterfaceC056402f;
import p000X.InterfaceC161947hw;

/* loaded from: classes4.dex */
public final class ClientPeriodicEventReporterManager {
    public InterfaceC056402f A01;
    public final C0M4 A05 = C271818c.A00(68411);
    public final C0M4 A03 = AbstractC93744aC.A0F();
    public final C0M4 A07 = C271818c.A00(66309);
    public final C0M4 A06 = AbstractC93744aC.A0G();
    public final C0M4 A02 = C271818c.A00(98396);
    public final C0M4 A04 = C271818c.A00(49586);
    public long A00 = -1;
    public volatile boolean A08 = false;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 com.facebook.analytics.ClientPeriodicEventReporterManager) */
    public static synchronized void A00(ClientPeriodicEventReporterManager clientPeriodicEventReporterManager, long j) {
        synchronized (clientPeriodicEventReporterManager) {
            clientPeriodicEventReporterManager.A00 = j;
        }
    }

    public C2R7 A01(InterfaceC161947hw interfaceC161947hw, String str, long j) {
        try {
            return interfaceC161947hw.AVk(str, j);
        } catch (Throwable th) {
            C18N.A0I(this.A06).softReport("client_side_periodic_reporter_throw", interfaceC161947hw.getClass().toString(), th);
            return null;
        }
    }

    public synchronized InterfaceC056402f A02() {
        if (this.A01 == null) {
            InterfaceC056402f interfaceC056402fA00 = ((C056302e) this.A07.get()).A00("analytics_periodic_events");
            this.A01 = interfaceC056402fA00;
            if (!interfaceC056402fA00.getBoolean("client_periodic_lightprefs_migration", false)) {
                C0M4 c0m4 = this.A03;
                FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
                C28051Cd c28051Cd = AbstractC56222fA.A0G;
                Set<C28051Cd> setAvC = fbSharedPreferencesA0Q.AvC(c28051Cd);
                C06F c06fAQD = this.A01.AQD();
                C48c c48cA0V = C18P.A0V(c0m4);
                for (C28051Cd c28051Cd2 : setAvC) {
                    c06fAQD.A09(c28051Cd2.A02(c28051Cd), C18O.A06(C18N.A0Q(c0m4), c28051Cd2));
                    c48cA0V.Co4(c28051Cd2);
                }
                c06fAQD.A0C("client_periodic_lightprefs_migration", true);
                c06fAQD.A0D();
                c48cA0V.commit();
            }
        }
        return this.A01;
    }

    public void A03(long j, String str, boolean z) {
        long j2 = z ? 3600000L : 900000L;
        if (j < j2) {
            C18960nH.A0C(getClass(), "Requested time interval of %d ms should be increased to at least %d ms for %s", Long.valueOf(j), Long.valueOf(j2), str);
        }
    }
}
