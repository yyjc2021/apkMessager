package p000X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.AsyncTask;
import android.os.Build;
import android.os.SystemClock;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityNr;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoNr;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrength;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthNr;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.NetworkRegistrationInfo;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.SignalStrength;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyDisplayInfo;
import android.telephony.TelephonyManager;
import android.util.Base64;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.2gs */
/* loaded from: classes2.dex */
public final class C56982gs {
    public SubscriptionManager A02;
    public C56952gp A03;
    public boolean A08;
    public long A0A;
    public long A0B;
    public final C56972gr A0G;
    public final C56962gq A0H;
    public final Context A0N;
    public final C56952gp A0O;
    public volatile boolean A0Q;
    public volatile boolean A0R;
    public volatile boolean A0S;
    public C77403ie A0F = null;
    public C57012gv A0E = null;
    public C57742iH A0D = null;
    public C57022gw A0C = null;
    public SubscriptionManager.OnSubscriptionsChangedListener A01 = null;
    public PhoneStateListener A00 = null;
    public boolean A09 = true;
    public C2L6 A04 = null;
    public String A05 = "";
    public String A06 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
    public boolean A07 = false;
    public final AtomicReference A0P = new AtomicReference();
    public final AtomicReference A0M = new AtomicReference();
    public final AtomicReference A0K = new AtomicReference();
    public final AtomicReference A0L = new AtomicReference();
    public final CopyOnWriteArraySet A0I = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet A0J = new CopyOnWriteArraySet();

    public C56982gs(Context context, C56952gp c56952gp, C56972gr c56972gr, C56962gq c56962gq) {
        this.A0O = c56952gp;
        this.A0H = c56962gq;
        this.A0G = c56972gr;
        this.A0N = context;
        this.A02 = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
        if (this.A0G.A03.A08("android.permission.READ_PHONE_STATE")) {
            A0P(new RunnableC77383ic(this));
        }
        A0M(this);
        if (Build.VERSION.SDK_INT < 29 || this.A0H.A00 <= 0) {
            this.A08 = false;
            return;
        }
        this.A08 = true;
        String str = Build.VERSION.RELEASE;
        if (str == null || !str.equals("10")) {
            return;
        }
        this.A08 = false;
        String[] strArrSplit = Build.ID.split("\\.");
        if (strArrSplit.length > 2) {
            try {
                if (Integer.parseInt(strArrSplit[1]) >= 200305) {
                    this.A08 = true;
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public static C77453ij A04(CellIdentityNr cellIdentityNr, long j) {
        int[] bands = Build.VERSION.SDK_INT >= 30 ? cellIdentityNr.getBands() : new int[0];
        return new C77453ij("nr", A07(cellIdentityNr.getMncString(), cellIdentityNr.getNci(), cellIdentityNr.getMccString()), cellIdentityNr.getMccString(), cellIdentityNr.getMncString(), bands, cellIdentityNr.getPci(), cellIdentityNr.getTac(), cellIdentityNr.getNrarfcn(), Integer.MAX_VALUE, Integer.MAX_VALUE, j, cellIdentityNr.getNci());
    }

    private String A05() {
        TelephonyDisplayInfo telephonyDisplayInfo;
        int overrideNetworkType;
        if (Build.VERSION.SDK_INT < 30 || (telephonyDisplayInfo = (TelephonyDisplayInfo) this.A0K.get()) == null || (overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType()) == 0) {
            return null;
        }
        return overrideNetworkType != 1 ? overrideNetworkType != 2 ? overrideNetworkType != 3 ? overrideNetworkType != 4 ? overrideNetworkType != 5 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "NR_ADVANCED" : "NR_NSA_MMWAVE" : "NR_NSA" : "LTE_ADV_PRO" : "LTE_CA";
    }

    private String A06() {
        ServiceState serviceState;
        if (Build.VERSION.SDK_INT >= 30) {
            synchronized (this) {
                serviceState = (ServiceState) this.A0L.get();
                if (serviceState == null) {
                    if (this.A09) {
                        C1GO c1go = this.A0G.A01;
                        if (!(c1go != null ? c1go.A0I() : false)) {
                            A0M(this);
                            this.A09 = false;
                        }
                    }
                    if (this.A03 != null) {
                        L77 l77 = this.A0G.A03;
                        if (l77.A08("android.permission.READ_PHONE_STATE") && l77.A08("android.permission.ACCESS_COARSE_LOCATION")) {
                            C56952gp c56952gp = this.A03;
                            serviceState = null;
                            if (!C56952gp.A01(c56952gp) && C56952gp.A02(c56952gp)) {
                                try {
                                    TelephonyManager telephonyManager = c56952gp.A00;
                                    C0ET.A00();
                                    serviceState = telephonyManager.getServiceState();
                                } catch (SecurityException unused) {
                                    serviceState = null;
                                }
                            }
                        }
                    }
                    serviceState = null;
                }
            }
            if (serviceState != null) {
                for (NetworkRegistrationInfo networkRegistrationInfo : serviceState.getNetworkRegistrationInfoList()) {
                    if (networkRegistrationInfo.isRegistered() && networkRegistrationInfo.getAvailableServices().contains(2)) {
                        return networkRegistrationInfo.getRegisteredPlmn();
                    }
                }
            }
        }
        return null;
    }

    public static String A07(String str, long j, String str2) {
        try {
            return Base64.encodeToString(MessageDigest.getInstance("SHA-512").digest(AbstractC10760Rg.A12(Long.toString(j), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, str, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, str2).getBytes()), 0);
        } catch (NoSuchAlgorithmException unused) {
            return "anonymized";
        }
    }

    private void A08() {
        A0P(new Runnable() { // from class: X.2gt
            public static final String __redex_internal_original_name = "CellDiagnostics$1";

            public RunnableC56992gt() {
            }

            @Override // java.lang.Runnable
            public void run() {
                C56982gs c56982gs = this.A00;
                if (c56982gs.A03 == null || AsyncTask.SERIAL_EXECUTOR == null) {
                    return;
                }
                L77 l77 = c56982gs.A0G.A03;
                if (l77.A08("android.permission.READ_PHONE_STATE") && l77.A08("android.permission.ACCESS_FINE_LOCATION")) {
                    if (c56982gs.A0F == null) {
                        c56982gs.A0F = new C77403ie(c56982gs);
                    }
                    int i = Build.VERSION.SDK_INT;
                    C56952gp c56952gp = c56982gs.A03;
                    Executor executor = AsyncTask.SERIAL_EXECUTOR;
                    C77403ie c77403ie = c56982gs.A0F;
                    if (i >= 33) {
                        c56952gp.A0C(executor, c77403ie);
                    } else {
                        c56952gp.A0B(executor, c77403ie);
                    }
                }
                if (c56982gs.A0E == null) {
                    c56982gs.A0E = new C57012gv(c56982gs);
                }
                C56952gp c56952gp2 = c56982gs.A03;
                Executor executor2 = AsyncTask.SERIAL_EXECUTOR;
                c56952gp2.A0B(executor2, c56982gs.A0E);
                if (l77.A08("android.permission.ACCESS_FINE_LOCATION")) {
                    if (c56982gs.A0D == null) {
                        c56982gs.A0D = new C57742iH(c56982gs);
                    }
                    int i2 = Build.VERSION.SDK_INT;
                    C56952gp c56952gp3 = c56982gs.A03;
                    if (i2 >= 33) {
                        c56952gp3.A0C(executor2, c56982gs.A0D);
                    } else {
                        c56952gp3.A0B(executor2, c56982gs.A0D);
                    }
                }
                if (c56982gs.A0C == null) {
                    c56982gs.A0C = new C57022gw(c56982gs);
                }
                c56982gs.A03.A0B(executor2, c56982gs.A0C);
            }
        });
    }

    private void A09() {
        C56952gp c56952gp = this.A03;
        if (c56952gp != null) {
            C77403ie c77403ie = this.A0F;
            if (c77403ie != null) {
                c56952gp.A0A(c77403ie);
            }
            C57012gv c57012gv = this.A0E;
            if (c57012gv != null) {
                this.A03.A0A(c57012gv);
            }
            C57742iH c57742iH = this.A0D;
            if (c57742iH != null) {
                this.A03.A0A(c57742iH);
            }
            C57022gw c57022gw = this.A0C;
            if (c57022gw != null) {
                this.A03.A0A(c57022gw);
            }
        }
    }

    private synchronized void A0A() {
        TelephonyDisplayInfo telephonyDisplayInfo;
        int overrideNetworkType;
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if (i >= 29 && (this.A0S || ((this.A0Q && this.A0H.A02.contains(Build.VERSION.RELEASE)) || (i >= 30 && (telephonyDisplayInfo = (TelephonyDisplayInfo) this.A0K.get()) != null && ((overrideNetworkType = telephonyDisplayInfo.getOverrideNetworkType()) == 3 || overrideNetworkType == 4 || overrideNetworkType == 5))))) {
            z = true;
        }
        if (z != this.A0R) {
            this.A0R = z;
            Iterator it = this.A0J.iterator();
            while (it.hasNext()) {
                C59392mT c59392mT = ((C59432md) it.next()).A00;
                synchronized (c59392mT) {
                    c59392mT.A03 = z;
                    C59392mT.A00(c59392mT);
                }
            }
        }
    }

    public static void A0B(CellIdentityNr cellIdentityNr, C2L6 c2l6) {
        int length;
        String mccString = cellIdentityNr.getMccString();
        if (mccString != null) {
            c2l6.A0r("nr_mcc", mccString);
        }
        String mncString = cellIdentityNr.getMncString();
        if (mncString != null) {
            c2l6.A0r("nr_mnc", mncString);
        }
        long nci = cellIdentityNr.getNci();
        if (nci != Long.MAX_VALUE) {
            c2l6.A0o("nr_nci", nci);
        }
        int nrarfcn = cellIdentityNr.getNrarfcn();
        if (nrarfcn != Integer.MAX_VALUE) {
            c2l6.A0n("nr_nrarfcn", nrarfcn);
        }
        int pci = cellIdentityNr.getPci();
        if (pci != Integer.MAX_VALUE) {
            c2l6.A0n("nr_pci", pci);
        }
        int tac = cellIdentityNr.getTac();
        if (tac != Integer.MAX_VALUE) {
            c2l6.A0n("nr_tac", tac);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            int[] bands = cellIdentityNr.getBands();
            if (bands != null && (length = bands.length) > 0) {
                StringBuilder sbA0l = AnonymousClass001.A0l(length * 5);
                sbA0l.append(bands[0]);
                for (int i = 1; i < length; i++) {
                    sbA0l.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                    sbA0l.append(bands[i]);
                }
                c2l6.A0r("bands", sbA0l.toString());
            }
            Set<String> additionalPlmns = cellIdentityNr.getAdditionalPlmns();
            if (additionalPlmns == null || additionalPlmns.isEmpty()) {
                return;
            }
            c2l6.A0r("additional_plmns", AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, additionalPlmns));
        }
    }

    public static void A0C(CellSignalStrength cellSignalStrength, C2L6 c2l6) {
        c2l6.A0n("signal_asu_level", cellSignalStrength.getAsuLevel());
        c2l6.A0n("signal_dbm", cellSignalStrength.getDbm());
    }

    public static void A0D(CellSignalStrengthNr cellSignalStrengthNr, C2L6 c2l6) {
        A0C(cellSignalStrengthNr, c2l6);
        c2l6.A0n("signal_level", cellSignalStrengthNr.getLevel());
        int csiRsrp = cellSignalStrengthNr.getCsiRsrp();
        if (csiRsrp != Integer.MAX_VALUE) {
            c2l6.A0n("nr_csi_rsrp", csiRsrp);
        }
        int csiRsrq = cellSignalStrengthNr.getCsiRsrq();
        if (csiRsrq != Integer.MAX_VALUE) {
            c2l6.A0n("nr_csi_rsrq", csiRsrq);
        }
        int csiSinr = cellSignalStrengthNr.getCsiSinr();
        if (csiSinr != Integer.MAX_VALUE) {
            c2l6.A0n("nr_csi_sinr", csiSinr);
        }
        int ssRsrp = cellSignalStrengthNr.getSsRsrp();
        if (ssRsrp != Integer.MAX_VALUE) {
            c2l6.A0n("nr_ss_rsrp", ssRsrp);
        }
        int ssRsrq = cellSignalStrengthNr.getSsRsrq();
        if (ssRsrq != Integer.MAX_VALUE) {
            c2l6.A0n("nr_ss_rsrq", ssRsrq);
        }
        int ssSinr = cellSignalStrengthNr.getSsSinr();
        if (ssSinr != Integer.MAX_VALUE) {
            c2l6.A0n("nr_ss_sinr", ssSinr);
        }
    }

    public static void A0E(ServiceState serviceState, C56982gs c56982gs) {
        c56982gs.A0L.set(serviceState);
        if (Build.VERSION.SDK_INT == 29) {
            c56982gs.A0S = serviceState.toString().contains("nrState=CONNECTED");
            c56982gs.A0A();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:186:0x01b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0F(SignalStrength signalStrength, C56982gs c56982gs) {
        C57032gx c57032gx;
        int rsrp;
        int rsrq;
        int rssnr;
        int rssi;
        int cqi;
        C1GO c1go;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || signalStrength == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            CellSignalStrength cellSignalStrength = null;
            CellSignalStrengthLte cellSignalStrengthLte = null;
            boolean z = false;
            boolean z2 = false;
            for (CellSignalStrength cellSignalStrength2 : signalStrength.getCellSignalStrengths()) {
                if (cellSignalStrength == null) {
                    cellSignalStrength = cellSignalStrength2;
                }
                if (cellSignalStrength2 instanceof CellSignalStrengthNr) {
                    cellSignalStrength = cellSignalStrength2;
                    z = true;
                } else if (cellSignalStrength2 instanceof CellSignalStrengthLte) {
                    cellSignalStrengthLte = (CellSignalStrengthLte) cellSignalStrength2;
                    z2 = true;
                }
            }
            if (z && z2) {
                if (!c56982gs.A0Q) {
                    c56982gs.A0Q = true;
                    c56982gs.A0A();
                }
                c56982gs.A0B = jElapsedRealtime;
            } else if (z2) {
                long j = c56982gs.A0B;
                if (j != 0 && jElapsedRealtime - j > c56982gs.A0H.A01 * 1000) {
                    if (c56982gs.A0Q) {
                        c56982gs.A0Q = false;
                        c56982gs.A0A();
                    }
                    c56982gs.A0B = 0L;
                }
            }
            if (cellSignalStrength != null) {
                long timestampMillis = i >= 30 ? signalStrength.getTimestampMillis() : jElapsedRealtime;
                if (cellSignalStrength instanceof CellSignalStrengthLte) {
                    CellSignalStrengthLte cellSignalStrengthLte2 = (CellSignalStrengthLte) cellSignalStrength;
                    c57032gx = new C57032gx("lte", cellSignalStrengthLte2.getDbm(), cellSignalStrengthLte2.getLevel(), Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, cellSignalStrengthLte2.getRsrp(), cellSignalStrengthLte2.getRsrq(), cellSignalStrengthLte2.getRssnr(), cellSignalStrengthLte2.getRssi(), cellSignalStrengthLte2.getCqi(), cellSignalStrengthLte2.getTimingAdvance(), timestampMillis);
                } else if (cellSignalStrength instanceof CellSignalStrengthNr) {
                    CellSignalStrengthNr cellSignalStrengthNr = (CellSignalStrengthNr) cellSignalStrength;
                    int timingAdvanceMicros = i >= 34 ? cellSignalStrengthNr.getTimingAdvanceMicros() : Integer.MAX_VALUE;
                    int dbm = cellSignalStrengthNr.getDbm();
                    int level = cellSignalStrengthNr.getLevel();
                    int csiRsrp = cellSignalStrengthNr.getCsiRsrp();
                    int csiRsrq = cellSignalStrengthNr.getCsiRsrq();
                    int csiSinr = cellSignalStrengthNr.getCsiSinr();
                    int ssRsrp = cellSignalStrengthNr.getSsRsrp();
                    int ssRsrq = cellSignalStrengthNr.getSsRsrq();
                    int ssSinr = cellSignalStrengthNr.getSsSinr();
                    if (cellSignalStrengthLte != null) {
                        rsrp = cellSignalStrengthLte.getRsrp();
                        rsrq = cellSignalStrengthLte.getRsrq();
                        rssnr = cellSignalStrengthLte.getRssnr();
                        rssi = cellSignalStrengthLte.getRssi();
                        cqi = cellSignalStrengthLte.getCqi();
                        if (timingAdvanceMicros == Integer.MAX_VALUE) {
                            timingAdvanceMicros = cellSignalStrengthLte.getTimingAdvance();
                        }
                    } else {
                        rsrp = Integer.MAX_VALUE;
                        rsrq = Integer.MAX_VALUE;
                        rssnr = Integer.MAX_VALUE;
                        rssi = Integer.MAX_VALUE;
                        cqi = Integer.MAX_VALUE;
                    }
                    c57032gx = new C57032gx("nr", dbm, level, csiRsrp, csiRsrq, csiSinr, ssRsrp, ssRsrq, ssSinr, rsrp, rsrq, rssnr, rssi, cqi, timingAdvanceMicros, timestampMillis);
                } else if (cellSignalStrength instanceof CellSignalStrengthWcdma) {
                    c57032gx = new C57032gx("wcdma", cellSignalStrength.getDbm(), cellSignalStrength.getLevel(), Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, timestampMillis);
                } else if (cellSignalStrength instanceof CellSignalStrengthGsm) {
                    CellSignalStrengthGsm cellSignalStrengthGsm = (CellSignalStrengthGsm) cellSignalStrength;
                    c57032gx = new C57032gx("gsm", cellSignalStrengthGsm.getDbm(), cellSignalStrengthGsm.getLevel(), Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, i >= 30 ? cellSignalStrengthGsm.getRssi() : Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, timestampMillis);
                } else {
                    c57032gx = new C57032gx(XplatRemoteAsset.UNKNOWN, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, timestampMillis);
                }
                AtomicReference atomicReference = c56982gs.A0M;
                if (c57032gx.equals(atomicReference.get())) {
                    return;
                }
                atomicReference.set(c57032gx);
                Iterator it = c56982gs.A0I.iterator();
                while (it.hasNext()) {
                    ((C4EN) it.next()).Btv(c57032gx);
                }
                if (!c56982gs.A08 || jElapsedRealtime - c56982gs.A0A <= c56982gs.A0H.A00) {
                    return;
                }
                if (c56982gs.A03 != null && AsyncTask.SERIAL_EXECUTOR != null) {
                    C56972gr c56972gr = c56982gs.A0G;
                    if (c56972gr.A03.A08("android.permission.ACCESS_FINE_LOCATION")) {
                        FbNetworkManager fbNetworkManager = c56972gr.A02;
                        if ((fbNetworkManager != null ? fbNetworkManager.A0J() : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID).equals("mobile") && ((c1go = c56972gr.A01) == null || !c1go.A0I())) {
                            c56982gs.A03.A0D(AsyncTask.SERIAL_EXECUTOR, new TelephonyManager.CellInfoCallback() { // from class: X.2ye
                                @Override // android.telephony.TelephonyManager.CellInfoCallback
                                public void onCellInfo(List list) {
                                }
                            });
                        }
                    }
                }
                c56982gs.A0A = jElapsedRealtime;
            }
        } catch (NullPointerException unused) {
        }
    }

    public void A0G(TelephonyDisplayInfo telephonyDisplayInfo) {
        this.A0K.set(telephonyDisplayInfo);
        A0A();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r12v0 X.2gs) */
    public static synchronized void A0M(C56982gs c56982gs) {
        PhoneStateListener phoneStateListener;
        synchronized (c56982gs) {
            C56952gp c56952gp = c56982gs.A0O;
            if (c56952gp != null) {
                int i = Build.VERSION.SDK_INT;
                if (i >= 31) {
                    c56982gs.A09();
                } else {
                    C56952gp c56952gp2 = c56982gs.A03;
                    if (c56952gp2 != null && (phoneStateListener = c56982gs.A00) != null) {
                        c56952gp2.A09(phoneStateListener, 0);
                    }
                }
                int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                if (defaultDataSubscriptionId != -1) {
                    c56982gs.A03 = new C56952gp(c56952gp.A00.createForSubscriptionId(defaultDataSubscriptionId), c56952gp.A01, c56952gp.A02, c56952gp.A03, c56952gp.A04);
                }
                if (c56982gs.A03 == null) {
                    c56982gs.A03 = c56952gp;
                }
                if (i >= 31) {
                    c56982gs.A08();
                } else {
                    int i2 = 0;
                    L77 l77 = c56982gs.A0G.A03;
                    if (l77.A08("android.permission.READ_PHONE_STATE") && l77.A08("android.permission.ACCESS_FINE_LOCATION")) {
                        i2 = 1024;
                    }
                    if (i >= 29) {
                        i2 |= 256;
                    }
                    if (l77.A08("android.permission.ACCESS_COARSE_LOCATION")) {
                        i2 |= 1;
                    }
                    if (i >= 30 && l77.A08("android.permission.READ_PHONE_STATE")) {
                        i2 |= Constants.LOAD_RESULT_NEED_REOPTIMIZATION;
                    } else if (i2 != 0) {
                    }
                    c56982gs.A0P(new RunnableC78953lj(c56982gs, i2));
                }
            }
        }
    }

    public static void A0N(C56982gs c56982gs, List list) {
        C77453ij c77453ij;
        CellInfo cellInfo;
        if (list != null) {
            Iterator it = list.iterator();
            do {
                c77453ij = null;
                if (!it.hasNext()) {
                    return;
                } else {
                    cellInfo = (CellInfo) it.next();
                }
            } while (!cellInfo.isRegistered());
            int i = Build.VERSION.SDK_INT;
            long timestampMillis = i >= 30 ? cellInfo.getTimestampMillis() : cellInfo.getTimeStamp() / 1000000;
            if (cellInfo instanceof CellInfoLte) {
                CellIdentityLte cellIdentity = ((CellInfoLte) cellInfo).getCellIdentity();
                long ci = cellIdentity.getCi() != Integer.MAX_VALUE ? cellIdentity.getCi() : Long.MAX_VALUE;
                String mccString = cellIdentity.getMccString();
                String mncString = cellIdentity.getMncString();
                c77453ij = new C77453ij("lte", A07(mncString, ci, mccString), mccString, mncString, i >= 30 ? cellIdentity.getBands() : new int[0], cellIdentity.getPci(), cellIdentity.getTac(), cellIdentity.getEarfcn(), Integer.MAX_VALUE, cellIdentity.getBandwidth(), timestampMillis, ci);
            } else if (cellInfo instanceof CellInfoWcdma) {
                CellIdentityWcdma cellIdentity2 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                String mccString2 = cellIdentity2.getMccString();
                String mncString2 = cellIdentity2.getMncString();
                c77453ij = new C77453ij("wcdma", A07(mncString2, cellIdentity2.getCid(), mccString2), mccString2, mncString2, new int[0], Integer.MAX_VALUE, cellIdentity2.getLac(), cellIdentity2.getUarfcn(), cellIdentity2.getPsc(), Integer.MAX_VALUE, timestampMillis, cellIdentity2.getCid());
            } else if (cellInfo instanceof CellInfoGsm) {
                CellIdentityGsm cellIdentity3 = ((CellInfoGsm) cellInfo).getCellIdentity();
                String mccString3 = cellIdentity3.getMccString();
                String mncString3 = cellIdentity3.getMncString();
                c77453ij = new C77453ij("gsm", A07(mncString3, cellIdentity3.getCid(), mccString3), mccString3, mncString3, new int[0], Integer.MAX_VALUE, cellIdentity3.getLac(), cellIdentity3.getArfcn(), Integer.MAX_VALUE, Integer.MAX_VALUE, timestampMillis, cellIdentity3.getCid());
            }
            if (i >= 29 && (cellInfo instanceof CellInfoNr)) {
                c77453ij = A04((CellIdentityNr) ((CellInfoNr) cellInfo).getCellIdentity(), timestampMillis);
            }
            if (c77453ij == null) {
                c77453ij = new C77453ij(XplatRemoteAsset.UNKNOWN, null, null, null, new int[0], Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MAX_VALUE, timestampMillis, Long.MAX_VALUE);
            }
            AtomicReference atomicReference = c56982gs.A0P;
            if (c77453ij.equals(atomicReference.get())) {
                return;
            }
            atomicReference.set(c77453ij);
            Iterator it2 = c56982gs.A0I.iterator();
            while (it2.hasNext()) {
                ((C4EN) it2.next()).Btt(c77453ij);
            }
        }
    }

    private void A0O(C2L6 c2l6) {
        if (this.A0S) {
            c2l6.A0r("nr_state", "CONNECTED");
        }
        String strA05 = A05();
        if (strA05 != null) {
            c2l6.A0r("override_network_type", strA05);
        }
        c2l6.A0s("is_nr_nsa_signal_strength", this.A0Q);
    }

    private void A0P(Runnable runnable) {
        C56972gr c56972gr = this.A0G;
        Runnable runnableA01 = C0w1.A01(runnable, "CellDiagnostics", 0);
        C24750yX.A0G(runnableA01, 0);
        c56972gr.A00.post(runnableA01);
    }

    public static boolean A0Q(int i) {
        return i != Integer.MAX_VALUE;
    }

    public int A0R() {
        C56952gp c56952gp = this.A0O;
        if (c56952gp != null) {
            return Build.VERSION.SDK_INT >= 30 ? c56952gp.A03() : c56952gp.A00.getPhoneCount();
        }
        return 1;
    }

    public int A0S() {
        L77 l77 = this.A0G.A03;
        if (!l77.A08("android.permission.READ_PHONE_STATE") || !l77.A08("android.permission.ACCESS_FINE_LOCATION")) {
            return -1;
        }
        C56952gp c56952gp = this.A0O;
        if (c56952gp == null) {
            return 0;
        }
        List<CellInfo> listA08 = c56952gp.A08("CellDiagnostics");
        if (listA08 == null) {
            return -1;
        }
        for (CellInfo cellInfo : listA08) {
            if (cellInfo.isRegistered()) {
                if (cellInfo instanceof CellInfoGsm) {
                    CellIdentityGsm cellIdentity = ((CellInfoGsm) cellInfo).getCellIdentity();
                    if (cellIdentity.getCid() != Integer.MAX_VALUE) {
                        return cellIdentity.getCid();
                    }
                } else if (cellInfo instanceof CellInfoLte) {
                    CellIdentityLte cellIdentity2 = ((CellInfoLte) cellInfo).getCellIdentity();
                    if (cellIdentity2.getCi() != Integer.MAX_VALUE) {
                        return cellIdentity2.getCi();
                    }
                } else {
                    continue;
                }
            }
        }
        return -1;
    }

    public void A0T(C4EN c4en) {
        this.A0I.add(c4en);
        C77453ij c77453ij = (C77453ij) this.A0P.get();
        if (c77453ij != null) {
            c4en.Btt(c77453ij);
        }
        C57032gx c57032gx = (C57032gx) this.A0M.get();
        if (c57032gx != null) {
            c4en.Btv(c57032gx);
        }
    }

    public void A0U(Map map) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.A0N.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetwork = connectivityManager.getActiveNetwork()) == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return;
        }
        if (connectivityManager.isActiveNetworkMetered()) {
            int restrictBackgroundStatus = connectivityManager.getRestrictBackgroundStatus();
            map.put("data_saver", restrictBackgroundStatus != 1 ? restrictBackgroundStatus != 2 ? restrictBackgroundStatus != 3 ? -1 : 1 : 2 : 0);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            map.put("unmetered", Boolean.valueOf(networkCapabilities.hasCapability(11) || networkCapabilities.hasCapability(25)));
        }
        map.put("upstream_bandwidth_kbps", Integer.valueOf(networkCapabilities.getLinkUpstreamBandwidthKbps()));
        map.put("downstream_bandwidth_kbps", Integer.valueOf(networkCapabilities.getLinkDownstreamBandwidthKbps()));
        map.put("is_congested", Boolean.valueOf(!networkCapabilities.hasCapability(20)));
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:325:0x0068. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:353:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x02fe A[Catch: all -> 0x050a, TryCatch #1 {, blocks: (B:299:0x0003, B:301:0x0008, B:303:0x0014, B:305:0x001e, B:307:0x0024, B:313:0x003b, B:315:0x0043, B:317:0x0047, B:318:0x004b, B:320:0x0053, B:321:0x0059, B:324:0x0060, B:325:0x0068, B:367:0x00e9, B:356:0x00ca, B:351:0x00bc, B:363:0x00de, B:326:0x006b, B:328:0x0072, B:330:0x0078, B:332:0x0082, B:333:0x0088, B:382:0x011e, B:383:0x0126, B:385:0x012c, B:388:0x013a, B:390:0x0140, B:392:0x0146, B:394:0x014c, B:396:0x0154, B:430:0x01ea, B:432:0x01fb, B:434:0x0211, B:435:0x0216, B:437:0x021c, B:438:0x0220, B:440:0x0226, B:441:0x022b, B:443:0x0231, B:444:0x0235, B:446:0x023b, B:447:0x0240, B:449:0x024a, B:450:0x024f, B:452:0x0259, B:453:0x025e, B:455:0x0268, B:456:0x026d, B:457:0x027a, B:458:0x027d, B:460:0x0283, B:462:0x0287, B:463:0x02a1, B:465:0x02c0, B:467:0x02c7, B:468:0x02ce, B:470:0x02fe, B:555:0x04b3, B:556:0x04b8, B:558:0x04be, B:559:0x04c5, B:561:0x04de, B:473:0x0315, B:475:0x0319, B:477:0x0331, B:478:0x0336, B:480:0x033c, B:481:0x0340, B:483:0x0346, B:484:0x034b, B:486:0x0351, B:487:0x0355, B:489:0x035b, B:490:0x0360, B:492:0x036a, B:493:0x036f, B:495:0x0379, B:496:0x037e, B:498:0x0388, B:499:0x038d, B:501:0x0397, B:502:0x039c, B:504:0x03a2, B:506:0x03aa, B:508:0x03ad, B:513:0x03c2, B:514:0x03cd, B:515:0x03d4, B:517:0x03da, B:519:0x03e0, B:520:0x03e9, B:522:0x0418, B:524:0x0421, B:525:0x0428, B:527:0x042c, B:529:0x0442, B:530:0x0447, B:532:0x044d, B:533:0x0451, B:535:0x0457, B:536:0x045c, B:538:0x0462, B:539:0x0466, B:541:0x046c, B:542:0x0471, B:544:0x047b, B:545:0x0480, B:547:0x048a, B:548:0x048f, B:550:0x0499, B:551:0x049e, B:397:0x015c, B:399:0x0168, B:400:0x016e, B:401:0x0172, B:403:0x0178, B:406:0x0182, B:408:0x0188, B:418:0x01b9, B:420:0x01bd, B:423:0x01d2, B:424:0x01d6, B:409:0x0194, B:411:0x0198, B:412:0x01a4, B:414:0x01a8, B:428:0x01e1, B:370:0x00f3, B:373:0x00fe, B:376:0x0109, B:379:0x0114, B:309:0x002c, B:311:0x0034), top: B:569:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:555:0x04b3 A[Catch: all -> 0x050a, TryCatch #1 {, blocks: (B:299:0x0003, B:301:0x0008, B:303:0x0014, B:305:0x001e, B:307:0x0024, B:313:0x003b, B:315:0x0043, B:317:0x0047, B:318:0x004b, B:320:0x0053, B:321:0x0059, B:324:0x0060, B:325:0x0068, B:367:0x00e9, B:356:0x00ca, B:351:0x00bc, B:363:0x00de, B:326:0x006b, B:328:0x0072, B:330:0x0078, B:332:0x0082, B:333:0x0088, B:382:0x011e, B:383:0x0126, B:385:0x012c, B:388:0x013a, B:390:0x0140, B:392:0x0146, B:394:0x014c, B:396:0x0154, B:430:0x01ea, B:432:0x01fb, B:434:0x0211, B:435:0x0216, B:437:0x021c, B:438:0x0220, B:440:0x0226, B:441:0x022b, B:443:0x0231, B:444:0x0235, B:446:0x023b, B:447:0x0240, B:449:0x024a, B:450:0x024f, B:452:0x0259, B:453:0x025e, B:455:0x0268, B:456:0x026d, B:457:0x027a, B:458:0x027d, B:460:0x0283, B:462:0x0287, B:463:0x02a1, B:465:0x02c0, B:467:0x02c7, B:468:0x02ce, B:470:0x02fe, B:555:0x04b3, B:556:0x04b8, B:558:0x04be, B:559:0x04c5, B:561:0x04de, B:473:0x0315, B:475:0x0319, B:477:0x0331, B:478:0x0336, B:480:0x033c, B:481:0x0340, B:483:0x0346, B:484:0x034b, B:486:0x0351, B:487:0x0355, B:489:0x035b, B:490:0x0360, B:492:0x036a, B:493:0x036f, B:495:0x0379, B:496:0x037e, B:498:0x0388, B:499:0x038d, B:501:0x0397, B:502:0x039c, B:504:0x03a2, B:506:0x03aa, B:508:0x03ad, B:513:0x03c2, B:514:0x03cd, B:515:0x03d4, B:517:0x03da, B:519:0x03e0, B:520:0x03e9, B:522:0x0418, B:524:0x0421, B:525:0x0428, B:527:0x042c, B:529:0x0442, B:530:0x0447, B:532:0x044d, B:533:0x0451, B:535:0x0457, B:536:0x045c, B:538:0x0462, B:539:0x0466, B:541:0x046c, B:542:0x0471, B:544:0x047b, B:545:0x0480, B:547:0x048a, B:548:0x048f, B:550:0x0499, B:551:0x049e, B:397:0x015c, B:399:0x0168, B:400:0x016e, B:401:0x0172, B:403:0x0178, B:406:0x0182, B:408:0x0188, B:418:0x01b9, B:420:0x01bd, B:423:0x01d2, B:424:0x01d6, B:409:0x0194, B:411:0x0198, B:412:0x01a4, B:414:0x01a8, B:428:0x01e1, B:370:0x00f3, B:373:0x00fe, B:376:0x0109, B:379:0x0114, B:309:0x002c, B:311:0x0034), top: B:569:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:558:0x04be A[Catch: all -> 0x050a, TryCatch #1 {, blocks: (B:299:0x0003, B:301:0x0008, B:303:0x0014, B:305:0x001e, B:307:0x0024, B:313:0x003b, B:315:0x0043, B:317:0x0047, B:318:0x004b, B:320:0x0053, B:321:0x0059, B:324:0x0060, B:325:0x0068, B:367:0x00e9, B:356:0x00ca, B:351:0x00bc, B:363:0x00de, B:326:0x006b, B:328:0x0072, B:330:0x0078, B:332:0x0082, B:333:0x0088, B:382:0x011e, B:383:0x0126, B:385:0x012c, B:388:0x013a, B:390:0x0140, B:392:0x0146, B:394:0x014c, B:396:0x0154, B:430:0x01ea, B:432:0x01fb, B:434:0x0211, B:435:0x0216, B:437:0x021c, B:438:0x0220, B:440:0x0226, B:441:0x022b, B:443:0x0231, B:444:0x0235, B:446:0x023b, B:447:0x0240, B:449:0x024a, B:450:0x024f, B:452:0x0259, B:453:0x025e, B:455:0x0268, B:456:0x026d, B:457:0x027a, B:458:0x027d, B:460:0x0283, B:462:0x0287, B:463:0x02a1, B:465:0x02c0, B:467:0x02c7, B:468:0x02ce, B:470:0x02fe, B:555:0x04b3, B:556:0x04b8, B:558:0x04be, B:559:0x04c5, B:561:0x04de, B:473:0x0315, B:475:0x0319, B:477:0x0331, B:478:0x0336, B:480:0x033c, B:481:0x0340, B:483:0x0346, B:484:0x034b, B:486:0x0351, B:487:0x0355, B:489:0x035b, B:490:0x0360, B:492:0x036a, B:493:0x036f, B:495:0x0379, B:496:0x037e, B:498:0x0388, B:499:0x038d, B:501:0x0397, B:502:0x039c, B:504:0x03a2, B:506:0x03aa, B:508:0x03ad, B:513:0x03c2, B:514:0x03cd, B:515:0x03d4, B:517:0x03da, B:519:0x03e0, B:520:0x03e9, B:522:0x0418, B:524:0x0421, B:525:0x0428, B:527:0x042c, B:529:0x0442, B:530:0x0447, B:532:0x044d, B:533:0x0451, B:535:0x0457, B:536:0x045c, B:538:0x0462, B:539:0x0466, B:541:0x046c, B:542:0x0471, B:544:0x047b, B:545:0x0480, B:547:0x048a, B:548:0x048f, B:550:0x0499, B:551:0x049e, B:397:0x015c, B:399:0x0168, B:400:0x016e, B:401:0x0172, B:403:0x0178, B:406:0x0182, B:408:0x0188, B:418:0x01b9, B:420:0x01bd, B:423:0x01d2, B:424:0x01d6, B:409:0x0194, B:411:0x0198, B:412:0x01a4, B:414:0x01a8, B:428:0x01e1, B:370:0x00f3, B:373:0x00fe, B:376:0x0109, B:379:0x0114, B:309:0x002c, B:311:0x0034), top: B:569:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:561:0x04de A[Catch: all -> 0x050a, TRY_LEAVE, TryCatch #1 {, blocks: (B:299:0x0003, B:301:0x0008, B:303:0x0014, B:305:0x001e, B:307:0x0024, B:313:0x003b, B:315:0x0043, B:317:0x0047, B:318:0x004b, B:320:0x0053, B:321:0x0059, B:324:0x0060, B:325:0x0068, B:367:0x00e9, B:356:0x00ca, B:351:0x00bc, B:363:0x00de, B:326:0x006b, B:328:0x0072, B:330:0x0078, B:332:0x0082, B:333:0x0088, B:382:0x011e, B:383:0x0126, B:385:0x012c, B:388:0x013a, B:390:0x0140, B:392:0x0146, B:394:0x014c, B:396:0x0154, B:430:0x01ea, B:432:0x01fb, B:434:0x0211, B:435:0x0216, B:437:0x021c, B:438:0x0220, B:440:0x0226, B:441:0x022b, B:443:0x0231, B:444:0x0235, B:446:0x023b, B:447:0x0240, B:449:0x024a, B:450:0x024f, B:452:0x0259, B:453:0x025e, B:455:0x0268, B:456:0x026d, B:457:0x027a, B:458:0x027d, B:460:0x0283, B:462:0x0287, B:463:0x02a1, B:465:0x02c0, B:467:0x02c7, B:468:0x02ce, B:470:0x02fe, B:555:0x04b3, B:556:0x04b8, B:558:0x04be, B:559:0x04c5, B:561:0x04de, B:473:0x0315, B:475:0x0319, B:477:0x0331, B:478:0x0336, B:480:0x033c, B:481:0x0340, B:483:0x0346, B:484:0x034b, B:486:0x0351, B:487:0x0355, B:489:0x035b, B:490:0x0360, B:492:0x036a, B:493:0x036f, B:495:0x0379, B:496:0x037e, B:498:0x0388, B:499:0x038d, B:501:0x0397, B:502:0x039c, B:504:0x03a2, B:506:0x03aa, B:508:0x03ad, B:513:0x03c2, B:514:0x03cd, B:515:0x03d4, B:517:0x03da, B:519:0x03e0, B:520:0x03e9, B:522:0x0418, B:524:0x0421, B:525:0x0428, B:527:0x042c, B:529:0x0442, B:530:0x0447, B:532:0x044d, B:533:0x0451, B:535:0x0457, B:536:0x045c, B:538:0x0462, B:539:0x0466, B:541:0x046c, B:542:0x0471, B:544:0x047b, B:545:0x0480, B:547:0x048a, B:548:0x048f, B:550:0x0499, B:551:0x049e, B:397:0x015c, B:399:0x0168, B:400:0x016e, B:401:0x0172, B:403:0x0178, B:406:0x0182, B:408:0x0188, B:418:0x01b9, B:420:0x01bd, B:423:0x01d2, B:424:0x01d6, B:409:0x0194, B:411:0x0198, B:412:0x01a4, B:414:0x01a8, B:428:0x01e1, B:370:0x00f3, B:373:0x00fe, B:376:0x0109, B:379:0x0114, B:309:0x002c, B:311:0x0034), top: B:569:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void A0V(Map map) {
        int dataNetworkType;
        String strA00;
        List<CellInfo> listA08;
        Class cls;
        String str;
        int level;
        int rssi;
        int length;
        int i;
        C57032gx c57032gx;
        CharSequence simCarrierIdName;
        String strA06;
        int i2;
        String str2;
        String str3;
        String str4;
        String str5;
        if (this.A03 != null) {
            C56972gr c56972gr = this.A0G;
            L77 l77 = c56972gr.A03;
            if (l77.A08("android.permission.ACCESS_FINE_LOCATION")) {
                C56952gp c56952gp = this.A03;
                if (l77.A08("android.permission.READ_PHONE_STATE") || (Build.VERSION.SDK_INT >= 33 && l77.A08("android.permission.READ_BASIC_PHONE_STATE"))) {
                    try {
                        dataNetworkType = c56952gp.A00.getDataNetworkType();
                    } catch (SecurityException unused) {
                        dataNetworkType = 0;
                    }
                    strA00 = AbstractC112905Ra.A00(dataNetworkType);
                } else {
                    strA00 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                }
                String str6 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                if (OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID.equals(strA00)) {
                    FbNetworkManager fbNetworkManager = c56972gr.A02;
                    String strA0I = fbNetworkManager != null ? fbNetworkManager.A0I() : OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    if (!strA0I.equals("none")) {
                        strA00 = strA0I.toUpperCase(Locale.US);
                    }
                }
                this.A05 = strA00;
                if (strA00 != null) {
                    String strA04 = C24750yX.A04(strA00);
                    switch (strA04.hashCode()) {
                        case -1324722188:
                            str2 = "dc_hspap";
                            if (strA04.equals(str2)) {
                                str6 = "3G";
                                break;
                            }
                            break;
                        case -1092835250:
                            str3 = "lte-ca";
                            if (strA04.equals(str3)) {
                                str6 = "4G";
                                break;
                            }
                            break;
                        case -1092787200:
                            str3 = "lte_ca";
                            if (strA04.equals(str3)) {
                            }
                            break;
                        case 1684:
                            str2 = "3g";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 1715:
                            str3 = "4g";
                            if (strA04.equals(str3)) {
                            }
                            break;
                        case 1746:
                            str4 = "5g";
                            if (strA04.equals(str4)) {
                                str6 = "5G";
                                break;
                            }
                            break;
                        case 3524:
                            str4 = "nr";
                            if (strA04.equals(str4)) {
                            }
                            break;
                        case 102657:
                            str5 = "gsm";
                            if (strA04.equals(str5)) {
                                str6 = "2G";
                                break;
                            }
                            break;
                        case 107485:
                            str3 = "lte";
                            if (strA04.equals(str3)) {
                            }
                            break;
                        case 3008352:
                            str3 = "axgp";
                            if (strA04.equals(str3)) {
                            }
                            break;
                        case 3108285:
                            str5 = "edge";
                            if (strA04.equals(str5)) {
                            }
                            break;
                        case 3179754:
                            str5 = "gprs";
                            if (strA04.equals(str5)) {
                            }
                            break;
                        case 3212348:
                            str2 = "hspa";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 3594007:
                            str2 = "umts";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 99571818:
                            str2 = "hsdpa";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 99582831:
                            str2 = "hspa+";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 99582900:
                            str2 = "hspap";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 99588155:
                            str2 = "hsupa";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 105028300:
                            str4 = "nr-14";
                            if (strA04.equals(str4)) {
                            }
                            break;
                        case 105028328:
                            str4 = "nr-21";
                            if (strA04.equals(str4)) {
                            }
                            break;
                        case 112947884:
                            str2 = "wcdma";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 1489923733:
                            str2 = "dchspap";
                            if (strA04.equals(str2)) {
                            }
                            break;
                        case 1538787489:
                            str2 = "dc-hspa+";
                            if (strA04.equals(str2)) {
                            }
                            break;
                    }
                }
                this.A06 = str6;
                CellInfo cellInfo = null;
                if (this.A03 != null && l77.A08("android.permission.ACCESS_FINE_LOCATION") && (listA08 = this.A03.A08("CellDiagnostics")) != null) {
                    String str7 = this.A06;
                    switch (str7.hashCode()) {
                        case 1621:
                            if (str7.equals("2G")) {
                                cls = CellInfoGsm.class;
                                break;
                            } else {
                                cls = null;
                                break;
                            }
                        case 1652:
                            if (str7.equals("3G")) {
                                cls = CellInfoWcdma.class;
                                break;
                            }
                            break;
                        case 1683:
                            if (str7.equals("4G")) {
                                cls = CellInfoLte.class;
                                break;
                            }
                            break;
                        case 1714:
                            if (str7.equals("5G")) {
                                cls = CellInfoNr.class;
                                break;
                            }
                            break;
                        default:
                            cls = null;
                            break;
                    }
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (CellInfo cellInfo2 : listA08) {
                        if (cellInfo2.isRegistered() && (cls == null || cls.isInstance(cellInfo2))) {
                            arrayListA0t.add(cellInfo2);
                        }
                    }
                    if (!arrayListA0t.isEmpty()) {
                        boolean z = false;
                        if (arrayListA0t.size() == 1) {
                            cellInfo = (CellInfo) arrayListA0t.get(0);
                        } else {
                            boolean zIsNetworkRoaming = this.A03.A00.isNetworkRoaming();
                            C56952gp c56952gp2 = this.A03;
                            String networkOperator = zIsNetworkRoaming ? c56952gp2.A00.getNetworkOperator() : c56952gp2.A00.getSimOperator();
                            Iterator it = arrayListA0t.iterator();
                            while (it.hasNext()) {
                                CellInfo cellInfo3 = (CellInfo) it.next();
                                if (cellInfo3 != null && networkOperator != null) {
                                    int i3 = Build.VERSION.SDK_INT;
                                    String mobileNetworkOperator = cellInfo3 instanceof CellInfoGsm ? ((CellInfoGsm) cellInfo3).getCellIdentity().getMobileNetworkOperator() : cellInfo3 instanceof CellInfoLte ? ((CellInfoLte) cellInfo3).getCellIdentity().getMobileNetworkOperator() : cellInfo3 instanceof CellInfoWcdma ? ((CellInfoWcdma) cellInfo3).getCellIdentity().getMobileNetworkOperator() : null;
                                    if (i3 >= 29 && (cellInfo3 instanceof CellInfoNr)) {
                                        CellIdentityNr cellIdentityNr = (CellIdentityNr) ((CellInfoNr) cellInfo3).getCellIdentity();
                                        String mccString = cellIdentityNr.getMccString();
                                        String mncString = cellIdentityNr.getMncString();
                                        if (mccString != null && mncString != null) {
                                            mobileNetworkOperator = AbstractC10760Rg.A0Z(mccString, mncString);
                                        }
                                    }
                                    if (!networkOperator.equals(mobileNetworkOperator)) {
                                        continue;
                                    } else if (!z) {
                                        cellInfo = cellInfo3;
                                        z = true;
                                    }
                                }
                            }
                        }
                        if (cellInfo != null) {
                            long jNanoTime = System.nanoTime();
                            C2L6 c2l6 = new C2L6(C38941mF.A00);
                            if (cellInfo instanceof CellInfoGsm) {
                                c2l6.A0r(TraceFieldType.NetworkType, "gsm");
                                CellInfoGsm cellInfoGsm = (CellInfoGsm) cellInfo;
                                CellIdentityGsm cellIdentity = cellInfoGsm.getCellIdentity();
                                int cid = cellIdentity.getCid();
                                if (A0Q(cid)) {
                                    c2l6.A0n("gsm_cid", cid);
                                }
                                String mccString2 = cellIdentity.getMccString();
                                int i4 = mccString2 != null ? Integer.parseInt(mccString2) : 0;
                                if (A0Q(i4)) {
                                    c2l6.A0n("gsm_mcc", i4);
                                }
                                String mncString2 = cellIdentity.getMncString();
                                int i5 = mncString2 != null ? Integer.parseInt(mncString2) : 0;
                                if (A0Q(i5)) {
                                    c2l6.A0n("gsm_mnc", i5);
                                }
                                int lac = cellIdentity.getLac();
                                if (A0Q(lac)) {
                                    c2l6.A0n("gsm_lac", lac);
                                }
                                int arfcn = cellIdentity.getArfcn();
                                if (A0Q(arfcn)) {
                                    c2l6.A0n("gsm_arfcn", arfcn);
                                }
                                int bsic = cellIdentity.getBsic();
                                if (A0Q(bsic)) {
                                    c2l6.A0n("gsm_bsic", bsic);
                                }
                                CellSignalStrengthGsm cellSignalStrength = cellInfoGsm.getCellSignalStrength();
                                A0C(cellSignalStrength, c2l6);
                                str = "signal_level";
                                level = cellSignalStrength.getLevel();
                            } else {
                                if (cellInfo instanceof CellInfoLte) {
                                    c2l6.A0r(TraceFieldType.NetworkType, "lte");
                                    CellInfoLte cellInfoLte = (CellInfoLte) cellInfo;
                                    CellIdentityLte cellIdentity2 = cellInfoLte.getCellIdentity();
                                    int ci = cellIdentity2.getCi();
                                    if (A0Q(ci)) {
                                        c2l6.A0n("lte_ci", ci);
                                    }
                                    String mccString3 = cellIdentity2.getMccString();
                                    int i6 = mccString3 != null ? Integer.parseInt(mccString3) : 0;
                                    if (A0Q(i6)) {
                                        c2l6.A0n("lte_mcc", i6);
                                    }
                                    String mncString3 = cellIdentity2.getMncString();
                                    int i7 = mncString3 != null ? Integer.parseInt(mncString3) : 0;
                                    if (A0Q(i7)) {
                                        c2l6.A0n("lte_mnc", i7);
                                    }
                                    int pci = cellIdentity2.getPci();
                                    if (A0Q(pci)) {
                                        c2l6.A0n("lte_pci", pci);
                                    }
                                    int tac = cellIdentity2.getTac();
                                    if (A0Q(tac)) {
                                        c2l6.A0n("lte_tac", tac);
                                    }
                                    int earfcn = cellIdentity2.getEarfcn();
                                    if (A0Q(earfcn)) {
                                        c2l6.A0n("lte_earfcn", earfcn);
                                    }
                                    int bandwidth = cellIdentity2.getBandwidth();
                                    if (A0Q(bandwidth)) {
                                        c2l6.A0n("lte_bandwidth", bandwidth);
                                    }
                                    int i8 = Build.VERSION.SDK_INT;
                                    if (i8 >= 30) {
                                        int[] bands = cellIdentity2.getBands();
                                        if (bands != null && (length = bands.length) > 0) {
                                            StringBuilder sbA0l = AnonymousClass001.A0l(length * 5);
                                            sbA0l.append(bands[0]);
                                            for (int i9 = 1; i9 < length; i9++) {
                                                sbA0l.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                                                sbA0l.append(bands[i9]);
                                            }
                                            c2l6.A0r("bands", sbA0l.toString());
                                        }
                                        Set<String> additionalPlmns = cellIdentity2.getAdditionalPlmns();
                                        if (additionalPlmns != null && !additionalPlmns.isEmpty()) {
                                            c2l6.A0r("additional_plmns", AbstractC863840k.A00(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, additionalPlmns));
                                        }
                                    }
                                    CellSignalStrengthLte cellSignalStrength2 = cellInfoLte.getCellSignalStrength();
                                    A0C(cellSignalStrength2, c2l6);
                                    c2l6.A0n("signal_level", cellSignalStrength2.getLevel());
                                    c2l6.A0n("signal_lte_timing_advance", cellSignalStrength2.getTimingAdvance());
                                    c2l6.A0n("lte_rsrq", cellSignalStrength2.getRsrq());
                                    c2l6.A0n("lte_rssnr", cellSignalStrength2.getRssnr());
                                    if (i8 >= 29 && (rssi = cellSignalStrength2.getRssi()) != Integer.MAX_VALUE) {
                                        c2l6.A0n("lte_rssi", rssi);
                                    }
                                } else if (cellInfo instanceof CellInfoWcdma) {
                                    c2l6.A0r(TraceFieldType.NetworkType, "wcdma");
                                    CellInfoWcdma cellInfoWcdma = (CellInfoWcdma) cellInfo;
                                    CellIdentityWcdma cellIdentity3 = cellInfoWcdma.getCellIdentity();
                                    int cid2 = cellIdentity3.getCid();
                                    if (A0Q(cid2)) {
                                        c2l6.A0n("wcdma_cid", cid2);
                                    }
                                    String mccString4 = cellIdentity3.getMccString();
                                    int i10 = mccString4 != null ? Integer.parseInt(mccString4) : 0;
                                    if (A0Q(i10)) {
                                        c2l6.A0n("wcdma_mcc", i10);
                                    }
                                    String mncString4 = cellIdentity3.getMncString();
                                    int i11 = mncString4 != null ? Integer.parseInt(mncString4) : 0;
                                    if (A0Q(i11)) {
                                        c2l6.A0n("wcdma_mnc", i11);
                                    }
                                    int psc = cellIdentity3.getPsc();
                                    if (A0Q(psc)) {
                                        c2l6.A0n("wcdma_psc", psc);
                                    }
                                    int lac2 = cellIdentity3.getLac();
                                    if (A0Q(lac2)) {
                                        c2l6.A0n("wcdma_lac", lac2);
                                    }
                                    int uarfcn = cellIdentity3.getUarfcn();
                                    if (A0Q(uarfcn)) {
                                        c2l6.A0n("wcdma_uarfcn", uarfcn);
                                    }
                                    CellSignalStrengthWcdma cellSignalStrength3 = cellInfoWcdma.getCellSignalStrength();
                                    A0C(cellSignalStrength3, c2l6);
                                    str = "signal_level";
                                    level = cellSignalStrength3.getLevel();
                                }
                                i = Build.VERSION.SDK_INT;
                                if (i >= 29 && (cellInfo instanceof CellInfoNr)) {
                                    c2l6.A0r(TraceFieldType.NetworkType, "nr");
                                    CellInfoNr cellInfoNr = (CellInfoNr) cellInfo;
                                    CellIdentityNr cellIdentityNr2 = (CellIdentityNr) cellInfoNr.getCellIdentity();
                                    CellSignalStrengthNr cellSignalStrengthNr = (CellSignalStrengthNr) cellInfoNr.getCellSignalStrength();
                                    A0B(cellIdentityNr2, c2l6);
                                    A0D(cellSignalStrengthNr, c2l6);
                                }
                                c2l6.A0n("connection_status", cellInfo.getCellConnectionStatus());
                                c2l6.A0o("freshness", jNanoTime - cellInfo.getTimeStamp());
                                this.A04 = c2l6;
                                c57032gx = (C57032gx) this.A0M.get();
                                if (c57032gx != null && (i2 = c57032gx.A09) != Integer.MAX_VALUE) {
                                    this.A04.A0n("lte_sinr", i2);
                                }
                                this.A04.A0r(AbstractC93724aA.A00(463), this.A03.A00.getSimOperator());
                                this.A04.A0r(AbstractC93724aA.A00(464), this.A03.A00.getSimOperatorName());
                                simCarrierIdName = this.A03.A00.getSimCarrierIdName();
                                if (simCarrierIdName != null) {
                                    this.A04.A0r(AbstractC93724aA.A00(1597), simCarrierIdName.toString());
                                }
                                if (i >= 29) {
                                    A0O(this.A04);
                                }
                                strA06 = A06();
                                if (strA06 != null) {
                                    this.A04.A0r("registered_plmn", strA06);
                                }
                                this.A04.A0s("has_phone_permission", l77.A08("android.permission.READ_PHONE_STATE"));
                                this.A07 = this.A03.A00.isNetworkRoaming();
                                if (this.A04 != null) {
                                    map.put("network_type_info", this.A05);
                                    map.put("network_generation", this.A06);
                                    map.put("network_params", this.A04.toString());
                                    map.put(AbstractC93724aA.A00(377), String.valueOf(this.A07));
                                }
                            }
                            c2l6.A0n(str, level);
                            i = Build.VERSION.SDK_INT;
                            if (i >= 29) {
                                c2l6.A0r(TraceFieldType.NetworkType, "nr");
                                CellInfoNr cellInfoNr2 = (CellInfoNr) cellInfo;
                                CellIdentityNr cellIdentityNr22 = (CellIdentityNr) cellInfoNr2.getCellIdentity();
                                CellSignalStrengthNr cellSignalStrengthNr2 = (CellSignalStrengthNr) cellInfoNr2.getCellSignalStrength();
                                A0B(cellIdentityNr22, c2l6);
                                A0D(cellSignalStrengthNr2, c2l6);
                            }
                            c2l6.A0n("connection_status", cellInfo.getCellConnectionStatus());
                            c2l6.A0o("freshness", jNanoTime - cellInfo.getTimeStamp());
                            this.A04 = c2l6;
                            c57032gx = (C57032gx) this.A0M.get();
                            if (c57032gx != null) {
                                this.A04.A0n("lte_sinr", i2);
                            }
                            this.A04.A0r(AbstractC93724aA.A00(463), this.A03.A00.getSimOperator());
                            this.A04.A0r(AbstractC93724aA.A00(464), this.A03.A00.getSimOperatorName());
                            simCarrierIdName = this.A03.A00.getSimCarrierIdName();
                            if (simCarrierIdName != null) {
                            }
                            if (i >= 29) {
                            }
                            strA06 = A06();
                            if (strA06 != null) {
                            }
                            this.A04.A0s("has_phone_permission", l77.A08("android.permission.READ_PHONE_STATE"));
                            this.A07 = this.A03.A00.isNetworkRoaming();
                            if (this.A04 != null) {
                            }
                        }
                    }
                }
            }
        }
    }
}
