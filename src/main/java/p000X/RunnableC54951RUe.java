package p000X;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.Context;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.blescan.BleScanOperation;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.location.foreground.ForegroundLocationFrameworkController;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.base.Preconditions;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.RUe */
/* loaded from: classes10.dex */
public final class RunnableC54951RUe implements Runnable {
    public static final String __redex_internal_original_name = "ForegroundLocationFrameworkController$periodicalLocationCollection$1";
    public int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ForegroundLocationFrameworkController A03;

    public RunnableC54951RUe(Context context, FbUserSession fbUserSession, ForegroundLocationFrameworkController foregroundLocationFrameworkController) {
        this.A03 = foregroundLocationFrameworkController;
        this.A02 = fbUserSession;
        this.A01 = context;
    }

    /* JADX WARN: Code restructure failed: missing block: B:362:0x0401, code lost:
    
        if (((android.net.wifi.WifiManager) r4.getSystemService("wifi")).isScanAlwaysAvailable() != false) goto L363;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:308:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x05cf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:440:0x05e6 A[Catch: Exception -> 0x080c, TryCatch #3 {Exception -> 0x080c, blocks: (B:277:0x0000, B:279:0x0019, B:281:0x0024, B:287:0x0054, B:289:0x0066, B:292:0x0099, B:295:0x00ca, B:298:0x00f6, B:301:0x010f, B:304:0x0159, B:306:0x01be, B:309:0x01c6, B:311:0x01dd, B:312:0x01e4, B:313:0x01ea, B:316:0x01f0, B:318:0x01f7, B:322:0x0215, B:324:0x0230, B:327:0x0238, B:329:0x0253, B:332:0x0259, B:333:0x0280, B:335:0x02af, B:336:0x02be, B:337:0x02c1, B:338:0x02c7, B:339:0x031b, B:340:0x0322, B:341:0x0329, B:342:0x0352, B:433:0x05ab, B:434:0x05ac, B:437:0x05d1, B:438:0x05d7, B:440:0x05e6, B:442:0x05f0, B:444:0x05fe, B:446:0x060f, B:448:0x0615, B:453:0x0635, B:454:0x06a4, B:456:0x06af, B:457:0x06b0, B:499:0x07ed, B:450:0x062e, B:451:0x0632, B:486:0x07db, B:315:0x01ee, B:320:0x0206, B:497:0x07e6, B:500:0x07ee, B:286:0x0047, B:284:0x002e), top: B:513:0x0000, inners: #14, #16 }] */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0633 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r3v107, types: [X.4XG] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws C52308PkN {
        EnumC52186Per enumC52186Per;
        int iResolveName;
        boolean zAddNmeaListener;
        ArrayList arrayListA0v;
        C52305PkK e;
        C42A c42a;
        String str;
        String strA00;
        try {
            ForegroundLocationFrameworkController foregroundLocationFrameworkController = this.A03;
            boolean zA1X = AbstractC93754aD.A1X(foregroundLocationFrameworkController.A08);
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession != null) {
                String str2 = ((FbUserSessionImpl) fbUserSession).A02;
                AbstractC77903je.A01(str2, 817893305, str2, " FbUserSession is propagated incorrectly to ForegroundLocationFrameworkController");
            }
            if (zA1X) {
                FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                if (fbUserSessionImpl.A04) {
                    return;
                }
                try {
                    C273418w.A0A(foregroundLocationFrameworkController.A0E).putBoolean(C18O.A0K(C41563Jjf.A01, fbUserSessionImpl.A00), true).commit();
                } catch (Exception e2) {
                    C273418w.A06(foregroundLocationFrameworkController.A0B).softReport("ForegroundLocationFrameworkController", "Something is wrong when set fresh install pref", e2);
                }
                Integer numA04 = ((C99214kJ) C273418w.A0D(foregroundLocationFrameworkController.A0C)).A04();
                Integer num = C0RG.A0N;
                if (numA04 != num) {
                    int i = this.A00 + 1;
                    this.A00 = i;
                    ForegroundLocationFrameworkController.A04(this.A01, fbUserSession, foregroundLocationFrameworkController, ForegroundLocationFrameworkController.A01(foregroundLocationFrameworkController) << Math.min(i, 4));
                    return;
                }
                this.A00 = 0;
                ForegroundLocationFrameworkController.A04(this.A01, fbUserSession, foregroundLocationFrameworkController, ForegroundLocationFrameworkController.A01(foregroundLocationFrameworkController));
                foregroundLocationFrameworkController.A00 = C273418w.A01(foregroundLocationFrameworkController.A0I);
                C0M4 c0m4 = foregroundLocationFrameworkController.A0L.A00;
                C54376R3b c54376R3b = (C54376R3b) c0m4.get();
                String str3 = foregroundLocationFrameworkController.A03;
                if (str3 != null) {
                    C24750yX.A0G(fbUserSession, 1);
                    c54376R3b.A00();
                    Integer num2 = C0RG.A01;
                    C273418w c273418w = c54376R3b.A0A;
                    c273418w.get();
                    C1BN.A09();
                    long jAxJ = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36592146404409895L, LocationComponentOptions.STALE_STATE_DELAY_MS);
                    if (jAxJ == 0) {
                        jAxJ = LocationComponentOptions.STALE_STATE_DELAY_MS;
                    }
                    Long lValueOf = Long.valueOf(jAxJ);
                    c273418w.get();
                    InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                    FbUserSession fbUserSession2 = C19p.A07;
                    C1BN.A06(interfaceC90234Iy);
                    InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                    long j = LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                    long jAxJ2 = ((MobileConfigUnsafeContext) interfaceC90164IoA08).AxJ(36592146404475432L, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
                    if (jAxJ2 != 0) {
                        j = jAxJ2;
                    }
                    c273418w.get();
                    float fA00 = C1Vd.A00(QD8.A00, ECJ.A0S(), 100);
                    float f = fA00 != 0.0f ? fA00 : 100.0f;
                    c273418w.get();
                    C48173MvG c48173MvG = new C48173MvG(num2, lValueOf, f, j, ((MobileConfigUnsafeContext) ECJ.A0S()).AxJ(36592146404606506L, 10000L), true, false);
                    C273418w c273418w2 = c54376R3b.A0A;
                    c273418w2.get();
                    long jAxJ3 = ((MobileConfigUnsafeContext) ECJ.A0S()).AxJ(36592146404606506L, 10000L);
                    c273418w2.get();
                    C1BN.A09();
                    long jAxJ4 = ((MobileConfigUnsafeContext) C1CO.A08()).AxJ(36592146404409895L, LocationComponentOptions.STALE_STATE_DELAY_MS);
                    if (jAxJ4 == 0) {
                        jAxJ4 = LocationComponentOptions.STALE_STATE_DELAY_MS;
                    }
                    C52757Pss c52757Pss = new C52757Pss();
                    c52757Pss.A01 = jAxJ3;
                    c52757Pss.A00 = jAxJ4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c273418w2.get();
                    long jA0B = C18N.A0B(ECJ.A0S(), 36591785631613057L);
                    c273418w2.get();
                    int iA08 = C18N.A08(ECJ.A0S(), 36591785631678594L);
                    c273418w2.get();
                    int iA082 = C18N.A08(ECJ.A0S(), 36591785632792707L);
                    C52764Psz c52764Psz = new C52764Psz();
                    c52764Psz.A02 = jA0B;
                    c52764Psz.A00 = iA08;
                    c52764Psz.A01 = iA082;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c273418w2.get();
                    String strBGE = ((MobileConfigUnsafeContext) ECJ.A0S()).BGE(36873621381578912L, "");
                    C24750yX.A0C(strBGE);
                    Integer numA01 = C61442qW.A01(num2, strBGE);
                    if (numA01 != num2) {
                        boolean z = numA01 == C0RG.A00;
                        C61442qW c61442qW = (C61442qW) C273418w.A0D(c273418w2);
                        if (C18N.A1V(C1DO.A0A, ECJ.A0S(), 2342153319874101479L)) {
                            try {
                                C273418w.A0G(c61442qW.A01);
                                try {
                                    AbstractC53840Qh6.A00(c61442qW.A00);
                                    C53564QOg.A00();
                                    enumC52186Per = EnumC52186Per.ENABLED;
                                } catch (C52305PkK e3) {
                                    enumC52186Per = e3.state;
                                }
                                C24750yX.A0C(enumC52186Per);
                            } catch (Exception e4) {
                                C273418w.A06(c61442qW.A02).softReport("ForegroundLocationFrameworkConfig", "Exception getting ble scanner state", e4);
                            }
                            boolean zA1X2 = enumC52186Per == EnumC52186Per.ENABLED ? C18N.A1X(C1CO.A08(), 2342153319874035942L) : false;
                            c273418w2.get();
                            String strBGE2 = ((MobileConfigUnsafeContext) ECJ.A0S()).BGE(36873621381644449L, "");
                            C24750yX.A0C(strBGE2);
                            Integer numA012 = C61442qW.A01(num2, strBGE2);
                            if (numA012 != num2) {
                                boolean z2 = numA012 == C0RG.A00;
                                c273418w2.get();
                                String strBGE3 = ((MobileConfigUnsafeContext) ECJ.A0S()).BGE(36873621381775523L, "");
                                C24750yX.A0C(strBGE3);
                                Integer numA013 = C61442qW.A01(num2, strBGE3);
                                if (numA013 != num2) {
                                    boolean z3 = numA013 == C0RG.A00;
                                    Boolean boolValueOf = Boolean.valueOf(AbstractC93754aD.A1X(c54376R3b.A06));
                                    C51718Oyn c4xg = (C51718Oyn) AbstractC93744aC.A0f(c54376R3b.A04, 131437);
                                    c54376R3b.A0E = c4xg;
                                    C54046Qn1 c54046Qn1 = (C54046Qn1) C273418w.A0D(c54376R3b.A05);
                                    try {
                                        C54046Qn1.A04(c54046Qn1, true);
                                        C54046Qn1.A02(c54046Qn1, false);
                                        C54046Qn1.A03(c54046Qn1, false);
                                        C54046Qn1.A05(c54046Qn1, false);
                                        c54046Qn1.A01++;
                                        long jNow = c54046Qn1.A0B.now();
                                        c54046Qn1.A07 = jNow;
                                        c54046Qn1.A08 = jNow;
                                        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                                        AbstractC62122ri abstractC62122riA00 = C54046Qn1.A00(c54046Qn1, "fgl_scan_start");
                                        if (abstractC62122riA00 != null) {
                                            C38941mF c38941mF = C38941mF.A00;
                                            C2L6 c2l6 = new C2L6(c38941mF);
                                            switch (c48173MvG.A03.intValue()) {
                                                case 1:
                                                    strA00 = AbstractC44809L6o.A00(188);
                                                    break;
                                                case 2:
                                                    strA00 = AbstractC44809L6o.A00(234);
                                                    break;
                                                default:
                                                    strA00 = AbstractC44809L6o.A00(89);
                                                    break;
                                            }
                                            c2l6.A0r("priority", strA00);
                                            c2l6.A0o("desired_age_ms", c48173MvG.A01);
                                            c2l6.A0m("desired_accuracy_meters", c48173MvG.A00);
                                            c2l6.A0o("timeout_ms", c48173MvG.A02);
                                            String strA002 = AbstractC44809L6o.A00(306);
                                            c2l6.A0k(c48173MvG.A04, strA002);
                                            c2l6.A0q(AbstractC44809L6o.A00(303), null);
                                            abstractC62122riA00.A04(c2l6, "location_manager_params");
                                            C2L6 c2l62 = new C2L6(c38941mF);
                                            c2l62.A0o("timeout_ms", c52757Pss.A01);
                                            c2l62.A0o(strA002, c52757Pss.A00);
                                            abstractC62122riA00.A04(c2l62, "wifi_scan_params");
                                            abstractC62122riA00.A0A("is_high_freq", false);
                                            abstractC62122riA00.A03();
                                        }
                                    } catch (IllegalStateException unused) {
                                    }
                                    C52698Prq c52698Prq = new C52698Prq();
                                    c52698Prq.A07 = z;
                                    c52698Prq.A01 = c48173MvG;
                                    c52698Prq.A08 = z2;
                                    c52698Prq.A03 = c52757Pss;
                                    c52698Prq.A02 = AnonymousClass429.A00();
                                    c52698Prq.A05 = zA1X2;
                                    c52698Prq.A00 = c52764Psz;
                                    c52698Prq.A06 = z3;
                                    c52698Prq.A04 = boolValueOf;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    MJh mJh = MJh.A0Q;
                                    synchronized (c4xg) {
                                        try {
                                            C54713RJu c54713RJu = new C54713RJu();
                                            C54713RJu c54713RJu2 = new C54713RJu();
                                            C54713RJu c54713RJu3 = new C54713RJu();
                                            if (c52698Prq.A07) {
                                                C45197LWs c45197LWs = (C45197LWs) c4xg.A0B.get();
                                                c45197LWs.A05(c52698Prq.A01, C54376R3b.__redex_internal_original_name, mJh);
                                                c45197LWs.addListener(new RunnableC54971RVb(c45197LWs, c4xg, c52698Prq, c54713RJu, c54713RJu2, c54713RJu3), c4xg.A09);
                                                c4xg.A03 = c45197LWs;
                                            }
                                            if (c52698Prq.A08) {
                                                C51717Oym c51717Oym = (C51717Oym) c4xg.A0C.get();
                                                C52757Pss c52757Pss2 = c52698Prq.A03;
                                                synchronized (c51717Oym) {
                                                    try {
                                                        try {
                                                            Preconditions.checkNotNull(c52757Pss2);
                                                            Preconditions.checkState(!c51717Oym.A0A, "already running");
                                                            Preconditions.checkState(!c51717Oym.isDone(), "already done");
                                                            c51717Oym.A0A = true;
                                                            c51717Oym.A06 = c52757Pss2;
                                                            c42a = c51717Oym.A05;
                                                        } catch (C52308PkN e5) {
                                                            C51717Oym.A00(c51717Oym);
                                                            c51717Oym.A04(e5);
                                                        }
                                                        try {
                                                            if (c42a.A00.getPackageManager().hasSystemFeature("android.hardware.wifi")) {
                                                                String strA003 = AbstractC76793hO.A00(132);
                                                                Context context = c42a.A00;
                                                                if (context.checkCallingOrSelfPermission(strA003) != 0 || !C42A.A00(c42a) || context.checkCallingOrSelfPermission("android.permission.CHANGE_WIFI_STATE") != 0) {
                                                                    throw new C52308PkN(PeV.PERMISSION_DENIED);
                                                                }
                                                                try {
                                                                    str = "wifi";
                                                                } catch (SecurityException unused2) {
                                                                }
                                                                if (!((WifiManager) context.getSystemService("wifi")).isWifiEnabled()) {
                                                                    try {
                                                                        str = "wifi";
                                                                    } catch (SecurityException unused3) {
                                                                    }
                                                                }
                                                                C42F c42f = c51717Oym.A04;
                                                                ArrayList arrayListA04 = c42f.A04(false);
                                                                c51717Oym.A07.A00(arrayListA04);
                                                                long j2 = c51717Oym.A06.A00;
                                                                C0Js c0Js = c51717Oym.A03;
                                                                ArrayList arrayListA00 = C4TY.A00(arrayListA04, j2, c0Js.now());
                                                                if (arrayListA00 == null || arrayListA00.isEmpty()) {
                                                                    long j3 = c51717Oym.A06.A01;
                                                                    if (j3 == 0) {
                                                                        throw new C52308PkN(PeV.TIMEOUT);
                                                                    }
                                                                    c51717Oym.A09 = c51717Oym.A08.schedule(new RunnableC54812ROe(c51717Oym), j3, TimeUnit.MILLISECONDS);
                                                                    Oqu oqu = new Oqu(c51717Oym, 1);
                                                                    c51717Oym.A00 = oqu;
                                                                    C03Z.A00(oqu, c51717Oym.A01, new IntentFilter("android.net.wifi.SCAN_RESULTS"));
                                                                    if (C42F.A00() && C42F.A01(c42f, false)) {
                                                                        WifiManager wifiManager = (WifiManager) c42f.A01.getSystemService(str);
                                                                        C0ET.A00();
                                                                        boolean zStartScan = wifiManager.startScan();
                                                                        if (zStartScan) {
                                                                            C42E c42e = c42f.A07;
                                                                            if (c42e != null) {
                                                                                C62112rg c62112rgA0A = C18O.A0A(c42e.A00, "wifi_scan_operation_active_scan_triggered");
                                                                                if (c62112rgA0A.isSampled()) {
                                                                                    c62112rgA0A.A7f("caller", C54376R3b.__redex_internal_original_name);
                                                                                    c62112rgA0A.Beo();
                                                                                }
                                                                            }
                                                                            C42B c42b = c42f.A04;
                                                                            if (c42b != null) {
                                                                                C0Iy c0Iy = c42b.A00;
                                                                                synchronized (c0Iy) {
                                                                                    try {
                                                                                        c0Iy.A00.wifiScanCount++;
                                                                                    } catch (Throwable th) {
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        if (zStartScan) {
                                                                        }
                                                                    }
                                                                    throw new C52308PkN(PeV.UNKNOWN_ERROR);
                                                                }
                                                                ArrayList arrayListA002 = C4UK.A00(c51717Oym.A02, c0Js, arrayListA00);
                                                                C51717Oym.A00(c51717Oym);
                                                                c51717Oym.A03(arrayListA002);
                                                            }
                                                        } catch (Exception unused4) {
                                                        }
                                                        throw new C52308PkN(PeV.NOT_SUPPORTED);
                                                    } finally {
                                                    }
                                                }
                                                c51717Oym.addListener(new RVc(c4xg, c52698Prq, c51717Oym, c54713RJu2, c54713RJu, c54713RJu3), c4xg.A09);
                                                c4xg.A05 = c51717Oym;
                                            }
                                            if (c52698Prq.A05) {
                                                BleScanOperation bleScanOperation = (BleScanOperation) c4xg.A0A.get();
                                                C52764Psz c52764Psz2 = c52698Prq.A00;
                                                synchronized (bleScanOperation) {
                                                    try {
                                                        try {
                                                            Preconditions.checkNotNull(c52764Psz2);
                                                            Preconditions.checkState(!bleScanOperation.A04, "already running");
                                                            Preconditions.checkState(!bleScanOperation.isDone(), "already done");
                                                            bleScanOperation.A01 = c52764Psz2;
                                                            bleScanOperation.A04 = true;
                                                            C53564QOg c53564QOg = bleScanOperation.A02;
                                                            Context context2 = bleScanOperation.A00;
                                                            synchronized (c53564QOg) {
                                                                AbstractC53840Qh6.A00(context2);
                                                                C53564QOg.A00();
                                                                BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                                                                c53564QOg.A02 = defaultAdapter;
                                                                Preconditions.checkNotNull(defaultAdapter);
                                                                BluetoothLeScanner bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner();
                                                                c53564QOg.A03 = bluetoothLeScanner;
                                                                if (bluetoothLeScanner == null) {
                                                                    throw new C52305PkK(EnumC52186Per.UNKNOWN_ERROR);
                                                                }
                                                            }
                                                            bleScanOperation.A03.execute(new RLU(bleScanOperation));
                                                        } catch (C52305PkK e6) {
                                                            e = e6;
                                                            BleScanOperation.A00(bleScanOperation);
                                                            bleScanOperation.A04(e);
                                                            bleScanOperation.addListener(new RVd(bleScanOperation, c4xg, c52698Prq, c54713RJu3, c54713RJu, c54713RJu2), c4xg.A09);
                                                            c4xg.A01 = bleScanOperation;
                                                            C51718Oyn.A01(c4xg, c52698Prq, c54713RJu.value, c54713RJu2.value, c54713RJu3.value);
                                                            O55 o55 = new O55(fbUserSession, c54376R3b, c4xg, str3, 2);
                                                            iResolveName = ReqContextTypeResolver.resolveName(AnonymousClass000.A00(129));
                                                            if (C0w1.A00() != C0w0.NONE) {
                                                                c4xg = new C4XG(c4xg, C54376R3b.__redex_internal_original_name, iResolveName);
                                                            }
                                                            C1E6.A0E(o55, c4xg, C18N.A14(c54376R3b.A02));
                                                            if (!foregroundLocationFrameworkController.A04) {
                                                            }
                                                            synchronized (foregroundLocationFrameworkController) {
                                                            }
                                                        } catch (Exception e7) {
                                                            EnumC52186Per enumC52186Per2 = EnumC52186Per.UNKNOWN_ERROR;
                                                            e = new C52305PkK(AnonymousClass001.A0Z(enumC52186Per2, "Ble scan error: ", AnonymousClass001.A0k()), e7);
                                                            e.state = enumC52186Per2;
                                                            BleScanOperation.A00(bleScanOperation);
                                                            bleScanOperation.A04(e);
                                                            bleScanOperation.addListener(new RVd(bleScanOperation, c4xg, c52698Prq, c54713RJu3, c54713RJu, c54713RJu2), c4xg.A09);
                                                            c4xg.A01 = bleScanOperation;
                                                            C51718Oyn.A01(c4xg, c52698Prq, c54713RJu.value, c54713RJu2.value, c54713RJu3.value);
                                                            O55 o552 = new O55(fbUserSession, c54376R3b, c4xg, str3, 2);
                                                            iResolveName = ReqContextTypeResolver.resolveName(AnonymousClass000.A00(129));
                                                            if (C0w1.A00() != C0w0.NONE) {
                                                            }
                                                            C1E6.A0E(o552, c4xg, C18N.A14(c54376R3b.A02));
                                                            if (!foregroundLocationFrameworkController.A04) {
                                                            }
                                                            synchronized (foregroundLocationFrameworkController) {
                                                            }
                                                        }
                                                    } catch (Throwable th2) {
                                                        throw th2;
                                                    }
                                                }
                                                bleScanOperation.addListener(new RVd(bleScanOperation, c4xg, c52698Prq, c54713RJu3, c54713RJu, c54713RJu2), c4xg.A09);
                                                c4xg.A01 = bleScanOperation;
                                            }
                                            C51718Oyn.A01(c4xg, c52698Prq, c54713RJu.value, c54713RJu2.value, c54713RJu3.value);
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    O55 o5522 = new O55(fbUserSession, c54376R3b, c4xg, str3, 2);
                                    iResolveName = ReqContextTypeResolver.resolveName(AnonymousClass000.A00(129));
                                    if (C0w1.A00() != C0w0.NONE && c4xg != null) {
                                        c4xg = new C4XG(c4xg, C54376R3b.__redex_internal_original_name, iResolveName);
                                    }
                                    C1E6.A0E(o5522, c4xg, C18N.A14(c54376R3b.A02));
                                    if (!foregroundLocationFrameworkController.A04) {
                                        C54376R3b c54376R3b2 = (C54376R3b) c0m4.get();
                                        String str4 = foregroundLocationFrameworkController.A03;
                                        if (str4 != null) {
                                            C48673NGf c48673NGfA03 = ((NNS) C273418w.A0D(c54376R3b2.A08)).A03(C54376R3b.__redex_internal_original_name, mJh);
                                            if (c48673NGfA03 != null) {
                                                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                                                if (!mobileConfigUnsafeContext.Ac4(36310671431566479L) || c54376R3b2.A00 <= 0 || C273418w.A01(c54376R3b2.A0B) - c54376R3b2.A00 >= 1000 * mobileConfigUnsafeContext.AxI(36592146408342070L)) {
                                                    c54376R3b2.A00 = C273418w.A01(c54376R3b2.A0B);
                                                    C273418w c273418w3 = c54376R3b2.A0D;
                                                    C48212Mw1 c48212Mw1 = new C48212Mw1(null, c48673NGfA03, ((C42F) C273418w.A0D(c273418w3)).A02(), null, true, null, null, null, null, null, null, null, null, "FG_LOCATION_CACHE", null, null, null, null, null, null, null, null, null, ((C42F) C273418w.A0D(c273418w3)).A03(Long.MAX_VALUE));
                                                    C0M4 c0m42 = c54376R3b2.A03;
                                                    ((Qml) c0m42.get()).A07(false);
                                                    Qml qml = (Qml) c0m42.get();
                                                    C42H c42h = (C42H) C273418w.A0D(c54376R3b2.A0C);
                                                    synchronized (c42h) {
                                                        try {
                                                            arrayListA0v = AnonymousClass001.A0v(c42h.A02.values());
                                                        } catch (Throwable th4) {
                                                            throw th4;
                                                        }
                                                    }
                                                    C1E6.A0E(new H8A(0), qml.A06(fbUserSession, c48212Mw1, str4, arrayListA0v, false), C18N.A14(c54376R3b2.A02));
                                                }
                                            }
                                            foregroundLocationFrameworkController.A04 = true;
                                        }
                                    }
                                    synchronized (foregroundLocationFrameworkController) {
                                        try {
                                            C0M4 c0m43 = foregroundLocationFrameworkController.A0F.A00;
                                            c0m43.get();
                                            if (C18N.A1X(ECJ.A0S(), 36310671429469313L)) {
                                                c0m43.get();
                                                if (C18N.A0B(ECJ.A0S(), 36592146406113838L) != 0) {
                                                    c0m43.get();
                                                    long jA0B2 = C18N.A0B(ECJ.A0S(), 36592146406244911L);
                                                    try {
                                                        C0M4 c0m44 = foregroundLocationFrameworkController.A0E.A00;
                                                        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m44.get();
                                                        C28051Cd c28051Cd = QD7.A01;
                                                        long jAxM = fbSharedPreferences.AxM(c28051Cd, 0L);
                                                        C0M4 c0m45 = foregroundLocationFrameworkController.A09.A00;
                                                        if (jA0B2 < (((InterfaceC17960lN) c0m45.get()).now() / 1000) - jAxM) {
                                                            c0m43.get();
                                                            long jA0B3 = C18N.A0B(ECJ.A0S(), 36592146406113838L);
                                                            c0m43.get();
                                                            long jA0B4 = C18N.A0B(ECJ.A0S(), 36592146406310448L);
                                                            MYM mym = (MYM) C273418w.A0D(((C54376R3b) c0m4.get()).A09);
                                                            synchronized (mym) {
                                                                zAddNmeaListener = false;
                                                                try {
                                                                    if (C99214kJ.A00(mym.A05, C0RG.A0C, null, null, false) == num && !mym.A0G) {
                                                                        mym.A01 = jA0B3;
                                                                        mym.A00 = mym.A04.now();
                                                                        mym.A0B.clear();
                                                                        NRL nrl = new NRL(mym);
                                                                        mym.A06 = nrl;
                                                                        zAddNmeaListener = mym.A03.addNmeaListener(nrl);
                                                                        if (zAddNmeaListener) {
                                                                            ScheduledExecutorService scheduledExecutorService = mym.A0D;
                                                                            RMS rms = new RMS(mym);
                                                                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                                            mym.A0E = scheduledExecutorService.schedule(rms, jA0B3, timeUnit);
                                                                            if (jA0B4 < jA0B3) {
                                                                                mym.A0F = mym.A0D.schedule(new RMT(mym), jA0B4, timeUnit);
                                                                            }
                                                                            NRJ nrj = new NRJ(mym);
                                                                            mym.A02 = nrj;
                                                                            AbstractC12440a2.A02(nrj, mym.A03, "gps", 0L);
                                                                            mym.A0G = true;
                                                                        }
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    throw th5;
                                                                }
                                                            }
                                                            if (zAddNmeaListener) {
                                                                C48c c48cA0U = C18P.A0U(c0m44);
                                                                c48cA0U.CkB(c28051Cd, ((InterfaceC17960lN) c0m45.get()).now() / 1000);
                                                                c48cA0U.commit();
                                                            }
                                                        }
                                                    } catch (Throwable th6) {
                                                        throw th6;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            throw th7;
                                        }
                                    }
                                    return;
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O("clientSessionId");
                throw C0RU.createAndThrow();
            }
        } catch (Exception e8) {
            ForegroundLocationFrameworkController foregroundLocationFrameworkController2 = this.A03;
            C54046Qn1 c54046Qn12 = (C54046Qn1) C273418w.A0D(foregroundLocationFrameworkController2.A07);
            c54046Qn12.A08 = Long.MIN_VALUE;
            c54046Qn12.A07 = Long.MIN_VALUE;
            C273418w.A06(foregroundLocationFrameworkController2.A0B).softReport("ForegroundLocationFrameworkController", "Something is wrong when requesting location", e8);
        }
    }
}
