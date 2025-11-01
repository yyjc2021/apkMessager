package p000X;

import android.os.Build;
import android.os.SystemClock;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.File;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.17f */
/* loaded from: classes.dex */
public final class C269617f implements InterfaceC20940qo {

    /* renamed from: $t */
    public final int f45$t;
    public final int A00;
    public final int A01;
    public final int A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;
    public final boolean A08;

    @Override // p000X.InterfaceC20940qo
    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
        switch (this.f45$t) {
            case 0:
                C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                C19740oc c19740ocA0B = AnonymousClass001.A0B(c21070r1);
                InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A04;
                C19260nm c19260nm = (C19260nm) this.A03;
                boolean z = this.A08;
                int i = this.A02;
                boolean z2 = this.A06;
                return new C21350rV(c19260nm, c19740ocA0B, c0v3A0D, this, interfaceC12750aj, i, this.A00, this.A01, z, z2, this.A07);
            case 1:
                final C0v3 c0v3A05 = c21070r1.A05();
                final C19740oc c19740ocA04 = c21070r1.A04();
                final InterfaceC12750aj interfaceC12750aj2 = (InterfaceC12750aj) this.A04;
                final C19260nm c19260nm2 = (C19260nm) this.A03;
                final boolean z3 = this.A08;
                final int i2 = this.A02;
                final boolean z4 = this.A06;
                final int i3 = this.A00;
                final boolean z5 = this.A07;
                final int i4 = this.A01;
                return new InterfaceC21340rU(c19260nm2, c19740ocA04, c0v3A05, this, interfaceC12750aj2, i2, i3, i4, z3, z4, z5) { // from class: X.0s3
                    public final int A00;
                    public final int A01;
                    public final int A02;
                    public final C19260nm A03;
                    public final C19740oc A04;
                    public final C0v3 A05;
                    public final InterfaceC12750aj A06;
                    public final boolean A07;
                    public final boolean A08;
                    public final boolean A09;
                    public final /* synthetic */ C269617f A0A;

                    {
                        this.A0A = this;
                        this.A05 = c0v3A05;
                        this.A04 = c19740ocA04;
                        this.A09 = z3;
                        this.A02 = i2;
                        this.A07 = z4;
                        this.A00 = i3;
                        this.A08 = z5;
                        this.A01 = i4;
                        this.A06 = interfaceC12750aj2;
                        this.A03 = c19260nm2;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A0V;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:77:0x015f, code lost:
                    
                        if (r4 == false) goto L29;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x007a  */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
                    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x00e7  */
                    @Override // p000X.InterfaceC21340rU
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void start() {
                        boolean z6;
                        boolean z7;
                        String str;
                        C04g c04gA00;
                        if (this.A0A.A05) {
                            z6 = true;
                        } else {
                            AbstractC23000uN.A00().CaA("UnexplainedAppDeathDetector");
                            z6 = false;
                        }
                        C19740oc.A0G.add("UnexplainedAppDeathDetector");
                        C20390pk c20390pk = (C20390pk) this.A06.get();
                        if (c20390pk.A07) {
                            C0v3 c0v3 = this.A05;
                            File fileA03 = c0v3.A03(c0v3.A07);
                            long jLastModified = AnonymousClass001.A0F(fileA03, "state.txt").lastModified();
                            long jCurrentTimeMillis = System.currentTimeMillis() - (SystemClock.uptimeMillis() - c0v3.A02);
                            int i5 = this.A01;
                            if (i5 <= 0 || jCurrentTimeMillis > 15000 + jLastModified) {
                                z7 = false;
                                if (AbstractC23020uP.A04) {
                                    i5 = 1;
                                    boolean zA05 = c20390pk.A05();
                                    if (!AbstractC20400pl.A01(EnumC20410pm.JAVA, c20390pk.A01) && !AnonymousClass001.A1R(fileA03, "critical_suppl_java_detect_prop.txt") && !AnonymousClass001.A1R(fileA03, "critical_java_prop.txt") && !AnonymousClass001.A1R(fileA03, "critical_java_detect_prop.txt")) {
                                        C18960nH.A0F("lacrima", "Java state with no java report, reporting as fad");
                                    }
                                    AbstractC22980uL.A00("UnexplainedAppDeathDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                                    C19700oY c19700oYA00 = C19700oY.A00();
                                    if (!AbstractC20300pb.A00()) {
                                        if (i5 > 0) {
                                            C19700oY.A02(AbstractC19630oQ.A1E, c19700oYA00, i5);
                                        }
                                        C19700oY.A02(AbstractC19630oQ.A3P, c19700oYA00, jLastModified / 1000);
                                        C19700oY.A02(AbstractC19630oQ.A1g, c19700oYA00, System.currentTimeMillis() / 1000);
                                        c19700oYA00.A0A(AbstractC19630oQ.A5J, "unexplained");
                                        AbstractC23020uP.A00(c19700oYA00);
                                        this.A04.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, this);
                                    }
                                    if (c20390pk.A06) {
                                        this.A04.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
                                        return;
                                    }
                                    return;
                                }
                                if (z6) {
                                    str = " - Dry run... do not assemble ufad report.";
                                } else {
                                    String strA02 = AbstractC12590aM.A02("fb.report_source");
                                    if ("jest_e2e".equals(strA02)) {
                                        str = "Ignore ufads on jest test runs.";
                                    } else if ("sapienz".equals(strA02) && c20390pk.A02 == 'f') {
                                        str = "Ignore f states on sapienz runs.";
                                    } else {
                                        if (!c20390pk.A06) {
                                            if (!z7) {
                                                char c = c20390pk.A02;
                                                if (c == C0a6.A00(C0RG.A02) || c == C0a6.A00(C0RG.A04) || c == C0a6.A00(C0RG.A03)) {
                                                    if (!this.A07) {
                                                        i5 = this.A00;
                                                        if (i5 <= 0) {
                                                            i5 = 0;
                                                        }
                                                    }
                                                } else if (!this.A09) {
                                                    i5 = this.A02;
                                                    if (i5 <= 0) {
                                                    }
                                                }
                                            } else if (!this.A08) {
                                            }
                                        }
                                        boolean zA052 = c20390pk.A05();
                                        if (!AbstractC20400pl.A01(EnumC20410pm.JAVA, c20390pk.A01)) {
                                        }
                                    }
                                }
                                C18960nH.A0F("lacrima", str);
                            } else {
                                C20590qA c20590qA = C20590qA.A03;
                                if (c20590qA == null) {
                                    throw AnonymousClass001.A0P("Did you call PreviousSessionHelper.init?");
                                }
                                int iA01 = c20590qA.A01();
                                if (Build.VERSION.SDK_INT >= 30 && iA01 != 0 && (c04gA00 = this.A03.A00(iA01)) != null) {
                                    String strA08 = c04gA00.A08();
                                    if (c04gA00.A03() == 10 && strA08 != null) {
                                        boolean zContains = strA08.toLowerCase(Locale.US).contains("remove task");
                                        z7 = true;
                                        if (!zContains) {
                                        }
                                        if (AbstractC23020uP.A04) {
                                        }
                                    }
                                }
                            }
                        }
                        Map mapSingletonMap = Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_FRONT);
                        if (AbstractC22980uL.A04) {
                            AbstractC22980uL.A01("UnexplainedAppDeathDetector", mapSingletonMap);
                        }
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            default:
                return null;
        }
    }

    public C269617f(C19260nm c19260nm, InterfaceC12750aj interfaceC12750aj, int i, int i2, int i3, int i4, boolean z, boolean z2, boolean z3, boolean z4) {
        this.f45$t = i4;
        this.A04 = interfaceC12750aj;
        this.A03 = c19260nm;
        this.A08 = z;
        this.A02 = i;
        this.A06 = z2;
        this.A00 = i2;
        this.A07 = z3;
        this.A01 = i3;
        this.A05 = z4;
    }
}
