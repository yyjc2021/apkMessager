package p000X;

import android.app.Application;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.00L */
/* loaded from: classes.dex */
public final class C00L implements InterfaceC21340rU {
    public final int A00;
    public final Application A01;
    public final C19740oc A02;
    public final C0v3 A03;
    public final InterfaceC12750aj A04;
    public final boolean A05;

    public static void A00(InterfaceC13230bV interfaceC13230bV, C19740oc c19740oc, EnumC20320pd enumC20320pd) {
        InterfaceC21340rU interfaceC21340rUA06 = c19740oc.A06(C00L.class);
        if (interfaceC21340rUA06 != null) {
            c19740oc.A07(interfaceC13230bV, enumC20320pd, interfaceC21340rUA06);
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        AbstractC19750od.A01(enumC20320pd, interfaceC13230bV.B1V(), mapA0w);
        AbstractC23000uN.A00().C3q("NativeCrashDetector.addExtraCollector", AnonymousClass001.A0T("Unable to add extra collector to NativeCrashDetector"), mapA0w);
        C18960nH.A0F("lacrima", "Cannot find registered detector");
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ C22370tF getLimiter() {
        return null;
    }

    @Override // p000X.InterfaceC21340rU
    public EnumC22360tE getName() {
        return EnumC22360tE.A0M;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x008e A[PHI: r4
      0x008e: PHI (r4v2 java.io.File) = (r4v0 java.io.File), (r4v3 java.io.File) binds: [B:120:0x008c, B:131:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00c3 A[PHI: r4
      0x00c3: PHI (r4v1 java.io.File) = (r4v2 java.io.File), (r4v3 java.io.File) binds: [B:122:0x0096, B:131:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC21340rU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void start() {
        int i;
        File fileA0G;
        C19740oc.A0G.add("NativeCrashDetector");
        AbstractC23000uN.A00().CaA("NativeCrashDetector");
        C20390pk c20390pk = (C20390pk) this.A04.get();
        if (c20390pk.A07) {
            if (AbstractC23020uP.A04 || c20390pk.A06) {
                i = 1;
            } else if (!this.A05) {
                i = this.A00;
                if (i <= 0) {
                    i = 0;
                }
            }
            C0v3 c0v3 = this.A03;
            File fileA03 = c0v3.A03(c0v3.A07);
            if (fileA03 != null) {
                File fileA00 = C00N.A00(this.A01, fileA03.getName());
                if (fileA00 == null || fileA00.length() == 0) {
                    C18960nH.A0F("lacrima", "The minidump file is empty!");
                    fileA0G = null;
                    if (fileA00 == null) {
                        if (AbstractC20400pl.A01(EnumC20410pm.NATIVE, c20390pk.A01)) {
                            if (AbstractC23020uP.A04 || c20390pk.A04 != EnumC20420pn.A0a.mSymbol || c20390pk.A06) {
                                AbstractC22980uL.A00("NativeCrashDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                                File fileA0F = AnonymousClass001.A0F(fileA03, "native_state.txt");
                                C19700oY c19700oY = new C19700oY(null);
                                if (!AbstractC20300pb.A00()) {
                                    if (i > 0) {
                                        try {
                                            C19700oY.A02(AbstractC19630oQ.A1E, c19700oY, i);
                                        } catch (Throwable th) {
                                            AbstractC23000uN.A00().C3q("NativeCrashDetectorStart", th, null);
                                            c19700oY.A0A(AbstractC19630oQ.A6Z, th.getMessage());
                                        }
                                    }
                                    c19700oY.A0A(AbstractC19630oQ.A5J, "native_crash");
                                    C19700oY.A02(AbstractC19630oQ.A1g, c19700oY, System.currentTimeMillis() / 1000);
                                    C19700oY.A02(AbstractC19630oQ.A3P, c19700oY, (fileA00 != null ? fileA00.lastModified() : fileA0F.lastModified()) / 1000);
                                    if (fileA00 != null) {
                                        C19700oY.A02(AbstractC19630oQ.A2S, c19700oY, fileA00.lastModified());
                                    }
                                    AbstractC23020uP.A00(c19700oY);
                                    AnonymousClass001.A17(c19700oY, this.A02, this);
                                }
                                if (fileA00 != null) {
                                    C19690oW c19690oW = C19690oW.A08;
                                    EnumC20320pd enumC20320pd = EnumC20320pd.LARGE_REPORT;
                                    c19700oY.A0B(c19690oW, enumC20320pd, fileA00);
                                    if (fileA0G != null) {
                                        c19700oY.A0B(C19690oW.A07, enumC20320pd, fileA0G);
                                    }
                                    C19740oc c19740oc = this.A02;
                                    c19740oc.A0E(enumC20320pd, this);
                                    c19740oc.A08(c19700oY, enumC20320pd, this);
                                    c19740oc.A0D(enumC20320pd, this);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                } else {
                    try {
                        RandomAccessFile randomAccessFileA0I = AnonymousClass001.A0I(fileA00);
                        try {
                            String customData = new MinidumpReader(randomAccessFileA0I).getCustomData(AbstractC19630oQ.A7O.name);
                            if (customData != null && !customData.isEmpty()) {
                                fileA0G = AnonymousClass001.A0G(customData);
                                if (fileA0G.isFile()) {
                                    randomAccessFileA0I.close();
                                }
                            }
                            randomAccessFileA0I.close();
                        } finally {
                        }
                    } catch (Throwable th2) {
                        AbstractC23000uN.A00().C3q("MinidumpLogcat", th2, null);
                        C18960nH.A0I("lacrima", "Could not extract LogcatInterceptor File", th2);
                    }
                    fileA0G = null;
                }
                fileA00.getPath();
                if (c20390pk.A04 == EnumC20420pn.A0Z.mSymbol) {
                }
            }
        }
        Map mapSingletonMap = Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_FRONT);
        if (AbstractC22980uL.A04) {
            AbstractC22980uL.A01("NativeCrashDetector", mapSingletonMap);
        }
    }

    public C00L(Application application, C19740oc c19740oc, C0v3 c0v3, InterfaceC12750aj interfaceC12750aj, int i, boolean z) {
        this.A01 = application;
        this.A03 = c0v3;
        this.A02 = c19740oc;
        this.A05 = z;
        this.A00 = i;
        this.A04 = interfaceC12750aj;
    }

    @Override // p000X.InterfaceC21340rU
    public /* synthetic */ int getHealthEventSamplingRate() {
        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
    }
}
