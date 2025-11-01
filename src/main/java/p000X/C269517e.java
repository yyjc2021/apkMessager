package p000X;

import android.app.Application;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.File;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.17e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C269517e implements InterfaceC20940qo {

    /* renamed from: $t */
    public final int f44$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final boolean A03;

    public C269517e(Application application, InterfaceC12750aj interfaceC12750aj, int i, int i2, boolean z) {
        this.f44$t = i2;
        if (i2 != 0) {
            this.A02 = application;
            this.A01 = interfaceC12750aj;
            this.A03 = z;
            this.A00 = i;
            return;
        }
        this.A01 = application;
        this.A02 = interfaceC12750aj;
        this.A03 = z;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC20940qo
    public final Object AJC(C21070r1 c21070r1) {
        switch (this.f44$t) {
            case 0:
                final Application application = (Application) this.A01;
                final InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A02;
                final boolean z = this.A03;
                final int i = this.A00;
                final C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                final C19740oc c19740ocA0B = AnonymousClass001.A0B(c21070r1);
                return new InterfaceC21340rU(application, c19740ocA0B, c0v3A0D, interfaceC12750aj, i, z) { // from class: X.0te
                    public final C19740oc A00;
                    public final int A01;
                    public final Application A02;
                    public final C0v3 A03;
                    public final InterfaceC12750aj A04;
                    public final boolean A05;

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A0N;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:25:0x0075 A[PHI: r14
                      0x0075: PHI (r14v2 java.io.File) = (r14v1 java.io.File), (r14v3 java.io.File) binds: [B:54:0x0112, B:24:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // p000X.InterfaceC21340rU
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void start() {
                        int i2;
                        File file;
                        AbstractC23000uN.A00().CaA("NativeCrashDetector");
                        C20390pk c20390pk = (C20390pk) this.A04.get();
                        if (c20390pk.A07) {
                            if (AbstractC23020uP.A04 || c20390pk.A06) {
                                i2 = 1;
                            } else if (!this.A05) {
                                i2 = this.A01;
                                if (i2 <= 0) {
                                    i2 = 0;
                                }
                            }
                            C0v3 c0v3 = this.A03;
                            File fileA03 = c0v3.A03(c0v3.A07);
                            if (fileA03 != null) {
                                Application application2 = this.A02;
                                String name = fileA03.getName();
                                File[] fileArrListFiles = application2.getDir("minidumps", 0).listFiles(new AnonymousClass184(2));
                                if (fileArrListFiles != null) {
                                    String strA0W = AnonymousClass001.A0W(name.indexOf(45), name);
                                    int length = fileArrListFiles.length;
                                    for (int i3 = 0; i3 < length; i3++) {
                                        file = fileArrListFiles[i3];
                                        String name2 = file.getName();
                                        if (file.length() == 0) {
                                            break;
                                        }
                                        if (name2.contains(strA0W)) {
                                            if (c20390pk.A04 != EnumC20420pn.A0Z.mSymbol) {
                                                if (AbstractC20400pl.A01(EnumC20410pm.NATIVE, c20390pk.A01)) {
                                                }
                                            } else if (AbstractC23020uP.A04 || c20390pk.A04 != EnumC20420pn.A0a.mSymbol || c20390pk.A06) {
                                                C0v3.A0A = EnumC22360tE.A0N;
                                                AbstractC22980uL.A00("NativeAppDeathEarlyDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                                                File fileA0F = AnonymousClass001.A0F(fileA03, "native_state.txt");
                                                C19700oY c19700oY = new C19700oY(null);
                                                if (i2 > 0) {
                                                    try {
                                                        C19700oY.A02(AbstractC19630oQ.A1E, c19700oY, i2);
                                                    } catch (Throwable th) {
                                                        c19700oY.A0A(AbstractC19630oQ.A6Z, th.getMessage());
                                                    }
                                                }
                                                c19700oY.A0A(AbstractC19630oQ.A5J, "native_crash");
                                                C19700oY.A02(AbstractC19630oQ.A1g, c19700oY, System.currentTimeMillis() / 1000);
                                                C19700oY.A02(AbstractC19630oQ.A3P, c19700oY, (file != null ? file.lastModified() : fileA0F.lastModified()) / 1000);
                                                if (file != null) {
                                                    C19700oY.A02(AbstractC19630oQ.A2S, c19700oY, file.lastModified());
                                                }
                                                AbstractC23020uP.A00(c19700oY);
                                                if (AbstractC20300pb.A00()) {
                                                    AnonymousClass001.A17(c19700oY, this.A00, this);
                                                    return;
                                                }
                                                return;
                                            }
                                        }
                                    }
                                    file = null;
                                    if (AbstractC20400pl.A01(EnumC20410pm.NATIVE, c20390pk.A01)) {
                                    }
                                } else {
                                    file = null;
                                    if (AbstractC20400pl.A01(EnumC20410pm.NATIVE, c20390pk.A01)) {
                                    }
                                }
                            }
                        }
                        Map mapSingletonMap = Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_FRONT);
                        if (AbstractC22980uL.A04) {
                            AbstractC22980uL.A01("NativeAppDeathEarlyDetector", mapSingletonMap);
                        }
                    }

                    {
                        this.A02 = application;
                        this.A03 = c0v3A0D;
                        this.A00 = c19740ocA0B;
                        this.A05 = z;
                        this.A01 = i;
                        this.A04 = interfaceC12750aj;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            case 1:
                Application application2 = (Application) this.A02;
                C0v3 c0v3A05 = c21070r1.A05();
                return new C00L(application2, c21070r1.A04(), c0v3A05, (InterfaceC12750aj) this.A01, this.A00, this.A03);
            default:
                return null;
        }
    }
}
