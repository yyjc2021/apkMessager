package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;

/* renamed from: X.1xz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44811xz {
    public boolean A00;
    public boolean A01;
    public final AnonymousClass033 A02;
    public final C273418w A03;
    public final C4A8 A04;
    public final C4M3 A05;
    public final C44821y1 A06;

    public C44811xz(C4A8 c4a8, C4M3 c4m3) {
        C24750yX.A0G(c4m3, 2);
        this.A04 = c4a8;
        this.A05 = c4m3;
        this.A02 = new AnonymousClass033(10);
        this.A03 = C273518x.A00(65750);
        this.A06 = new C44821y1(new Runnable() { // from class: X.1y0
            public static final String __redex_internal_original_name = "PassiveImpressionTracker$impressionTrackerIdleProcessor$1";

            @Override // java.lang.Runnable
            public final void run() {
                C44811xz c44811xz = this.A00;
                C44811xz.A01(c44811xz);
                ArrayList arrayList = new ArrayList();
                AnonymousClass033 anonymousClass033 = c44811xz.A02;
                int iA01 = anonymousClass033.A01();
                for (int i = 0; i < iA01; i++) {
                    arrayList.add(anonymousClass033.A05(i));
                }
                c44811xz.A05.Bhg(arrayList);
                C4A8 c4a82 = c44811xz.A04;
                if (c4a82 != null) {
                    c4a82.Bhh(arrayList);
                }
                int iA012 = anonymousClass033.A01();
                while (true) {
                    iA012--;
                    if (-1 >= iA012) {
                        return;
                    }
                    C51802Rf c51802Rf = (C51802Rf) anonymousClass033.A05(iA012);
                    if (c51802Rf == null) {
                        throw AnonymousClass001.A0O();
                    }
                    if (c51802Rf.A08) {
                        c51802Rf.A02 = 0L;
                    } else {
                        anonymousClass033.A09(iA012);
                        AbstractC54962cj.A00.A02(c51802Rf);
                    }
                }
            }
        });
    }

    private final void A00() {
        boolean z;
        if (this.A00 && this.A01) {
            z = true;
            long jNow = ((C0Js) this.A03.A00.get()).now();
            AnonymousClass033 anonymousClass033 = this.A02;
            int iA01 = anonymousClass033.A01();
            for (int i = 0; i < iA01; i++) {
                C51802Rf c51802Rf = (C51802Rf) anonymousClass033.A06(anonymousClass033.A03(i));
                if (c51802Rf == null) {
                    throw AnonymousClass001.A0O();
                }
                if (c51802Rf.A08) {
                    c51802Rf.A04 = jNow;
                    c51802Rf.A03 = jNow;
                }
            }
        } else {
            z = false;
            A01(this);
        }
        C4A8 c4a8 = this.A04;
        if (c4a8 != null) {
            c4a8.DII(this.A02, z);
        }
    }

    public static final void A01(C44811xz c44811xz) {
        long jNow = ((C0Js) c44811xz.A03.A00.get()).now();
        AnonymousClass033 anonymousClass033 = c44811xz.A02;
        int iA01 = anonymousClass033.A01();
        for (int i = 0; i < iA01; i++) {
            C51802Rf c51802Rf = (C51802Rf) anonymousClass033.A05(i);
            if (c51802Rf == null) {
                throw AnonymousClass001.A0O();
            }
            if (c51802Rf.A08) {
                c51802Rf.A02 += jNow - c51802Rf.A04;
                c51802Rf.A04 = jNow;
            }
        }
    }

    public final void A02(FbUserSession fbUserSession, InterfaceC88884Cl interfaceC88884Cl) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC88884Cl, 1);
        long jNow = ((C0Js) this.A03.A00.get()).now();
        long jAuf = interfaceC88884Cl.Auf();
        AnonymousClass033 anonymousClass033 = this.A02;
        C51802Rf c51802Rf = (C51802Rf) anonymousClass033.A06(jAuf);
        if (c51802Rf == null) {
            Object objA01 = AbstractC54962cj.A00.A01();
            C24750yX.A0C(objA01);
            c51802Rf = (C51802Rf) objA01;
            if (c51802Rf == null) {
                C24750yX.A0K(c51802Rf, "null cannot be cast to non-null type com.facebook.messaging.analytics.tracker.ItemInfo<T of com.facebook.messaging.analytics.tracker.PassiveImpressionTracker>");
                throw C0RU.createAndThrow();
            }
            anonymousClass033.A0D(jAuf, c51802Rf);
        }
        c51802Rf.A05 = interfaceC88884Cl;
        if (!c51802Rf.A08) {
            c51802Rf.A08 = true;
            c51802Rf.A04 = jNow;
        }
        c51802Rf.A03 = jNow;
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314141761216633L)) {
            c51802Rf.A07.add(Long.valueOf(System.currentTimeMillis()));
        }
        C4A8 c4a8 = this.A04;
        if (c4a8 != null) {
            c4a8.Bm2(c51802Rf);
        }
        this.A06.A01();
    }

    public final void A03(FbUserSession fbUserSession, InterfaceC88884Cl interfaceC88884Cl) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(interfaceC88884Cl, 1);
        C51802Rf c51802Rf = (C51802Rf) this.A02.A06(interfaceC88884Cl.Auf());
        if (c51802Rf != null) {
            c51802Rf.A05 = interfaceC88884Cl;
            long jNow = ((C0Js) this.A03.A00.get()).now();
            if (c51802Rf.A08) {
                c51802Rf.A08 = false;
                c51802Rf.A02 += jNow - c51802Rf.A04;
            }
            c51802Rf.A03 = jNow;
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36314141761216633L)) {
                c51802Rf.A06.add(AnonymousClass002.A06());
            }
            C4A8 c4a8 = this.A04;
            if (c4a8 != null) {
                c4a8.Bm4(c51802Rf);
            }
            this.A06.A01();
        }
    }

    public final void A04(boolean z) {
        if (this.A00 != z) {
            this.A00 = z;
            A00();
            C44821y1 c44821y1 = this.A06;
            c44821y1.A02 = z;
            c44821y1.A01();
        }
    }

    public final void A05(boolean z) {
        if (this.A01 != z) {
            this.A01 = z;
            C4A8 c4a8 = this.A04;
            if (c4a8 != null) {
                c4a8.D0Q(z);
            }
            A00();
        }
    }
}
