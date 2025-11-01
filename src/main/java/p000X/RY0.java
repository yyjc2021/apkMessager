package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.graphics.YuvImage;
import android.opengl.EGLContext;
import android.os.Handler;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.util.concurrent.Callable;
import javax.microedition.khronos.egl.EGL10;
import org.webrtc.EglBase$Context;
import org.webrtc.EglBase10Impl;
import org.webrtc.Logging;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RY0 implements Callable {

    /* renamed from: $t */
    public final int f3222$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public RY0(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f3222$t = i;
        this.A03 = str;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01f0 A[Catch: all -> 0x0226, TRY_LEAVE, TryCatch #0 {, blocks: (B:142:0x00cc, B:148:0x00f0, B:160:0x0146, B:161:0x0149, B:171:0x0186, B:172:0x0199, B:173:0x019f, B:175:0x01f0, B:177:0x0213, B:183:0x021b, B:184:0x021e, B:185:0x021f, B:186:0x0225, B:169:0x016f, B:170:0x0183, B:168:0x015d, B:153:0x00ff, B:154:0x0103, B:155:0x0104, B:156:0x0128, B:158:0x012c, B:159:0x013c, B:176:0x020c, B:181:0x0219), top: B:197:0x00cc, outer: #1, inners: #2, #4 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x021f A[Catch: all -> 0x0226, TryCatch #0 {, blocks: (B:142:0x00cc, B:148:0x00f0, B:160:0x0146, B:161:0x0149, B:171:0x0186, B:172:0x0199, B:173:0x019f, B:175:0x01f0, B:177:0x0213, B:183:0x021b, B:184:0x021e, B:185:0x021f, B:186:0x0225, B:169:0x016f, B:170:0x0183, B:168:0x015d, B:153:0x00ff, B:154:0x0103, B:155:0x0104, B:156:0x0128, B:158:0x012c, B:159:0x013c, B:176:0x020c, B:181:0x0219), top: B:197:0x00cc, outer: #1, inners: #2, #4 }] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() {
        QZ1 qz1;
        EGLContext eGLContext;
        C55143Raz c55143Raz;
        int iWidth;
        int iHeight;
        int i;
        int i2;
        Bitmap bitmapDecodeByteArray;
        if (this.f3222$t != 0) {
            try {
                EglBase$Context eglBase$Context = (EglBase$Context) this.A02;
                Handler handler = (Handler) this.A01;
                QK6 qk6 = (QK6) this.A00;
                qz1 = new QZ1();
                qz1.A08 = new C55148Rb7(qz1);
                qz1.A06 = new RP7(qz1);
                if (AbstractC50863Ofy.A0x(handler) != Thread.currentThread()) {
                    throw AnonymousClass001.A0P("SurfaceTextureHelper must be created on the handler thread");
                }
                qz1.A05 = handler;
                qz1.A0B = qk6;
                int[] iArr = InterfaceC56097Rvm.A01;
                QB4 qb4 = QB4.$redex_init_class;
                if (eglBase$Context == null) {
                    eGLContext = null;
                    c55143Raz = new C55143Raz(eGLContext, iArr);
                    qz1.A07 = c55143Raz;
                    try {
                        c55143Raz.createDummyPbufferSurface();
                        c55143Raz.makeCurrent();
                        int iA02 = AbstractC50865Og0.A02(36197);
                        QB6.A00("generateTexture");
                        qz1.A01 = iA02;
                        SurfaceTexture surfaceTexture = new SurfaceTexture(iA02);
                        qz1.A04 = surfaceTexture;
                        surfaceTexture.setOnFrameAvailableListener(new C51049OjB(qz1, 5), handler);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } catch (RuntimeException e) {
                        qz1.A07.release();
                        handler.getLooper().quit();
                        throw e;
                    }
                } else if (eglBase$Context instanceof C55139Rau) {
                    C55139Rau c55139Rau = (C55139Rau) eglBase$Context;
                    if (c55139Rau != null) {
                        eGLContext = c55139Rau.A00;
                    }
                    c55143Raz = new C55143Raz(eGLContext, iArr);
                    qz1.A07 = c55143Raz;
                    c55143Raz.createDummyPbufferSurface();
                    c55143Raz.makeCurrent();
                    int iA022 = AbstractC50865Og0.A02(36197);
                    QB6.A00("generateTexture");
                    qz1.A01 = iA022;
                    SurfaceTexture surfaceTexture2 = new SurfaceTexture(iA022);
                    qz1.A04 = surfaceTexture2;
                    surfaceTexture2.setOnFrameAvailableListener(new C51049OjB(qz1, 5), handler);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    if (!(eglBase$Context instanceof C55140Rav)) {
                        throw AnonymousClass001.A0L("Unrecognized Context");
                    }
                    C55140Rav c55140Rav = (C55140Rav) eglBase$Context;
                    javax.microedition.khronos.egl.EGLContext eGLContext2 = c55140Rav == null ? null : c55140Rav.A02;
                    EglBase10Impl eglBase10Impl = new EglBase10Impl();
                    eglBase10Impl.A00 = EGL10.EGL_NO_SURFACE;
                    eglBase10Impl.A01 = new C55142Rax(eGLContext2, iArr);
                    c55143Raz = eglBase10Impl;
                    qz1.A07 = c55143Raz;
                    c55143Raz.createDummyPbufferSurface();
                    c55143Raz.makeCurrent();
                    int iA0222 = AbstractC50865Og0.A02(36197);
                    QB6.A00("generateTexture");
                    qz1.A01 = iA0222;
                    SurfaceTexture surfaceTexture22 = new SurfaceTexture(iA0222);
                    qz1.A04 = surfaceTexture22;
                    surfaceTexture22.setOnFrameAvailableListener(new C51049OjB(qz1, 5), handler);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } catch (RuntimeException e2) {
                Logging.m495e("SurfaceTextureHelper", AbstractC10760Rg.A0Z(this.A03, " create failure"), e2);
                return null;
            }
        } else {
            qz1 = null;
            try {
                String str = this.A03;
                C52720PsD c52720PsD = (C52720PsD) this.A01;
                C52801Ptc c52801Ptc = (C52801Ptc) this.A02;
                Rect rect = (Rect) this.A00;
                synchronized (str) {
                    byte[] bArr = c52720PsD.A0A;
                    int i3 = c52720PsD.A01;
                    int i4 = c52720PsD.A03;
                    int i5 = c52720PsD.A00;
                    YuvImage yuvImage = new YuvImage(bArr, i3, i4, i5, null);
                    int iIntValue = c52801Ptc.A0A.intValue();
                    if (iIntValue == 0) {
                        RectF rectF = c52801Ptc.A03;
                        if (rectF != null) {
                            QT2.A00(rect, rectF.top, rectF.bottom, (rectF.left + rectF.right) / 2.0f);
                        } else {
                            QT2.A00(rect, 0.2f, 0.15f, 0.15f);
                        }
                    } else {
                        if (iIntValue != 1) {
                            if (iIntValue != 2) {
                                throw C18N.A16();
                            }
                            int i6 = c52720PsD.A02;
                            if (i6 != 90) {
                                int i7 = i4;
                                int i8 = i5;
                                if (i6 == 270) {
                                    i7 = i5;
                                    i8 = i4;
                                }
                                QT2.A01(rect, i7, i8);
                            }
                        }
                        C24750yX.A0G(rect, 0);
                        int iWidth2 = rect.width() / 2;
                        int iHeight2 = rect.height() / 2;
                        rect.left -= iWidth2;
                        rect.top -= iHeight2;
                        rect.right += iWidth2;
                        rect.bottom += iHeight2;
                    }
                    int i9 = c52720PsD.A02;
                    int i10 = 360 - i9;
                    C24750yX.A0G(rect, 0);
                    if (i10 == 90) {
                        iWidth = rect.width();
                        iHeight = rect.height();
                        i = (i4 - iHeight) - rect.top;
                        i2 = rect.left;
                        rect.top = i2;
                    } else if (i10 != 180) {
                        if (i10 == 270) {
                            iWidth = rect.width();
                            iHeight = rect.height();
                            i2 = (i5 - iWidth) - rect.left;
                            i = rect.top;
                            rect.left = i;
                            rect.top = i2;
                            rect.bottom = i2 + iWidth;
                            rect.right = i + iHeight;
                        }
                        rect.left = Math.max(0, rect.left);
                        rect.top = Math.max(0, rect.top);
                        rect.right = Math.min(i4, rect.right);
                        rect.bottom = Math.min(i5, rect.bottom);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        yuvImage.compressToJpeg(rect, 100, byteArrayOutputStream);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        float fMin = c52801Ptc.A00 / Math.min(rect.width(), rect.height());
                        Matrix matrixA0T = AbstractC36435HSq.A0T();
                        matrixA0T.postRotate(i9);
                        matrixA0T.postScale(fMin, fMin);
                        bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        if (bitmapDecodeByteArray != null) {
                            throw AnonymousClass001.A0P("Unable to decode jpeg");
                        }
                        int iWidth3 = rect.width();
                        int iHeight3 = rect.height();
                        AbstractC11090Sv.A00(bitmapDecodeByteArray);
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, iWidth3, iHeight3, matrixA0T, true);
                        C24750yX.A0C(bitmapCreateBitmap);
                        FileOutputStream fileOutputStream = new FileOutputStream(str);
                        try {
                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 95, fileOutputStream);
                            fileOutputStream.close();
                        } finally {
                        }
                    } else {
                        iHeight = rect.width();
                        iWidth = rect.height();
                        i2 = (i5 - iWidth) - rect.top;
                        rect.top = i2;
                        i = (i4 - iHeight) - rect.left;
                    }
                    rect.left = i;
                    rect.bottom = i2 + iWidth;
                    rect.right = i + iHeight;
                    rect.left = Math.max(0, rect.left);
                    rect.top = Math.max(0, rect.top);
                    rect.right = Math.min(i4, rect.right);
                    rect.bottom = Math.min(i5, rect.bottom);
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    yuvImage.compressToJpeg(rect, 100, byteArrayOutputStream2);
                    byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                    float fMin2 = c52801Ptc.A00 / Math.min(rect.width(), rect.height());
                    Matrix matrixA0T2 = AbstractC36435HSq.A0T();
                    matrixA0T2.postRotate(i9);
                    matrixA0T2.postScale(fMin2, fMin2);
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(byteArray2, 0, byteArray2.length);
                    if (bitmapDecodeByteArray != null) {
                    }
                }
                return null;
            } catch (Exception e3) {
                QPL qpl = ((C52801Ptc) this.A02).A07;
                if (qpl != null) {
                    qpl.A01(e3);
                    return null;
                }
            }
        }
        return qz1;
    }
}
