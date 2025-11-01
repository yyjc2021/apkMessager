package p000X;

import android.os.Build;
import android.os.SystemClock;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.File;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.0rV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C21350rV implements InterfaceC21340rU {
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

    /* JADX WARN: Removed duplicated region for block: B:17:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    @Override // p000X.InterfaceC21340rU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void start() {
        int i;
        boolean zA1N = AnonymousClass001.A1N(this.A0A.A05 ? 1 : 0);
        C20390pk c20390pk = (C20390pk) this.A06.get();
        if (c20390pk.A07) {
            C0v3 c0v3 = this.A05;
            File fileA03 = c0v3.A03(c0v3.A07);
            final long jLastModified = AnonymousClass001.A0F(fileA03, "state.txt").lastModified();
            final long jCurrentTimeMillis = System.currentTimeMillis() - (SystemClock.uptimeMillis() - c0v3.A02);
            C17T c17t = new C17T(new InterfaceC12750aj() { // from class: X.0tf
                @Override // p000X.InterfaceC12750aj
                public final Object get() {
                    return this.A02.A00(jCurrentTimeMillis, jLastModified);
                }
            }, 1);
            if (AbstractC23020uP.A04) {
                i = 1;
                boolean zA05 = c20390pk.A05();
                if ((AbstractC20400pl.A01(EnumC20410pm.JAVA, c20390pk.A01) && !AnonymousClass001.A1R(fileA03, "critical_suppl_java_detect_prop.txt") && !AnonymousClass001.A1R(fileA03, "critical_java_prop.txt") && !AnonymousClass001.A1R(fileA03, "critical_java_detect_prop.txt")) || zA05) {
                    C0v3.A0A = EnumC22360tE.A0W;
                    AbstractC22980uL.A00("UnexplainedAppDeathEarlyDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                    C19700oY c19700oYA00 = C19700oY.A00();
                    if (i > 0) {
                        C19700oY.A02(AbstractC19630oQ.A1E, c19700oYA00, i);
                    }
                    C19700oY.A02(AbstractC19630oQ.A3P, c19700oYA00, jLastModified / 1000);
                    C19700oY.A02(AbstractC19630oQ.A1g, c19700oYA00, System.currentTimeMillis() / 1000);
                    c19700oYA00.A0A(AbstractC19630oQ.A5J, "unexplained");
                    AbstractC23020uP.A00(c19700oYA00);
                    if (AbstractC20300pb.A00()) {
                        AnonymousClass001.A17(c19700oYA00, this.A04, this);
                        return;
                    }
                    return;
                }
            } else if (!zA1N) {
                String strA02 = AbstractC12590aM.A02("fb.report_source");
                if (!"jest_e2e".equals(strA02) && (!"sapienz".equals(strA02) || c20390pk.A02 != 'f')) {
                    if (!c20390pk.A06) {
                        if (!AnonymousClass001.A1U(c17t.get())) {
                            char c = c20390pk.A02;
                            if (c == C0a6.A00(C0RG.A02) || c == C0a6.A00(C0RG.A04) || c == C0a6.A00(C0RG.A03)) {
                                if (!this.A07) {
                                    i = this.A00;
                                    if (i <= 0) {
                                        i = 0;
                                    }
                                }
                            } else if (!this.A09) {
                                i = this.A02;
                                if (i <= 0) {
                                }
                            }
                        } else if (!this.A08) {
                            i = this.A01;
                        }
                    }
                    boolean zA052 = c20390pk.A05();
                    if (AbstractC20400pl.A01(EnumC20410pm.JAVA, c20390pk.A01)) {
                        C0v3.A0A = EnumC22360tE.A0W;
                        AbstractC22980uL.A00("UnexplainedAppDeathEarlyDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                        C19700oY c19700oYA002 = C19700oY.A00();
                        if (i > 0) {
                        }
                        C19700oY.A02(AbstractC19630oQ.A3P, c19700oYA002, jLastModified / 1000);
                        C19700oY.A02(AbstractC19630oQ.A1g, c19700oYA002, System.currentTimeMillis() / 1000);
                        c19700oYA002.A0A(AbstractC19630oQ.A5J, "unexplained");
                        AbstractC23020uP.A00(c19700oYA002);
                        if (AbstractC20300pb.A00()) {
                        }
                    }
                    C0v3.A0A = EnumC22360tE.A0W;
                    AbstractC22980uL.A00("UnexplainedAppDeathEarlyDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                    C19700oY c19700oYA0022 = C19700oY.A00();
                    if (i > 0) {
                    }
                    C19700oY.A02(AbstractC19630oQ.A3P, c19700oYA0022, jLastModified / 1000);
                    C19700oY.A02(AbstractC19630oQ.A1g, c19700oYA0022, System.currentTimeMillis() / 1000);
                    c19700oYA0022.A0A(AbstractC19630oQ.A5J, "unexplained");
                    AbstractC23020uP.A00(c19700oYA0022);
                    if (AbstractC20300pb.A00()) {
                    }
                }
            }
        }
        Map mapSingletonMap = Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_FRONT);
        if (AbstractC22980uL.A04) {
            AbstractC22980uL.A01("UnexplainedAppDeathEarlyDetector", mapSingletonMap);
        }
    }

    public C21350rV(C19260nm c19260nm, C19740oc c19740oc, C0v3 c0v3, C269617f c269617f, InterfaceC12750aj interfaceC12750aj, int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        this.A0A = c269617f;
        this.A05 = c0v3;
        this.A04 = c19740oc;
        this.A09 = z;
        this.A02 = i;
        this.A07 = z2;
        this.A00 = i2;
        this.A08 = z3;
        this.A01 = i3;
        this.A06 = interfaceC12750aj;
        this.A03 = c19260nm;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ Boolean A00(long j, long j2) {
        boolean z;
        C04g c04gA00;
        if (this.A01 <= 0 || j > j2 + 15000) {
            z = false;
        } else {
            C20590qA c20590qA = C20590qA.A03;
            if (c20590qA == null) {
                throw AnonymousClass001.A0P("Did you call PreviousSessionHelper.init?");
            }
            int iA01 = c20590qA.A01();
            if (Build.VERSION.SDK_INT >= 30 && iA01 != 0 && (c04gA00 = this.A03.A00(iA01)) != null) {
                String strA08 = c04gA00.A08();
                if (c04gA00.A03() == 10 && strA08 != null) {
                    z = true;
                    if (!strA08.toLowerCase(Locale.US).contains("remove task")) {
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0W;
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
