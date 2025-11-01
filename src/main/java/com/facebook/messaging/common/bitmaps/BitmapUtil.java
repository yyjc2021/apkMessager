package com.facebook.messaging.common.bitmaps;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC066207a;
import p000X.AbstractC11090Sv;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22360AkL;
import p000X.AbstractC37843Hyi;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C066307b;
import p000X.C09710Mg;
import p000X.C0AK;
import p000X.C0AW;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C22451Alr;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2CD;
import p000X.C2D2;
import p000X.C2DT;
import p000X.C2F8;
import p000X.C37844Hyj;
import p000X.C41869Jqp;
import p000X.C4AG;
import p000X.C4KU;
import p000X.C5L7;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44437Kwf;

/* loaded from: classes6.dex */
public final class BitmapUtil {
    public static final C41869Jqp A05 = new C41869Jqp();
    public static final CallerContext A06 = CallerContext.A0B("BitmapUtil");
    public final C273418w A03 = AbstractC165607oQ.A0K();
    public final C273418w A00 = C273518x.A00(16422);
    public final C273418w A01 = C273518x.A00(32785);
    public final C273418w A04 = C273518x.A00(32821);
    public final C273418w A02 = C273518x.A00(67301);

    public static final C2D2 A00(Bitmap bitmap, BitmapUtil bitmapUtil) {
        C0M4 c0m4 = bitmapUtil.A02.A00;
        int iA03 = AbstractC22360AkL.A03(c0m4);
        int iA04 = AbstractC22360AkL.A04(c0m4);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width > iA03) {
            iA04 = (int) (height * (iA03 / width));
        } else {
            iA03 = (int) (width * (iA04 / height));
        }
        return A02(bitmapUtil).A06(bitmap, iA03, iA04, true);
    }

    public static final C2D2 A01(C2D2 c2d2, BitmapUtil bitmapUtil, int i, boolean z) {
        Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2);
        int i2 = z ? (int) (i * 1.5d) : i;
        C4KU c4kuA02 = A02(bitmapUtil);
        int i3 = i2 * 2;
        int width = bitmapA0C.getWidth() + i3;
        int height = bitmapA0C.getHeight() + i3;
        bitmapA0C.getConfig();
        C2D2 c2d2A03 = c4kuA02.A03(width, height);
        Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
        if (z) {
            Paint paint = new Paint();
            paint.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP));
            C4KU c4kuA022 = A02(bitmapUtil);
            int width2 = bitmapA0C.getWidth() + i3;
            int height2 = bitmapA0C.getHeight() + i3;
            bitmapA0C.getConfig();
            C2D2 c2d2A032 = c4kuA022.A03(width2, height2);
            float f = i2;
            AbstractC22360AkL.A0D(c2d2A032).drawBitmap(bitmapA0C, f, f, (Paint) null);
            Bitmap bitmapA0C2 = AbstractC22357AkI.A0C(c2d2A032);
            int i4 = BitmapExtKt.A00;
            C24750yX.A0G(bitmapA0C2, 0);
            NativeBlurFilter.iterativeBoxBlur(bitmapA0C2, 2, i);
            canvasA0D.drawBitmap(bitmapA0C2, 0.0f, 0.0f, paint);
            bitmapA0C2.recycle();
        }
        Paint paint2 = new Paint();
        float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 255.0f, -254.0f};
        AbstractC22360AkL.A1U(fArr, 0.0f);
        paint2.setColorFilter(new ColorMatrixColorFilter(fArr));
        C09710Mg c09710MgA08 = AbstractC066207a.A08(new C066307b(0, 359), 36);
        int i5 = c09710MgA08.A00;
        int i6 = c09710MgA08.A01;
        int i7 = c09710MgA08.A02;
        if (i7 <= 0 ? !(i7 >= 0 || i6 > i5) : i5 <= i6) {
            while (true) {
                double radians = Math.toRadians(i5);
                double d = i;
                double dCos = Math.cos(radians) * d;
                double dSin = Math.sin(radians) * d;
                if (!bitmapA0C.isRecycled()) {
                    float f2 = i2;
                    canvasA0D.drawBitmap(bitmapA0C, f2 + ((float) dCos), f2 + ((float) dSin), paint2);
                    if (i5 == i6) {
                        break;
                    }
                    i5 += i7;
                } else {
                    break;
                }
            }
        }
        float f3 = i2;
        canvasA0D.drawBitmap(bitmapA0C, f3, f3, (Paint) null);
        return c2d2A03;
    }

    public static final C4KU A02(BitmapUtil bitmapUtil) {
        return (C4KU) C273418w.A0D(bitmapUtil.A04);
    }

    public final C2D2 A03(Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        C0M4 c0m4 = this.A02.A00;
        return (bitmap.getWidth() > AbstractC22360AkL.A03(c0m4) || bitmap.getHeight() > AbstractC22360AkL.A04(c0m4)) ? A00(bitmap, this) : C4KU.A01(bitmap, A02(this));
    }

    public final C2D2 A04(Bitmap bitmap, Bitmap bitmap2, PorterDuff.Mode mode) {
        boolean zA0V = C24750yX.A0V(bitmap, bitmap2);
        C4KU c4kuA02 = A02(this);
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        bitmap.getConfig();
        C2D2 c2d2A03 = c4kuA02.A03(width, height);
        Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
        canvasA0D.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        Paint paint = new Paint();
        paint.setXfermode(new PorterDuffXfermode(mode));
        if (bitmap2.getWidth() != bitmap.getWidth() || bitmap2.getHeight() != bitmap.getHeight()) {
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            AbstractC11090Sv.A00(bitmap2);
            bitmap2 = Bitmap.createScaledBitmap(bitmap2, width2, height2, zA0V);
        }
        canvasA0D.drawBitmap(bitmap2, 0.0f, 0.0f, paint);
        return c2d2A03;
    }

    public final C2D2 A05(C2D2 c2d2, int i) {
        if (i % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH == 0) {
            return c2d2;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        Bitmap bitmap = (Bitmap) c2d2.A09();
        return C4KU.A00(bitmap, matrix, A02(this), 0, 0, bitmap.getWidth(), bitmap.getHeight(), true);
    }

    public final C4AG A06(CallerContext callerContext, AbstractC37843Hyi abstractC37843Hyi, C2CD c2cd) {
        C4AG c4agA09 = ((C2DT) C273418w.A0D(this.A01)).A09(c2cd, callerContext);
        c4agA09.DDv(abstractC37843Hyi, C273418w.A0E(this.A03));
        return c4agA09;
    }

    public final SettableFuture A07(Uri uri, CallerContext callerContext, ExecutorService executorService) {
        AbstractC93754aD.A1K(uri, executorService);
        SettableFuture settableFutureA0f = C18N.A0f();
        ((C2DT) C273418w.A0D(this.A01)).A09(C2F8.A01(uri).A04(), callerContext).DDv(new C37844Hyj(settableFutureA0f, 4), executorService);
        return settableFutureA0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A08(Uri uri, InterfaceC09350Kg interfaceC09350Kg) {
        C22451Alr c22451AlrA00;
        Object objA0u;
        Uri uri2;
        if (C22451Alr.A01(8, interfaceC09350Kg)) {
            c22451AlrA00 = (C22451Alr) interfaceC09350Kg;
            int i = c22451AlrA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22451AlrA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c22451AlrA00 = C22451Alr.A00(this, interfaceC09350Kg, 8);
            }
        }
        Object objA00 = c22451AlrA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22451AlrA00.A00;
        try {
        } catch (Throwable th) {
            objA0u = AbstractC22352AkD.A0u(th);
            uri2 = uri;
        }
        if (i2 == 0) {
            C0AX.A01(objA00);
            if (uri != null) {
                CallerContext callerContext = A06;
                C24750yX.A0D(callerContext);
                SettableFuture settableFutureA07 = A07(uri, callerContext, (ExecutorService) C273418w.A0D(this.A00));
                c22451AlrA00.A01 = uri;
                c22451AlrA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA07, c22451AlrA00);
                uri = uri;
                if (objA00 == c0ay) {
                    return c0ay;
                }
            }
            return null;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        Object obj = c22451AlrA00.A01;
        C0AX.A01(objA00);
        uri = obj;
        objA0u = (C2D2) objA00;
        uri2 = uri;
        Throwable thA00 = C0AW.A00(objA0u);
        if (thA00 != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Failed to fetch bitmap for image uri: ");
            sbA0k.append(uri2);
            sbA0k.append(", error message: ");
            C18960nH.A0E("BitmapUtil", AnonymousClass001.A0e(thA00.getMessage(), sbA0k));
        }
        if (objA0u instanceof C0AK) {
            return null;
        }
        return objA0u;
    }

    public final void A09(CallerContext callerContext, C2CD c2cd, InterfaceC44437Kwf interfaceC44437Kwf) {
        C24750yX.A0G(callerContext, 1);
        ((C2DT) C273418w.A0D(this.A01)).A09(c2cd, callerContext).DDv(new C37844Hyj(interfaceC44437Kwf, 5), C273418w.A0E(this.A03));
    }
}
