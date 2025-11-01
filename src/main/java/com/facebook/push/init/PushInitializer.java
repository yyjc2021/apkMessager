package com.facebook.push.init;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.build.BuildConstants;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.Set;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C02P;
import p000X.C0M4;
import p000X.C0NX;
import p000X.C112595Pn;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1P4;
import p000X.C1YW;
import p000X.C271818c;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C30851Pw;
import p000X.C48c;
import p000X.C4DV;
import p000X.C4JT;
import p000X.C5JG;
import p000X.C80853p2;
import p000X.InterfaceC12540aG;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC164867mt;
import p000X.InterfaceC88924Cq;
import p000X.InterfaceC90164Io;

/* loaded from: classes4.dex */
public final class PushInitializer {
    public final Set A03 = C272118f.A02(70);
    public final C0M4 A05 = C271818c.A00(16518);
    public final Context A04 = FbInjector.A00();
    public final C0M4 A06 = AbstractC93744aC.A0I(131436);
    public final C0M4 A02 = AbstractC93744aC.A0G();
    public final C0NX A08 = (C0NX) AbstractC272018e.A05(66216);
    public final C02P A01 = (C02P) AbstractC93734aB.A11();
    public final C0M4 A07 = C271818c.A00(114698);
    public boolean A00 = false;

    public static void A00(FbUserSession fbUserSession, final PushInitializer pushInitializer) {
        Context context;
        InterfaceC12540aG interfaceC12540aG;
        C0NX c0nx;
        C4JT c4jt;
        InterfaceC12750aj interfaceC12750aj;
        if (pushInitializer.A01 == C02P.A0j && C18N.A1X(C1CO.A08(), 36326635821096120L)) {
            return;
        }
        final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C4DV c4dv = new C4DV() { // from class: X.5gO
            @Override // p000X.C4DV
            public int B8E() {
                return C18N.A08(interfaceC90164IoA08, 36603549542980496L);
            }

            @Override // p000X.C4DV
            public boolean BDf() {
                return C18N.A1X(interfaceC90164IoA08, 36322074566806059L);
            }

            @Override // p000X.C4DV
            public boolean BDg() {
                return C18N.A1X(interfaceC90164IoA08, 36322074567264817L);
            }

            @Override // p000X.C4DV
            public boolean BDh() {
                return C18N.A1X(interfaceC90164IoA08, 36322074566085160L);
            }

            @Override // p000X.C4DV
            public boolean BDu() {
                return C18N.A1X(interfaceC90164IoA08, 36322074566478378L);
            }

            @Override // p000X.C4DV
            public int BKC() {
                return C18N.A08(interfaceC90164IoA08, 36603549542980496L);
            }
        };
        if (C18N.A1X((InterfaceC88924Cq) C273418w.A0D(C273518x.A00(131089)), 72341530034314243L)) {
            context = pushInitializer.A04;
            interfaceC12540aG = (InterfaceC12540aG) pushInitializer.A05.get();
            c0nx = pushInitializer.A08;
            c4jt = (C4JT) C1C7.A04(fbUserSession, 16586);
            interfaceC12750aj = null;
            AbstractC93754aD.A1L(context, c0nx);
        } else {
            ((C30851Pw) pushInitializer.A07.get()).A03();
            context = pushInitializer.A04;
            interfaceC12540aG = (InterfaceC12540aG) pushInitializer.A05.get();
            c0nx = pushInitializer.A08;
            c4jt = (C4JT) C1C7.A04(fbUserSession, 16586);
            interfaceC12750aj = null;
        }
        if (C1YW.A00(context, interfaceC12540aG, c4jt, c4dv, c0nx, interfaceC12750aj) == null) {
            C18960nH.A02(PushInitializer.class, C18M.A00(704));
        }
    }

    public void A01() {
        C02M.A05("PushInitializer.ensureRegistered", 1475847351);
        try {
            for (InterfaceC164867mt interfaceC164867mt : this.A03) {
                C02M.A05(AnonymousClass001.A0Y(interfaceC164867mt), -1856529332);
                try {
                    interfaceC164867mt.AEu();
                    C02M.A00(-918274597);
                } finally {
                }
            }
            C02M.A00(439214296);
            long jA0B = C18N.A0B(C1CO.A08(), 36592292434739965L) * 60000;
            C112595Pn c112595Pn = (C112595Pn) this.A06.get();
            C0M4 c0m4 = c112595Pn.A02;
            if (c0m4.get() == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() + jA0B;
                C0M4 c0m42 = c112595Pn.A00;
                ((C5JG) c0m42.get()).A00(C112595Pn.A00((Context) c112595Pn.A01.get()), jElapsedRealtime);
                C5JG c5jg = (C5JG) c0m42.get();
                C28051Cd c28051Cd = C112595Pn.A05;
                C1BN.A0B();
                C48c c48cA0V = C18P.A0V(c5jg.A01);
                c48cA0V.CkB(c28051Cd, LocationComponentOptions.STALE_STATE_DELAY_MS);
                c48cA0V.commit();
                return;
            }
            long j = jA0B * 2;
            C80853p2 c80853p2 = new C80853p2();
            c80853p2.A00.putInt("__VERSION_CODE", BuildConstants.A01());
            if (jA0B >= 0) {
                if (j < 0) {
                    throw AnonymousClass001.A0L("You must call setSoftMaximumLatencyMs(long) or setHardMaximumLatencyMs(long)");
                }
                if (j <= jA0B) {
                    throw AnonymousClass001.A0L("setSoftMaximumLatencyMs(long) <= setMinimumLatencyMs(long)");
                }
            }
            if (j >= 0 && jA0B < 0) {
                throw AnonymousClass001.A0L("setSoftMaximumLatencyMs(long) <= setMinimumLatencyMs(long)");
            }
            C1P4.A01((C1P4) c0m4.get(), c80853p2, R.id.jobscheduler_push_negative_logging_service, 1, -1L, jA0B, true);
        } catch (Throwable th) {
            C02M.A00(1216014532);
            throw th;
        }
    }

    public void A02() {
        C02M.A05("PushInitializer.ensureSupported", -613077558);
        try {
            for (InterfaceC164867mt interfaceC164867mt : this.A03) {
                C02M.A05(AnonymousClass001.A0Y(interfaceC164867mt), 677875783);
                try {
                    interfaceC164867mt.AQW();
                    C02M.A00(-812040324);
                } finally {
                }
            }
            C02M.A00(1446801883);
        } catch (Throwable th) {
            C02M.A00(417327809);
            throw th;
        }
    }

    public void A03(String str) {
        C02M.A05(str, 1571309410);
        try {
            for (InterfaceC164867mt interfaceC164867mt : this.A03) {
                C02M.A05(AnonymousClass001.A0Y(interfaceC164867mt), 341363042);
                try {
                    interfaceC164867mt.Cmd();
                    C02M.A00(-1428355101);
                } finally {
                }
            }
            C02M.A00(-408189306);
        } catch (Throwable th) {
            C02M.A00(-1906561461);
            throw th;
        }
    }
}
