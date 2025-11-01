package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import com.mapbox.mapboxsdk.C0424R;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.Ori, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class HandlerC51362Ori extends Handler {
    public long A00;
    public long A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final Queue A06;
    public final Queue A07;

    public HandlerC51362Ori(Looper looper) {
        super(looper);
        this.A00 = -1L;
        this.A03 = false;
        this.A04 = false;
        this.A01 = -1L;
        this.A02 = false;
        this.A06 = C18N.A11();
        this.A07 = C18N.A11();
    }

    public static String A00(Throwable th) {
        return th.getMessage() != null ? th.getMessage() : AbstractC165597oP.A00(361);
    }

    public static void A01(C53995QlD c53995QlD, String str, Throwable th) {
        InterfaceC56158Rwx interfaceC56158Rwx = c53995QlD.A01;
        interfaceC56158Rwx.BfI(new C51784P2p(str, th, 10004), "camera_error", "CameraEventLoggerImpl", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, "CameraEventLoggerImpl", null, c53995QlD.hashCode());
        interfaceC56158Rwx.DBO(interfaceC56158Rwx.B7f(), th, false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03d7  */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void handleMessage(Message message) throws ClassNotFoundException {
        char c;
        InterfaceC56158Rwx interfaceC56158Rwx;
        String str;
        long jA06;
        String str2;
        HashMap mapA01;
        int i;
        InterfaceC56158Rwx interfaceC56158Rwx2;
        Map mapA17;
        String str3;
        long jA062;
        C51784P2p c51784P2p;
        String str4;
        int i2;
        Object objRemove;
        String str5;
        long jA063;
        int i3;
        int i4;
        String str6;
        long jA064;
        String str7;
        int i5;
        String strA00;
        String strA002;
        int i6;
        QKR qkr = (QKR) message.obj;
        if (qkr == null) {
            throw AnonymousClass001.A0P("LoggerEventData must not be null");
        }
        C53995QlD c53995QlD = qkr.A04;
        if (c53995QlD == null) {
            throw AnonymousClass001.A0T(AnonymousClass001.A0Z(message, "Null camera event logger found when processing message:", AnonymousClass001.A0k()));
        }
        switch (message.what) {
            case 3:
                String str8 = (String) qkr.A05;
                if (str8 == null) {
                    str8 = "";
                }
                A01(c53995QlD, str8, AnonymousClass001.A0P(str8));
                synchronized (QKR.A08) {
                    qkr.A04 = null;
                    qkr.A05 = null;
                    int i7 = QKR.A06;
                    if (i7 < 5) {
                        qkr.A00 = QKR.A07;
                        QKR.A07 = qkr;
                        QKR.A06 = i7 + 1;
                    }
                }
                return;
            case 4:
                Object obj = qkr.A05;
                C06D.A02(obj);
                Throwable th = (Throwable) obj;
                A01(c53995QlD, th.getMessage() != null ? th.getMessage() : "Optic Camera Unhandled Exception", th);
                synchronized (QKR.A08) {
                }
                break;
            case 5:
                c = 5;
                long j = qkr.A03;
                if (c != 5) {
                    if (c == 6) {
                        i6 = 458;
                    } else if (c == 7) {
                        strA002 = "camera_warmup_finished";
                    } else if (c == 23) {
                        i6 = 445;
                    } else if (c != 24) {
                        switch (c) {
                            case 30:
                                i6 = 454;
                                break;
                            case 31:
                                i6 = 453;
                                break;
                            case ' ':
                                i6 = 687;
                                break;
                            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                i6 = 686;
                                break;
                            default:
                                switch (c) {
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                                        i6 = 550;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                                        i6 = 549;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                                        i6 = 568;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                                        i6 = 567;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                                        i6 = 452;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                                        i6 = 451;
                                        break;
                                    case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                                        i6 = 449;
                                        break;
                                    case ',':
                                        i6 = 448;
                                        break;
                                    default:
                                        strA002 = null;
                                        break;
                                }
                        }
                    } else {
                        strA002 = "camera_disconnect_started";
                    }
                    strA002 = AbstractC165597oP.A00(i6);
                } else {
                    strA002 = "camera_warmup_requested";
                }
                if (strA002 != null) {
                    interfaceC56158Rwx2 = c53995QlD.A01;
                    mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j);
                    interfaceC56158Rwx2.BfJ(strA002, "CameraEventLoggerImpl", mapA17, AbstractC165607oQ.A06(c53995QlD));
                    interfaceC56158Rwx2.Cmr(mapA17);
                }
                synchronized (QKR.A08) {
                }
                break;
            case 6:
                c = 6;
                long j2 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 7:
                c = 7;
                long j22 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 8:
                long j3 = qkr.A03;
                Object obj2 = qkr.A05;
                C06D.A02(obj2);
                Throwable th2 = (Throwable) obj2;
                interfaceC56158Rwx2 = c53995QlD.A01;
                mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j3);
                String strA003 = A00(th2);
                str3 = "CameraEventLoggerImpl";
                jA062 = AbstractC165607oQ.A06(c53995QlD);
                c51784P2p = new C51784P2p(strA003, th2, 10012);
                str4 = "low";
                strA00 = "camera_warmup_failed";
                interfaceC56158Rwx2.BfI(c51784P2p, strA00, str3, str4, str3, mapA17, jA062);
                interfaceC56158Rwx2.Cmr(mapA17);
                synchronized (QKR.A08) {
                }
                break;
            case 9:
                this.A03 = false;
                this.A02 = false;
                this.A01 = -1L;
                this.A00 = qkr.A02;
                long j4 = qkr.A03;
                str5 = "CameraEventLoggerImpl";
                interfaceC56158Rwx2 = c53995QlD.A01;
                mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j4);
                mapA17.put(AbstractC93724aA.A00(87), String.valueOf(C53995QlD.A04));
                if (C53995QlD.A04) {
                    C53995QlD.A04 = false;
                }
                jA063 = AbstractC165607oQ.A06(c53995QlD);
                i3 = 441;
                interfaceC56158Rwx2.BfJ(AbstractC165597oP.A00(i3), str5, mapA17, jA063);
                interfaceC56158Rwx2.Cmr(mapA17);
                synchronized (QKR.A08) {
                }
                break;
            case 10:
                long j5 = qkr.A03;
                str5 = "CameraEventLoggerImpl";
                interfaceC56158Rwx2 = c53995QlD.A01;
                mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j5);
                jA063 = AbstractC165607oQ.A06(c53995QlD);
                i3 = 440;
                interfaceC56158Rwx2.BfJ(AbstractC165597oP.A00(i3), str5, mapA17, jA063);
                interfaceC56158Rwx2.Cmr(mapA17);
                synchronized (QKR.A08) {
                }
                break;
            case 11:
                this.A03 = true;
                this.A02 = true;
                this.A06.clear();
                c53995QlD.A03(qkr.A03);
                synchronized (QKR.A08) {
                }
                break;
            case 12:
                if (this.A03) {
                    long j6 = qkr.A03;
                    int i8 = message.arg1;
                    Object obj3 = qkr.A05;
                    C06D.A02(obj3);
                    c53995QlD.A04((C53689QWx) obj3, i8, j6);
                }
                synchronized (QKR.A08) {
                }
                break;
            case 13:
                long j7 = qkr.A03;
                Object obj4 = qkr.A05;
                C06D.A02(obj4);
                Throwable th3 = (Throwable) obj4;
                String strA004 = A00(th3);
                interfaceC56158Rwx2 = c53995QlD.A01;
                mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j7);
                str3 = "CameraEventLoggerImpl";
                jA062 = AbstractC165607oQ.A06(c53995QlD);
                c51784P2p = new C51784P2p(strA004, th3, 10013);
                str4 = "high";
                i2 = 438;
                strA00 = AbstractC165597oP.A00(i2);
                interfaceC56158Rwx2.BfI(c51784P2p, strA00, str3, str4, str3, mapA17, jA062);
                interfaceC56158Rwx2.Cmr(mapA17);
                synchronized (QKR.A08) {
                }
                break;
            case 14:
                this.A02 = false;
                this.A01 = qkr.A02;
                long j8 = qkr.A03;
                interfaceC56158Rwx2 = c53995QlD.A01;
                mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j8);
                str6 = "CameraEventLoggerImpl";
                jA064 = AbstractC165607oQ.A06(c53995QlD);
                str7 = "SWITCH";
                i5 = 456;
                interfaceC56158Rwx2.BfL(AbstractC165597oP.A00(i5), str6, str7, mapA17, jA064);
                interfaceC56158Rwx2.Cmr(mapA17);
                synchronized (QKR.A08) {
                }
                break;
            case 15:
                this.A02 = true;
                synchronized (QKR.A08) {
                }
                break;
            case 16:
                long j9 = qkr.A03;
                Object obj5 = qkr.A05;
                C06D.A02(obj5);
                Throwable th4 = (Throwable) obj5;
                String strA005 = A00(th4);
                interfaceC56158Rwx2 = c53995QlD.A01;
                mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j9);
                interfaceC56158Rwx2.BfK(new C51784P2p(strA005, th4, 10016), "CameraEventLoggerImpl", "CameraEventLoggerImpl", mapA17, AbstractC165607oQ.A06(c53995QlD));
                interfaceC56158Rwx2.Cmr(mapA17);
                synchronized (QKR.A08) {
                }
                break;
            case 17:
                long j10 = qkr.A03;
                int i9 = message.arg1;
                interfaceC56158Rwx2 = c53995QlD.A01;
                InterfaceC22238AiI interfaceC22238AiIAdl = interfaceC56158Rwx2.Adl();
                if (i9 != 0) {
                    i4 = 0;
                    if (i9 != 1) {
                        i4 = -1;
                    }
                } else {
                    i4 = 1;
                }
                interfaceC22238AiIAdl.Cx0(i4);
                mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j10);
                str6 = "CameraEventLoggerImpl";
                jA064 = AbstractC165607oQ.A06(c53995QlD);
                str7 = "SWITCH";
                i5 = 151;
                interfaceC56158Rwx2.BfL(AbstractC165597oP.A00(i5), str6, str7, mapA17, jA064);
                interfaceC56158Rwx2.Cmr(mapA17);
                synchronized (QKR.A08) {
                }
                break;
            case 18:
                if (!this.A02) {
                    return;
                }
                if (this.A05) {
                    this.A05 = false;
                } else {
                    long j11 = this.A01;
                    if (j11 == -1) {
                        j11 = this.A00;
                    }
                    long j12 = qkr.A03;
                    int i10 = (int) (qkr.A02 - j11);
                    str5 = "CameraEventLoggerImpl";
                    if (qkr.A01 == 9) {
                        interfaceC56158Rwx2 = c53995QlD.A01;
                        mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j12);
                        ECG.A1T("ttff_optic_value_ms", mapA17, i10);
                        jA063 = AbstractC165607oQ.A06(c53995QlD);
                        i3 = 450;
                        interfaceC56158Rwx2.BfJ(AbstractC165597oP.A00(i3), str5, mapA17, jA063);
                        interfaceC56158Rwx2.Cmr(mapA17);
                    }
                }
                synchronized (QKR.A08) {
                }
                break;
            case 19:
                this.A06.add(Long.valueOf(qkr.A02));
                synchronized (QKR.A08) {
                }
                break;
            case 20:
                Queue queue = this.A06;
                if (!queue.isEmpty() && (objRemove = queue.remove()) != null) {
                    this.A07.add(objRemove);
                }
                synchronized (QKR.A08) {
                }
                break;
            case 21:
                this.A05 = true;
                Queue queue2 = this.A07;
                if (!queue2.isEmpty()) {
                    queue2.remove();
                }
                synchronized (QKR.A08) {
                }
                break;
            case 22:
                Queue queue3 = this.A07;
                if (!queue3.isEmpty()) {
                    queue3.remove();
                }
                this.A05 = true;
                synchronized (QKR.A08) {
                }
                break;
            case 23:
                this.A04 = false;
                c = 23;
                long j222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 24:
                this.A04 = true;
                this.A06.clear();
                c = 24;
                long j2222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 25:
                if (this.A04) {
                    this.A05 = false;
                    long j13 = qkr.A03;
                    boolean z = message.arg1 == 1;
                    interfaceC56158Rwx2 = c53995QlD.A01;
                    String activeSessionId = interfaceC56158Rwx2.getActiveSessionId();
                    HashMap map = C53995QlD.A0A;
                    if (!map.containsKey(activeSessionId)) {
                        AnonymousClass001.A1E(activeSessionId, map, 0);
                    }
                    HashMap map2 = C53995QlD.A0B;
                    AnonymousClass001.A1E(activeSessionId, map2, map2.get(activeSessionId) != null ? AnonymousClass001.A01(map2.get(activeSessionId)) + 1 : 1);
                    mapA17 = interfaceC56158Rwx2.A3s();
                    mapA17.put("session_connect_count", String.valueOf(map.get(activeSessionId)));
                    mapA17.put("session_disconnect_count", String.valueOf(map2.get(activeSessionId)));
                    int i11 = C53995QlD.A05 - 1;
                    C53995QlD.A05 = i11;
                    mapA17.put("open_connections_count", String.valueOf(i11));
                    AtomicBoolean atomicBoolean = c53995QlD.A03;
                    mapA17.put("has_connect_request", String.valueOf(atomicBoolean.get()));
                    AbstractC93744aC.A1P(AbstractC165597oP.A00(527), z, mapA17);
                    mapA17.put("timestamp", String.valueOf(j13));
                    interfaceC56158Rwx2.BfJ(AbstractC165597oP.A00(444), "CameraEventLoggerImpl", mapA17, AbstractC165607oQ.A06(c53995QlD));
                    atomicBoolean.set(false);
                    interfaceC56158Rwx2.Cmr(mapA17);
                }
                synchronized (QKR.A08) {
                }
                break;
            case 26:
                long j14 = qkr.A03;
                Object obj6 = qkr.A05;
                C06D.A02(obj6);
                Throwable th5 = (Throwable) obj6;
                String strA006 = A00(th5);
                interfaceC56158Rwx2 = c53995QlD.A01;
                mapA17 = AbstractC50865Og0.A17(interfaceC56158Rwx2, j14);
                str3 = "CameraEventLoggerImpl";
                jA062 = AbstractC165607oQ.A06(c53995QlD);
                c51784P2p = new C51784P2p(strA006, th5, 10014);
                str4 = SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
                i2 = 443;
                strA00 = AbstractC165597oP.A00(i2);
                interfaceC56158Rwx2.BfI(c51784P2p, strA00, str3, str4, str3, mapA17, jA062);
                interfaceC56158Rwx2.Cmr(mapA17);
                synchronized (QKR.A08) {
                }
                break;
            case 27:
                Object obj7 = qkr.A05;
                C06D.A02(obj7);
                Pair pair = (Pair) obj7;
                c53995QlD.A05((String) pair.first, (String) pair.second);
                synchronized (QKR.A08) {
                }
                break;
            case 28:
            case 29:
                C06D.A02(qkr.A05);
                synchronized (QKR.A08) {
                }
                break;
            case 30:
                c = 30;
                long j22222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 31:
                c = 31;
                long j222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 32:
                c = ' ';
                long j2222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c = '!';
                long j22222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 34:
                long j15 = qkr.A03;
                int i12 = message.arg1;
                interfaceC56158Rwx = c53995QlD.A01;
                str = "CameraEventLoggerImpl";
                jA06 = AbstractC165607oQ.A06(c53995QlD);
                str2 = "SETTINGS";
                mapA01 = C53995QlD.A01(i12, j15);
                i = 457;
                interfaceC56158Rwx.BfL(AbstractC165597oP.A00(i), str, str2, mapA01, jA06);
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                long j16 = qkr.A03;
                int i13 = message.arg1;
                interfaceC56158Rwx = c53995QlD.A01;
                str = "CameraEventLoggerImpl";
                jA06 = AbstractC165607oQ.A06(c53995QlD);
                str2 = "SETTINGS";
                mapA01 = C53995QlD.A01(i13, j16);
                i = 151;
                interfaceC56158Rwx.BfL(AbstractC165597oP.A00(i), str, str2, mapA01, jA06);
                synchronized (QKR.A08) {
                }
                break;
            case 36:
                long j17 = qkr.A03;
                int i14 = message.arg1;
                Object obj8 = qkr.A05;
                C06D.A02(obj8);
                Throwable th6 = (Throwable) obj8;
                c53995QlD.A01.BfI(new C51784P2p(A00(th6), th6, 10017), AbstractC165597oP.A00(455), "CameraEventLoggerImpl", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, "CameraEventLoggerImpl", C53995QlD.A01(i14, j17), AbstractC165607oQ.A06(c53995QlD));
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c = '%';
                long j222222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c = '&';
                long j2222222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c = '\'';
                long j22222222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c = '(';
                long j222222222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c = ')';
                long j2222222222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c = '*';
                long j22222222222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c = '+';
                long j222222222222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 44:
                c = ',';
                long j2222222222222222 = qkr.A03;
                if (c != 5) {
                }
                if (strA002 != null) {
                }
                synchronized (QKR.A08) {
                }
                break;
            case 45:
                int i15 = message.arg1;
                Object obj9 = qkr.A05;
                C06D.A02(obj9);
                c53995QlD.A02(i15, (Map) obj9);
                synchronized (QKR.A08) {
                }
                break;
            default:
                synchronized (QKR.A08) {
                }
                break;
        }
    }
}
