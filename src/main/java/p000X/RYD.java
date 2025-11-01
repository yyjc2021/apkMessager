package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Movie;
import android.graphics.Point;
import android.hardware.Camera;
import android.hardware.camera2.CameraAccessException;
import android.net.Uri;
import android.opengl.GLES20;
import android.opengl.GLException;
import android.util.Pair;
import android.widget.Toast;
import com.facebook.smartcapture.logging.IdCaptureButton;
import com.facebook.smartcapture.logging.SmartCaptureLogger;
import com.facebook.smartcapture.view.IdCaptureBaseActivity;
import com.facebook.wearable.common.comms.rtc.hera.video.core.YuvConverter;
import com.google.common.p123io.Closeables;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import org.webrtc.JavaI420Buffer;
import org.webrtc.JniCommon;
import org.webrtc.Logging;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RYD implements Callable {

    /* renamed from: $t */
    public final int f3225$t;
    public final Object A00;

    public RYD(R8H r8h, int i) {
        this.f3225$t = i;
        this.A00 = r8h;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0842: IF  (r6 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:806:0x0847, block:B:804:0x0842 */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0294 A[Catch: Exception -> 0x0298, TRY_LEAVE, TryCatch #23 {Exception -> 0x0298, blocks: (B:552:0x028f, B:554:0x0294), top: B:844:0x028f }] */
    /* JADX WARN: Removed duplicated region for block: B:560:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:807:0x0849 A[Catch: Exception -> 0x084d, TRY_LEAVE, TryCatch #19 {Exception -> 0x084d, blocks: (B:805:0x0844, B:807:0x0849), top: B:838:0x0844 }] */
    /* JADX WARN: Removed duplicated region for block: B:844:0x028f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:870:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:889:? A[RETURN, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws Exception {
        C54055QnF c54055QnF;
        String str;
        String str2;
        Object obj;
        InterfaceC55939Rsq interfaceC55939Rsq;
        Point[] pointArr;
        InterfaceC55541RkA interfaceC55541RkA;
        C52454Pne c52454Pne;
        int i;
        InputStream inputStreamOpenInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        List list;
        boolean zA1b;
        try {
        } catch (Exception unused) {
            c54055QnF = (C54055QnF) this.A00;
            c54055QnF.A0A.A01.A01();
        }
        switch (this.f3225$t) {
            case 0:
                RJZ rjz = (RJZ) this.A00;
                synchronized (rjz) {
                    if (rjz.A03 != null) {
                        while (rjz.A02 > rjz.A01) {
                            rjz.A07((String) AbstractC50864Ofz.A0x(AnonymousClass001.A10(rjz.A0A)));
                        }
                        if (RJZ.A06(rjz)) {
                            RJZ.A01(rjz);
                            rjz.A00 = 0;
                        }
                    }
                }
                return null;
            case 1:
                return ((Function0) this.A00).invoke();
            case 2:
                return Boolean.valueOf(((R4I) this.A00).Bch());
            case 3:
                C54003QlR c54003QlR = (C54003QlR) this.A00;
                C50899Ogd c50899Ogd = c54003QlR.A0G;
                c50899Ogd.A01("acp_start");
                C273418w.A07(c54003QlR.A09).A00();
                c54003QlR.A05();
                String path = c54003QlR.A05().getPath();
                if (path == null) {
                    throw AnonymousClass001.A0O();
                }
                FileInputStream fileInputStream = new FileInputStream(AnonymousClass001.A0G(path));
                try {
                    try {
                        InterfaceC56007RuB interfaceC56007RuB = c54003QlR.A02;
                        C24750yX.A0F(interfaceC56007RuB);
                        FileDescriptor fd = fileInputStream.getFD();
                        C24750yX.A0C(fd);
                        interfaceC56007RuB.CyF(fd);
                        InterfaceC56007RuB interfaceC56007RuB2 = c54003QlR.A02;
                        if ((interfaceC56007RuB2 instanceof R5H) || (interfaceC56007RuB2 instanceof R96)) {
                            C24750yX.A0F(interfaceC56007RuB2);
                            interfaceC56007RuB2.D5y(c54003QlR.A05());
                        }
                        InterfaceC56007RuB interfaceC56007RuB3 = c54003QlR.A02;
                        C24750yX.A0F(interfaceC56007RuB3);
                        interfaceC56007RuB3.CiR();
                        c54003QlR.A07 = true;
                    } catch (IOException e) {
                        c50899Ogd.A04("acp_prepare_io_error", e.toString());
                        c50899Ogd.A01("acp_prepare_io_error");
                        C54003QlR.A00(c54003QlR);
                        c50899Ogd.A01("vmplayback_fail");
                        c50899Ogd.A00();
                        Closeables.A01(fileInputStream);
                        InterfaceC56007RuB interfaceC56007RuB4 = c54003QlR.A02;
                        C24750yX.A0F(interfaceC56007RuB4);
                        interfaceC56007RuB4.start();
                        return null;
                    } catch (IllegalArgumentException e2) {
                        c50899Ogd.A04("acp_prepare_arg_error", e2.toString());
                        c50899Ogd.A01("acp_prepare_arg_error");
                        C54003QlR.A00(c54003QlR);
                        c50899Ogd.A01("vmplayback_fail");
                        c50899Ogd.A00();
                        Closeables.A01(fileInputStream);
                        InterfaceC56007RuB interfaceC56007RuB42 = c54003QlR.A02;
                        C24750yX.A0F(interfaceC56007RuB42);
                        interfaceC56007RuB42.start();
                        return null;
                    }
                    Closeables.A01(fileInputStream);
                    InterfaceC56007RuB interfaceC56007RuB422 = c54003QlR.A02;
                    C24750yX.A0F(interfaceC56007RuB422);
                    interfaceC56007RuB422.start();
                    return null;
                } catch (Throwable th) {
                    Closeables.A01(fileInputStream);
                    throw th;
                }
            case 4:
                R8H r8h = (R8H) this.A00;
                if (!r8h.isConnected() || r8h.A0e) {
                    return null;
                }
                r8h.A09.A01();
                return null;
            case 5:
                R8H r8h2 = (R8H) this.A00;
                if (!r8h2.isConnected()) {
                    return null;
                }
                QRC qrc = r8h2.A0B;
                synchronized (qrc) {
                    zA1b = AbstractC165607oQ.A1b(qrc.A03.A00);
                }
                if (zA1b) {
                    return null;
                }
                Camera camera = r8h2.A0a;
                C06D.A02(camera);
                qrc.A01(camera);
                synchronized (qrc) {
                    qrc.A04.clear();
                }
                return null;
            case 6:
                R8H r8h3 = (R8H) this.A00;
                AbstractC54007Qlg.A00(15, r8h3.A00, null);
                try {
                    R8H.A0H(r8h3, "Cannot switch cameras.");
                    boolean zA1O = AnonymousClass001.A1O(r8h3.A00);
                    C53984QkP c53984QkP = r8h3.A08;
                    if (!(C53984QkP.A03(c53984QkP) ? zA1O ? C53984QkP.A05 : C53984QkP.A04 : AbstractC93754aD.A1U(C53984QkP.A00(c53984QkP, zA1O ? 1 : 0), -1))) {
                        throw new C55208RcW(AbstractC10760Rg.A0k("Cannot switch to ", zA1O ? "FRONT" : "BACK", ", camera is not present"));
                    }
                    R8H.A0F(r8h3, zA1O ? 1 : 0);
                    InterfaceC56101Rvr interfaceC56101Rvr = r8h3.A0I;
                    C06D.A02(interfaceC56101Rvr);
                    QPx qPx = r8h3.A0J;
                    C06D.A02(qPx);
                    C53689QWx c53689QWxA08 = R8H.A08(r8h3, interfaceC56101Rvr, qPx, r8h3.A01);
                    AbstractC54007Qlg.A00(17, zA1O ? 1 : 0, null);
                    return c53689QWxA08;
                } catch (Exception e3) {
                    AbstractC54007Qlg.A00(16, r8h3.A00, e3);
                    throw e3;
                }
            case 7:
                R8H r8h4 = (R8H) this.A00;
                obj = null;
                if (r8h4.isConnected()) {
                    r8h4.A0A.A00(true, r8h4.A0a);
                }
                return obj;
            case 8:
                R8H.A0A((R8H) this.A00);
                return null;
            case 9:
                R8H r8h5 = (R8H) this.A00;
                obj = null;
                if (r8h5.isConnected()) {
                    C53556QNw c53556QNw = r8h5.A0A;
                    QPK qpk = c53556QNw.A00;
                    if ((qpk.A00 & 4) != 4) {
                        qpk.A01.lock();
                        try {
                            boolean zA00 = qpk.A00();
                            ReentrantLock reentrantLock = qpk.A01;
                            reentrantLock.lock();
                            try {
                                if (!qpk.A01()) {
                                    reentrantLock.lock();
                                    boolean zA1P = AnonymousClass001.A1P(qpk.A00 & 4, 4);
                                    reentrantLock.unlock();
                                    if (!zA1P) {
                                        qpk.A00 = (qpk.A00 | 4) & (-2);
                                    }
                                }
                                reentrantLock.unlock();
                                if (zA00) {
                                    AbstractC54007Qlg.A00(18, 0, null);
                                    AbstractC54007Qlg.A00 = -1;
                                    if (c53556QNw.A03 != null) {
                                        c53556QNw.A03.A00();
                                    }
                                    C8F9 c8f9 = c53556QNw.A01;
                                    if (!c8f9.A00.isEmpty()) {
                                        C53958Qju.A00(new RR3(c53556QNw, c8f9.A00));
                                    }
                                }
                                return null;
                            } catch (Throwable th2) {
                                throw th2;
                            } finally {
                                reentrantLock.unlock();
                            }
                        } catch (Throwable th3) {
                            ReentrantLock reentrantLock2 = qpk.A01;
                            throw th3;
                        }
                    }
                }
                return obj;
            case 10:
                C53984QkP.A02();
                return null;
            case 11:
                QpY qpY = (QpY) this.A00;
                qpY.A00(qpY.A02);
                return null;
            case 12:
                R8G.A02((R8G) this.A00);
                return null;
            case 13:
                R8G r8g = (R8G) this.A00;
                if (!r8g.isConnected()) {
                    throw new C55179Rbs("Can not update preview display rotation");
                }
                R8G.A04(r8g);
                if (r8g.A0o != null) {
                    InterfaceC56020RuQ interfaceC56020RuQ = r8g.A0o;
                    int i2 = r8g.A03;
                    if (i2 == 1) {
                        i = 90;
                    } else if (i2 != 2) {
                        i = 270;
                        if (i2 != 3) {
                            i = 0;
                        }
                    } else {
                        i = 180;
                    }
                    interfaceC56020RuQ.Bsv(i);
                }
                return C53689QWx.A00(r8g);
            case 14:
                C54055QnF c54055QnF2 = ((R8G) this.A00).A0V;
                C52849PuT c52849PuT = c54055QnF2.A06;
                c52849PuT.A01("Can only check if is retrieving preview frames from the Optic thread");
                c52849PuT.A01("Can only check if the prepared on the Optic thread");
                if (!c52849PuT.A01 || !c54055QnF2.A0T) {
                    try {
                        c54055QnF2.A0B(true, false);
                    } catch (CameraAccessException | IllegalArgumentException unused2) {
                    } catch (Exception e4) {
                        throw new C55160RbY(AbstractC10760Rg.A1C("Could not start preview: ", e4));
                    }
                }
                return null;
            case 15:
                ((QFU) this.A00).A00.A0W.A01("camera_closed");
                return null;
            case 16:
                R8G r8g2 = (R8G) this.A00;
                AbstractC54007Qlg.A00(15, r8g2.A00, null);
                try {
                    try {
                        if (r8g2.A0l == null) {
                            throw new C55160RbY("Cannot switch camera, no cameras open.");
                        }
                        boolean zA1O2 = AnonymousClass001.A1O(r8g2.A00);
                        Qm7 qm7 = r8g2.A0T;
                        if (!qm7.A08(zA1O2 ? 0 : 1)) {
                            throw new C55208RcW(AbstractC10760Rg.A0k("Cannot switch to ", zA1O2 ? "FRONT" : "BACK", ", camera is not present"));
                        }
                        r8g2.A0u = true;
                        String strA07 = qm7.A07(zA1O2 ? 1 : 0);
                        R8G.A06(r8g2, strA07);
                        r8g2.A0B(strA07);
                        R8G.A03(r8g2);
                        R8G.A05(r8g2, null, strA07, false);
                        C53689QWx c53689QWx = new C53689QWx(r8g2.Ae1(), null, r8g2.BDS(), r8g2.A00, false);
                        AbstractC54007Qlg.A00(17, zA1O2 ? 1 : 0, null);
                        r8g2.A0u = false;
                        return c53689QWx;
                    } catch (Exception e5) {
                        AbstractC54007Qlg.A00(16, r8g2.A00, e5);
                        throw e5;
                    }
                } catch (Throwable th4) {
                    r8g2.A0u = false;
                    throw th4;
                }
            case 17:
                R8G r8g3 = (R8G) this.A00;
                if (R8G.A09(r8g3)) {
                    return null;
                }
                C54055QnF c54055QnF3 = r8g3.A0V;
                if (!c54055QnF3.A0S) {
                    return null;
                }
                c54055QnF3.A0K.A07("restart_preview_on_background_thread", new CallableC55031RXt(c54055QnF3, 3, false, false));
                return null;
            case 18:
                Qm7.A03((Qm7) this.A00);
                return null;
            case 19:
                C54055QnF c54055QnF4 = ((C53390QFb) this.A00).A00;
                c54055QnF4.A06.A01("Method onCameraSessionActive must be called on Optic Thread.");
                c54055QnF4.A0K.A04("camera_session_active_on_camera_handler_thread", new CallableC51116OkM(new R8O(), c54055QnF4, 13));
                return null;
            case 20:
                C54055QnF c54055QnF5 = (C54055QnF) this.A00;
                if (!c54055QnF5.A0S) {
                    return null;
                }
                List list2 = c54055QnF5.A0L;
                if (list2.isEmpty() || (c52454Pne = (C52454Pne) list2.remove(0)) == null) {
                    return null;
                }
                c54055QnF5.A0K.A07("restart_preview_on_background_thread", new CallableC55031RXt(c54055QnF5, 3, c52454Pne.A01, c52454Pne.A00));
                return null;
            case 21:
                c54055QnF = (C54055QnF) this.A00;
                InterfaceC55937Rso interfaceC55937Rso = c54055QnF.A0B;
                if (interfaceC55937Rso != null) {
                    interfaceC55937Rso.A3b();
                } else {
                    c54055QnF.A0A.A01.A01();
                }
                return c54055QnF.A0A;
            case 22:
                c54055QnF = (C54055QnF) this.A00;
                InterfaceC55937Rso interfaceC55937Rso2 = c54055QnF.A0B;
                if (interfaceC55937Rso2 != null) {
                    interfaceC55937Rso2.close();
                    c54055QnF.A0B = null;
                } else {
                    c54055QnF.A0A.A01.A01();
                }
                return c54055QnF.A0A;
            case 23:
                R84.A00((R84) this.A00);
                return null;
            case 24:
                R85.A01((R85) this.A00);
                return null;
            case 25:
                QQD qqd = (QQD) this.A00;
                Context context = (Context) qqd.A08.get();
                if (context == null) {
                    return null;
                }
                try {
                    SmartCaptureLogger smartCaptureLogger = qqd.A05;
                    smartCaptureLogger.qplMarkerStart(33888866);
                    smartCaptureLogger.qplMarkerAnnotate(33888866, "event", "download");
                    String str3 = qqd.A06;
                    smartCaptureLogger.qplMarkerAnnotate(33888866, "tracker", str3);
                    Map mapB0u = qqd.A03.B0u(context);
                    smartCaptureLogger.qplMarkerEnd(33888866, true);
                    smartCaptureLogger.qplMarkerStart(33888866);
                    smartCaptureLogger.qplMarkerAnnotate(33888866, "event", "init");
                    smartCaptureLogger.qplMarkerAnnotate(33888866, "tracker", str3);
                    C24750yX.A0G(mapB0u, 3);
                    C53472QIw c53472QIw = new C53472QIw(context, mapB0u);
                    smartCaptureLogger.qplMarkerEnd(33888866, true);
                    synchronized (qqd) {
                        qqd.A0A = mapB0u;
                        qqd.A09 = c53472QIw;
                        qqd.A01.post(new RRF(qqd, C0RG.A0N));
                    }
                    return null;
                } catch (Exception e6) {
                    qqd.A05.qplMarkerEnd(33888866, false);
                    qqd.A02(e6);
                    return null;
                }
            case 26:
                P4f p4f = (P4f) this.A00;
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(p4f.A0V);
                p4f.A06 = bitmapDecodeFile;
                if (bitmapDecodeFile == null) {
                    WeakReference weakReference = ((AbstractC51818P4g) p4f).A00;
                    obj = null;
                    if (weakReference != null && (interfaceC55541RkA = (InterfaceC55541RkA) weakReference.get()) != null) {
                        IdCaptureBaseActivity idCaptureBaseActivity = (IdCaptureBaseActivity) interfaceC55541RkA;
                        Toast.makeText(idCaptureBaseActivity, 2132032631, 0).show();
                        idCaptureBaseActivity.setResult(0);
                        idCaptureBaseActivity.finish();
                        idCaptureBaseActivity.A2f().logButtonClick(IdCaptureButton.RETAKE_PHOTO);
                        return null;
                    }
                    return obj;
                }
                if (p4f.A0a != null && (interfaceC55939Rsq = ((P4h) p4f).A01) != null && interfaceC55939Rsq.BbJ() && (pointArr = p4f.A0a) != null) {
                    float fA00 = AbstractC54009Qli.A00(pointArr[0], pointArr[3]);
                    float fA002 = AbstractC54009Qli.A00(pointArr[0], pointArr[1]);
                    float fA003 = AbstractC54009Qli.A00(pointArr[1], pointArr[2]);
                    int iA00 = ((int) (fA002 + AbstractC54009Qli.A00(pointArr[2], pointArr[3]))) / 2;
                    int i3 = ((int) (fA00 + fA003)) / 2;
                    int length = pointArr.length;
                    int i4 = length * 2;
                    float[] fArr = new float[i4];
                    for (int i5 = 0; i5 < length; i5++) {
                        int i6 = i5 * 2;
                        Point point = pointArr[i5];
                        fArr[i6] = point.x;
                        fArr[i6 + 1] = point.y;
                    }
                    Matrix matrixA0T = AbstractC36435HSq.A0T();
                    float f = iA00;
                    float f2 = i3;
                    matrixA0T.setPolyToPoly(fArr, 0, new float[]{0.0f, 0.0f, f, 0.0f, f, f2, 0.0f, f2}, 0, i4 / 2);
                    Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iA00, i3, Bitmap.Config.ARGB_8888);
                    C24750yX.A0C(bitmapCreateBitmap);
                    AbstractC36435HSq.A0S(bitmapCreateBitmap).drawBitmap(bitmapDecodeFile, matrixA0T, null);
                    bitmapDecodeFile = bitmapCreateBitmap;
                }
                C37093HiQ c37093HiQ = new C37093HiQ(p4f.requireContext().getResources(), bitmapDecodeFile);
                c37093HiQ.A0A.setAntiAlias(true);
                c37093HiQ.invalidateSelf();
                c37093HiQ.A01(bitmapDecodeFile.getWidth() * 0.024f);
                return c37093HiQ;
            case 27:
                C54587RBw c54587RBw = (C54587RBw) this.A00;
                C54044Qmv c54044Qmv = c54587RBw.A09.A0C;
                if (c54044Qmv == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C53778Qax c53778QaxA07 = c54044Qmv.A07(PfR.A05, c54587RBw.A02);
                if (c53778QaxA07 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                OutputStream outputStream = null;
                File file = ((C52891PvD) AnonymousClass001.A0v(c53778QaxA07.A04).get(0)).A04.A01;
                AbstractC54086QoK.A08(file);
                Uri uriFromFile = Uri.fromFile(file);
                c54587RBw.A05 = uriFromFile;
                C53581QPn c53581QPn = c54587RBw.A07;
                Context context2 = c54587RBw.A04;
                if (uriFromFile == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C24750yX.A0G(context2, 0);
                try {
                    try {
                        inputStreamOpenInputStream = context2.getContentResolver().openInputStream(uriFromFile);
                    } catch (Exception e7) {
                        e = e7;
                        inputStreamOpenInputStream = null;
                    }
                    if (inputStreamOpenInputStream != null) {
                        try {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                        } catch (Exception e8) {
                            e = e8;
                            byteArrayOutputStream = null;
                            AbstractC19000nL.A04("AndroidGifLoader", "Failed to load animated image", e);
                            if (inputStreamOpenInputStream != null) {
                            }
                            if (byteArrayOutputStream != null) {
                            }
                            new Pair(null, null);
                            List list3 = c54587RBw.A0B;
                            list3.clear();
                            C53581QPn c53581QPn2 = c54587RBw.A07;
                            list = c53581QPn2.A03;
                            if (list == null) {
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            outputStream = null;
                            try {
                                inputStreamOpenInputStream.close();
                                if (outputStream != null) {
                                }
                            } catch (Exception e9) {
                                AbstractC50863Ofy.A1P(e9, "AndroidGifLoader", "Failed to close streams");
                                throw th;
                            }
                        }
                        try {
                            C54016Qlv c54016Qlv = new C54016Qlv();
                            c54016Qlv.A01 = inputStreamOpenInputStream;
                            c54016Qlv.A02 = byteArrayOutputStream;
                            c54016Qlv.A06 = new byte[256];
                            c54016Qlv.A03 = AnonymousClass001.A0t();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c54016Qlv.A04();
                            if (byteArrayOutputStream.size() > 0) {
                                inputStreamOpenInputStream.close();
                                inputStreamOpenInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                            }
                            if (inputStreamOpenInputStream instanceof FileInputStream) {
                                ((FileInputStream) inputStreamOpenInputStream).getChannel().position(0L);
                            } else {
                                inputStreamOpenInputStream.reset();
                            }
                            Movie movieDecodeStream = Movie.decodeStream(inputStreamOpenInputStream);
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            if (!c54016Qlv.A04) {
                                throw AnonymousClass001.A0P("getFrameCount called before extract");
                            }
                            List list4 = c54016Qlv.A03;
                            int size = list4.size();
                            int i7 = 0;
                            int i8 = 0;
                            while (i7 < size) {
                                if (!c54016Qlv.A04) {
                                    throw AnonymousClass001.A0P("getFrameDurationMs called before extract");
                                }
                                int i9 = i7 >= list4.size() ? 1 : ((int[]) list4.get(i7))[1];
                                i8 += i9;
                                int iWidth = movieDecodeStream.width();
                                int iHeight = movieDecodeStream.height();
                                C52600Pq7 c52600Pq7 = new C52600Pq7();
                                c52600Pq7.A02 = i8;
                                c52600Pq7.A00 = i9;
                                c52600Pq7.A03 = iWidth;
                                c52600Pq7.A01 = iHeight;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.add(c52600Pq7);
                                i7++;
                            }
                            c53581QPn.A01 = movieDecodeStream;
                            c53581QPn.A03 = arrayListA0t;
                            C2D2 c2d2A00 = c53581QPn.A00();
                            c53581QPn.A02 = c2d2A00;
                            new Pair(c2d2A00, arrayListA0t.size() > 1 ? Pdt.A02 : Pdt.A03);
                            try {
                                inputStreamOpenInputStream.close();
                                byteArrayOutputStream.close();
                            } catch (Exception e10) {
                                AbstractC50863Ofy.A1P(e10, "AndroidGifLoader", "Failed to close streams");
                            }
                        } catch (Exception e11) {
                            e = e11;
                            AbstractC19000nL.A04("AndroidGifLoader", "Failed to load animated image", e);
                            if (inputStreamOpenInputStream != null) {
                                try {
                                    inputStreamOpenInputStream.close();
                                } catch (Exception e12) {
                                    AbstractC50863Ofy.A1P(e12, "AndroidGifLoader", "Failed to close streams");
                                }
                            }
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            new Pair(null, null);
                            List list32 = c54587RBw.A0B;
                            list32.clear();
                            C53581QPn c53581QPn22 = c54587RBw.A07;
                            list = c53581QPn22.A03;
                            if (list == null) {
                            }
                        }
                    } else {
                        new Pair(null, null);
                    }
                    List list322 = c54587RBw.A0B;
                    list322.clear();
                    C53581QPn c53581QPn222 = c54587RBw.A07;
                    list = c53581QPn222.A03;
                    if (list == null) {
                        return null;
                    }
                    int size2 = list.size();
                    long jA04 = 0;
                    int i10 = 0;
                    while (i10 < size2) {
                        AbstractC50863Ofy.A1E(jA04, list322);
                        List list5 = c53581QPn222.A03;
                        jA04 += AbstractC22355AkG.A04((list5 == null || list5.size() <= i10) ? 0 : ((C52600Pq7) list5.get(i10)).A00);
                        i10++;
                    }
                    return null;
                } catch (Throwable th6) {
                    th = th6;
                    if (inputStreamOpenInputStream != null) {
                    }
                    if (outputStream != null) {
                        throw th;
                    }
                    outputStream.close();
                    throw th;
                }
            case 28:
                C55152RbI c55152RbI = (C55152RbI) this.A00;
                QK6 qk6 = c55152RbI.A01;
                try {
                    c55152RbI.getWidth();
                    c55152RbI.getHeight();
                    c55152RbI.retain();
                    int width = c55152RbI.getWidth();
                    int height = c55152RbI.getHeight();
                    int i11 = ((width + 7) / 8) * 8;
                    int i12 = (height + 1) / 2;
                    int i13 = height + i12;
                    final ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i11 * i13);
                    int i14 = i11 / 4;
                    Matrix matrixA0T2 = AbstractC36435HSq.A0T();
                    matrixA0T2.preTranslate(0.5f, 0.5f);
                    matrixA0T2.preScale(1.0f, -1.0f);
                    matrixA0T2.preTranslate(-0.5f, -0.5f);
                    C52782PtI c52782PtI = qk6.A01;
                    if (i14 <= 0 || i13 <= 0) {
                        throw AbstractC50864Ofz.A0p("Invalid size: ", "x", i14, i13);
                    }
                    if (i14 != c52782PtI.A04 || i13 != c52782PtI.A01) {
                        c52782PtI.A04 = i14;
                        c52782PtI.A01 = i13;
                        if (c52782PtI.A03 == 0) {
                            int iA02 = AbstractC50865Og0.A02(3553);
                            QB6.A00("generateTexture");
                            c52782PtI.A03 = iA02;
                        }
                        if (c52782PtI.A00 == 0) {
                            int[] iArr = new int[1];
                            GLES20.glGenFramebuffers(1, iArr, 0);
                            c52782PtI.A00 = iArr[0];
                        }
                        GLES20.glActiveTexture(33984);
                        GLES20.glBindTexture(3553, c52782PtI.A03);
                        int i15 = c52782PtI.A02;
                        GLES20.glTexImage2D(3553, 0, i15, i14, i13, 0, i15, 5121, null);
                        GLES20.glBindTexture(3553, 0);
                        QB6.A00("GlTextureFrameBuffer setSize");
                        GLES20.glBindFramebuffer(36160, c52782PtI.A00);
                        GLES20.glFramebufferTexture2D(36160, 36064, 3553, c52782PtI.A03, 0);
                        int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
                        if (iGlCheckFramebufferStatus != 36053) {
                            throw C18O.A0V("Framebuffer not complete, status: ", iGlCheckFramebufferStatus);
                        }
                        GLES20.glBindFramebuffer(36160, 0);
                    }
                    GLES20.glBindFramebuffer(36160, c52782PtI.A00);
                    QB6.A00("glBindFramebuffer");
                    C55145Rb1 c55145Rb1 = qk6.A04;
                    c55145Rb1.A01 = C55145Rb1.A06;
                    c55145Rb1.A00 = 1.0f;
                    C55146Rb5 c55146Rb5 = qk6.A00;
                    C53986QkR.A00(matrixA0T2, c55146Rb5, c55152RbI, width, height, 0, 0, i14, height);
                    c55145Rb1.A01 = C55145Rb1.A04;
                    c55145Rb1.A00 = 2.0f;
                    int i16 = i14 / 2;
                    C53986QkR.A00(matrixA0T2, c55146Rb5, c55152RbI, width, height, 0, height, i16, i12);
                    c55145Rb1.A01 = C55145Rb1.A05;
                    c55145Rb1.A00 = 2.0f;
                    C53986QkR.A00(matrixA0T2, c55146Rb5, c55152RbI, width, height, i16, height, i16, i12);
                    GLES20.glReadPixels(0, 0, c52782PtI.A04, c52782PtI.A01, 6408, 5121, byteBufferNativeAllocateByteBuffer);
                    QB6.A00("YuvConverter.convert");
                    GLES20.glBindFramebuffer(36160, 0);
                    int i17 = i11 * height;
                    int i18 = i11 / 2;
                    int i19 = i18 + i17;
                    byteBufferNativeAllocateByteBuffer.position(0);
                    ByteBuffer byteBufferA0y = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i17);
                    byteBufferNativeAllocateByteBuffer.position(i17);
                    int i20 = ((i12 - 1) * i11) + i18;
                    ByteBuffer byteBufferA0y2 = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i17 + i20);
                    byteBufferNativeAllocateByteBuffer.position(i19);
                    ByteBuffer byteBufferA0y3 = AbstractC50863Ofy.A0y(byteBufferNativeAllocateByteBuffer, i19 + i20);
                    c55152RbI.release();
                    return JavaI420Buffer.A01(new Runnable() { // from class: X.RP8
                        public static final String __redex_internal_original_name = "YuvConverter$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                            JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
                        }
                    }, byteBufferA0y, byteBufferA0y2, byteBufferA0y3, width, height, i11, i11, i11);
                } catch (C79543mn e13) {
                    e = e13;
                    str2 = "OOM exception in YuvConverter.convert. Failed to convert TextureBuffer ";
                    Logging.m498w(YuvConverter.TAG, str2, e);
                    return null;
                } catch (GLException e14) {
                    e = e14;
                    str2 = "Generic exception in YuvConverter.convert. Failed to convert TextureBuffer";
                    Logging.m498w(YuvConverter.TAG, str2, e);
                    return null;
                } catch (Error e15) {
                    e = e15;
                    str = "Java Error in YuvConverter.convert. Rethrowing";
                    Logging.m495e(YuvConverter.TAG, str, e);
                    throw e;
                } catch (Exception e16) {
                    e = e16;
                    str = "Generic exception in YuvConverter.convert. Rethrowing";
                    Logging.m495e(YuvConverter.TAG, str, e);
                    throw e;
                }
            default:
                ((Runnable) this.A00).run();
                return null;
        }
    }

    public RYD(Object obj, int i) {
        this.f3225$t = i;
        this.A00 = obj;
    }

    public RYD(R8G r8g, int i) {
        this.f3225$t = i;
        switch (i) {
            case 12:
            case 13:
            case 14:
                this.A00 = r8g;
                break;
            default:
                this.A00 = r8g;
                break;
        }
    }
}
