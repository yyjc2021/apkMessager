package p000X;

import android.content.Context;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.base.Joiner;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.90Q */
/* loaded from: classes5.dex */
public abstract class C90Q extends AbstractC190608yH {
    public static final SparseIntArray A05;
    public boolean A00;
    public final InterfaceC22227Ai5 A01;
    public final Context A02;
    public volatile long A03;
    public volatile InterfaceC22173Ah1 A04;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        sparseIntArray.put(7, 11272208);
        sparseIntArray.put(16, 11272224);
        sparseIntArray.put(17, 11272227);
        sparseIntArray.put(18, 11272228);
        sparseIntArray.put(19, 11272235);
        sparseIntArray.put(20, 11272236);
        sparseIntArray.put(21, 11276595);
        sparseIntArray.put(22, 11287468);
        sparseIntArray.put(24, 11283980);
        sparseIntArray.put(25, 11287836);
        sparseIntArray.put(26, 11275520);
        sparseIntArray.put(27, 11280956);
        sparseIntArray.put(28, 11276921);
        A05 = sparseIntArray;
    }

    public C90Q(InterfaceC56103Rvt interfaceC56103Rvt, InterfaceC22201AhZ interfaceC22201AhZ, InterfaceC22227Ai5 interfaceC22227Ai5) {
        Context context;
        super(interfaceC56103Rvt, interfaceC22201AhZ);
        try {
            context = ((AbstractC54465R6y) this).A00.getContext();
        } catch (RuntimeException unused) {
            context = null;
        }
        this.A02 = context;
        this.A03 = 0L;
        this.A00 = false;
        this.A01 = interfaceC22227Ai5;
    }

    public static int A02(int i) {
        int i2 = A05.get(i);
        if (i2 != 0) {
            return i2;
        }
        throw AnonymousClass001.A0L(AbstractC10760Rg.A0i("Event ", " is not part of FbCameraLogger.FbCameraEvent", 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0033 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A03(String str, String str2) {
        switch (str) {
            case "recording_finished":
                return 16;
            case "recording_started":
                return 12;
            case "camera_connect_failed":
                return 3;
            case "recording_stop_requested":
                return 14;
            case "camera_connect_requested":
                return 0;
            case "camera_evicted":
                return 6;
            case "camera_update_failed":
                return "SWITCH".equals(str2) ? 18 : 25;
            case "photo_capture_requested":
                return 8;
            case "photo_capture_finished":
                return 10;
            case "camera_first_frame_rendered":
                return 4;
            case "camera_update_finished":
                if ("SWITCH".equals(str2)) {
                    return 19;
                }
                break;
            case "camera_disconnect_finished":
                return 7;
            case "recording_requested":
                return 11;
            case "recording_failed":
                return 15;
            case "camera_connect_finished":
                return 2;
            case "camera_swipe_to_open_finished":
                return 5;
            case "camera_connect_started":
                return 1;
            case "photo_capture_failed":
                return 9;
            case "recording_rendered_first_frame_to_surface":
                return 13;
            case "camera_update_requested":
                if ("SWITCH".equals(str2)) {
                    return 17;
                }
                break;
        }
    }

    public static final boolean A05(Context context) {
        PowerManager powerManager;
        C24750yX.A0G(context, 0);
        try {
            Object systemService = context.getSystemService("power");
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            powerManager = (PowerManager) systemService;
        } catch (RuntimeException unused) {
        }
        return powerManager.isPowerSaveMode() && !AnonymousClass001.A1N(powerManager.isIgnoringBatteryOptimizations(context.getPackageName()) ? 1 : 0);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x019b  */
    @Override // p000X.AbstractC190608yH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A07(String str, String str2, String str3, String str4, Map map, int i) {
        String strOnFailureEvent;
        long jA00;
        long jA002;
        int i2;
        boolean zEquals;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        super.A07(str, str2, str3, str4, map, i);
        int iA03 = A03(str, str2);
        if (iA03 == 25) {
            strOnFailureEvent = this.A01.getActiveSessionId();
        } else {
            long j = (map == null || !map.containsKey("timestamp")) ? -1L : Long.parseLong(AnonymousClass001.A0c("timestamp", map));
            strOnFailureEvent = null;
            String strA0c = (map == null || !map.containsKey("photo_capture_type")) ? null : AnonymousClass001.A0c("photo_capture_type", map);
            if (map != null) {
                String strA00 = AbstractC93724aA.A00(87);
                if (map.containsKey(strA00)) {
                    boolean z = Boolean.parseBoolean(AnonymousClass001.A0c(strA00, map));
                    switch (str.hashCode()) {
                        case -1771728128:
                            if (str.equals("recording_finished")) {
                                if (this.A02 != null) {
                                    boolean z2 = this.A00 ? false : true;
                                    InterfaceC22227Ai5 interfaceC22227Ai5 = this.A01;
                                    int i3 = super.A03;
                                    String str5 = ((AbstractC190608yH) this).A01;
                                    String str6 = ((AbstractC190608yH) this).A00;
                                    String str7 = super.A04;
                                    C174428Ck c174428Ck = this.A06;
                                    int i4 = c174428Ck.A00;
                                    List list = c174428Ck.A05;
                                    List list2 = c174428Ck.A06;
                                    List list3 = c174428Ck.A07;
                                    if (z2) {
                                        jA00 = AbstractC203529kx.A00(((AbstractC54465R6y) this).A00.getContext(), false);
                                        jA002 = AbstractC203529kx.A00(((AbstractC54465R6y) this).A00.getContext(), true);
                                    } else {
                                        jA00 = -1;
                                        jA002 = -1;
                                    }
                                    if (strA0c != null) {
                                        switch (strA0c.hashCode()) {
                                            case -779044650:
                                                zEquals = strA0c.equals("NATIVE_LOW_LIGHT_PHOTO");
                                                i2 = 4;
                                                if (!zEquals) {
                                                    i2 = -1;
                                                    break;
                                                }
                                                break;
                                            case -85671418:
                                                zEquals = strA0c.equals("NATIVE_VIEW_SIZE_PHOTO");
                                                i2 = 2;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 371328422:
                                                zEquals = strA0c.equals("PREVIEW_BITMAP");
                                                i2 = 1;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 440515259:
                                                zEquals = strA0c.equals("PREVIEW_PHOTO");
                                                i2 = 0;
                                                if (!zEquals) {
                                                }
                                                break;
                                            case 1266396786:
                                                zEquals = strA0c.equals("NATIVE_FULL_SIZE_FILE");
                                                i2 = 3;
                                                if (!zEquals) {
                                                }
                                                break;
                                        }
                                        if (z2) {
                                            boolean z3 = A05(((AbstractC54465R6y) this).A00.getContext());
                                            strOnFailureEvent = interfaceC22227Ai5.onEvent(iA03, i3, str5, str6, str7, i4, list, list2, list3, j, jA00, jA002, i2, z, false, z3);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case -1655512013:
                            if (str.equals("recording_started")) {
                            }
                            break;
                        case -1449690740:
                            if (str.equals("camera_connect_failed")) {
                                strOnFailureEvent = this.A01.onFailureEvent(iA03, i, str3, str4);
                                break;
                            }
                            break;
                        case -1366347905:
                            if (str.equals("recording_stop_requested")) {
                            }
                            break;
                        case -610698305:
                            if (str.equals("camera_connect_requested")) {
                            }
                            break;
                        case -291368050:
                            if (str.equals("camera_evicted")) {
                            }
                            break;
                        case -279952167:
                            if (str.equals("camera_update_failed")) {
                            }
                            break;
                        case -151308056:
                            if (str.equals("photo_capture_requested")) {
                            }
                            break;
                        case -8190024:
                            if (str.equals("photo_capture_finished")) {
                            }
                            break;
                        case 148122000:
                            if (str.equals("camera_first_frame_rendered")) {
                            }
                            break;
                        case 199801358:
                            if (str.equals("camera_update_finished")) {
                            }
                            break;
                        case 1013585568:
                            if (str.equals("recording_requested")) {
                            }
                            break;
                        case 1219670603:
                            if (str.equals("recording_failed")) {
                            }
                            break;
                        case 1362464257:
                            if (str.equals("camera_connect_finished")) {
                            }
                            break;
                        case 1487228098:
                            if (str.equals("camera_swipe_to_open_finished")) {
                            }
                            break;
                        case 1493632274:
                            if (str.equals("camera_connect_started")) {
                            }
                            break;
                        case 1570108675:
                            if (str.equals("photo_capture_failed")) {
                            }
                            break;
                        case 1644790566:
                            if (str.equals("recording_rendered_first_frame_to_surface")) {
                            }
                            break;
                        case 2001457490:
                            if (str.equals("camera_update_requested")) {
                            }
                            break;
                    }
                }
            }
        }
        this.A03 += SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
        return strOnFailureEvent;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0034  */
    @Override // p000X.AbstractC190608yH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0C(String str, String str2, Map map) {
        long jA00;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        super.A0C(str, str2, map);
        if ("camera_disconnect_finished".equals(str)) {
            boolean z = false;
            boolean z2 = (map == null || !map.containsKey("evicted_during_disconnect")) ? false : Boolean.parseBoolean(AnonymousClass001.A0c("evicted_during_disconnect", map));
            if (this.A02 != null) {
                boolean z3 = this.A00 ? false : true;
                InterfaceC22227Ai5 interfaceC22227Ai5 = this.A01;
                int iA03 = A03(str, str2);
                int i = super.A03;
                String str3 = ((AbstractC190608yH) this).A01;
                String str4 = ((AbstractC190608yH) this).A00;
                String str5 = super.A04;
                long jA002 = -1;
                if (z3) {
                    jA00 = AbstractC203529kx.A00(((AbstractC54465R6y) this).A00.getContext(), false);
                    jA002 = AbstractC203529kx.A00(((AbstractC54465R6y) this).A00.getContext(), true);
                    if (A05(((AbstractC54465R6y) this).A00.getContext())) {
                        z = true;
                    }
                } else {
                    jA00 = -1;
                }
                interfaceC22227Ai5.onEvent(iA03, i, str3, str4, str5, -1, null, null, null, -1L, jA00, jA002, -1, false, z2, z);
            }
        }
        this.A03 += SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
    }

    @Override // p000X.InterfaceC56158Rwx
    public InterfaceC22173Ah1 B3I() {
        if (this.A04 == null) {
            synchronized (C90Q.class) {
                if (this.A04 == null) {
                    this.A04 = this.A01.createOneCameraARXLogger();
                }
            }
        }
        return this.A04;
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Bgc(int i, int i2) {
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        this.A01.onPostCaptureEvent(i, super.A03, ((AbstractC190608yH) this).A01, ((AbstractC190608yH) this).A00, i2);
        this.A03 += SystemClock.elapsedRealtimeNanos() - jElapsedRealtimeNanos;
    }

    @Override // p000X.InterfaceC56158Rwx
    public void BpH(int i, String str, String str2) {
        this.A05.B8F().markerAnnotate(A02(i), str, str2);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void C3c(int i) {
        this.A05.B8F().markerEnd(A02(i), (short) 3);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void C3d(int i) {
        this.A05.B8F().markerEnd(A02(i), (short) 2);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void C3e(Map map, long j) {
        map.put("product_name", ((AbstractC190608yH) this).A00);
        this.A05.B8F().markerGenerateWithAnnotations(A02(27), (short) 2, j, TimeUnit.NANOSECONDS, map);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void C3f(int i, String str) {
        this.A05.B8F().markerPoint(A02(i), str);
    }

    @Override // p000X.InterfaceC56158Rwx
    public void C3h(int i) {
        int iA02 = A02(i);
        InterfaceC22201AhZ interfaceC22201AhZ = this.A05;
        interfaceC22201AhZ.B8F().markerStart(iA02);
        QuickPerformanceLogger quickPerformanceLoggerB8F = interfaceC22201AhZ.B8F();
        quickPerformanceLoggerB8F.markerTag(iA02, AbstractC10760Rg.A0Z("product_name:", ((AbstractC190608yH) this).A00));
        quickPerformanceLoggerB8F.markerAnnotate(iA02, "product_name", ((AbstractC190608yH) this).A00);
        String str = ((AbstractC190608yH) this).A01;
        if (str != null && !str.isEmpty()) {
            quickPerformanceLoggerB8F.markerTag(iA02, AbstractC10760Rg.A0Z("product_session_id:", str));
            quickPerformanceLoggerB8F.markerAnnotate(iA02, "product_session_id", ((AbstractC190608yH) this).A01);
        }
        C174428Ck c174428Ck = this.A06;
        boolean zA1b = AbstractC165607oQ.A1b(c174428Ck.A05);
        quickPerformanceLoggerB8F.markerTag(iA02, AbstractC10760Rg.A1D("enabled_effects:", zA1b));
        quickPerformanceLoggerB8F.markerAnnotate(iA02, "enabled_effects", zA1b);
        String strA17 = AbstractC93734aB.A17(C8Cm.A01, this.A07.A00);
        if (strA17 != null) {
            quickPerformanceLoggerB8F.markerTag(iA02, AbstractC10760Rg.A0Z("media_pipeline_session_id:", strA17));
            quickPerformanceLoggerB8F.markerAnnotate(iA02, "media_pipeline_session_id", strA17);
        }
        quickPerformanceLoggerB8F.markerAnnotate(iA02, "enabled_effect_ids", Joiner.m405on(',').join(c174428Ck.A05));
    }

    @Override // p000X.InterfaceC56158Rwx
    public void destroy() {
        if (this.A03 > 0) {
            this.A05.B8F().markerGenerate(11279864, (short) 2, this.A03, TimeUnit.NANOSECONDS);
            this.A03 = 0L;
        }
    }

    @Override // p000X.InterfaceC56158Rwx
    public final String getActiveSessionId() {
        return this.A01.getActiveSessionId();
    }

    @Deprecated
    public C90Q(InterfaceC22201AhZ interfaceC22201AhZ, InterfaceC22227Ai5 interfaceC22227Ai5, String str, String str2) {
        Context context;
        super(interfaceC22201AhZ, str, str2);
        try {
            context = ((AbstractC54465R6y) this).A00.getContext();
        } catch (RuntimeException unused) {
            context = null;
        }
        this.A02 = context;
        this.A03 = 0L;
        this.A00 = false;
        this.A01 = interfaceC22227Ai5;
    }
}
