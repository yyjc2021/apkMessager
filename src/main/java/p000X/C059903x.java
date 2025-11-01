package p000X;

import android.os.SystemClock;
import com.facebook.acra.anr.IANRDetector;
import com.facebook.acra.anr.multisignal.MultiSignalANRDetector;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.03x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C059903x implements InterfaceC21340rU {
    public static IANRDetector A0B;
    public static AnonymousClass040 A0C;
    public static volatile boolean A0D;
    public int A00 = 0;
    public boolean A01;
    public final C060003y A02;
    public final int A03;
    public final InterfaceC19730ob A04;
    public final C19740oc A05;
    public final C059803w A06;
    public final C0v3 A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r13v0 X.03x) */
    public static synchronized void A01(C059903x c059903x, AnonymousClass048 anonymousClass048) {
        EnumC20420pn enumC20420pn;
        int i;
        C19740oc c19740oc;
        File file;
        synchronized (c059903x) {
            C0v3 c0v3 = c059903x.A07;
            C20430po c20430poA01 = c0v3.A01();
            C20380pj c20380pj = new C20380pj(c20430poA01.A01.A01);
            char cA08 = c20380pj.A08();
            boolean zA00 = AbstractC20400pl.A00(cA08);
            String strName = anonymousClass048.name();
            AnonymousClass048 anonymousClass0482 = AnonymousClass048.A03;
            if (anonymousClass048 == anonymousClass0482 || anonymousClass048 == AnonymousClass048.A07 || anonymousClass048 == AnonymousClass048.A08 || anonymousClass048 == AnonymousClass048.A09 || anonymousClass048 == AnonymousClass048.A0A || anonymousClass048 == AnonymousClass048.A0B || anonymousClass048 == AnonymousClass048.A05 || anonymousClass048 == AnonymousClass048.A06 || anonymousClass048 == AnonymousClass048.A02) {
                switch (anonymousClass048.ordinal()) {
                    case 1:
                    case 4:
                        enumC20420pn = EnumC20420pn.A01;
                        break;
                    case 2:
                    case 5:
                    default:
                        enumC20420pn = EnumC20420pn.A06;
                        break;
                    case 3:
                        enumC20420pn = EnumC20420pn.A07;
                        break;
                    case 6:
                        enumC20420pn = EnumC20420pn.A05;
                        break;
                    case 7:
                        enumC20420pn = EnumC20420pn.A04;
                        break;
                    case 8:
                        enumC20420pn = EnumC20420pn.A02;
                        break;
                    case 9:
                        enumC20420pn = EnumC20420pn.A03;
                        break;
                }
                c20430poA01.A0D(enumC20420pn);
                if (anonymousClass048 == anonymousClass0482 || anonymousClass048 == AnonymousClass048.A0A || anonymousClass048 == AnonymousClass048.A05) {
                    A0D = true;
                    int i2 = c059903x.A00 + 1;
                    c059903x.A00 = i2;
                    C060003y c060003y = c059903x.A02;
                    c060003y.A02 = i2;
                    c060003y.A0F = AnonymousClass001.A0F(c060003y.A0d.A02(), AbstractC10760Rg.A0i("anr_report_", ".dmp", c060003y.A02));
                    c059903x.A01 = zA00;
                    if (AbstractC23020uP.A04 || zA00) {
                        i = 1;
                    } else if (!c059903x.A0A) {
                        i = c059903x.A03;
                        if (i <= 0) {
                            i = 0;
                        }
                    }
                    C19700oY c19700oY = new C19700oY(null);
                    if (i > 0) {
                        try {
                            C19700oY.A02(AbstractC19630oQ.A1E, c19700oY, i);
                            C19700oY.A02(AbstractC19630oQ.A1g, c19700oY, AnonymousClass001.A06());
                            c19700oY.A07(AbstractC19630oQ.A01, c059903x.A01);
                            C19700oY.A02(AbstractC19630oQ.A2m, c19700oY, SystemClock.uptimeMillis() - c0v3.A02);
                            c19700oY.A0A(AbstractC19630oQ.A4H, String.valueOf(enumC20420pn.mSymbol));
                            c19700oY.A0A(AbstractC19630oQ.A65, Character.toString(cA08));
                            c19700oY.A0A(AbstractC19630oQ.A64, c20380pj.A0K());
                        } catch (Throwable th) {
                            AbstractC23000uN.A00().C3q("AnrDetectStateChange", th, null);
                            c19700oY.A0A(AbstractC19630oQ.A6Z, th.getMessage());
                        }
                        c19740oc = c059903x.A05;
                        AnonymousClass001.A17(c19700oY, c19740oc, c059903x);
                        if (c059903x.A09 && ((c059903x.A01 || !c059903x.A0A) && (file = c060003y.A0F) != null)) {
                            C19690oW c19690oW = C19690oW.A02;
                            EnumC20320pd enumC20320pd = EnumC20320pd.LARGE_REPORT;
                            c19700oY.A0B(c19690oW, enumC20320pd, file);
                            c19740oc.A0E(enumC20320pd, c059903x);
                            C19740oc.A03(c19700oY, c19740oc, enumC20320pd, c059903x, null, null, c059903x.A00);
                            c19740oc.A0D(enumC20320pd, c059903x);
                        }
                    } else {
                        C19700oY.A02(AbstractC19630oQ.A1g, c19700oY, AnonymousClass001.A06());
                        c19700oY.A07(AbstractC19630oQ.A01, c059903x.A01);
                        C19700oY.A02(AbstractC19630oQ.A2m, c19700oY, SystemClock.uptimeMillis() - c0v3.A02);
                        c19700oY.A0A(AbstractC19630oQ.A4H, String.valueOf(enumC20420pn.mSymbol));
                        c19700oY.A0A(AbstractC19630oQ.A65, Character.toString(cA08));
                        c19700oY.A0A(AbstractC19630oQ.A64, c20380pj.A0K());
                        c19740oc = c059903x.A05;
                        AnonymousClass001.A17(c19700oY, c19740oc, c059903x);
                        if (c059903x.A09) {
                            C19690oW c19690oW2 = C19690oW.A02;
                            EnumC20320pd enumC20320pd2 = EnumC20320pd.LARGE_REPORT;
                            c19700oY.A0B(c19690oW2, enumC20320pd2, file);
                            c19740oc.A0E(enumC20320pd2, c059903x);
                            C19740oc.A03(c19700oY, c19740oc, enumC20320pd2, c059903x, null, null, c059903x.A00);
                            c19740oc.A0D(enumC20320pd2, c059903x);
                        }
                    }
                }
            } else if (anonymousClass048 == AnonymousClass048.A04) {
                A0D = false;
                c059903x.A04.CI5(EnumC20320pd.LARGE_REPORT, c059903x);
                c20430poA01.A0D(EnumC20420pn.A0A);
                c059903x.A01 = false;
            } else {
                C18960nH.A0O("lacrima", "Ignored anr state: %s", strName);
            }
        }
    }

    public static void A00(InterfaceC13230bV interfaceC13230bV, C19740oc c19740oc, EnumC20320pd enumC20320pd) {
        InterfaceC21340rU interfaceC21340rUA06 = c19740oc.A06(C059903x.class);
        if (interfaceC21340rUA06 != null) {
            c19740oc.A07(interfaceC13230bV, enumC20320pd, interfaceC21340rUA06);
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC19750od.A01(enumC20320pd, interfaceC13230bV.B1V(), mapA0w);
        AbstractC23000uN.A00().C3q("AnrDetector.addExtraCollector", AnonymousClass001.A0T("Unable to add extra collector to AnrDetector"), mapA0w);
        C18960nH.A0F("lacrima", "Cannot find registered detector");
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A02;
    }

    @Override // p000X.InterfaceC21340rU
    public void start() {
        AbstractC23000uN.A00().CaA("AnrDetector");
        AnonymousClass040 anonymousClass040 = new AnonymousClass040(this);
        A0C = anonymousClass040;
        MultiSignalANRDetector multiSignalANRDetectorA00 = this.A06.A00(anonymousClass040, this.A02, this.A08);
        A0B = multiSignalANRDetectorA00;
        C18960nH.A0O("lacrima", "Start AnrDetector... %s", multiSignalANRDetectorA00.getClass().getName());
        A0B.start();
        C17000jT.A03(new C271317w(this, 0), 100);
    }

    public C059903x(InterfaceC19730ob interfaceC19730ob, C19740oc c19740oc, C059803w c059803w, C0v3 c0v3, String str, InterfaceC12750aj interfaceC12750aj, InterfaceC12750aj interfaceC12750aj2, InterfaceC12750aj interfaceC12750aj3, int i, boolean z, boolean z2) {
        this.A07 = c0v3;
        this.A05 = c19740oc;
        this.A06 = c059803w;
        this.A08 = str;
        this.A0A = z;
        this.A03 = i;
        this.A09 = z2;
        this.A04 = interfaceC19730ob;
        this.A02 = new C060003y(c0v3, interfaceC12750aj, interfaceC12750aj2, interfaceC12750aj3);
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
