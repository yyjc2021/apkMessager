package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.ExecutionLogger;
import com.facebook.msys.mci.PlatformLogger;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.5Ng */
/* loaded from: classes4.dex */
public final class C112155Ng implements InterfaceC36410HRk {
    public final C273418w A00;
    public final List A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public C112155Ng(ThreadKey threadKey) {
        C17700kr<Number> c17700krA1H;
        C24750yX.A0G(threadKey, 1);
        this.A00 = C273318u.A00(68975);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        if (threadKey.A19()) {
            ?? A1E = AbstractC16250gj.A1E(5520807);
            A1E.add(5515690);
            c17700krA1H = A1E;
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324909244962814L)) {
                A1E.add(919808481);
                c17700krA1H = A1E;
            }
        } else {
            c17700krA1H = threadKey.A1S() ? AbstractC16250gj.A1H(5505076, 5518907) : (threadKey.A16() && C18N.A1X(C1CO.A08(), 36321052378350757L)) ? C24750yX.A07(5505076) : C17700kr.A00;
        }
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(c17700krA1H, 10));
        for (Number number : c17700krA1H) {
            this.A00.A00.get();
            if (number == null) {
                C24750yX.A0F(number);
            }
            final int iIntValue = number.intValue();
            arrayList.add(iIntValue == 919808481 ? new InterfaceC36410HRk() { // from class: X.2w7
                public final C273418w A01 = C273518x.A00(16494);
                public final C273418w A02 = C273318u.A00(83241);
                public final C273418w A00 = C273518x.A00(65824);
                public final Map A03 = new ConcurrentHashMap();
                public final Set A04 = C18N.A13("SEND_MESSAGE_API_END");
                public final Set A05 = AbstractC061004r.A0G(new String[]{"sticker", "custom_sticker", "image", "gif", "audio", "video", "file", "xma"});

                @Override // p000X.InterfaceC36410HRk
                public void A7I(int i, String str, long j) {
                    Map map = this.A03;
                    Integer numValueOf = Integer.valueOf(i);
                    Number number2 = (Number) map.get(numValueOf);
                    if (number2 != null) {
                        int iLongValue = (int) number2.longValue();
                        if (Integer.valueOf(iLongValue) != null) {
                            C273418w c273418w = this.A01;
                            if (C273418w.A0C(c273418w).isMarkerOn(919808481, iLongValue)) {
                                C273418w.A0C(c273418w).markerPoint(919808481, iLongValue, str, j, TimeUnit.NANOSECONDS);
                            }
                            if (this.A04.contains(str)) {
                                map.remove(numValueOf);
                            }
                        }
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
                java.lang.NullPointerException
                 */
                /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
                @Override // p000X.InterfaceC36410HRk
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public void A8U(int i, String str, String str2) {
                    String str3;
                    C24750yX.A0G(str2, 2);
                    Number number2 = (Number) this.A03.get(Integer.valueOf(i));
                    if (number2 != null) {
                        int iLongValue = (int) number2.longValue();
                        if (Integer.valueOf(iLongValue) != null) {
                            C273418w c273418w = this.A01;
                            if (C273418w.A0C(c273418w).isMarkerOn(919808481, iLongValue)) {
                                C273418w.A0C(c273418w).markerAnnotate(919808481, iLongValue, str, str2);
                                if (str.equals("send_type")) {
                                    QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c273418w);
                                    switch (str2.hashCode()) {
                                        case -1890252483:
                                            if (!str2.equals("sticker")) {
                                                str3 = XplatRemoteAsset.UNKNOWN;
                                                break;
                                            } else {
                                                str3 = ConstantsKt.CAMERA_ID_BACK;
                                                break;
                                            }
                                        case 102340:
                                            if (str2.equals("gif")) {
                                                str3 = "3";
                                                break;
                                            }
                                            break;
                                        case 118796:
                                            if (str2.equals("xma")) {
                                                str3 = "7";
                                                break;
                                            }
                                            break;
                                        case 3143036:
                                            if (str2.equals("file")) {
                                                str3 = "6";
                                                break;
                                            }
                                            break;
                                        case 93166550:
                                            if (str2.equals("audio")) {
                                                str3 = "5";
                                                break;
                                            }
                                            break;
                                        case 100313435:
                                            if (str2.equals("image")) {
                                                str3 = "2";
                                                break;
                                            }
                                            break;
                                        case 112202875:
                                            if (str2.equals("video")) {
                                                str3 = "4";
                                                break;
                                            }
                                            break;
                                    }
                                    quickPerformanceLoggerA0C.markerAnnotate(919808481, iLongValue, "at", str3);
                                    C273418w.A0C(c273418w).markerAnnotate(919808481, iLongValue, "send_type", str2);
                                }
                            }
                        }
                    }
                }

                @Override // p000X.InterfaceC36410HRk
                public void ARG() {
                    this.A03.clear();
                }

                @Override // p000X.InterfaceC36410HRk
                public boolean Bed(int i, long j) {
                    A7I(i, "local_send", j);
                    return true;
                }

                @Override // p000X.InterfaceC36410HRk
                public boolean Bee(String str, String str2, int i, long j, boolean z) {
                    return false;
                }

                @Override // p000X.InterfaceC36410HRk
                public void DBn(Long l, String str, int i, int i2, long j) {
                    if (l == null || !AbstractC12100Xa.A15(this.A05, str)) {
                        return;
                    }
                    long jLongValue = l.longValue();
                    C273418w.A0G(this.A02);
                    PlatformLogger.platformEventStructuredLoggerFBNStartS2SFlowForMedia(jLongValue, 0, "send_speed_logger", null);
                    C18N.A1M(l, this.A03, i);
                    C273418w c273418w = this.A01;
                    QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(c273418w);
                    int i3 = (int) jLongValue;
                    C0M4 c0m4 = this.A00.A00;
                    quickPerformanceLoggerA0C.markerAnnotate(919808481, i3, "network_type_at_start", ((FbNetworkManager) c0m4.get()).A0H());
                    C273418w.A0C(c273418w).markerAnnotate(919808481, i3, "network_state_at_start", FbNetworkManager.A07(c0m4) ? "connected" : "disconnected");
                    C273418w.A0C(c273418w).markerAnnotate(919808481, i3, "background_data_status_at_start", ((FbNetworkManager) c0m4.get()).A0E());
                    C273418w.A0C(c273418w).markerAnnotate(919808481, i3, "is_doze_at_start", ((FbNetworkManager) c0m4.get()).A0U());
                    C273418w.A0C(c273418w).markerAnnotate(919808481, i3, "is_power_saving_at_start", ((FbNetworkManager) c0m4.get()).A0V());
                }
            } : new InterfaceC36410HRk(iIntValue) { // from class: X.5Ni
                public final int A00;
                public final C273418w A01 = C273518x.A00(16494);
                public final ConcurrentHashMap A02 = new ConcurrentHashMap();

                {
                    this.A00 = iIntValue;
                }

                private final boolean A00(long j, int i, int i2) {
                    C0M4 c0m4 = this.A01.A00;
                    if (!((QuickPerformanceLogger) c0m4.get()).isMarkerOn(i2, i)) {
                        return false;
                    }
                    ((QuickPerformanceLogger) c0m4.get()).markerEnd(i2, i, (short) 2, j, TimeUnit.NANOSECONDS);
                    ExecutionLogger.activeFlowMarkerEnd(i2);
                    this.A02.remove(Integer.valueOf(i));
                    return true;
                }

                @Override // p000X.InterfaceC36410HRk
                public void A7I(int i, String str, long j) {
                    C0M4 c0m4 = this.A01.A00;
                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
                    int i2 = this.A00;
                    if (quickPerformanceLogger.isMarkerOn(i2, i)) {
                        ((QuickPerformanceLogger) c0m4.get()).markerPoint(i2, i, str, j, TimeUnit.NANOSECONDS);
                    }
                }

                @Override // p000X.InterfaceC36410HRk
                public void A8U(int i, String str, String str2) {
                    C24750yX.A0G(str2, 2);
                    C0M4 c0m4 = this.A01.A00;
                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0m4.get();
                    int i2 = this.A00;
                    if (quickPerformanceLogger.isMarkerOn(i2, i)) {
                        ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(i2, i, str, str2);
                    }
                }

                @Override // p000X.InterfaceC36410HRk
                public void ARG() {
                    ((QuickPerformanceLogger) this.A01.A00.get()).endAllInstancesOfMarker(this.A00, (short) 615);
                    this.A02.clear();
                }

                @Override // p000X.InterfaceC36410HRk
                public boolean Bed(int i, long j) {
                    AtomicInteger atomicInteger;
                    int i2 = this.A00;
                    if (5515690 == i2 || 5518907 == i2) {
                        ConcurrentHashMap concurrentHashMap = this.A02;
                        Integer numValueOf = Integer.valueOf(i);
                        C186328po c186328po = (C186328po) concurrentHashMap.get(numValueOf);
                        if (c186328po != null && (atomicInteger = (AtomicInteger) c186328po.A02) != null) {
                            int i3 = atomicInteger.get();
                            if (Integer.valueOf(i3) != null && i3 > 0) {
                                C186328po c186328po2 = (C186328po) concurrentHashMap.get(numValueOf);
                                if (c186328po2 != null) {
                                    c186328po2.A01 = new AtomicBoolean(true);
                                }
                                A7I(i, "IMAGE_RENDER_START", j);
                                return false;
                            }
                        }
                    }
                    return A00(j, i, i2);
                }

                /* JADX WARN: Removed duplicated region for block: B:36:0x007d A[RETURN] */
                /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00b7  */
                @Override // p000X.InterfaceC36410HRk
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean Bee(String str, String str2, int i, long j, boolean z) {
                    String str3;
                    C186328po c186328po;
                    AtomicInteger atomicInteger;
                    Set set;
                    Set set2;
                    AtomicBoolean atomicBoolean;
                    C186328po c186328po2;
                    AtomicInteger atomicInteger2;
                    int i2 = this.A00;
                    if (5515690 == i2 || 5518907 == i2) {
                        A8U(i, "is_fos_overlay_image", String.valueOf(z));
                        ConcurrentHashMap concurrentHashMap = this.A02;
                        Integer numValueOf = Integer.valueOf(i);
                        C186328po c186328po3 = (C186328po) concurrentHashMap.get(numValueOf);
                        if (c186328po3 != null && (atomicBoolean = (AtomicBoolean) c186328po3.A01) != null && atomicBoolean.get() && (c186328po2 = (C186328po) concurrentHashMap.get(numValueOf)) != null && (atomicInteger2 = (AtomicInteger) c186328po2.A02) != null && atomicInteger2.get() == 1) {
                            A7I(i, "IMAGE_RENDER_END", j);
                            if (5515690 == i2) {
                                return A00(j, i, 5515690);
                            }
                            if (5518907 == i2) {
                                return A00(j, i, 5518907);
                            }
                        }
                        if (str != null) {
                            switch (str.hashCode()) {
                                case -1890252483:
                                    str3 = "sticker";
                                    if (!str.equals(str3)) {
                                        return false;
                                    }
                                    if (str2 != null) {
                                        C186328po c186328po4 = (C186328po) concurrentHashMap.get(numValueOf);
                                        if (c186328po4 != null && (set2 = (Set) c186328po4.A00) != null && set2.contains(str2)) {
                                            return false;
                                        }
                                        C186328po c186328po5 = (C186328po) concurrentHashMap.get(numValueOf);
                                        if (c186328po5 != null && (set = (Set) c186328po5.A00) != null) {
                                            set.add(str2);
                                        }
                                    }
                                    c186328po = (C186328po) concurrentHashMap.get(numValueOf);
                                    if (c186328po != null) {
                                        C186328po c186328po6 = (C186328po) concurrentHashMap.get(numValueOf);
                                        c186328po.A02 = new AtomicInteger((c186328po6 == null || (atomicInteger = (AtomicInteger) c186328po6.A02) == null) ? 0 : atomicInteger.decrementAndGet());
                                        return false;
                                    }
                                    break;
                                case -867509719:
                                    str3 = "reaction";
                                    if (!str.equals(str3)) {
                                    }
                                    if (str2 != null) {
                                    }
                                    c186328po = (C186328po) concurrentHashMap.get(numValueOf);
                                    if (c186328po != null) {
                                    }
                                    break;
                                case 118796:
                                    if (str.equals("xma")) {
                                        if (str2 != null) {
                                        }
                                        c186328po = (C186328po) concurrentHashMap.get(numValueOf);
                                        if (c186328po != null) {
                                        }
                                    }
                                    break;
                                case 100313435:
                                    str3 = "image";
                                    if (!str.equals(str3)) {
                                    }
                                    if (str2 != null) {
                                    }
                                    c186328po = (C186328po) concurrentHashMap.get(numValueOf);
                                    if (c186328po != null) {
                                    }
                                    break;
                                case 112202875:
                                    str3 = "video";
                                    if (!str.equals(str3)) {
                                    }
                                    if (str2 != null) {
                                    }
                                    c186328po = (C186328po) concurrentHashMap.get(numValueOf);
                                    if (c186328po != null) {
                                    }
                                    break;
                                case 1099388260:
                                    str3 = "hotlike";
                                    if (!str.equals(str3)) {
                                    }
                                    if (str2 != null) {
                                    }
                                    c186328po = (C186328po) concurrentHashMap.get(numValueOf);
                                    if (c186328po != null) {
                                    }
                                    break;
                                default:
                                    return false;
                            }
                        }
                    }
                    return false;
                }

                @Override // p000X.InterfaceC36410HRk
                public void DBn(Long l, String str, int i, int i2, long j) {
                    QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) this.A01.A00.get();
                    int i3 = this.A00;
                    quickPerformanceLogger.markerStart(i3, i, j, TimeUnit.NANOSECONDS);
                    ExecutionLogger.activeFlowMarkerStart(i3);
                    if (i2 > 0) {
                        Integer numValueOf = Integer.valueOf(i);
                        ConcurrentHashMap concurrentHashMap = this.A02;
                        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        if (i2 > 4) {
                            i2 = 4;
                        }
                        concurrentHashMap.put(numValueOf, new C186328po(1, new AtomicInteger(i2), atomicBoolean, new LinkedHashSet()));
                    }
                }
            });
        }
        this.A01 = arrayList;
    }

    @Override // p000X.InterfaceC36410HRk
    public void A7I(int i, String str, long j) {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC36410HRk) it.next()).A7I(i, str, j);
        }
    }

    @Override // p000X.InterfaceC36410HRk
    public void A8U(int i, String str, String str2) {
        C24750yX.A0G(str2, 2);
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC36410HRk) it.next()).A8U(i, str, str2);
        }
    }

    @Override // p000X.InterfaceC36410HRk
    public void ARG() {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC36410HRk) it.next()).ARG();
        }
    }

    @Override // p000X.InterfaceC36410HRk
    public boolean Bed(int i, long j) {
        Iterator it = this.A01.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((InterfaceC36410HRk) it.next()).Bed(i, j)) {
                z = true;
            }
        }
        return z;
    }

    @Override // p000X.InterfaceC36410HRk
    public boolean Bee(String str, String str2, int i, long j, boolean z) {
        Iterator it = this.A01.iterator();
        boolean z2 = false;
        while (it.hasNext()) {
            if (((InterfaceC36410HRk) it.next()).Bee(str, str2, i, j, z)) {
                z2 = true;
            }
        }
        return z2;
    }

    @Override // p000X.InterfaceC36410HRk
    public void DBn(Long l, String str, int i, int i2, long j) {
        Iterator it = this.A01.iterator();
        while (it.hasNext()) {
            ((InterfaceC36410HRk) it.next()).DBn(l, str, i, i2, j);
        }
    }
}
