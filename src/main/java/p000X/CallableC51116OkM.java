package p000X;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import android.hardware.camera2.CameraManager;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.net.Uri;
import android.os.Process;
import android.util.Log;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.ffmpeg.FFMpegMediaDemuxer;
import com.facebook.inspiration.imagetovideo.model.VideoConversionConfiguration;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.videocodec.policy.VideoTranscodeProfileLevelParams;
import com.google.common.base.Throwables;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLContext;
import org.webrtc.EglBase$Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.OkM */
/* loaded from: classes10.dex */
public final class CallableC51116OkM implements Callable {

    /* renamed from: $t */
    public final int f3080$t;
    public final Object A00;
    public final Object A01;

    public CallableC51116OkM(Object obj, Object obj2, int i) {
        this.f3080$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "Main";
            case 2:
                return "Baseline";
            default:
                return "High";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:1009:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:1010:0x055b  */
    /* JADX WARN: Removed duplicated region for block: B:1019:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:1055:0x0657 A[Catch: all -> 0x0be0, TryCatch #0 {all -> 0x0be0, blocks: (B:1044:0x0633, B:1046:0x063b, B:1048:0x0643, B:1050:0x0649, B:1053:0x0651, B:1055:0x0657, B:1056:0x065a, B:1059:0x0661, B:1061:0x0667, B:1062:0x066b, B:1076:0x06fc, B:1078:0x0701, B:1079:0x0704, B:1094:0x0820, B:1096:0x08b7, B:1098:0x08df, B:1203:0x0b59, B:1205:0x0b65, B:1206:0x0b7f, B:1237:0x0bdf, B:1236:0x0bd9, B:1224:0x0bb8, B:1229:0x0bc4, B:1063:0x0670, B:1234:0x0bcf, B:1235:0x0bd4, B:1075:0x06bf), top: B:1480:0x0633, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:1059:0x0661 A[Catch: all -> 0x0be0, TryCatch #0 {all -> 0x0be0, blocks: (B:1044:0x0633, B:1046:0x063b, B:1048:0x0643, B:1050:0x0649, B:1053:0x0651, B:1055:0x0657, B:1056:0x065a, B:1059:0x0661, B:1061:0x0667, B:1062:0x066b, B:1076:0x06fc, B:1078:0x0701, B:1079:0x0704, B:1094:0x0820, B:1096:0x08b7, B:1098:0x08df, B:1203:0x0b59, B:1205:0x0b65, B:1206:0x0b7f, B:1237:0x0bdf, B:1236:0x0bd9, B:1224:0x0bb8, B:1229:0x0bc4, B:1063:0x0670, B:1234:0x0bcf, B:1235:0x0bd4, B:1075:0x06bf), top: B:1480:0x0633, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:1093:0x081c  */
    /* JADX WARN: Removed duplicated region for block: B:1096:0x08b7 A[Catch: all -> 0x0be0, TryCatch #0 {all -> 0x0be0, blocks: (B:1044:0x0633, B:1046:0x063b, B:1048:0x0643, B:1050:0x0649, B:1053:0x0651, B:1055:0x0657, B:1056:0x065a, B:1059:0x0661, B:1061:0x0667, B:1062:0x066b, B:1076:0x06fc, B:1078:0x0701, B:1079:0x0704, B:1094:0x0820, B:1096:0x08b7, B:1098:0x08df, B:1203:0x0b59, B:1205:0x0b65, B:1206:0x0b7f, B:1237:0x0bdf, B:1236:0x0bd9, B:1224:0x0bb8, B:1229:0x0bc4, B:1063:0x0670, B:1234:0x0bcf, B:1235:0x0bd4, B:1075:0x06bf), top: B:1480:0x0633, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:1129:0x09df  */
    /* JADX WARN: Removed duplicated region for block: B:1135:0x09f0 A[Catch: Exception -> 0x0b97, all -> 0x0ba8, TryCatch #21 {Exception -> 0x0b97, blocks: (B:1132:0x09e5, B:1135:0x09f0, B:1138:0x0a10, B:1142:0x0a1b, B:1149:0x0a2b, B:1151:0x0a32, B:1153:0x0a3e, B:1154:0x0a41, B:1156:0x0a45, B:1158:0x0a4a, B:1150:0x0a2d, B:1160:0x0a59, B:1163:0x0a67, B:1165:0x0a6f, B:1167:0x0a75, B:1190:0x0b29, B:1192:0x0b30, B:1170:0x0a83, B:1172:0x0a91, B:1174:0x0a97, B:1175:0x0aa0, B:1176:0x0aa5, B:1179:0x0ac6, B:1181:0x0add, B:1183:0x0ae7, B:1185:0x0afc, B:1178:0x0aae, B:1186:0x0b06, B:1188:0x0b0c, B:1196:0x0b3c, B:1199:0x0b49, B:1207:0x0b8f, B:1208:0x0b96), top: B:1511:0x09e5, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:1192:0x0b30 A[Catch: Exception -> 0x0b97, all -> 0x0ba8, LOOP:1: B:1164:0x0a6d->B:1192:0x0b30, LOOP_END, TryCatch #21 {Exception -> 0x0b97, blocks: (B:1132:0x09e5, B:1135:0x09f0, B:1138:0x0a10, B:1142:0x0a1b, B:1149:0x0a2b, B:1151:0x0a32, B:1153:0x0a3e, B:1154:0x0a41, B:1156:0x0a45, B:1158:0x0a4a, B:1150:0x0a2d, B:1160:0x0a59, B:1163:0x0a67, B:1165:0x0a6f, B:1167:0x0a75, B:1190:0x0b29, B:1192:0x0b30, B:1170:0x0a83, B:1172:0x0a91, B:1174:0x0a97, B:1175:0x0aa0, B:1176:0x0aa5, B:1179:0x0ac6, B:1181:0x0add, B:1183:0x0ae7, B:1185:0x0afc, B:1178:0x0aae, B:1186:0x0b06, B:1188:0x0b0c, B:1196:0x0b3c, B:1199:0x0b49, B:1207:0x0b8f, B:1208:0x0b96), top: B:1511:0x09e5, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:1207:0x0b8f A[Catch: Exception -> 0x0b97, all -> 0x0ba8, TRY_ENTER, TryCatch #21 {Exception -> 0x0b97, blocks: (B:1132:0x09e5, B:1135:0x09f0, B:1138:0x0a10, B:1142:0x0a1b, B:1149:0x0a2b, B:1151:0x0a32, B:1153:0x0a3e, B:1154:0x0a41, B:1156:0x0a45, B:1158:0x0a4a, B:1150:0x0a2d, B:1160:0x0a59, B:1163:0x0a67, B:1165:0x0a6f, B:1167:0x0a75, B:1190:0x0b29, B:1192:0x0b30, B:1170:0x0a83, B:1172:0x0a91, B:1174:0x0a97, B:1175:0x0aa0, B:1176:0x0aa5, B:1179:0x0ac6, B:1181:0x0add, B:1183:0x0ae7, B:1185:0x0afc, B:1178:0x0aae, B:1186:0x0b06, B:1188:0x0b0c, B:1196:0x0b3c, B:1199:0x0b49, B:1207:0x0b8f, B:1208:0x0b96), top: B:1511:0x09e5, outer: #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:1234:0x0bcf A[Catch: all -> 0x0be0, TRY_ENTER, TryCatch #0 {all -> 0x0be0, blocks: (B:1044:0x0633, B:1046:0x063b, B:1048:0x0643, B:1050:0x0649, B:1053:0x0651, B:1055:0x0657, B:1056:0x065a, B:1059:0x0661, B:1061:0x0667, B:1062:0x066b, B:1076:0x06fc, B:1078:0x0701, B:1079:0x0704, B:1094:0x0820, B:1096:0x08b7, B:1098:0x08df, B:1203:0x0b59, B:1205:0x0b65, B:1206:0x0b7f, B:1237:0x0bdf, B:1236:0x0bd9, B:1224:0x0bb8, B:1229:0x0bc4, B:1063:0x0670, B:1234:0x0bcf, B:1235:0x0bd4, B:1075:0x06bf), top: B:1480:0x0633, inners: #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:1342:0x0e94 A[Catch: Exception -> 0x10a2, all -> 0x10b3, PHI: r0
      0x0e94: PHI (r0v58 long) = (r0v57 long), (r0v75 long), (r0v75 long) binds: [B:1337:0x0e6b, B:1339:0x0e7b, B:1340:0x0e7d] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {Exception -> 0x10a2, blocks: (B:1333:0x0e58, B:1334:0x0e5d, B:1336:0x0e66, B:1338:0x0e6d, B:1341:0x0e7f, B:1342:0x0e94, B:1344:0x0e9d, B:1349:0x0ea9, B:1351:0x0eb0, B:1352:0x0f25, B:1366:0x0f57, B:1369:0x0f64, B:1371:0x0f6d, B:1373:0x0f93, B:1375:0x0fa3, B:1376:0x0fb7, B:1377:0x0fbd, B:1379:0x0fc6, B:1385:0x0fdc, B:1387:0x0fed, B:1388:0x0ff1, B:1390:0x0ffe, B:1391:0x1002, B:1394:0x100a, B:1395:0x100f, B:1397:0x101b, B:1396:0x1015, B:1398:0x1021, B:1412:0x1069, B:1414:0x106f, B:1415:0x1076, B:1417:0x107c, B:1420:0x1089, B:1422:0x108d, B:1427:0x10a1, B:1425:0x1095, B:1426:0x109a), top: B:1499:0x0e58, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:1511:0x09e5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1538:0x08ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1555:0x0b36 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:976:0x03de  */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() throws Throwable {
        RuntimeException runtimeExceptionA0U;
        C52542PpB c52542PpB;
        int i;
        Throwable cause;
        boolean zBc7;
        C52470Pnu c52470Pnu;
        int i2;
        Object next;
        Uri uriFromFile;
        String string;
        String str;
        int i3;
        int i4;
        InterfaceC56013RuJ interfaceC56013RuJ;
        MobileConfigUnsafeContext mobileConfigUnsafeContext;
        boolean zEqualsIgnoreCase;
        VideoTranscodeProfileLevelParams videoTranscodeProfileLevelParams;
        int i5;
        long j;
        long j2;
        C54538R9z c54538R9zANl;
        RuntimeException runtimeExceptionA0U2;
        boolean z;
        boolean z2;
        Number number;
        C54482R7p c54482R7p;
        Number number2;
        Object obj;
        C53768Qag c53768Qag;
        C54055QnF c54055QnF;
        InterfaceC55937Rso interfaceC55937Rso;
        C54040Qmo c54040Qmo;
        QYE qye;
        EGLContext eGLContext;
        switch (this.f3080$t) {
            case 0:
                ((R8H) this.A00).A0A.A01.A01(this.A01);
                return null;
            case 1:
                R8H r8h = (R8H) this.A00;
                AbstractC53883Qhv abstractC53883Qhv = (AbstractC53883Qhv) this.A01;
                if (!r8h.isConnected()) {
                    return null;
                }
                r8h.A0B.A02(r8h.A0a, AbstractC50864Ofz.A0a(abstractC53883Qhv), AbstractC50865Og0.A0D(AbstractC53883Qhv.A0n, abstractC53883Qhv));
                return null;
            case 2:
                final R8H r8h2 = (R8H) this.A00;
                Rect rect = (Rect) this.A01;
                if (!r8h2.isConnected()) {
                    return null;
                }
                R8H.A0E(r8h2);
                r8h2.A09.A03(rect, new InterfaceC22015AeD() { // from class: X.R7Q
                    @Override // p000X.InterfaceC22015AeD
                    public final void C6Q(Point point, Integer num) {
                        R8H r8h3 = r8h2;
                        if (r8h3.A0e) {
                            return;
                        }
                        long j3 = r8h3.A0U ? 4000L : 2000L;
                        synchronized (r8h3) {
                            R8H.A0E(r8h3);
                            r8h3.A0d = r8h3.A0L.A02("reset_focus", new RYD(r8h3, 4), j3);
                        }
                    }
                });
                return null;
            case 3:
                R8H r8h3 = (R8H) this.A00;
                C52802Ptd c52802Ptd = (C52802Ptd) this.A01;
                R8H.A0H(r8h3, "Cannot modify settings");
                r8h3.A0E.A00(r8h3.A00).A04(c52802Ptd);
                return r8h3.A0E.A02(r8h3.A00);
            case 4:
                R8H r8h4 = (R8H) this.A00;
                Rect rect2 = (Rect) this.A01;
                if (r8h4.isConnected() && AbstractC50864Ofz.A1a(QYE.A0b, r8h4.Ae1())) {
                    C51803P3i c51803P3iA00 = r8h4.A0E.A00(r8h4.A00);
                    ((AbstractC53851QhI) c51803P3iA00).A00.A02(AbstractC53883Qhv.A0g, AbstractC54004Qlc.A00(rect2));
                    c51803P3iA00.A02();
                }
                return null;
            case 5:
                ((R8H) this.A00).A0A.A01.A02(this.A01);
                return null;
            case 6:
                R8H r8h5 = (R8H) this.A00;
                obj = this.A01;
                try {
                    try {
                        C53768Qag c53768Qag2 = r8h5.A0K;
                        AbstractC54007Qlg.A00(24, !AbstractC57752iI.A00(obj, c53768Qag2.A04) ? 1 : 0, null);
                        R8H.A0B(r8h5);
                        AbstractC54007Qlg.A00(25, !AbstractC57752iI.A00(obj, c53768Qag2.A04) ? 1 : 0, null);
                        return null;
                    } catch (Throwable th) {
                        th = th;
                        c53768Qag = r8h5.A0K;
                        break;
                    }
                } catch (Exception e) {
                    AbstractC54007Qlg.A00(26, !AbstractC57752iI.A00(obj, r8h5.A0K.A04) ? 1 : 0, e);
                    throw e;
                }
            case 7:
                R8H r8h6 = (R8H) this.A00;
                C53556QNw c53556QNw = r8h6.A0A;
                Camera camera = (Camera) this.A01;
                c53556QNw.A00(true, camera);
                try {
                    camera.setPreviewTexture(null);
                } catch (IOException e2) {
                    Log.e("Camera1Device", "Unable to remove the current SurfaceTexture", e2);
                }
                r8h6.A0B.A01(camera);
                C0R8.A00(camera);
                QP5 qp5 = r8h6.A0b;
                if (qp5 != null) {
                    r8h6.A0K.A03();
                    if (!qp5.A00.isEmpty()) {
                        C53958Qju.A00(new RNB(qp5));
                        return null;
                    }
                }
                return null;
            case 8:
                P3V p3v = (P3V) this.A00;
                C53719QZa c53719QZa = (C53719QZa) this.A01;
                R8H r8h7 = (R8H) p3v.A00;
                boolean zA1b = AbstractC50865Og0.A1b(C53719QZa.A07, c53719QZa);
                C53958Qju.A01("Performing post photo capture on UI thread");
                if (!r8h7.isConnected()) {
                    return null;
                }
                if (zA1b) {
                    R8H.A0C(r8h7);
                }
                r8h7.A0C.A01(0);
                return null;
            case 9:
                R8G r8g = (R8G) this.A00;
                Rect rect3 = (Rect) this.A01;
                if (r8g.isConnected()) {
                    C54055QnF c54055QnF2 = r8g.A0V;
                    C52849PuT c52849PuT = c54055QnF2.A06;
                    c52849PuT.A01("Can only check if the prepared on the Optic thread");
                    if (c52849PuT.A01 && (c54040Qmo = r8g.A0A) != null) {
                        MeteringRectangle[] meteringRectangleArr = {new MeteringRectangle(c54040Qmo.A07(rect3), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)};
                        C52849PuT c52849PuT2 = c54055QnF2.A06;
                        c52849PuT2.A01("Can only perform spot metering on the Optic thread");
                        c52849PuT2.A01("Can only check if the prepared on the Optic thread");
                        if (c52849PuT2.A01 && c54055QnF2.A0S && c54055QnF2.A02 != null && c54055QnF2.A0B != null && (qye = c54055QnF2.A0J) != null && AbstractC50864Ofz.A1a(QYE.A0b, qye)) {
                            C06D.A02(c54055QnF2.A0I);
                            c54055QnF2.A02.set(CaptureRequest.CONTROL_AE_REGIONS, meteringRectangleArr);
                            c54055QnF2.A0B.D46(c54055QnF2.A02.build(), null);
                            return null;
                        }
                    }
                }
                return null;
            case 10:
                R8G r8g2 = (R8G) this.A00;
                Rect rect4 = (Rect) this.A01;
                float[] fArr = {rect4.centerX(), rect4.centerY()};
                if (r8g2.A06 != null) {
                    Matrix matrixA0T = AbstractC36435HSq.A0T();
                    r8g2.A06.invert(matrixA0T);
                    matrixA0T.mapPoints(fArr);
                }
                C52888PvA c52888PvA = r8g2.A0U;
                boolean z3 = r8g2.A0L;
                CaptureRequest.Builder builder = r8g2.A08;
                InterfaceC56056Rv4 interfaceC56056Rv4 = r8g2.A0F;
                C54482R7p c54482R7p2 = r8g2.A0m;
                C52849PuT c52849PuT3 = c52888PvA.A04;
                c52849PuT3.A01("Cannot perform focus, not on Optic thread.");
                c52849PuT3.A01("Can only check if the prepared on the Optic thread");
                if (!c52849PuT3.A01) {
                    return null;
                }
                QFT qft = c52888PvA.A03;
                C06D.A02(qft);
                if (!qft.A00.isConnected() || (c54055QnF = c52888PvA.A05) == null || !c54055QnF.A0S || builder == null || c54482R7p2 == null) {
                    return null;
                }
                QYE qye2 = c52888PvA.A08;
                C06D.A02(qye2);
                if (!AbstractC50864Ofz.A1a(QYE.A0a, qye2) || interfaceC56056Rv4 == null || c52888PvA.A06 == null || !c52888PvA.A0D || (interfaceC55937Rso = c52888PvA.A05.A0B) == null) {
                    return null;
                }
                c52888PvA.A00();
                c52888PvA.A04(C0RG.A00, fArr);
                MeteringRectangle[] meteringRectangleArr2 = {new MeteringRectangle(c52888PvA.A06.A07(rect4), SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)};
                c54482R7p2.A06 = null;
                c54482R7p2.A08 = new C54473R7g(builder, c52888PvA, c54482R7p2, fArr, z3);
                builder.set(CaptureRequest.CONTROL_AF_MODE, 1);
                builder.set(CaptureRequest.CONTROL_AF_REGIONS, meteringRectangleArr2);
                c52888PvA.A0C = true;
                CaptureRequest.Key key = CaptureRequest.CONTROL_AF_TRIGGER;
                AbstractC50863Ofy.A1F(builder, key, 2);
                interfaceC55937Rso.AEL(builder.build(), c54482R7p2);
                AbstractC50863Ofy.A1F(builder, key, 0);
                interfaceC55937Rso.D46(builder.build(), c54482R7p2);
                builder.set(key, 1);
                interfaceC55937Rso.AEL(builder.build(), c54482R7p2);
                c52888PvA.A02(builder, c54482R7p2, z3 ? 6000L : 4000L);
                return null;
            case 11:
                try {
                    try {
                        UUID uuid = (UUID) this.A01;
                        R8G r8g3 = (R8G) this.A00;
                        C53768Qag c53768Qag3 = r8g3.A0a;
                        AbstractC54007Qlg.A00(24, !AbstractC57752iI.A00(uuid, c53768Qag3.A04) ? 1 : 0, null);
                        R8G.A02(r8g3);
                        if (r8g3.A0o != null) {
                            r8g3.A0o.Cn5(r8g3.A0o.BHG());
                            r8g3.A0o = null;
                            r8g3.A0F = null;
                        }
                        r8g3.A0I = null;
                        r8g3.A0D = null;
                        r8g3.A0q = false;
                        AbstractC54007Qlg.A00(25, !AbstractC57752iI.A00(uuid, c53768Qag3.A04) ? 1 : 0, null);
                        return null;
                    } catch (Exception e3) {
                        AbstractC54007Qlg.A00(26, !AbstractC57752iI.A00((UUID) this.A01, ((R8G) this.A00).A0a.A04) ? 1 : 0, e3);
                        throw e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    obj = this.A01;
                    c53768Qag = ((R8G) this.A00).A0a;
                    break;
                }
            case 12:
                R8G r8g4 = (R8G) this.A00;
                if (r8g4.A0B == null || r8g4.A08 == null || r8g4.A0l == null || r8g4.A0G == null) {
                    throw AnonymousClass001.A0P("Cannot modify settings, camera was closed.");
                }
                C51801P3g c51801P3g = r8g4.A0B;
                if (c51801P3g == null || (number2 = (Number) c51801P3g.A05(AbstractC53883Qhv.A0f)) == null) {
                    z = false;
                } else {
                    z = true;
                    if (number2.intValue() != 1) {
                    }
                }
                C51801P3g c51801P3g2 = r8g4.A0B;
                C53393QFe c53393QFe = AbstractC53883Qhv.A03;
                boolean zA1a = AbstractC50865Og0.A1a(c53393QFe, c51801P3g2);
                C51801P3g c51801P3g3 = r8g4.A0B;
                C53393QFe c53393QFe2 = AbstractC53883Qhv.A0M;
                boolean zA1a2 = AbstractC50865Og0.A1a(c53393QFe2, c51801P3g3);
                C51801P3g c51801P3g4 = r8g4.A0B;
                C53393QFe c53393QFe3 = AbstractC53883Qhv.A02;
                HashMap map = (HashMap) c51801P3g4.A05(c53393QFe3);
                HashMap mapA12 = map != null ? AbstractC50863Ofy.A12(map) : AnonymousClass001.A0w();
                if (r8g4.A0B.A06((C52802Ptd) this.A01)) {
                    C54055QnF c54055QnF3 = r8g4.A0V;
                    if (c54055QnF3.A0S) {
                        if (r8g4.A0F != null) {
                            boolean zA1a3 = AbstractC50865Og0.A1a(c53393QFe2, r8g4.A0B);
                            HashMap map2 = (HashMap) r8g4.A0B.A05(c53393QFe3);
                            HashMap mapA122 = map2 != null ? AbstractC50863Ofy.A12(map2) : AnonymousClass001.A0w();
                            if (zA1a2 == zA1a3) {
                                if (zA1a2 && zA1a3 && !mapA122.equals(mapA12)) {
                                    R8G.A08(r8g4, true);
                                } else {
                                    r8g4.A0r = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0U, r8g4.A0B);
                                    if (AbstractC50865Og0.A1a(AbstractC53883Qhv.A0Q, r8g4.A0B) && r8g4.A0m != null) {
                                        r8g4.A0U.A03(r8g4.A0m);
                                    }
                                    c54055QnF3.A08();
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 0);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 1);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 2);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 3);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 4);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 5);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 6);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 7);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 8);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 9);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 10);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 11);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 12);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 13);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 14);
                                    AbstractC53614QSz.A01(r8g4.A08, r8g4.A0B, r8g4.A0G, 15);
                                    CameraManager cameraManager = r8g4.A0P;
                                    AbstractC53614QSz.A00(cameraManager, r8g4.A08, r8g4.A0B, r8g4.A0G, r8g4.A0l.getId(), 0);
                                    AbstractC53614QSz.A00(cameraManager, r8g4.A08, r8g4.A0B, r8g4.A0G, r8g4.A0l.getId(), 1);
                                    if (AbstractC50864Ofz.A1a(QYE.A0K, r8g4.A0G)) {
                                        r8g4.A0B.A05(AbstractC53883Qhv.A0m);
                                    }
                                    C51801P3g c51801P3g5 = c54055QnF3.A0C;
                                    if (c51801P3g5 != null && (c54482R7p = c54055QnF3.A09) != null) {
                                        c54482R7p.A0I = AbstractC50865Og0.A1a(AbstractC53883Qhv.A0S, c51801P3g5);
                                    }
                                    C51801P3g c51801P3g6 = r8g4.A0B;
                                    if (c51801P3g6 == null || (number = (Number) c51801P3g6.A05(AbstractC53883Qhv.A0f)) == null) {
                                        z2 = false;
                                        if ((r8g4.A0G instanceof C51798P3d) || r8g4.A09.Bbk() || r8g4.A0W.A0D || z2 == z) {
                                            boolean zA1a4 = AbstractC50865Og0.A1a(c53393QFe, r8g4.A0B);
                                            if ((r8g4.A0G instanceof C51798P3d) || zA1a4 == zA1a) {
                                                c54055QnF3.A07();
                                            } else {
                                                R8G.A08(r8g4, true);
                                                ((C51798P3d) r8g4.A0G).A03(zA1a4 ? 2 : -1);
                                                r8g4.A0B(r8g4.A0l.getId());
                                                R8G.A03(r8g4);
                                            }
                                        } else {
                                            Float fValueOf = Float.valueOf(1.0f);
                                            C54040Qmo c54040Qmo2 = r8g4.A0A;
                                            if (c54040Qmo2 != null) {
                                                fValueOf = Float.valueOf(C54040Qmo.A01(c54040Qmo2, c54040Qmo2.A05()) * 100.0f);
                                            }
                                            R8G.A08(r8g4, true);
                                            ((C51798P3d) r8g4.A0G).A03(z2 ? 4 : -1);
                                            r8g4.A0B(r8g4.A0l.getId());
                                            R8G.A03(r8g4);
                                            R8G.A05(r8g4, fValueOf, r8g4.A0l.getId(), false);
                                        }
                                    } else {
                                        z2 = true;
                                        if (number.intValue() != 1) {
                                        }
                                        if (r8g4.A0G instanceof C51798P3d) {
                                            boolean zA1a42 = AbstractC50865Og0.A1a(c53393QFe, r8g4.A0B);
                                            if (r8g4.A0G instanceof C51798P3d) {
                                            }
                                            c54055QnF3.A07();
                                        }
                                    }
                                }
                                R8G.A05(r8g4, null, r8g4.A0l.getId(), false);
                            }
                        }
                    }
                }
                return r8g4.A0B;
            case 13:
                R8O r8o = (R8O) this.A01;
                r8o.A00.A01();
                return r8o;
            case 14:
                try {
                    C51072OjZ.A01((C51072OjZ) this.A01);
                    return null;
                } catch (Exception e4) {
                    C18960nH.A0H(C51072OjZ.A09, "Exception", e4);
                    throw new IllegalStateException(e4);
                }
            case 15:
                try {
                    QLB qlb = (QLB) AbstractC272018e.A07(C18N.A0D(), 148413);
                    QXT qxt = (QXT) AbstractC272018e.A05(148412);
                    QL5 ql5 = (QL5) this.A01;
                    VideoConversionConfiguration videoConversionConfiguration = ql5.A05;
                    if (videoConversionConfiguration == null) {
                        C02M.A05("resizeVideoOnCurrentThread", 201429579);
                        synchronized (qlb) {
                            try {
                                c52542PpB = null;
                                qlb.A0B = new RAX(qlb.A06);
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                        QOR qor = new QOR();
                        try {
                            if (qlb.A03.A0A()) {
                                throw C18N.A0k();
                            }
                            File file = ql5.A09;
                            if (!file.exists()) {
                                throw AbstractC10760Rg.A04("Input file does not exist: ", file.getPath());
                            }
                            file.length();
                            Uri uriFromFile2 = Uri.fromFile(file);
                            InterfaceC55713RnE interfaceC55713RnE = qlb.A09;
                            C24750yX.A0F(uriFromFile2);
                            EFY efyAT6 = interfaceC55713RnE.AT6(uriFromFile2);
                            MediaExtractor mediaExtractor = new MediaExtractor();
                            mediaExtractor.setDataSource(qlb.A00, uriFromFile2, (Map<String, String>) null);
                            C52542PpB c52542PpBA01 = qlb.A0A.A01(mediaExtractor);
                            if (!ql5.A0C) {
                                C53894QiA c53894QiA = qlb.A0A;
                                C24750yX.A0G(uriFromFile2, 1);
                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                int trackCount = mediaExtractor.getTrackCount();
                                int i6 = 0;
                                while (true) {
                                    c52542PpB = null;
                                    if (i6 < trackCount) {
                                        MediaFormat trackFormat = mediaExtractor.getTrackFormat(i6);
                                        C24750yX.A0C(trackFormat);
                                        String string2 = trackFormat.getString("mime");
                                        if (string2 == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (string2.equals("audio/unknown")) {
                                            try {
                                                QEW qew = c53894QiA.A01;
                                                String path = uriFromFile2.getPath();
                                                if (path == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                FFMpegMediaDemuxer fFMpegMediaDemuxer = new FFMpegMediaDemuxer(qew.A00, path);
                                                fFMpegMediaDemuxer.initialize();
                                                C52543PpC c52543PpCA01 = c53894QiA.A02.A01(fFMpegMediaDemuxer);
                                                if (c52543PpCA01 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                string2 = c52543PpCA01.A02;
                                                trackFormat.setString("mime", string2);
                                            } catch (C79443ma e5) {
                                                String message = e5.getMessage();
                                                if (message == null) {
                                                    message = "";
                                                }
                                                throw new FFN(message);
                                            }
                                        }
                                        if (AbstractC18140lj.A0d(string2, "audio/", false)) {
                                            C24750yX.A0G(string2, 1);
                                            C52542PpB c52542PpB2 = new C52542PpB();
                                            c52542PpB2.A02 = string2;
                                            c52542PpB2.A01 = trackFormat;
                                            c52542PpB2.A00 = i6;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            arrayListA0t.add(c52542PpB2);
                                        }
                                        i6++;
                                    } else if (!arrayListA0t.isEmpty()) {
                                        Iterator it = arrayListA0t.iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next = it.next();
                                                if (C53894QiA.A04.contains(((C52542PpB) next).A02)) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        c52542PpB = (C52542PpB) next;
                                        if (c52542PpB == null) {
                                            String strA0Z = AbstractC10760Rg.A0Z("Unsupported audio codec. Contained ", C53894QiA.A00(arrayListA0t));
                                            C24750yX.A0G(strA0Z, 1);
                                            throw new FFN(strA0Z);
                                        }
                                        if (arrayListA0t.size() > 1) {
                                            c53894QiA.A00.DBI("VideoTrackExtractor_multiple_audio_tracks", C53894QiA.A00(arrayListA0t));
                                        }
                                    }
                                }
                            }
                            try {
                                C50932OhE c50932OhEA02 = ql5.A07.A02(ql5.A04, efyAT6, ql5.A08, ql5.A0B, ql5.A00, ql5.A02, ql5.A0F);
                                Object obj2 = qlb.A0D.A00.get();
                                C24750yX.A0F(obj2);
                                InterfaceC56013RuJ interfaceC56013RuJ2 = (InterfaceC56013RuJ) obj2;
                                System.gc();
                                FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(qlb.A01);
                                MobileConfigUnsafeContext mobileConfigUnsafeContext2 = (MobileConfigUnsafeContext) C1CO.A08();
                                if (mobileConfigUnsafeContext2.Ac4(36311332852861972L)) {
                                    long jAxI = mobileConfigUnsafeContext2.AxI(36592807829701717L) * 1000;
                                    FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(qlb.A08);
                                    C28051Cd c28051Cd = QLB.A0I;
                                    long jAxM = fbSharedPreferencesA0B.AxM(c28051Cd, 0L);
                                    long jNow = qlb.A05.now();
                                    if (jNow - jAxM >= jAxI) {
                                        System.gc();
                                        C48c c48cA0A = C273418w.A0A(qlb.A08);
                                        c48cA0A.CkB(c28051Cd, jNow);
                                        c48cA0A.commit();
                                    }
                                }
                                if (interfaceC56013RuJ2 != null) {
                                    try {
                                        interfaceC56013RuJ2.Cil(c50932OhEA02);
                                        MediaFormat mediaFormat = c52542PpBA01.A01;
                                        if (mediaFormat != null) {
                                            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                            int i7 = 0;
                                            while (true) {
                                                int i8 = i7 + 1;
                                                if (i7 < 4) {
                                                    try {
                                                        if (arrayListA0t2.isEmpty()) {
                                                            interfaceC56013RuJ2.Cii(mediaFormat);
                                                        } else {
                                                            interfaceC56013RuJ2.Cij(mediaFormat, arrayListA0t2);
                                                        }
                                                    } finally {
                                                    }
                                                }
                                            }
                                        }
                                        interfaceC56013RuJ2.Am5();
                                        interfaceC56013RuJ2.Aiu();
                                    } catch (Throwable th4) {
                                        try {
                                            throw th4;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            interfaceC56013RuJ2.release();
                                            throw th;
                                        }
                                    }
                                }
                                try {
                                    File file2 = ql5.A0A;
                                    qlb.A0B.AHW(AbstractC50863Ofy.A0s(file2));
                                    boolean z4 = c50932OhEA02.A0K;
                                    C53443QHp c53443QHp = qlb.A0C;
                                    AnonymousClass001.A1B(C24750yX.A03(uriFromFile2), C273418w.A00(c53443QHp.A00), c53443QHp.A01);
                                    boolean z5 = ql5.A0E;
                                    boolean z6 = ql5.A0D;
                                    long j3 = ql5.A03 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    long sampleTime = ql5.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                    N0D n0d = ql5.A06;
                                    qlb.A0E = false;
                                    file2.length();
                                    if (j3 < 0) {
                                        j3 = 0;
                                    }
                                    try {
                                        if (sampleTime < 0) {
                                            try {
                                                sampleTime = efyAT6.A0D * 1000;
                                            } catch (Exception e6) {
                                                e6.getMessage();
                                                Throwable cause2 = e6.getCause();
                                                if (cause2 != null) {
                                                    cause2.getMessage();
                                                }
                                                Log.getStackTraceString(e6);
                                                throw e6;
                                            }
                                        }
                                        mediaExtractor.selectTrack(c52542PpBA01.A00);
                                        if (c52542PpB != null) {
                                            mediaExtractor.selectTrack(c52542PpB.A00);
                                        }
                                        if (z5) {
                                            mediaExtractor.seekTo(sampleTime, 0);
                                            sampleTime = mediaExtractor.getSampleTime() - 1;
                                            if (sampleTime > 0 || !z6) {
                                                mediaExtractor.seekTo(j3, 0);
                                                long sampleTime2 = j3 == 0 ? mediaExtractor.getSampleTime() : j3;
                                                if (sampleTime <= j3) {
                                                    throw new C52298PkC("EndTime is less than or equal to the start time for this segment.");
                                                }
                                                if (c52542PpB != null) {
                                                    mediaExtractor.unselectTrack(c52542PpB.A00);
                                                }
                                                if (interfaceC56013RuJ2 == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                qlb.A0H = true;
                                                qor.A05 = 0L;
                                                qor.A04 = 0L;
                                                qlb.A0G = 0L;
                                                qlb.A0F = 0.0d;
                                                int threadPriority = Process.getThreadPriority(Process.myTid());
                                                int iA00 = C1Vd.A00(AbstractC53314QBv.A00, C1CO.A08(), 250);
                                                final String str2 = "VideoResize";
                                                ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(2, new ThreadFactory(str2) { // from class: X.0lB
                                                    public final String A00;
                                                    public final ThreadGroup A01;
                                                    public final AtomicInteger A02 = new AtomicInteger(1);

                                                    @Override // java.util.concurrent.ThreadFactory
                                                    public Thread newThread(Runnable runnable) {
                                                        Thread thread = new Thread(this.A01, runnable, AbstractC10760Rg.A0V(this.A00, this.A02.getAndIncrement()), 0L);
                                                        if (thread.isDaemon()) {
                                                            thread.setDaemon(false);
                                                        }
                                                        if (thread.getPriority() != 5) {
                                                            thread.setPriority(5);
                                                        }
                                                        return thread;
                                                    }

                                                    {
                                                        SecurityManager securityManager = System.getSecurityManager();
                                                        this.A01 = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
                                                        this.A00 = AbstractC10760Rg.A0Z(str2, "-");
                                                    }
                                                });
                                                C24750yX.A0C(executorServiceNewFixedThreadPool);
                                                Future<?> futureSubmit = executorServiceNewFixedThreadPool.submit(new RWB(mediaExtractor, fbUserSessionA0M, qlb, qor, interfaceC56013RuJ2, threadPriority, iA00, sampleTime2, sampleTime));
                                                Future futureSubmit2 = executorServiceNewFixedThreadPool.submit(new RY5(n0d, c52542PpB, qlb, qor, interfaceC56013RuJ2, file2, threadPriority, iA00, sampleTime - sampleTime2, z4));
                                                C24750yX.A0C(futureSubmit2);
                                                boolean z7 = false;
                                                boolean z8 = false;
                                                do {
                                                    try {
                                                        interfaceC56013RuJ2.DFV(fbUserSessionA0M, iA00);
                                                        zBc7 = interfaceC56013RuJ2.Bc7();
                                                        if (futureSubmit.isDone() && !z7) {
                                                            futureSubmit.get();
                                                            z7 = true;
                                                        }
                                                        if (futureSubmit2.isDone() && !z8) {
                                                            futureSubmit2.get();
                                                            z8 = true;
                                                        }
                                                    } catch (Throwable th6) {
                                                        if (!futureSubmit.isDone()) {
                                                            futureSubmit.cancel(true);
                                                        }
                                                        if (!futureSubmit2.isDone()) {
                                                            futureSubmit2.cancel(true);
                                                        }
                                                        try {
                                                            futureSubmit.get();
                                                        } catch (Throwable unused) {
                                                        }
                                                        try {
                                                            futureSubmit2.get();
                                                        } catch (Throwable unused2) {
                                                        }
                                                        if (!(th6 instanceof ExecutionException) || (cause = th6.getCause()) == null) {
                                                            throw th6;
                                                        }
                                                        throw cause;
                                                    }
                                                } while (!zBc7);
                                                if (!z7) {
                                                    futureSubmit.get();
                                                }
                                                if (!z8) {
                                                    futureSubmit2.get();
                                                }
                                                interfaceC56013RuJ2.AUb();
                                                double d = 1.0d - qlb.A0F;
                                                if (d >= 0.0d && n0d != null) {
                                                    n0d.A00(d * 1.0d);
                                                }
                                                if (c52542PpB != null) {
                                                    qor.A02 = 0L;
                                                    mediaExtractor.selectTrack(c52542PpB.A00);
                                                    mediaExtractor.seekTo(sampleTime2, 2);
                                                    mediaExtractor.unselectTrack(c52542PpBA01.A00);
                                                    qor.A03 = 0L;
                                                    C54537R9y c54537R9y = new C54537R9y();
                                                    MediaFormat mediaFormat2 = c52542PpB.A01;
                                                    ByteBuffer byteBuffer = mediaFormat2.getByteBuffer("csd-0");
                                                    if (!qlb.A0E) {
                                                        qlb.A0B.CwS(mediaFormat2);
                                                        qlb.A0B.start();
                                                        qlb.A0E = true;
                                                    }
                                                    if (byteBuffer != null) {
                                                        c54537R9y.A00.set(0, byteBuffer.limit(), 0L, 2);
                                                        AbstractC50867Og2.A16(c54537R9y.A01, byteBuffer);
                                                        try {
                                                            qlb.A0B.DMB(c54537R9y);
                                                        } catch (Exception unused3) {
                                                            qor.A02++;
                                                        }
                                                    }
                                                    boolean z9 = true;
                                                    while (true) {
                                                        int sampleData = mediaExtractor.readSampleData(c54537R9y.A01, 0);
                                                        long sampleTime3 = mediaExtractor.getSampleTime();
                                                        if (sampleData > 0 && sampleTime3 <= sampleTime) {
                                                            if (sampleTime3 >= sampleTime2) {
                                                                int sampleFlags = mediaExtractor.getSampleFlags();
                                                                MediaCodec.BufferInfo bufferInfo = c54537R9y.A00;
                                                                bufferInfo.set(0, sampleData, sampleTime3 - sampleTime2, sampleFlags);
                                                                if (z9) {
                                                                    qor.A00 = sampleTime3;
                                                                    z9 = false;
                                                                }
                                                                long j4 = bufferInfo.presentationTimeUs;
                                                                long j5 = qor.A00 - sampleTime2;
                                                                if (j4 <= j5) {
                                                                    bufferInfo.presentationTimeUs = j5 + 1;
                                                                }
                                                                qor.A00 = sampleTime3;
                                                                if (!qlb.A0E && z4) {
                                                                    qlb.A0B.CwS(mediaFormat2);
                                                                }
                                                                try {
                                                                    qlb.A0B.DMB(c54537R9y);
                                                                } catch (Exception unused4) {
                                                                    qor.A02++;
                                                                }
                                                                qor.A03++;
                                                            }
                                                            mediaExtractor.advance();
                                                        }
                                                    }
                                                }
                                            } else {
                                                qlb.A02.DBI("VideoResizeOperation_InvalidEndTime", AbstractC10760Rg.A0t("file:", file.getName(), ",endTimeUs:", sampleTime));
                                            }
                                            if (interfaceC56013RuJ2 != null) {
                                                interfaceC56013RuJ2.release();
                                            }
                                            if (!file2.exists()) {
                                                C52309PkO c52309PkO = new C52309PkO("No output file created");
                                                c52309PkO.isCodecInitError = false;
                                                c52309PkO.videoResizeStatus = qor;
                                                throw c52309PkO;
                                            }
                                            file2.length();
                                            C24750yX.A0C(uriFromFile2.toString());
                                            c52470Pnu = new C52470Pnu();
                                            c52470Pnu.A01 = file2;
                                            c52470Pnu.A00 = qor;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            mediaExtractor.release();
                                            i2 = -1041300273;
                                        }
                                        C02M.A00(i2);
                                        return c52470Pnu;
                                    } finally {
                                        if (qlb.A0E) {
                                            qlb.A0B.stop();
                                        }
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    if (interfaceC56013RuJ2 == null) {
                                        throw th;
                                    }
                                    interfaceC56013RuJ2.release();
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                mediaExtractor.release();
                                throw th8;
                            }
                        } catch (Throwable th9) {
                            try {
                                qlb.A02.softReport("VideoResizeOperation_Exception", th9);
                                ql5.A0A.delete();
                                Throwables.throwIfInstanceOf(th9, C52309PkO.class);
                                String strA0b = AbstractC93764aE.A0b("Failed to resize video (", th9.getMessage());
                                C24750yX.A0G(strA0b, 1);
                                C52309PkO c52309PkO2 = new C52309PkO(strA0b, th9);
                                c52309PkO2.isCodecInitError = false;
                                c52309PkO2.videoResizeStatus = qor;
                                throw c52309PkO2;
                            } catch (Throwable th10) {
                                try {
                                    throw th10;
                                } catch (Throwable th11) {
                                    th = th11;
                                    i = -1064713623;
                                    C02M.A00(i);
                                    throw th;
                                }
                            }
                        }
                    }
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    C02M.A05("resizeVideoOnCurrentThread", 302262867);
                    synchronized (qxt) {
                        try {
                            qxt.A00 = new RAX((QEY) C273418w.A0D(qxt.A06));
                        } catch (Throwable th12) {
                            throw th12;
                        }
                    }
                    QOR qor2 = new QOR();
                    try {
                        if (qxt.A03.A0A()) {
                            throw C18N.A0k();
                        }
                        File file3 = ql5.A09;
                        if (file3.exists()) {
                            uriFromFile = Uri.fromFile(file3);
                            if (uriFromFile == null || (string = uriFromFile.toString()) == null) {
                            }
                            if (file3.exists()) {
                                file3.length();
                            }
                            str = videoConversionConfiguration.A04;
                            if (str != null) {
                                throw AnonymousClass001.A0O();
                            }
                            Uri uriA04 = AbstractC1277960g.A00(fbUserSession) ? C0C4.A04(str) : C0C4.A04(str);
                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                            if (uriA04 == null) {
                                try {
                                    if (!file3.exists()) {
                                        throw AbstractC10760Rg.A04("Input file does not exist: ", file3.getPath());
                                    }
                                } catch (Throwable th13) {
                                    throw th13;
                                }
                            } else {
                                uriFromFile = uriA04;
                            }
                            C2DT c2dt = (C2DT) C272118f.A01(32785);
                            if (uriFromFile == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C2F8 c2f8A01 = C2F8.A01(uriFromFile);
                            C112745Qc c112745Qc = new C112745Qc();
                            c112745Qc.A02 = true;
                            c2f8A01.A04 = new C82713sZ(c112745Qc);
                            C4AG c4agA09 = c2dt.A09(c2f8A01.A04(), QXT.A0D);
                            try {
                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                Object objA00 = AbstractC40378JBv.A00(c4agA09, timeUnit, -1L);
                                if (objA00 == null) {
                                    throw AnonymousClass001.A0O();
                                }
                                C2D2 c2d2 = (C2D2) objA00;
                                try {
                                    Object objA09 = c2d2.A09();
                                    C24750yX.A0K(objA09, AbstractC36434HSp.A00(367));
                                    Bitmap bitmap = ((C2D5) objA09).A04;
                                    C24750yX.A0C(bitmap);
                                    Matrix matrixA0T2 = AbstractC36435HSq.A0T();
                                    matrixA0T2.postScale(1.0f, -1.0f);
                                    C2D2 c2d2A00 = C4KU.A00(bitmap, matrixA0T2, (C4KU) C272118f.A01(32821), 0, 0, bitmap.getWidth(), bitmap.getHeight(), true);
                                    c2d2.close();
                                    if (c4agA09 != null) {
                                        c4agA09.AGF();
                                    }
                                    Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A00);
                                    int i9 = videoConversionConfiguration.A01;
                                    int i10 = videoConversionConfiguration.A02;
                                    long j6 = 0;
                                    C24750yX.A0G(bitmapA0C, 1);
                                    int width = bitmapA0C.getWidth();
                                    int height = bitmapA0C.getHeight();
                                    long j7 = i9;
                                    long micros = timeUnit.toMicros(j7);
                                    long seconds = timeUnit.toSeconds(j7) * i10;
                                    EFY efy = new EFY(null, null, null, null, null, null, null, null, null, width, height, 0, -1, -1, j7, -1L);
                                    C0M4 c0m4 = qxt.A07.A00;
                                    NCH nch = (NCH) c0m4.get();
                                    int i11 = efy.A0C;
                                    int i12 = efy.A0A;
                                    RectF rectF = ql5.A04;
                                    float f = ql5.A00;
                                    boolean z10 = ql5.A0F;
                                    AbstractC50878OgF abstractC50878OgF = ql5.A07;
                                    int i13 = abstractC50878OgF.A01().A03;
                                    abstractC50878OgF.A01();
                                    NCH.A00(nch).markerAnnotate(53673985, "video_width_meta_data", i11);
                                    NCH.A00(nch).markerAnnotate(53673985, "video_height_meta_data", i12);
                                    NCH.A00(nch).markerAnnotate(53673985, "video_rotation_angle_meta_data", 0);
                                    double d2 = f;
                                    NCH.A00(nch).markerAnnotate(53673985, "output_aspect_ratio", d2);
                                    NCH.A00(nch).markerAnnotate(53673985, "crop_rect", rectF.toString());
                                    NCH.A00(nch).markerAnnotate(53673985, "output_aspect_ratio", d2);
                                    NCH.A00(nch).markerAnnotate(53673985, "rotate_video_before_rendering", z10);
                                    NCH.A00(nch).markerAnnotate(53673985, "longest_dimension", i13);
                                    NCH.A00(nch).markerAnnotate(53673985, "should_expand_to_longest_dimension", false);
                                    C50932OhE c50932OhEA022 = abstractC50878OgF.A02(rectF, efy, ql5.A08, ql5.A0B, f, ql5.A02, z10);
                                    int i14 = c50932OhEA022.A0D;
                                    int i15 = c50932OhEA022.A0B;
                                    if (i11 == 1080) {
                                        if (i12 == 1920 && i14 == 1088) {
                                            i3 = 1080;
                                            i4 = 1920;
                                            if (i15 != 1936) {
                                                i3 = i14;
                                                i4 = i15;
                                            }
                                            C50932OhE c50932OhE = new C50932OhE(bitmapA0C, c50932OhEA022.A0G, c50932OhEA022.A0H, c50932OhEA022.A01, c50932OhEA022.A02, c50932OhEA022.A0A, c50932OhEA022.A08, c50932OhEA022.A09, i3, i4, c50932OhEA022.A0C, c50932OhEA022.A07, c50932OhEA022.A04, c50932OhEA022.A00, c50932OhEA022.A05, c50932OhEA022.A06, c50932OhEA022.A0E, c50932OhEA022.A0J, c50932OhEA022.A0K);
                                            NCH nch2 = (NCH) c0m4.get();
                                            int i16 = c50932OhE.A0D;
                                            int i17 = c50932OhE.A0B;
                                            boolean z11 = c50932OhE.A0J;
                                            NCH.A00(nch2).markerAnnotate(53673985, "image_output_width", i16);
                                            NCH.A00(nch2).markerAnnotate(53673985, "image_output_height", i17);
                                            NCH.A00(nch2).markerAnnotate(53673985, "is_output_aspect_ratio_modified", z11);
                                            Object obj3 = qxt.A09.A00.get();
                                            C24750yX.A0F(obj3);
                                            interfaceC56013RuJ = (InterfaceC56013RuJ) obj3;
                                            System.gc();
                                            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                            if (mobileConfigUnsafeContext.Ac4(36311332852861972L)) {
                                            }
                                            if (interfaceC56013RuJ != null) {
                                            }
                                            File file4 = ql5.A0A;
                                            qxt.A00.AHW(AbstractC50863Ofy.A0s(file4));
                                            C0M4 c0m42 = qxt.A08.A00;
                                            C53443QHp c53443QHp2 = (C53443QHp) c0m42.get();
                                            AnonymousClass001.A1B(string, C273418w.A00(c53443QHp2.A00), c53443QHp2.A01);
                                            j = ql5.A03 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                            j2 = ql5.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                            N0D n0d2 = ql5.A06;
                                            qxt.A01 = false;
                                            file4.length();
                                            if (j < 0) {
                                            }
                                            if (j2 < 0) {
                                            }
                                            if (j2 <= j) {
                                            }
                                        } else {
                                            i3 = i14;
                                            i4 = i15;
                                            C50932OhE c50932OhE2 = new C50932OhE(bitmapA0C, c50932OhEA022.A0G, c50932OhEA022.A0H, c50932OhEA022.A01, c50932OhEA022.A02, c50932OhEA022.A0A, c50932OhEA022.A08, c50932OhEA022.A09, i3, i4, c50932OhEA022.A0C, c50932OhEA022.A07, c50932OhEA022.A04, c50932OhEA022.A00, c50932OhEA022.A05, c50932OhEA022.A06, c50932OhEA022.A0E, c50932OhEA022.A0J, c50932OhEA022.A0K);
                                            NCH nch22 = (NCH) c0m4.get();
                                            int i162 = c50932OhE2.A0D;
                                            int i172 = c50932OhE2.A0B;
                                            boolean z112 = c50932OhE2.A0J;
                                            NCH.A00(nch22).markerAnnotate(53673985, "image_output_width", i162);
                                            NCH.A00(nch22).markerAnnotate(53673985, "image_output_height", i172);
                                            NCH.A00(nch22).markerAnnotate(53673985, "is_output_aspect_ratio_modified", z112);
                                            Object obj32 = qxt.A09.A00.get();
                                            C24750yX.A0F(obj32);
                                            interfaceC56013RuJ = (InterfaceC56013RuJ) obj32;
                                            System.gc();
                                            mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                            if (mobileConfigUnsafeContext.Ac4(36311332852861972L)) {
                                                long jAxI2 = mobileConfigUnsafeContext.AxI(36592807829701717L) * 1000;
                                                C0M4 c0m43 = qxt.A05.A00;
                                                FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m43.get();
                                                C28051Cd c28051Cd2 = QXT.A0E;
                                                long jAxM2 = fbSharedPreferences.AxM(c28051Cd2, 0L);
                                                long jNow2 = qxt.A04.now();
                                                if (jNow2 - jAxM2 >= jAxI2) {
                                                    System.gc();
                                                    C48c c48cA0U = C18P.A0U(c0m43);
                                                    c48cA0U.CkB(c28051Cd2, jNow2);
                                                    c48cA0U.commit();
                                                }
                                            }
                                            if (interfaceC56013RuJ != null) {
                                                try {
                                                    Integer[] numArrA00 = C0RG.A00(3);
                                                    int length = numArrA00.length;
                                                    int i18 = 0;
                                                    while (i18 < length) {
                                                        Integer num = numArrA00[i18];
                                                        try {
                                                            String strA00 = A00(num);
                                                            if ("high".equalsIgnoreCase(strA00)) {
                                                                i5 = 8;
                                                            } else if ("main".equalsIgnoreCase(strA00)) {
                                                                i5 = 2;
                                                            } else {
                                                                videoTranscodeProfileLevelParams = null;
                                                                c50932OhE2.A01 = videoTranscodeProfileLevelParams;
                                                                if (videoTranscodeProfileLevelParams != null && !"baseline".equalsIgnoreCase(A00(num))) {
                                                                    int i19 = c50932OhE2.A04;
                                                                    c50932OhE2.A00 = Math.min(Math.max((int) (i19 * 0.8d), 655000), i19);
                                                                }
                                                                interfaceC56013RuJ.Cil(c50932OhE2);
                                                                MediaFormat mediaFormat3 = new MediaFormat();
                                                                mediaFormat3.setString("mime", Q8A.A00(C0RG.A03));
                                                                mediaFormat3.setInteger(Property.ICON_TEXT_FIT_WIDTH, i11);
                                                                mediaFormat3.setInteger(Property.ICON_TEXT_FIT_HEIGHT, i12);
                                                                interfaceC56013RuJ.Cii(mediaFormat3);
                                                                interfaceC56013RuJ.Am5();
                                                                interfaceC56013RuJ.Aiu();
                                                            }
                                                            videoTranscodeProfileLevelParams = new VideoTranscodeProfileLevelParams();
                                                            videoTranscodeProfileLevelParams.A01 = i5;
                                                            videoTranscodeProfileLevelParams.A00 = 256;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            c50932OhE2.A01 = videoTranscodeProfileLevelParams;
                                                            if (videoTranscodeProfileLevelParams != null) {
                                                                int i192 = c50932OhE2.A04;
                                                                c50932OhE2.A00 = Math.min(Math.max((int) (i192 * 0.8d), 655000), i192);
                                                            }
                                                            interfaceC56013RuJ.Cil(c50932OhE2);
                                                            MediaFormat mediaFormat32 = new MediaFormat();
                                                            mediaFormat32.setString("mime", Q8A.A00(C0RG.A03));
                                                            mediaFormat32.setInteger(Property.ICON_TEXT_FIT_WIDTH, i11);
                                                            mediaFormat32.setInteger(Property.ICON_TEXT_FIT_HEIGHT, i12);
                                                            interfaceC56013RuJ.Cii(mediaFormat32);
                                                            interfaceC56013RuJ.Am5();
                                                            interfaceC56013RuJ.Aiu();
                                                        } finally {
                                                            if (!zEqualsIgnoreCase) {
                                                            }
                                                        }
                                                    }
                                                    MediaFormat mediaFormat322 = new MediaFormat();
                                                    mediaFormat322.setString("mime", Q8A.A00(C0RG.A03));
                                                    mediaFormat322.setInteger(Property.ICON_TEXT_FIT_WIDTH, i11);
                                                    mediaFormat322.setInteger(Property.ICON_TEXT_FIT_HEIGHT, i12);
                                                    interfaceC56013RuJ.Cii(mediaFormat322);
                                                    interfaceC56013RuJ.Am5();
                                                    interfaceC56013RuJ.Aiu();
                                                } catch (Throwable th14) {
                                                    try {
                                                        throw th14;
                                                    } catch (Throwable th15) {
                                                        th = th15;
                                                        interfaceC56013RuJ.release();
                                                        c2d2A00.close();
                                                        throw th;
                                                    }
                                                }
                                            }
                                            try {
                                                File file42 = ql5.A0A;
                                                qxt.A00.AHW(AbstractC50863Ofy.A0s(file42));
                                                C0M4 c0m422 = qxt.A08.A00;
                                                C53443QHp c53443QHp22 = (C53443QHp) c0m422.get();
                                                AnonymousClass001.A1B(string, C273418w.A00(c53443QHp22.A00), c53443QHp22.A01);
                                                j = ql5.A03 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                j2 = ql5.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                                N0D n0d22 = ql5.A06;
                                                qxt.A01 = false;
                                                file42.length();
                                                if (j < 0) {
                                                    j = 0;
                                                }
                                                try {
                                                    if (j2 < 0) {
                                                        try {
                                                            j2 = efy.A0D * 1000;
                                                        } catch (Exception e7) {
                                                            e7.getMessage();
                                                            Throwable cause3 = e7.getCause();
                                                            if (cause3 != null) {
                                                                cause3.getMessage();
                                                            }
                                                            Log.getStackTraceString(e7);
                                                            throw e7;
                                                        }
                                                    }
                                                    if (j2 <= j) {
                                                        throw new C52298PkC("EndTime is less than or equal to the start time for this segment.");
                                                    }
                                                    qxt.A0C = true;
                                                    qor2.A05 = 0L;
                                                    qor2.A04 = 0L;
                                                    long j8 = j2 - j;
                                                    qxt.A0B = 0L;
                                                    qxt.A0A = 0.0d;
                                                    boolean z12 = false;
                                                    boolean zBc72 = false;
                                                    boolean z13 = false;
                                                    while (true) {
                                                        if (!z12 && (c54538R9zANl = interfaceC56013RuJ.ANl(250L)) != null) {
                                                            int i20 = j6 <= seconds ? i11 * i12 * 4 : -1;
                                                            long j9 = j6 > seconds ? -1L : (micros * j6) / seconds;
                                                            if (i20 <= 0 || j9 > j2) {
                                                                c54538R9zANl.A00(0, 0L, 4);
                                                                interfaceC56013RuJ.CkU(c54538R9zANl);
                                                                z12 = true;
                                                            } else {
                                                                c54538R9zANl.A00(i20, j9 - j, 0);
                                                                interfaceC56013RuJ.CkU(c54538R9zANl);
                                                                if (j6 <= seconds) {
                                                                    j6++;
                                                                }
                                                                if (qxt.A0C) {
                                                                    qxt.A0C = false;
                                                                }
                                                                z12 = false;
                                                            }
                                                        }
                                                        if (zBc72) {
                                                            zBc72 = true;
                                                        } else {
                                                            interfaceC56013RuJ.DFV(fbUserSession, 250L);
                                                            zBc72 = interfaceC56013RuJ.Bc7();
                                                        }
                                                        if (!z13) {
                                                            z13 = false;
                                                            for (C54538R9z c54538R9zANn = interfaceC56013RuJ.ANn(250L); c54538R9zANn != null; c54538R9zANn = interfaceC56013RuJ.ANn(250L)) {
                                                                if (c54538R9zANn.A02 >= 0) {
                                                                    if ((c54538R9zANn.AcZ().flags & 4) != 0) {
                                                                        z13 = true;
                                                                        interfaceC56013RuJ.Cmv(c54538R9zANn);
                                                                        if (z13) {
                                                                        }
                                                                    } else {
                                                                        if (c54538R9zANn.AcZ().presentationTimeUs <= qor2.A01 && !qor2.A06) {
                                                                            qor2.A06 = true;
                                                                            c54538R9zANn.AcZ();
                                                                        }
                                                                        c54538R9zANn.AcZ();
                                                                        try {
                                                                            qxt.A00.DMg(c54538R9zANn);
                                                                        } catch (Exception e8) {
                                                                            qor2.A04++;
                                                                            AbstractC19000nL.A04("PhotoToVideoOperation", "Error writing video sample data: %s", e8.getMessage());
                                                                        }
                                                                        qor2.A01 = c54538R9zANn.AcZ().presentationTimeUs;
                                                                        qor2.A05++;
                                                                        long jNow3 = qxt.A04.now();
                                                                        if (n0d22 != null && jNow3 - qxt.A0B >= 1000) {
                                                                            qxt.A0B = jNow3;
                                                                            double d3 = c54538R9zANn.AcZ().presentationTimeUs / j8;
                                                                            double d4 = d3 - qxt.A0A;
                                                                            if (d4 >= 0.0d) {
                                                                                qxt.A0A = d3;
                                                                                n0d22.A00(1.0d * d4);
                                                                            }
                                                                        }
                                                                    }
                                                                } else if (c54538R9zANn.A00) {
                                                                    qxt.A00.D6N(interfaceC56013RuJ.B3l());
                                                                    qxt.A00.D2I(interfaceC56013RuJ.B3s());
                                                                    qxt.A00.start();
                                                                    qxt.A01 = true;
                                                                }
                                                                z13 = false;
                                                                interfaceC56013RuJ.Cmv(c54538R9zANn);
                                                                if (z13) {
                                                                }
                                                            }
                                                        }
                                                        if (z12 && zBc72 && z13) {
                                                            interfaceC56013RuJ.AUb();
                                                            double d5 = 1.0d - qxt.A0A;
                                                            if (d5 >= 0.0d && n0d22 != null) {
                                                                n0d22.A00(d5 * 1.0d);
                                                            }
                                                            interfaceC56013RuJ.release();
                                                            c2d2A00.close();
                                                            if (!file42.exists()) {
                                                                C52309PkO c52309PkO3 = new C52309PkO("No output file created");
                                                                c52309PkO3.isCodecInitError = false;
                                                                c52309PkO3.videoResizeStatus = qor2;
                                                                throw c52309PkO3;
                                                            }
                                                            file42.length();
                                                            c0m422.get();
                                                            c52470Pnu = new C52470Pnu();
                                                            c52470Pnu.A01 = file42;
                                                            c52470Pnu.A00 = qor2;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            i2 = 720100310;
                                                        }
                                                    }
                                                } finally {
                                                    if (qxt.A01) {
                                                        qxt.A00.stop();
                                                    }
                                                }
                                            } catch (Throwable th16) {
                                                th = th16;
                                                interfaceC56013RuJ.release();
                                                c2d2A00.close();
                                                throw th;
                                            }
                                        }
                                    } else if (i11 == 1920 && i12 == 1080 && i14 == 1936) {
                                        i3 = 1920;
                                        i4 = 1080;
                                        if (i15 != 1088) {
                                        }
                                        C50932OhE c50932OhE22 = new C50932OhE(bitmapA0C, c50932OhEA022.A0G, c50932OhEA022.A0H, c50932OhEA022.A01, c50932OhEA022.A02, c50932OhEA022.A0A, c50932OhEA022.A08, c50932OhEA022.A09, i3, i4, c50932OhEA022.A0C, c50932OhEA022.A07, c50932OhEA022.A04, c50932OhEA022.A00, c50932OhEA022.A05, c50932OhEA022.A06, c50932OhEA022.A0E, c50932OhEA022.A0J, c50932OhEA022.A0K);
                                        NCH nch222 = (NCH) c0m4.get();
                                        int i1622 = c50932OhE22.A0D;
                                        int i1722 = c50932OhE22.A0B;
                                        boolean z1122 = c50932OhE22.A0J;
                                        NCH.A00(nch222).markerAnnotate(53673985, "image_output_width", i1622);
                                        NCH.A00(nch222).markerAnnotate(53673985, "image_output_height", i1722);
                                        NCH.A00(nch222).markerAnnotate(53673985, "is_output_aspect_ratio_modified", z1122);
                                        Object obj322 = qxt.A09.A00.get();
                                        C24750yX.A0F(obj322);
                                        interfaceC56013RuJ = (InterfaceC56013RuJ) obj322;
                                        System.gc();
                                        mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
                                        if (mobileConfigUnsafeContext.Ac4(36311332852861972L)) {
                                        }
                                        if (interfaceC56013RuJ != null) {
                                        }
                                        File file422 = ql5.A0A;
                                        qxt.A00.AHW(AbstractC50863Ofy.A0s(file422));
                                        C0M4 c0m4222 = qxt.A08.A00;
                                        C53443QHp c53443QHp222 = (C53443QHp) c0m4222.get();
                                        AnonymousClass001.A1B(string, C273418w.A00(c53443QHp222.A00), c53443QHp222.A01);
                                        j = ql5.A03 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                        j2 = ql5.A01 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                                        N0D n0d222 = ql5.A06;
                                        qxt.A01 = false;
                                        file422.length();
                                        if (j < 0) {
                                        }
                                        if (j2 < 0) {
                                        }
                                        if (j2 <= j) {
                                        }
                                    }
                                    C02M.A00(i2);
                                    return c52470Pnu;
                                } catch (Throwable th17) {
                                    th = th17;
                                    if (c2d2 != null) {
                                        c2d2.close();
                                    }
                                    if (c4agA09 == null) {
                                        throw th;
                                    }
                                    c4agA09.AGF();
                                    throw th;
                                }
                            } catch (Throwable th18) {
                                th = th18;
                            }
                        } else {
                            uriFromFile = null;
                        }
                        string = "";
                        if (file3.exists()) {
                        }
                        str = videoConversionConfiguration.A04;
                        if (str != null) {
                        }
                    } catch (Throwable th19) {
                        try {
                            qxt.A02.softReport("PhotoToVideoOperation_Exception", th19);
                            ql5.A0A.delete();
                            Throwables.throwIfInstanceOf(th19, C52309PkO.class);
                            String strA0b2 = AbstractC93764aE.A0b("Failed to resize video (", th19.getMessage());
                            C24750yX.A0G(strA0b2, 1);
                            C52309PkO c52309PkO4 = new C52309PkO(strA0b2, th19);
                            c52309PkO4.isCodecInitError = false;
                            c52309PkO4.videoResizeStatus = qor2;
                            throw c52309PkO4;
                        } catch (Throwable th20) {
                            try {
                                throw th20;
                            } catch (Throwable th21) {
                                th = th21;
                                i = -2096926964;
                                C02M.A00(i);
                                throw th;
                            }
                        }
                    }
                } finally {
                }
                break;
            case 16:
                try {
                    InterfaceC56028RuZ interfaceC56028RuZ = (InterfaceC56028RuZ) ((Future) this.A00).get();
                    if (interfaceC56028RuZ == null) {
                        return null;
                    }
                    interfaceC56028RuZ.release();
                    return null;
                } catch (Throwable th22) {
                    AbstractC93734aB.A1I(((C54033Qme) this.A01).A0D, th22, 7);
                    return null;
                }
            case 17:
                try {
                    C54557RAs.A04((QGK) this.A00, (C54557RAs) this.A01);
                    return null;
                } finally {
                }
            case 18:
                InterfaceC56028RuZ interfaceC56028RuZ2 = (InterfaceC56028RuZ) ((Future) this.A00).get();
                try {
                    C54094Qom.A0F("scheduleReleaseDemuxDecodeWrapper: demuxDecodeWrapper.release", new Object[0]);
                    interfaceC56028RuZ2.release();
                    return null;
                } catch (Throwable th23) {
                    C54094Qom.A0F("scheduleReleaseDemuxDecodeWrapper: Throwable=%s", th23);
                    throw new C52313PkT("async release failed", th23);
                }
            default:
                EglBase$Context eglBase$Context = (EglBase$Context) this.A00;
                int[] iArr = (int[]) this.A01;
                if (eglBase$Context == null) {
                    eGLContext = null;
                } else {
                    if (eglBase$Context instanceof C55139Rau) {
                        return new C55141Raw(((C55139Rau) eglBase$Context).A00, iArr);
                    }
                    if (!(eglBase$Context instanceof C55140Rav)) {
                        throw AnonymousClass001.A0L("Unrecognized Context");
                    }
                    eGLContext = ((C55140Rav) eglBase$Context).A02;
                }
                return new C55142Rax(eGLContext, iArr);
        }
        AbstractC54007Qlg.A00(25, !AbstractC57752iI.A00(obj, c53768Qag.A04) ? 1 : 0, null);
        throw th;
    }
}
