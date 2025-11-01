package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.location.LocationComponentCompassEngine;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;
import java.util.Map;
import java.util.Properties;

/* renamed from: X.17c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C269317c implements InterfaceC20940qo {

    /* renamed from: $t */
    public final int f42$t;
    public final int A00;
    public final Object A01;
    public final boolean A02;

    public C269317c(InterfaceC12750aj interfaceC12750aj, int i, int i2, boolean z) {
        this.f42$t = i2;
        switch (i2) {
            case 0:
            case 3:
                this.A01 = interfaceC12750aj;
                this.A02 = z;
                this.A00 = i;
                break;
            case 1:
            case 2:
            default:
                this.A01 = interfaceC12750aj;
                this.A02 = z;
                this.A00 = i;
                break;
        }
    }

    @Override // p000X.InterfaceC20940qo
    public /* bridge */ /* synthetic */ Object AJC(C21070r1 c21070r1) {
        switch (this.f42$t) {
            case 0:
                final C0v3 c0v3A05 = c21070r1.A05();
                final C19740oc c19740ocA04 = c21070r1.A04();
                final InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A01;
                final boolean z = this.A02;
                final int i = this.A00;
                return new InterfaceC21340rU(c19740ocA04, c0v3A05, interfaceC12750aj, i, z) { // from class: X.00m
                    public final int A00;
                    public final C19740oc A01;
                    public final C0v3 A02;
                    public final InterfaceC12750aj A03;
                    public final boolean A04;

                    public static Properties A00(File file) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        Properties properties = new Properties();
                        if (file == null) {
                            return properties;
                        }
                        try {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            try {
                                properties.load(fileInputStream);
                                fileInputStream.close();
                                return properties;
                            } finally {
                            }
                        } catch (IOException e) {
                            AbstractC23000uN.A02("lacrima", "Error while reading Anr report", e).C3q("ReadAnrReport", e, null);
                            return properties;
                        }
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A03;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
                    /* JADX WARN: Removed duplicated region for block: B:58:0x0138  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x0159 A[PHI: r4
                      0x0159: PHI (r4v1 java.util.Properties) = (r4v0 java.util.Properties), (r4v0 java.util.Properties), (r4v9 java.util.Properties) binds: [B:20:0x0086, B:22:0x008a, B:24:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // p000X.InterfaceC21340rU
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void start() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        int i2;
                        boolean z2;
                        C19740oc.A0G.add("AnrAppDeathDetector");
                        AbstractC23000uN.A00().CaA("AnrAppDeathDetector");
                        C18960nH.A0O("lacrima", "Start AnrAppDeathDetector... %s", getClass().getName());
                        C20390pk c20390pk = (C20390pk) this.A03.get();
                        if (c20390pk.A07) {
                            C0v3 c0v3 = this.A02;
                            File fileA03 = c0v3.A03(c0v3.A07);
                            if (fileA03 != null) {
                                File[] fileArrListFiles = fileA03.listFiles(new AnonymousClass183(this, 0));
                                File file = null;
                                if (fileArrListFiles != null) {
                                    int i3 = -1;
                                    File file2 = null;
                                    for (File file3 : fileArrListFiles) {
                                        try {
                                            int i4 = Integer.parseInt(file3.getName().replace("anr_report_", "").replace(".dmp", ""));
                                            if (i4 > i3) {
                                                file2 = file3;
                                                i3 = i4;
                                            }
                                        } catch (NumberFormatException e) {
                                            C18960nH.A0O("lacrima", "Invalid anr report name %s", file3.getName(), e);
                                            AbstractC23000uN.A00().C3q("InvalidAnrReportName", e, null);
                                        }
                                    }
                                    file = file2;
                                }
                                Properties propertiesA00 = null;
                                if (AbstractC23020uP.A04 || c20390pk.A06) {
                                    i2 = 1;
                                    if (c20390pk.A03()) {
                                        AbstractC22980uL.A00("AnrAppDeathDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                                        File fileA0F = AnonymousClass001.A0F(fileA03, "anr_state.txt");
                                        C19700oY c19700oYA00 = C19700oY.A00();
                                        if (!AbstractC20300pb.A00()) {
                                            if (i2 > 0) {
                                                C19700oY.A02(AbstractC19630oQ.A1E, c19700oYA00, i2);
                                            }
                                            C19700oY.A02(AbstractC19630oQ.A3P, c19700oYA00, (file != null ? file.lastModified() : fileA0F.lastModified()) / 1000);
                                            C19700oY.A02(AbstractC19630oQ.A1g, c19700oYA00, System.currentTimeMillis() / 1000);
                                            if (file != null) {
                                                c19700oYA00.A0B(C19690oW.A02, EnumC20320pd.CRITICAL_REPORT, file);
                                                if (propertiesA00 == null) {
                                                    propertiesA00 = A00(file);
                                                }
                                                if (!c20390pk.A06) {
                                                    z2 = !"true".equals(propertiesA00.getProperty(AbstractC19630oQ.A9C.name));
                                                } else if ("true".equals(propertiesA00.getProperty(AbstractC19630oQ.A01.name))) {
                                                    boolean zEquals = "true".equals(propertiesA00.getProperty(AbstractC19630oQ.A9C.name));
                                                    z2 = true;
                                                    if (zEquals) {
                                                    }
                                                }
                                            }
                                            z2 = false;
                                        } else if (file != null) {
                                            if (propertiesA00 == null) {
                                            }
                                            if (!c20390pk.A06) {
                                            }
                                        } else {
                                            z2 = false;
                                        }
                                        if (!AbstractC20300pb.A00()) {
                                            AbstractC23020uP.A00(c19700oYA00);
                                            this.A01.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, this);
                                        }
                                        if (z2) {
                                            if (file != null) {
                                                c19700oYA00.A0B(C19690oW.A02, EnumC20320pd.LARGE_REPORT, file);
                                            }
                                            this.A01.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    propertiesA00 = A00(file);
                                    if (!"true".equals(propertiesA00.getProperty(AbstractC19630oQ.A01.name))) {
                                        if (!this.A04) {
                                            i2 = this.A00;
                                            if (i2 <= 0) {
                                                i2 = 0;
                                            }
                                        }
                                    }
                                    if (c20390pk.A03()) {
                                    }
                                }
                            }
                        }
                        Map mapSingletonMap = Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_FRONT);
                        if (AbstractC22980uL.A04) {
                            AbstractC22980uL.A01("AnrAppDeathDetector", mapSingletonMap);
                        }
                    }

                    {
                        this.A02 = c0v3A05;
                        this.A01 = c19740ocA04;
                        this.A03 = interfaceC12750aj;
                        this.A04 = z;
                        this.A00 = i;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            case 1:
                final InterfaceC12750aj interfaceC12750aj2 = (InterfaceC12750aj) this.A01;
                final boolean z2 = this.A02;
                final int i2 = this.A00;
                final C0v3 c0v3A0D = AnonymousClass001.A0D(c21070r1);
                final C19740oc c19740ocA0B = AnonymousClass001.A0B(c21070r1);
                return new InterfaceC21340rU(c19740ocA0B, c0v3A0D, interfaceC12750aj2, i2, z2) { // from class: X.0td
                    public int A00;
                    public boolean A01;
                    public final C19740oc A02;
                    public final C0v3 A03;
                    public final InterfaceC12750aj A04;

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A0F;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public void start() {
                        int i3;
                        C20390pk c20390pk = (C20390pk) this.A04.get();
                        if (c20390pk.A07) {
                            if (AbstractC23020uP.A04 || c20390pk.A06) {
                                i3 = 1;
                            } else if (!this.A01) {
                                i3 = this.A00;
                                if (i3 <= 0) {
                                    i3 = 0;
                                }
                            }
                            char c = c20390pk.A01;
                            if (AbstractC20400pl.A01(EnumC20410pm.JAVA, c)) {
                                C0v3.A0A = EnumC22360tE.A0F;
                                AbstractC22980uL.A00("JavaAppDeathEarlyDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                                C19700oY c19700oYA00 = C19700oY.A00();
                                if (i3 > 0) {
                                    C19700oY.A02(AbstractC19630oQ.A1E, c19700oYA00, i3);
                                }
                                C19700oY.A02(AbstractC19630oQ.A1g, c19700oYA00, AnonymousClass001.A06());
                                AbstractC23020uP.A00(c19700oYA00);
                                c19700oYA00.A0A(AbstractC19630oQ.A4k, String.valueOf(c));
                                if (AbstractC20300pb.A00()) {
                                    AnonymousClass001.A17(c19700oYA00, this.A02, this);
                                    return;
                                }
                                return;
                            }
                        }
                        Map mapSingletonMap = Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_FRONT);
                        if (AbstractC22980uL.A04) {
                            AbstractC22980uL.A01("JavaAppDeathEarlyDetector", mapSingletonMap);
                        }
                    }

                    {
                        this.A03 = c0v3A0D;
                        this.A02 = c19740ocA0B;
                        this.A04 = interfaceC12750aj2;
                        this.A01 = z2;
                        this.A00 = i2;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            case 2:
                final InterfaceC12750aj interfaceC12750aj3 = (InterfaceC12750aj) this.A01;
                final boolean z3 = this.A02;
                final int i3 = this.A00;
                final C0v3 c0v3A0D2 = AnonymousClass001.A0D(c21070r1);
                final C19740oc c19740ocA0B2 = AnonymousClass001.A0B(c21070r1);
                return new InterfaceC21340rU(c19740ocA0B2, c0v3A0D2, interfaceC12750aj3, i3, z3) { // from class: X.0tb
                    public final C19740oc A00;
                    public final int A01;
                    public final C0v3 A02;
                    public final InterfaceC12750aj A03;
                    public final boolean A04;

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A04;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
                    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
                    @Override // p000X.InterfaceC21340rU
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void start() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
                        int i4;
                        C20390pk c20390pk = (C20390pk) this.A03.get();
                        if (c20390pk.A07) {
                            C0v3 c0v3 = this.A02;
                            File fileA03 = c0v3.A03(c0v3.A07);
                            if (fileA03 != null) {
                                File[] fileArrListFiles = fileA03.listFiles(new AnonymousClass185(this, 0));
                                File file = null;
                                if (fileArrListFiles != null) {
                                    int i5 = -1;
                                    for (File file2 : fileArrListFiles) {
                                        try {
                                            int i6 = Integer.parseInt(file2.getName().replace("anr_report_", "").replace(".dmp", ""));
                                            if (i6 > i5) {
                                                file = file2;
                                                i5 = i6;
                                            }
                                        } catch (NumberFormatException unused) {
                                        }
                                    }
                                }
                                if (AbstractC23020uP.A04 || c20390pk.A06) {
                                    i4 = 1;
                                    if (c20390pk.A03()) {
                                        C0v3.A0A = EnumC22360tE.A04;
                                        AbstractC22980uL.A00("AnrAppDeathEarlyDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                                        File fileA0F = AnonymousClass001.A0F(fileA03, "anr_state.txt");
                                        C19700oY c19700oYA00 = C19700oY.A00();
                                        if (i4 > 0) {
                                            C19700oY.A02(AbstractC19630oQ.A1E, c19700oYA00, i4);
                                        }
                                        C19700oY.A02(AbstractC19630oQ.A3P, c19700oYA00, (file != null ? file.lastModified() : fileA0F.lastModified()) / 1000);
                                        C19700oY.A02(AbstractC19630oQ.A1g, c19700oYA00, System.currentTimeMillis() / 1000);
                                        if (file != null) {
                                            c19700oYA00.A0B(C19690oW.A02, EnumC20320pd.CRITICAL_REPORT, file);
                                        }
                                        AbstractC23020uP.A00(c19700oYA00);
                                        if (AbstractC20300pb.A00()) {
                                            AnonymousClass001.A17(c19700oYA00, this.A00, this);
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    Properties properties = new Properties();
                                    if (file != null) {
                                        try {
                                            FileInputStream fileInputStream = new FileInputStream(file);
                                            try {
                                                properties.load(fileInputStream);
                                                fileInputStream.close();
                                            } finally {
                                            }
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    if (!"true".equals(properties.getProperty(AbstractC19630oQ.A01.name))) {
                                        if (!this.A04) {
                                            i4 = this.A01;
                                            if (i4 <= 0) {
                                                i4 = 0;
                                            }
                                        }
                                    }
                                    if (c20390pk.A03()) {
                                    }
                                }
                            }
                        }
                        Map mapSingletonMap = Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_FRONT);
                        if (AbstractC22980uL.A04) {
                            AbstractC22980uL.A01("AnrAppDeathEarlyDetector", mapSingletonMap);
                        }
                    }

                    {
                        this.A02 = c0v3A0D2;
                        this.A00 = c19740ocA0B2;
                        this.A03 = interfaceC12750aj3;
                        this.A04 = z3;
                        this.A01 = i3;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
            default:
                final C0v3 c0v3A052 = c21070r1.A05();
                final C19740oc c19740ocA042 = c21070r1.A04();
                final InterfaceC12750aj interfaceC12750aj4 = (InterfaceC12750aj) this.A01;
                final boolean z4 = this.A02;
                final int i4 = this.A00;
                return new InterfaceC21340rU(c19740ocA042, c0v3A052, interfaceC12750aj4, i4, z4) { // from class: X.0tj
                    public int A00;
                    public boolean A01;
                    public final C19740oc A02;
                    public final C0v3 A03;
                    public final InterfaceC12750aj A04;

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ C22370tF getLimiter() {
                        return null;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public EnumC22360tE getName() {
                        return EnumC22360tE.A0E;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public void start() {
                        int i5;
                        C19740oc.A0G.add("JavaAppDeathDetector");
                        AbstractC23000uN.A00().CaA("JavaAppDeathDetector");
                        C18960nH.A0O("lacrima", "Start JavaAppDeathCrashDetector... %s", AnonymousClass001.A0Y(this));
                        C20390pk c20390pk = (C20390pk) this.A04.get();
                        if (c20390pk.A07) {
                            if (AbstractC23020uP.A04 || c20390pk.A06) {
                                i5 = 1;
                            } else if (!this.A01) {
                                i5 = this.A00;
                                if (i5 <= 0) {
                                    i5 = 0;
                                }
                            }
                            char c = c20390pk.A01;
                            if (AbstractC20400pl.A01(EnumC20410pm.JAVA, c)) {
                                AbstractC22980uL.A00("JavaAppDeathDetector", Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_BACK));
                                C19700oY c19700oYA00 = C19700oY.A00();
                                if (!AbstractC20300pb.A00()) {
                                    if (i5 > 0) {
                                        C19700oY.A02(AbstractC19630oQ.A1E, c19700oYA00, i5);
                                    }
                                    C19700oY.A02(AbstractC19630oQ.A1g, c19700oYA00, AnonymousClass001.A06());
                                    AbstractC23020uP.A00(c19700oYA00);
                                    c19700oYA00.A0A(AbstractC19630oQ.A4k, String.valueOf(c));
                                    this.A02.A09(c19700oYA00, EnumC20320pd.CRITICAL_REPORT, this);
                                }
                                C0v3 c0v3 = this.A03;
                                if (AnonymousClass001.A1R(c0v3.A03(c0v3.A07), "large_suppl_java_detect_prop.txt")) {
                                    this.A02.A09(c19700oYA00, EnumC20320pd.LARGE_REPORT, this);
                                    return;
                                }
                                return;
                            }
                        }
                        Map mapSingletonMap = Collections.singletonMap("detected", ConstantsKt.CAMERA_ID_FRONT);
                        if (AbstractC22980uL.A04) {
                            AbstractC22980uL.A01("JavaAppDeathDetector", mapSingletonMap);
                        }
                    }

                    {
                        this.A03 = c0v3A052;
                        this.A02 = c19740ocA042;
                        this.A04 = interfaceC12750aj4;
                        this.A01 = z4;
                        this.A00 = i4;
                    }

                    @Override // p000X.InterfaceC21340rU
                    public /* synthetic */ int getHealthEventSamplingRate() {
                        return LocationComponentCompassEngine.SENSOR_DELAY_MICROS;
                    }
                };
        }
    }
}
