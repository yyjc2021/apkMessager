package p000X;

import android.util.Log;
import android.util.SparseArray;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.onecamera.components.logging.xlogger.cppimpl.OneCameraXLoggerCpp;
import com.facebook.onecamera.components.logging.xlogger.p082ar.OneCameraARXLoggerImpl;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.8Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C174388Cf extends C90Q {
    public static final AtomicLong A03 = new AtomicLong(0);
    public final SparseArray A00;
    public final C07e A01;
    public final C174488Cr A02;

    public C174388Cf(InterfaceC56103Rvt interfaceC56103Rvt, InterfaceC22201AhZ interfaceC22201AhZ) {
        boolean zEquals;
        boolean zEquals2;
        InterfaceC22227Ai5 oneCameraXLoggerCpp = Boolean.TRUE.equals(interfaceC56103Rvt.Afr(AbstractC53323QCf.A01)) ? new InterfaceC22227Ai5() { // from class: X.8Ch
            public final C174418Ci A01 = new C174418Ci();
            public final InterfaceC22251AiW A00 = new C8Cj();

            private final void A00(String str) {
                C174418Ci c174418Ci = this.A01;
                long j = c174418Ci.A01;
                if (j != 0) {
                    this.A00.endCancel(j, str);
                    c174418Ci.A01 = 0L;
                }
                long j2 = c174418Ci.A02;
                if (j2 != 0) {
                    this.A00.endCancel(j2, str);
                    c174418Ci.A02 = 0L;
                }
                long j3 = c174418Ci.A04;
                if (j3 != 0) {
                    this.A00.endCancel(j3, str);
                    c174418Ci.A04 = 0L;
                }
                long j4 = c174418Ci.A05;
                if (j4 != 0) {
                    this.A00.endCancel(j4, str);
                    c174418Ci.A05 = 0L;
                    c174418Ci.A06 = "";
                }
            }

            @Override // p000X.InterfaceC22227Ai5
            public InterfaceC22173Ah1 createOneCameraARXLogger() {
                OneCameraARXLoggerImpl oneCameraARXLoggerImpl = new OneCameraARXLoggerImpl();
                oneCameraARXLoggerImpl.createStandaloneOneCameraARXLogger();
                return oneCameraARXLoggerImpl;
            }

            @Override // p000X.InterfaceC22227Ai5
            public String getActiveSessionId() {
                return this.A01.A00();
            }

            @Override // p000X.InterfaceC22227Ai5
            public String getRecordingSessionId() {
                return this.A01.A06;
            }

            @Override // p000X.InterfaceC22227Ai5
            public void onAnnotationUpdateEvent(int i, String str) {
                C24750yX.A0G(str, 1);
                C174418Ci c174418Ci = this.A01;
                if (!C24750yX.areEqual(c174418Ci.A00(), "")) {
                    InterfaceC22251AiW interfaceC22251AiW = this.A00;
                    interfaceC22251AiW.annotate(interfaceC22251AiW.getInstanceIdWithString(11287468, c174418Ci.A00()), "product_name", str);
                }
                long j = c174418Ci.A01;
                if (j != 0) {
                    this.A00.annotate(j, "product_name", str);
                }
                long j2 = c174418Ci.A02;
                if (j2 != 0) {
                    this.A00.annotate(j2, "product_name", str);
                }
                long j3 = c174418Ci.A04;
                if (j3 != 0) {
                    this.A00.annotate(j3, "product_name", str);
                }
                long j4 = c174418Ci.A05;
                if (j4 != 0) {
                    this.A00.annotate(j4, "product_name", str);
                }
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            @Override // p000X.InterfaceC22227Ai5
            public String onEvent(int i, int i2, String str, String str2, String str3, int i3, List list, List list2, List list3, long j, long j2, long j3, int i4, boolean z, boolean z2, boolean z3) {
                String strA00;
                long j4;
                C174418Ci c174418Ci;
                InterfaceC22251AiW interfaceC22251AiW;
                long j5;
                int i5;
                C174418Ci c174418Ci2;
                long j6;
                InterfaceC22251AiW interfaceC22251AiW2;
                int i6;
                C24750yX.A0G(str2, 3);
                switch (i) {
                    case 0:
                        c174418Ci = this.A01;
                        String strA002 = c174418Ci.A00();
                        long j7 = c174418Ci.A01;
                        if (strA002.length() > 0) {
                            if (j7 != 0) {
                                this.A00.endCancel(j7, "New camera session interrupted");
                            }
                            InterfaceC22251AiW interfaceC22251AiW3 = this.A00;
                            interfaceC22251AiW3.endCancel(interfaceC22251AiW3.getInstanceIdWithString(11287468, strA002), "New camera session interrupted");
                        }
                        c174418Ci.A01(AnonymousClass001.A0b(AbstractC066106z.A00(), AnonymousClass001.A0n("PRECAPTURE_")));
                        synchronized (c174418Ci) {
                        }
                        InterfaceC22251AiW interfaceC22251AiW4 = this.A00;
                        interfaceC22251AiW4.startWithFlowInstanceId(interfaceC22251AiW4.getInstanceIdWithString(11287468, c174418Ci.A00()), new AFP(c174418Ci.A00(), str, str2, str3, "", z3 ? "true" : "false", list, list2, list3, i3, -1, i2, j2, j3), 3600L);
                        c174418Ci.A01 = interfaceC22251AiW4.start(11287836, new AFP(c174418Ci.A00(), str, str2, str3, z ? "true" : "false", z3 ? "true" : "false", list, list2, list3, i3, -1, i2, j2, j3), 5L);
                        c174418Ci.A03 = j;
                        c174418Ci.A00 = i2;
                        return c174418Ci.A00();
                    case 1:
                        interfaceC22251AiW = this.A00;
                        c174418Ci = this.A01;
                        j5 = c174418Ci.A01;
                        i5 = 11;
                        interfaceC22251AiW.markPoint(j5, i5);
                        return c174418Ci.A00();
                    case 2:
                        interfaceC22251AiW = this.A00;
                        c174418Ci = this.A01;
                        j5 = c174418Ci.A01;
                        i5 = 12;
                        interfaceC22251AiW.markPoint(j5, i5);
                        return c174418Ci.A00();
                    case 3:
                    case 9:
                    case 15:
                    case 18:
                    default:
                        return "invalid";
                    case 4:
                        C174418Ci c174418Ci3 = this.A01;
                        long j8 = c174418Ci3.A03;
                        if (j8 > -1 && j > -1) {
                            this.A00.annotate(c174418Ci3.A01, "real_ttff_value_ms", String.valueOf(j - j8));
                        }
                        if (i3 != -1) {
                            this.A00.annotate(c174418Ci3.A01, "camera_facing", i3 != 0 ? "Back" : "Front");
                        }
                        this.A00.endSuccess(c174418Ci3.A01);
                        String strA0W = AbstractC10760Rg.A0W(c174418Ci3.A00(), c174418Ci3.A01);
                        c174418Ci3.A01 = 0L;
                        return strA0W;
                    case 5:
                        interfaceC22251AiW = this.A00;
                        c174418Ci = this.A01;
                        j5 = c174418Ci.A01;
                        i5 = 13;
                        interfaceC22251AiW.markPoint(j5, i5);
                        return c174418Ci.A00();
                    case 6:
                        InterfaceC22251AiW interfaceC22251AiW5 = this.A00;
                        C174418Ci c174418Ci4 = this.A01;
                        long instanceIdWithString = interfaceC22251AiW5.getInstanceIdWithString(11287468, c174418Ci4.A00());
                        A00("Camera evicted");
                        interfaceC22251AiW5.endCancel(instanceIdWithString, "Camera evicted");
                        String strA003 = c174418Ci4.A00();
                        c174418Ci4.A01("");
                        return strA003;
                    case 7:
                        if (z2) {
                            C18960nH.A0F("OneCameraXLoggerJava", "OneCameraXLoggerJava::onEvent CameraDisconnectFinished after CameraEvicted, skipping");
                            c174418Ci = this.A01;
                            return c174418Ci.A00();
                        }
                        InterfaceC22251AiW interfaceC22251AiW6 = this.A00;
                        C174418Ci c174418Ci5 = this.A01;
                        long instanceIdWithString2 = interfaceC22251AiW6.getInstanceIdWithString(11287468, c174418Ci5.A00());
                        A00("Camera closed");
                        interfaceC22251AiW6.endSuccess(instanceIdWithString2);
                        String strA004 = c174418Ci5.A00();
                        c174418Ci5.A01("");
                        c174418Ci5.A00 = 0;
                        return strA004;
                    case 8:
                        C174418Ci c174418Ci6 = this.A01;
                        long j9 = c174418Ci6.A04;
                        if (j9 != 0) {
                            this.A00.endCancel(j9, "New capture started");
                        }
                        c174418Ci6.A04 = this.A00.start(11276595, new AFP(c174418Ci6.A00(), str, str2, "", "", z3 ? "true" : "false", list, list2, list3, i3, i4, c174418Ci6.A00, j2, j3), 60L);
                        strA00 = c174418Ci6.A00();
                        j4 = c174418Ci6.A04;
                        return AbstractC10760Rg.A0W(strA00, j4);
                    case 10:
                        if (i4 != -1) {
                            this.A00.annotate(this.A01.A04, "photo_capture_type", i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? "NativeLowLightPhoto" : "NativeFullSizeFile" : "NativeViewSizePhoto" : "PreviewBitmap" : "PreviewPhoto");
                        }
                        InterfaceC22251AiW interfaceC22251AiW7 = this.A00;
                        C174418Ci c174418Ci7 = this.A01;
                        interfaceC22251AiW7.endSuccess(c174418Ci7.A04);
                        String strA0W2 = AbstractC10760Rg.A0W(c174418Ci7.A00(), c174418Ci7.A04);
                        c174418Ci7.A04 = 0L;
                        return strA0W2;
                    case 11:
                        C174418Ci c174418Ci8 = this.A01;
                        long j10 = c174418Ci8.A05;
                        if (j10 != 0) {
                            this.A00.endCancel(j10, "New recording started");
                        }
                        c174418Ci8.A05 = this.A00.start(11283980, new AFP(c174418Ci8.A00(), str, str2, "", "", z3 ? "true" : "false", list, list2, list3, i3, -1, c174418Ci8.A00, j2, j3), 3600L);
                        String strA0W3 = AbstractC10760Rg.A0W(c174418Ci8.A00(), c174418Ci8.A05);
                        C24750yX.A0G(strA0W3, 0);
                        c174418Ci8.A06 = strA0W3;
                        return strA0W3;
                    case 12:
                        c174418Ci2 = this.A01;
                        j6 = c174418Ci2.A05;
                        if (j6 != 0) {
                            interfaceC22251AiW2 = this.A00;
                            i6 = 14;
                            interfaceC22251AiW2.markPoint(j6, i6);
                            return c174418Ci2.A06;
                        }
                        return "invalid";
                    case 13:
                        c174418Ci2 = this.A01;
                        j6 = c174418Ci2.A05;
                        if (j6 != 0) {
                            interfaceC22251AiW2 = this.A00;
                            i6 = 15;
                            interfaceC22251AiW2.markPoint(j6, i6);
                            return c174418Ci2.A06;
                        }
                        return "invalid";
                    case 14:
                        c174418Ci2 = this.A01;
                        j6 = c174418Ci2.A05;
                        if (j6 != 0) {
                            interfaceC22251AiW2 = this.A00;
                            i6 = 17;
                            interfaceC22251AiW2.markPoint(j6, i6);
                            return c174418Ci2.A06;
                        }
                        return "invalid";
                    case 16:
                        InterfaceC22251AiW interfaceC22251AiW8 = this.A00;
                        C174418Ci c174418Ci9 = this.A01;
                        interfaceC22251AiW8.endSuccess(c174418Ci9.A05);
                        String strA0W4 = AbstractC10760Rg.A0W(c174418Ci9.A00(), c174418Ci9.A05);
                        c174418Ci9.A05 = 0L;
                        c174418Ci9.A06 = "";
                        return strA0W4;
                    case 17:
                        C174418Ci c174418Ci10 = this.A01;
                        long j11 = c174418Ci10.A02;
                        if (j11 != 0) {
                            this.A00.endCancel(j11, "New camera switch started");
                        }
                        c174418Ci10.A02 = this.A00.start(11275520, new AFP(c174418Ci10.A00(), str, str2, "", "", z3 ? "true" : "false", list, list2, list3, i3, -1, c174418Ci10.A00, j2, j3), 30L);
                        strA00 = c174418Ci10.A00();
                        j4 = c174418Ci10.A02;
                        return AbstractC10760Rg.A0W(strA00, j4);
                    case 19:
                        InterfaceC22251AiW interfaceC22251AiW9 = this.A00;
                        C174418Ci c174418Ci11 = this.A01;
                        interfaceC22251AiW9.endSuccess(c174418Ci11.A02);
                        String strA0W5 = AbstractC10760Rg.A0W(c174418Ci11.A00(), c174418Ci11.A02);
                        c174418Ci11.A02 = 0L;
                        return strA0W5;
                }
            }

            @Override // p000X.InterfaceC22227Ai5
            public String onFailureEvent(int i, int i2, String str, String str2) {
                String str3 = str;
                if (i == 3) {
                    InterfaceC22251AiW interfaceC22251AiW = this.A00;
                    C174418Ci c174418Ci = this.A01;
                    long j = c174418Ci.A01;
                    if (str2 == null) {
                        str2 = "";
                    }
                    interfaceC22251AiW.annotate(j, "error_severity", str2);
                    long j2 = c174418Ci.A01;
                    if (str == null) {
                        str3 = "";
                    }
                    interfaceC22251AiW.endFail(j2, "onecamera", i2, str3);
                    String strA0W = AbstractC10760Rg.A0W(c174418Ci.A00(), c174418Ci.A01);
                    c174418Ci.A01 = 0L;
                    return strA0W;
                }
                if (i == 9) {
                    InterfaceC22251AiW interfaceC22251AiW2 = this.A00;
                    C174418Ci c174418Ci2 = this.A01;
                    long j3 = c174418Ci2.A04;
                    if (str2 == null) {
                        str2 = "";
                    }
                    interfaceC22251AiW2.annotate(j3, "error_severity", str2);
                    long j4 = c174418Ci2.A04;
                    if (str == null) {
                        str3 = "";
                    }
                    interfaceC22251AiW2.endFail(j4, "onecamera", i2, str3);
                    String strA0W2 = AbstractC10760Rg.A0W(c174418Ci2.A00(), c174418Ci2.A04);
                    c174418Ci2.A04 = 0L;
                    return strA0W2;
                }
                if (i == 15) {
                    InterfaceC22251AiW interfaceC22251AiW3 = this.A00;
                    C174418Ci c174418Ci3 = this.A01;
                    long j5 = c174418Ci3.A05;
                    if (str2 == null) {
                        str2 = "";
                    }
                    interfaceC22251AiW3.annotate(j5, "error_severity", str2);
                    long j6 = c174418Ci3.A05;
                    if (str == null) {
                        str3 = "";
                    }
                    interfaceC22251AiW3.endFail(j6, "onecamera", i2, str3);
                    String strA0W3 = AbstractC10760Rg.A0W(c174418Ci3.A00(), c174418Ci3.A05);
                    c174418Ci3.A05 = 0L;
                    c174418Ci3.A06 = "";
                    return strA0W3;
                }
                if (i != 18) {
                    return "invalid";
                }
                InterfaceC22251AiW interfaceC22251AiW4 = this.A00;
                C174418Ci c174418Ci4 = this.A01;
                long j7 = c174418Ci4.A02;
                if (str2 == null) {
                    str2 = "";
                }
                interfaceC22251AiW4.annotate(j7, "error_severity", str2);
                long j8 = c174418Ci4.A02;
                if (str == null) {
                    str3 = "";
                }
                interfaceC22251AiW4.endFail(j8, "onecamera", i2, str3);
                String strA0W4 = AbstractC10760Rg.A0W(c174418Ci4.A00(), c174418Ci4.A02);
                c174418Ci4.A02 = 0L;
                return strA0W4;
            }

            @Override // p000X.InterfaceC22227Ai5
            public String onPostCaptureEvent(int i, int i2, String str, String str2, int i3) {
                C24750yX.A0G(str2, 3);
                int i4 = i3 == 0 ? 11283810 : 11281891;
                if (i == 20) {
                    C174418Ci c174418Ci = this.A01;
                    c174418Ci.A01(AnonymousClass001.A0b(AbstractC066106z.A00(), AnonymousClass001.A0n("POSTCAPTURE_")));
                    synchronized (c174418Ci) {
                    }
                    InterfaceC22251AiW interfaceC22251AiW = this.A00;
                    interfaceC22251AiW.startWithFlowInstanceId(interfaceC22251AiW.getInstanceIdWithString(i4, c174418Ci.A00()), new AFP(c174418Ci.A00(), str, str2, "", "", "false", null, null, null, -1, -1, i2, -1L, -1L), 3600L);
                    return c174418Ci.A00();
                }
                if (i != 23) {
                    return "invalid";
                }
                InterfaceC22251AiW interfaceC22251AiW2 = this.A00;
                C174418Ci c174418Ci2 = this.A01;
                interfaceC22251AiW2.endSuccess(interfaceC22251AiW2.getInstanceIdWithString(i4, c174418Ci2.A00()));
                String strA00 = c174418Ci2.A00();
                c174418Ci2.A01("");
                c174418Ci2.A00 = 0;
                return strA00;
            }
        } : new OneCameraXLoggerCpp(false);
        C174488Cr c174488Cr = new C174488Cr(interfaceC22201AhZ);
        super(interfaceC56103Rvt, interfaceC22201AhZ, oneCameraXLoggerCpp);
        this.A00 = new SparseArray();
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C0NI c0ni = new C0NI() { // from class: X.8Cq
            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ Object AJB() {
                return new HashMap(8);
            }

            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ void COl(Object obj) {
                Map map = (Map) obj;
                Preconditions.checkNotNull(map);
                map.clear();
            }
        };
        if (awakeTimeSinceBootClock == null) {
            throw AnonymousClass001.A0L(AnonymousClass000.A00(100));
        }
        this.A01 = new C07e(c0ni, awakeTimeSinceBootClock, Map.class, 16, 1024, 16);
        this.A02 = c174488Cr;
        QSt qSt = AbstractC53323QCf.A00;
        try {
            zEquals = Boolean.TRUE.equals(interfaceC56103Rvt.Afr(qSt));
        } catch (RuntimeException unused) {
            zEquals = false;
        }
        ((C90Q) this).A00 = zEquals;
        try {
            zEquals2 = Boolean.TRUE.equals(interfaceC56103Rvt.Afr(qSt));
        } catch (RuntimeException unused2) {
            zEquals2 = false;
        }
        ((C90Q) this).A00 = zEquals2;
    }

    public static C174608De A00(AbstractC52316PkX abstractC52316PkX, C174388Cf c174388Cf, String str, String str2, String str3, String str4, Map map, long j) {
        Map map2;
        long jNowNanos = c174388Cf.A05.B0y().nowNanos();
        InterfaceC22227Ai5 interfaceC22227Ai5 = ((C90Q) c174388Cf).A01;
        String str5 = interfaceC22227Ai5.getActiveSessionId() != null ? "pre_capture" : null;
        C174608De c174608De = new C174608De();
        c174608De.A07("product_name", ((AbstractC190608yH) c174388Cf).A00);
        c174608De.A07("component_name", str);
        c174608De.A07("component_instance_id", String.valueOf(j));
        c174608De.A07("logger_instance_id", c174388Cf.A09);
        c174608De.A04("client_time_ms", Double.valueOf(jNowNanos / 1000000.0d));
        c174608De.A07("product_session_id", ((AbstractC190608yH) c174388Cf).A01);
        C174428Ck c174428Ck = c174388Cf.A06;
        c174608De.A08("effect_ids", c174428Ck.A05);
        c174608De.A07("video_recording_state", c174428Ck.A04);
        c174608De.A07("stage", str5);
        c174608De.A07("active_session_id", interfaceC22227Ai5.getActiveSessionId());
        c174608De.A07("custom_session_id", str4);
        if (abstractC52316PkX != null && str2 != null && str3 != null) {
            C9BZ c9bz = new C9BZ();
            c9bz.A06(TraceFieldType.ErrorCode, C18N.A0l(abstractC52316PkX.mErrorCode));
            c9bz.A07(AbstractC93724aA.A00(9), abstractC52316PkX.getMessage());
            c9bz.A07("error_severity", str2);
            c9bz.A07(AbstractC76793hO.A00(454), str3);
            c9bz.A07(AbstractC44809L6o.A00(51), Log.getStackTraceString(abstractC52316PkX));
            c174608De.A02(c9bz, "error");
        }
        HashMap map3 = new HashMap();
        if (map != null) {
            map3.putAll(map);
        }
        if (abstractC52316PkX != null && (map2 = abstractC52316PkX.mExtras) != null) {
            map3.putAll(map2);
        }
        map3.put("event_counter", String.valueOf(A03.getAndIncrement()));
        c174608De.A09("extra_data", map3);
        return c174608De;
    }

    public static boolean A01(C174388Cf c174388Cf, Throwable th) {
        if (th == null) {
            return false;
        }
        int iHashCode = th.toString().hashCode();
        long jCurrentTimeMillis = System.currentTimeMillis();
        SparseArray sparseArray = c174388Cf.A00;
        Number number = (Number) sparseArray.get(iHashCode, C18O.A0Z());
        if (number == null) {
            throw new NullPointerException();
        }
        sparseArray.put(iHashCode, Long.valueOf(jCurrentTimeMillis));
        return jCurrentTimeMillis - number.longValue() <= 300;
    }

    @Override // p000X.InterfaceC56158Rwx
    public Map A3s() {
        return (Map) this.A01.A01();
    }

    @Override // p000X.InterfaceC56158Rwx
    public void Cmr(Map map) {
        this.A01.A02(map);
    }

    @Deprecated
    public C174388Cf(InterfaceC22201AhZ interfaceC22201AhZ, String str, String str2, boolean z) {
        InterfaceC22227Ai5 oneCameraXLoggerCpp;
        if (z) {
            oneCameraXLoggerCpp = new InterfaceC22227Ai5() { // from class: X.8Ch
                public final C174418Ci A01 = new C174418Ci();
                public final InterfaceC22251AiW A00 = new C8Cj();

                private final void A00(String str3) {
                    C174418Ci c174418Ci = this.A01;
                    long j = c174418Ci.A01;
                    if (j != 0) {
                        this.A00.endCancel(j, str3);
                        c174418Ci.A01 = 0L;
                    }
                    long j2 = c174418Ci.A02;
                    if (j2 != 0) {
                        this.A00.endCancel(j2, str3);
                        c174418Ci.A02 = 0L;
                    }
                    long j3 = c174418Ci.A04;
                    if (j3 != 0) {
                        this.A00.endCancel(j3, str3);
                        c174418Ci.A04 = 0L;
                    }
                    long j4 = c174418Ci.A05;
                    if (j4 != 0) {
                        this.A00.endCancel(j4, str3);
                        c174418Ci.A05 = 0L;
                        c174418Ci.A06 = "";
                    }
                }

                @Override // p000X.InterfaceC22227Ai5
                public InterfaceC22173Ah1 createOneCameraARXLogger() {
                    OneCameraARXLoggerImpl oneCameraARXLoggerImpl = new OneCameraARXLoggerImpl();
                    oneCameraARXLoggerImpl.createStandaloneOneCameraARXLogger();
                    return oneCameraARXLoggerImpl;
                }

                @Override // p000X.InterfaceC22227Ai5
                public String getActiveSessionId() {
                    return this.A01.A00();
                }

                @Override // p000X.InterfaceC22227Ai5
                public String getRecordingSessionId() {
                    return this.A01.A06;
                }

                @Override // p000X.InterfaceC22227Ai5
                public void onAnnotationUpdateEvent(int i, String str3) {
                    C24750yX.A0G(str3, 1);
                    C174418Ci c174418Ci = this.A01;
                    if (!C24750yX.areEqual(c174418Ci.A00(), "")) {
                        InterfaceC22251AiW interfaceC22251AiW = this.A00;
                        interfaceC22251AiW.annotate(interfaceC22251AiW.getInstanceIdWithString(11287468, c174418Ci.A00()), "product_name", str3);
                    }
                    long j = c174418Ci.A01;
                    if (j != 0) {
                        this.A00.annotate(j, "product_name", str3);
                    }
                    long j2 = c174418Ci.A02;
                    if (j2 != 0) {
                        this.A00.annotate(j2, "product_name", str3);
                    }
                    long j3 = c174418Ci.A04;
                    if (j3 != 0) {
                        this.A00.annotate(j3, "product_name", str3);
                    }
                    long j4 = c174418Ci.A05;
                    if (j4 != 0) {
                        this.A00.annotate(j4, "product_name", str3);
                    }
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // p000X.InterfaceC22227Ai5
                public String onEvent(int i, int i2, String str3, String str22, String str32, int i3, List list, List list2, List list3, long j, long j2, long j3, int i4, boolean z2, boolean z22, boolean z3) {
                    String strA00;
                    long j4;
                    C174418Ci c174418Ci;
                    InterfaceC22251AiW interfaceC22251AiW;
                    long j5;
                    int i5;
                    C174418Ci c174418Ci2;
                    long j6;
                    InterfaceC22251AiW interfaceC22251AiW2;
                    int i6;
                    C24750yX.A0G(str22, 3);
                    switch (i) {
                        case 0:
                            c174418Ci = this.A01;
                            String strA002 = c174418Ci.A00();
                            long j7 = c174418Ci.A01;
                            if (strA002.length() > 0) {
                                if (j7 != 0) {
                                    this.A00.endCancel(j7, "New camera session interrupted");
                                }
                                InterfaceC22251AiW interfaceC22251AiW3 = this.A00;
                                interfaceC22251AiW3.endCancel(interfaceC22251AiW3.getInstanceIdWithString(11287468, strA002), "New camera session interrupted");
                            }
                            c174418Ci.A01(AnonymousClass001.A0b(AbstractC066106z.A00(), AnonymousClass001.A0n("PRECAPTURE_")));
                            synchronized (c174418Ci) {
                            }
                            InterfaceC22251AiW interfaceC22251AiW4 = this.A00;
                            interfaceC22251AiW4.startWithFlowInstanceId(interfaceC22251AiW4.getInstanceIdWithString(11287468, c174418Ci.A00()), new AFP(c174418Ci.A00(), str3, str22, str32, "", z3 ? "true" : "false", list, list2, list3, i3, -1, i2, j2, j3), 3600L);
                            c174418Ci.A01 = interfaceC22251AiW4.start(11287836, new AFP(c174418Ci.A00(), str3, str22, str32, z2 ? "true" : "false", z3 ? "true" : "false", list, list2, list3, i3, -1, i2, j2, j3), 5L);
                            c174418Ci.A03 = j;
                            c174418Ci.A00 = i2;
                            return c174418Ci.A00();
                        case 1:
                            interfaceC22251AiW = this.A00;
                            c174418Ci = this.A01;
                            j5 = c174418Ci.A01;
                            i5 = 11;
                            interfaceC22251AiW.markPoint(j5, i5);
                            return c174418Ci.A00();
                        case 2:
                            interfaceC22251AiW = this.A00;
                            c174418Ci = this.A01;
                            j5 = c174418Ci.A01;
                            i5 = 12;
                            interfaceC22251AiW.markPoint(j5, i5);
                            return c174418Ci.A00();
                        case 3:
                        case 9:
                        case 15:
                        case 18:
                        default:
                            return "invalid";
                        case 4:
                            C174418Ci c174418Ci3 = this.A01;
                            long j8 = c174418Ci3.A03;
                            if (j8 > -1 && j > -1) {
                                this.A00.annotate(c174418Ci3.A01, "real_ttff_value_ms", String.valueOf(j - j8));
                            }
                            if (i3 != -1) {
                                this.A00.annotate(c174418Ci3.A01, "camera_facing", i3 != 0 ? "Back" : "Front");
                            }
                            this.A00.endSuccess(c174418Ci3.A01);
                            String strA0W = AbstractC10760Rg.A0W(c174418Ci3.A00(), c174418Ci3.A01);
                            c174418Ci3.A01 = 0L;
                            return strA0W;
                        case 5:
                            interfaceC22251AiW = this.A00;
                            c174418Ci = this.A01;
                            j5 = c174418Ci.A01;
                            i5 = 13;
                            interfaceC22251AiW.markPoint(j5, i5);
                            return c174418Ci.A00();
                        case 6:
                            InterfaceC22251AiW interfaceC22251AiW5 = this.A00;
                            C174418Ci c174418Ci4 = this.A01;
                            long instanceIdWithString = interfaceC22251AiW5.getInstanceIdWithString(11287468, c174418Ci4.A00());
                            A00("Camera evicted");
                            interfaceC22251AiW5.endCancel(instanceIdWithString, "Camera evicted");
                            String strA003 = c174418Ci4.A00();
                            c174418Ci4.A01("");
                            return strA003;
                        case 7:
                            if (z22) {
                                C18960nH.A0F("OneCameraXLoggerJava", "OneCameraXLoggerJava::onEvent CameraDisconnectFinished after CameraEvicted, skipping");
                                c174418Ci = this.A01;
                                return c174418Ci.A00();
                            }
                            InterfaceC22251AiW interfaceC22251AiW6 = this.A00;
                            C174418Ci c174418Ci5 = this.A01;
                            long instanceIdWithString2 = interfaceC22251AiW6.getInstanceIdWithString(11287468, c174418Ci5.A00());
                            A00("Camera closed");
                            interfaceC22251AiW6.endSuccess(instanceIdWithString2);
                            String strA004 = c174418Ci5.A00();
                            c174418Ci5.A01("");
                            c174418Ci5.A00 = 0;
                            return strA004;
                        case 8:
                            C174418Ci c174418Ci6 = this.A01;
                            long j9 = c174418Ci6.A04;
                            if (j9 != 0) {
                                this.A00.endCancel(j9, "New capture started");
                            }
                            c174418Ci6.A04 = this.A00.start(11276595, new AFP(c174418Ci6.A00(), str3, str22, "", "", z3 ? "true" : "false", list, list2, list3, i3, i4, c174418Ci6.A00, j2, j3), 60L);
                            strA00 = c174418Ci6.A00();
                            j4 = c174418Ci6.A04;
                            return AbstractC10760Rg.A0W(strA00, j4);
                        case 10:
                            if (i4 != -1) {
                                this.A00.annotate(this.A01.A04, "photo_capture_type", i4 != 0 ? i4 != 1 ? i4 != 2 ? i4 != 3 ? "NativeLowLightPhoto" : "NativeFullSizeFile" : "NativeViewSizePhoto" : "PreviewBitmap" : "PreviewPhoto");
                            }
                            InterfaceC22251AiW interfaceC22251AiW7 = this.A00;
                            C174418Ci c174418Ci7 = this.A01;
                            interfaceC22251AiW7.endSuccess(c174418Ci7.A04);
                            String strA0W2 = AbstractC10760Rg.A0W(c174418Ci7.A00(), c174418Ci7.A04);
                            c174418Ci7.A04 = 0L;
                            return strA0W2;
                        case 11:
                            C174418Ci c174418Ci8 = this.A01;
                            long j10 = c174418Ci8.A05;
                            if (j10 != 0) {
                                this.A00.endCancel(j10, "New recording started");
                            }
                            c174418Ci8.A05 = this.A00.start(11283980, new AFP(c174418Ci8.A00(), str3, str22, "", "", z3 ? "true" : "false", list, list2, list3, i3, -1, c174418Ci8.A00, j2, j3), 3600L);
                            String strA0W3 = AbstractC10760Rg.A0W(c174418Ci8.A00(), c174418Ci8.A05);
                            C24750yX.A0G(strA0W3, 0);
                            c174418Ci8.A06 = strA0W3;
                            return strA0W3;
                        case 12:
                            c174418Ci2 = this.A01;
                            j6 = c174418Ci2.A05;
                            if (j6 != 0) {
                                interfaceC22251AiW2 = this.A00;
                                i6 = 14;
                                interfaceC22251AiW2.markPoint(j6, i6);
                                return c174418Ci2.A06;
                            }
                            return "invalid";
                        case 13:
                            c174418Ci2 = this.A01;
                            j6 = c174418Ci2.A05;
                            if (j6 != 0) {
                                interfaceC22251AiW2 = this.A00;
                                i6 = 15;
                                interfaceC22251AiW2.markPoint(j6, i6);
                                return c174418Ci2.A06;
                            }
                            return "invalid";
                        case 14:
                            c174418Ci2 = this.A01;
                            j6 = c174418Ci2.A05;
                            if (j6 != 0) {
                                interfaceC22251AiW2 = this.A00;
                                i6 = 17;
                                interfaceC22251AiW2.markPoint(j6, i6);
                                return c174418Ci2.A06;
                            }
                            return "invalid";
                        case 16:
                            InterfaceC22251AiW interfaceC22251AiW8 = this.A00;
                            C174418Ci c174418Ci9 = this.A01;
                            interfaceC22251AiW8.endSuccess(c174418Ci9.A05);
                            String strA0W4 = AbstractC10760Rg.A0W(c174418Ci9.A00(), c174418Ci9.A05);
                            c174418Ci9.A05 = 0L;
                            c174418Ci9.A06 = "";
                            return strA0W4;
                        case 17:
                            C174418Ci c174418Ci10 = this.A01;
                            long j11 = c174418Ci10.A02;
                            if (j11 != 0) {
                                this.A00.endCancel(j11, "New camera switch started");
                            }
                            c174418Ci10.A02 = this.A00.start(11275520, new AFP(c174418Ci10.A00(), str3, str22, "", "", z3 ? "true" : "false", list, list2, list3, i3, -1, c174418Ci10.A00, j2, j3), 30L);
                            strA00 = c174418Ci10.A00();
                            j4 = c174418Ci10.A02;
                            return AbstractC10760Rg.A0W(strA00, j4);
                        case 19:
                            InterfaceC22251AiW interfaceC22251AiW9 = this.A00;
                            C174418Ci c174418Ci11 = this.A01;
                            interfaceC22251AiW9.endSuccess(c174418Ci11.A02);
                            String strA0W5 = AbstractC10760Rg.A0W(c174418Ci11.A00(), c174418Ci11.A02);
                            c174418Ci11.A02 = 0L;
                            return strA0W5;
                    }
                }

                @Override // p000X.InterfaceC22227Ai5
                public String onFailureEvent(int i, int i2, String str3, String str22) {
                    String str32 = str3;
                    if (i == 3) {
                        InterfaceC22251AiW interfaceC22251AiW = this.A00;
                        C174418Ci c174418Ci = this.A01;
                        long j = c174418Ci.A01;
                        if (str22 == null) {
                            str22 = "";
                        }
                        interfaceC22251AiW.annotate(j, "error_severity", str22);
                        long j2 = c174418Ci.A01;
                        if (str3 == null) {
                            str32 = "";
                        }
                        interfaceC22251AiW.endFail(j2, "onecamera", i2, str32);
                        String strA0W = AbstractC10760Rg.A0W(c174418Ci.A00(), c174418Ci.A01);
                        c174418Ci.A01 = 0L;
                        return strA0W;
                    }
                    if (i == 9) {
                        InterfaceC22251AiW interfaceC22251AiW2 = this.A00;
                        C174418Ci c174418Ci2 = this.A01;
                        long j3 = c174418Ci2.A04;
                        if (str22 == null) {
                            str22 = "";
                        }
                        interfaceC22251AiW2.annotate(j3, "error_severity", str22);
                        long j4 = c174418Ci2.A04;
                        if (str3 == null) {
                            str32 = "";
                        }
                        interfaceC22251AiW2.endFail(j4, "onecamera", i2, str32);
                        String strA0W2 = AbstractC10760Rg.A0W(c174418Ci2.A00(), c174418Ci2.A04);
                        c174418Ci2.A04 = 0L;
                        return strA0W2;
                    }
                    if (i == 15) {
                        InterfaceC22251AiW interfaceC22251AiW3 = this.A00;
                        C174418Ci c174418Ci3 = this.A01;
                        long j5 = c174418Ci3.A05;
                        if (str22 == null) {
                            str22 = "";
                        }
                        interfaceC22251AiW3.annotate(j5, "error_severity", str22);
                        long j6 = c174418Ci3.A05;
                        if (str3 == null) {
                            str32 = "";
                        }
                        interfaceC22251AiW3.endFail(j6, "onecamera", i2, str32);
                        String strA0W3 = AbstractC10760Rg.A0W(c174418Ci3.A00(), c174418Ci3.A05);
                        c174418Ci3.A05 = 0L;
                        c174418Ci3.A06 = "";
                        return strA0W3;
                    }
                    if (i != 18) {
                        return "invalid";
                    }
                    InterfaceC22251AiW interfaceC22251AiW4 = this.A00;
                    C174418Ci c174418Ci4 = this.A01;
                    long j7 = c174418Ci4.A02;
                    if (str22 == null) {
                        str22 = "";
                    }
                    interfaceC22251AiW4.annotate(j7, "error_severity", str22);
                    long j8 = c174418Ci4.A02;
                    if (str3 == null) {
                        str32 = "";
                    }
                    interfaceC22251AiW4.endFail(j8, "onecamera", i2, str32);
                    String strA0W4 = AbstractC10760Rg.A0W(c174418Ci4.A00(), c174418Ci4.A02);
                    c174418Ci4.A02 = 0L;
                    return strA0W4;
                }

                @Override // p000X.InterfaceC22227Ai5
                public String onPostCaptureEvent(int i, int i2, String str3, String str22, int i3) {
                    C24750yX.A0G(str22, 3);
                    int i4 = i3 == 0 ? 11283810 : 11281891;
                    if (i == 20) {
                        C174418Ci c174418Ci = this.A01;
                        c174418Ci.A01(AnonymousClass001.A0b(AbstractC066106z.A00(), AnonymousClass001.A0n("POSTCAPTURE_")));
                        synchronized (c174418Ci) {
                        }
                        InterfaceC22251AiW interfaceC22251AiW = this.A00;
                        interfaceC22251AiW.startWithFlowInstanceId(interfaceC22251AiW.getInstanceIdWithString(i4, c174418Ci.A00()), new AFP(c174418Ci.A00(), str3, str22, "", "", "false", null, null, null, -1, -1, i2, -1L, -1L), 3600L);
                        return c174418Ci.A00();
                    }
                    if (i != 23) {
                        return "invalid";
                    }
                    InterfaceC22251AiW interfaceC22251AiW2 = this.A00;
                    C174418Ci c174418Ci2 = this.A01;
                    interfaceC22251AiW2.endSuccess(interfaceC22251AiW2.getInstanceIdWithString(i4, c174418Ci2.A00()));
                    String strA00 = c174418Ci2.A00();
                    c174418Ci2.A01("");
                    c174418Ci2.A00 = 0;
                    return strA00;
                }
            };
        } else {
            oneCameraXLoggerCpp = new OneCameraXLoggerCpp(false);
        }
        super(interfaceC22201AhZ, oneCameraXLoggerCpp, str, str2);
        this.A00 = new SparseArray();
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C0NI c0ni = new C0NI() { // from class: X.8Cq
            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ Object AJB() {
                return new HashMap(8);
            }

            @Override // p000X.C0LH
            public /* bridge */ /* synthetic */ void COl(Object obj) {
                Map map = (Map) obj;
                Preconditions.checkNotNull(map);
                map.clear();
            }
        };
        if (awakeTimeSinceBootClock != null) {
            this.A01 = new C07e(c0ni, awakeTimeSinceBootClock, Map.class, 16, 1024, 16);
            this.A02 = new C174488Cr(interfaceC22201AhZ);
            return;
        }
        throw AnonymousClass001.A0L(AnonymousClass000.A00(100));
    }
}
