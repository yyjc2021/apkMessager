package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.BandwidthEstimate;
import com.facebook.proxygen.EventBase;
import com.facebook.proxygen.NetworkStatus;
import com.facebook.proxygen.NetworkStatusMonitor;
import com.facebook.proxygen.NetworkType;
import com.facebook.proxygen.ProxygenRadioMeter;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.base.Absent;
import com.google.common.base.Optional;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.2ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59212ls extends NetworkStatusMonitor implements InterfaceC76443fK {
    public int A00;
    public int A01;
    public InterfaceC90234Iy A02;
    public C49Y A03;
    public int A04;
    public C1GO A05;
    public final Context A06;
    public final FbUserSession A07;
    public final FbNetworkManager A08;
    public final int A09;
    public final int A0A;
    public final C59202lr A0B;
    public final C56912gl A0C;
    public final C0M4 A0D;
    public final C0M4 A0E;
    public final C0M4 A0F;
    public final C0M4 A0G;
    public final AtomicLong A0H;
    public final AtomicLong A0I;

    public C59212ls(Context context, C49Y c49y, C1GO c1go, C59202lr c59202lr, C56912gl c56912gl, FbNetworkManager fbNetworkManager, EventBase eventBase, ProxygenRadioMeter proxygenRadioMeter, int i, int i2) {
        super(eventBase);
        this.A0D = new C271818c(16832);
        this.A0G = new C271818c(67711);
        this.A0E = new C271818c(65673);
        C271818c c271818c = new C271818c(65750);
        this.A0F = c271818c;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A00(), null, 65552);
        this.A02 = interfaceC90234Iy;
        FbUserSession fbUserSession = C19p.A07;
        this.A07 = C1BN.A06(interfaceC90234Iy);
        this.A0I = new AtomicLong(((C0Js) c271818c.get()).now() - LocationComponentOptions.STALE_STATE_DELAY_MS);
        this.A0H = new AtomicLong(((C0Js) c271818c.get()).now() - LocationComponentOptions.STALE_STATE_DELAY_MS);
        this.A06 = context;
        this.A0A = i;
        this.A09 = i2;
        this.A0B = c59202lr;
        this.A08 = fbNetworkManager;
        this.A03 = c49y;
        this.A0C = c56912gl;
        this.A05 = c1go;
        this.mRadioMeter = proxygenRadioMeter;
        this.mCalcBandwidthOnEvbThreadEnabled = false;
        this.mCacheDurationInSeconds = i2;
        init(i);
        A01(fbNetworkManager.A0A());
        try {
            Context context2 = this.A06;
            this.A00 = Settings.Global.getInt(context2.getContentResolver(), "auto_time");
            this.A01 = Settings.Global.getInt(context2.getContentResolver(), "auto_time_zone");
        } catch (Exception unused) {
        }
    }

    private double A00(String str, AtomicLong atomicLong, double d) {
        if (d > 0.0d) {
            C0M4 c0m4 = this.A0F;
            if (((C0Js) c0m4.get()).now() - LocationComponentOptions.STALE_STATE_DELAY_MS >= atomicLong.get()) {
                C06F c06fAQD = ((C32451Zy) this.A0E.get()).A00(163540940).AQD();
                c06fAQD.A0A(str, Double.toString(d));
                c06fAQD.A05();
                atomicLong.set(((C0Js) c0m4.get()).now());
            }
        } else {
            String string = ((C32451Zy) this.A0E.get()).A00(163540940).getString(str, null);
            if (string != null) {
                try {
                    return Double.parseDouble(string);
                } catch (NumberFormatException unused) {
                    return -1.0d;
                }
            }
        }
        return d;
    }

    public void A01(NetworkInfo networkInfo) {
        this.A04 = -1;
        NetworkType.ConnectivityType connectivityType = NetworkType.ConnectivityType.NOCONN;
        NetworkType.CellularType cellularType = NetworkType.CellularType.NOT_CELLULAR;
        if (networkInfo != null && networkInfo.isConnected()) {
            this.A04 = networkInfo.getType();
            int subtype = networkInfo.getSubtype();
            int i = this.A04;
            if (i == 0) {
                connectivityType = NetworkType.ConnectivityType.CELLULAR;
            } else if (i == 1) {
                connectivityType = NetworkType.ConnectivityType.WIFI;
            } else if (i != 6) {
                connectivityType = NetworkType.ConnectivityType.OTHER;
            } else {
                connectivityType = NetworkType.ConnectivityType.CELLULAR;
                cellularType = NetworkType.CellularType.G4;
            }
            if (i == 0) {
                switch (subtype) {
                    case 1:
                    case 2:
                    case 4:
                    case 7:
                    case 11:
                    case 16:
                        cellularType = NetworkType.CellularType.G2;
                        break;
                    case 3:
                    case 5:
                    case 6:
                    case 8:
                    case 9:
                    case 10:
                    case 12:
                    case 14:
                    case 15:
                        cellularType = NetworkType.CellularType.G3;
                        break;
                    case 13:
                    case 18:
                        cellularType = NetworkType.CellularType.G4;
                        break;
                    case 17:
                    default:
                        cellularType = NetworkType.CellularType.UNKNOWN;
                        break;
                }
            }
        }
        setNetworkType(connectivityType.value, cellularType.value);
    }

    @Override // p000X.InterfaceC76443fK
    public int Ad0() {
        return this.A09;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    @Override // p000X.InterfaceC76443fK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C86033zW B1j() {
        boolean z;
        boolean z2;
        int frequency;
        int i;
        int linkSpeed;
        C57032gx c57032gx;
        long j;
        long j2;
        double dAal;
        double d;
        NetworkStatus networkStatus = getNetworkStatus();
        if (networkStatus == null) {
            return null;
        }
        FbNetworkManager fbNetworkManager = this.A08;
        Optional optionalA0D = fbNetworkManager.A0D();
        C59202lr c59202lr = this.A0B;
        Optional optionalM407of = c59202lr.A00 == Long.MIN_VALUE ? Absent.INSTANCE : Optional.m407of(Long.valueOf(((C0Js) c59202lr.A05.get()).now() - c59202lr.A00));
        int i2 = 1;
        int rssi = 0;
        if (optionalA0D.isPresent()) {
            z = ((Number) optionalA0D.get()).longValue() < ((long) (this.A0A * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        }
        if (optionalM407of.isPresent()) {
            z2 = ((Number) optionalM407of.get()).longValue() < ((long) (this.A0A * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE));
        }
        int i3 = this.A04;
        if (i3 == 1) {
            WifiInfo wifiInfoA0C = fbNetworkManager.A0C();
            if (wifiInfoA0C != null) {
                rssi = wifiInfoA0C.getRssi();
                frequency = wifiInfoA0C.getFrequency();
                linkSpeed = wifiInfoA0C.getLinkSpeed();
            } else {
                linkSpeed = 0;
                frequency = 0;
            }
            int iCalculateSignalLevel = WifiManager.calculateSignalLevel(fbNetworkManager.A08(), 5);
            i = rssi;
            rssi = iCalculateSignalLevel;
        } else if (i3 != 0 || (c57032gx = (C57032gx) this.A0C.A00().A0M.get()) == null) {
            frequency = 0;
            i = 0;
            linkSpeed = 0;
        } else {
            rssi = c57032gx.A05;
            i = c57032gx.A04;
            i2 = c57032gx.A07;
            linkSpeed = 0;
            frequency = 0;
        }
        BandwidthEstimate bandwidthEstimate = getBandwidthEstimate();
        if (bandwidthEstimate != null) {
            j2 = bandwidthEstimate.ttfbMs;
            j = bandwidthEstimate.bandwidthBps;
        } else {
            j = -1;
            j2 = -1;
        }
        C57662i9 c57662i9 = (C57662i9) this.A0D.get();
        synchronized (c57662i9) {
            C45R c45r = c57662i9.A00;
            dAal = c45r == null ? -1.0d : c45r.Aal();
        }
        C61122ps c61122ps = (C61122ps) this.A0G.get();
        synchronized (c61122ps) {
            d = c61122ps.A00.A00;
        }
        double dA00 = A00(AbstractC10760Rg.A0V("downloadBweKbps.", this.A04), this.A0H, dAal);
        double dA002 = A00(AbstractC10760Rg.A0V("uploadBweKbps.", this.A04), this.A0I, d);
        long j3 = networkStatus.mRttAvg;
        Long lValueOf = j3 != -1 ? Long.valueOf(j3) : null;
        double d2 = networkStatus.mRttStdDev;
        Double dValueOf = Math.abs((-1.0d) - d2) > Math.ulp(1.0d) ? Double.valueOf(d2) : null;
        Boolean boolValueOf = Boolean.valueOf(z);
        Boolean boolValueOf2 = Boolean.valueOf(z2);
        Long lValueOf2 = Long.valueOf(networkStatus.mOpenedConn);
        Integer numValueOf = Integer.valueOf(rssi);
        Integer numValueOf2 = Integer.valueOf(i);
        Integer numValueOf3 = Integer.valueOf(frequency);
        Integer numValueOf4 = Integer.valueOf(linkSpeed);
        return new C86033zW(boolValueOf, boolValueOf2, Boolean.valueOf(this.A05.A0I()), Boolean.valueOf(networkStatus.mMayHaveNetwork), dValueOf, Double.valueOf(networkStatus.mReqBwIngressStdDev), Double.valueOf(networkStatus.mReqBwEgressStdDev), Double.valueOf(dA00), Double.valueOf(dA002), numValueOf, numValueOf2, numValueOf3, numValueOf4, Integer.valueOf(i2), lValueOf, lValueOf2, Long.valueOf(networkStatus.mReqBwIngressAvg), Long.valueOf(networkStatus.mReqBwEgressAvg), Long.valueOf(j2), Long.valueOf(j), networkStatus.mLatencyQuality, networkStatus.mUploadBwQuality, networkStatus.mDownloadBwQuality);
    }

    @Override // p000X.InterfaceC76443fK
    public C3Aq BJe() {
        try {
            Context context = this.A06;
            this.A00 = Settings.Global.getInt(context.getContentResolver(), "auto_time");
            this.A01 = Settings.Global.getInt(context.getContentResolver(), "auto_time_zone");
        } catch (Exception unused) {
        }
        Integer numValueOf = Integer.valueOf(this.A00);
        Integer numValueOf2 = Integer.valueOf(this.A01);
        C3Aq c3Aq = new C3Aq();
        c3Aq.A00 = numValueOf;
        c3Aq.A01 = numValueOf2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3Aq;
    }

    @Override // p000X.InterfaceC76443fK
    public int BOm() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC76443fK
    public void CyO(InterfaceC76443fK interfaceC76443fK) {
    }

    @Override // p000X.InterfaceC76443fK
    public boolean isEnabled() {
        return true;
    }
}
