package p000X;

import android.app.ActivityManager;
import android.content.BroadcastReceiver;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import com.facebook.android.maps.model.CameraPosition;
import com.facebook.android.maps.model.LatLng;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.EnumSet;
import java.util.List;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicLong;
import redex.C$StoreFenceHelper;

/* renamed from: X.OsH */
/* loaded from: classes10.dex */
public abstract class AbstractC51389OsH extends FrameLayout implements InterfaceC55525Rjq, InterfaceC55526Rjr, InterfaceC55527Rjs {
    public static final double A0p = Math.log(2.0d);
    public double A00;
    public double A01;
    public double A02;
    public double A03;
    public float A04;
    public float A05;
    public float A06;
    public float A07;
    public float A08;
    public float A09;
    public float A0A;
    public float A0B;
    public float A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public BroadcastReceiver A0M;
    public ComponentCallbacks A0N;
    public Context A0O;
    public Matrix A0P;
    public Matrix A0Q;
    public Paint A0R;
    public RectF A0S;
    public R1V A0T;
    public C53507QKs A0U;
    public AbstractC53782Qb4 A0V;
    public C51401OsX A0W;
    public C52776PtC A0X;
    public RunnableC54726RKj A0Y;
    public C52731PsP A0Z;
    public InterfaceC56082RvX A0a;
    public EnumSet A0b;
    public Queue A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public float[] A0l;
    public float[] A0m;
    public boolean A0n;
    public boolean A0o;

    public static double A00(double d) {
        int i;
        if (d < 0.0d) {
            i = 1;
        } else {
            i = 0;
            if (d > 1.0d) {
                i = -1;
            }
        }
        return d + i;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01() {
        boolean z;
        R1V r1v = this.A0T;
        if (r1v.A0X) {
            z = r1v.A0K != null;
        }
        if (z) {
            C48993Nee c48993Nee = r1v.A0L;
            if (!c48993Nee.A06) {
                c48993Nee.A02(true);
            }
        }
        if (this.A0n) {
            return;
        }
        this.A0O.registerComponentCallbacks(this.A0N);
        C03Z.A00(this.A0M, this.A0O, new IntentFilter(AnonymousClass000.A00(24)));
        this.A0n = true;
    }

    private void A02() {
        C48993Nee c48993Nee = this.A0T.A0L;
        int i = 0;
        if (c48993Nee.A06) {
            c48993Nee.A02(false);
        }
        if (this.A0n) {
            this.A0O.unregisterComponentCallbacks(this.A0N);
            try {
                this.A0O.unregisterReceiver(this.A0M);
            } catch (IllegalArgumentException unused) {
            }
            this.A0n = false;
        }
        this.A0T.A06();
        C53996QlE[] c53996QlEArr = C53996QlE.A0Y;
        do {
            C53996QlE c53996QlE = c53996QlEArr[i];
            if (c53996QlE.A06) {
                synchronized (c53996QlE) {
                    C53996QlE.A01(c53996QlE);
                }
            } else {
                C53996QlE.A01(c53996QlE);
            }
            i++;
        } while (i < 8);
    }

    private void A03() {
        RectF rectF = this.A0S;
        rectF.left = 0.0f;
        rectF.right = this.A0G;
        rectF.top = 0.0f;
        rectF.bottom = this.A0E;
        Matrix matrix = this.A0Q;
        matrix.mapRect(rectF);
        float[] fArr = this.A0m;
        float f = this.A04;
        fArr[0] = -f;
        float f2 = -this.A05;
        fArr[1] = f2;
        fArr[2] = f;
        fArr[3] = f2;
        matrix.mapVectors(fArr);
        float fMax = Math.max(Math.abs(fArr[0]), Math.abs(fArr[2]));
        float fMax2 = Math.max(Math.abs(fArr[1]), Math.abs(fArr[3]));
        float f3 = this.A0K;
        this.A00 = fMax / f3;
        this.A01 = fMax2 / f3;
    }

    private void A04(float f, float f2, float f3, float f4) {
        float[] fArr = this.A0l;
        fArr[0] = this.A04 - f;
        fArr[1] = this.A05 - f2;
        this.A0Q.mapVectors(fArr);
        double d = fArr[0];
        long j = this.A0K;
        double d2 = j;
        this.A02 = A00(f3 + (d / d2));
        this.A03 = A0B(j, f4 + (fArr[1] / d2));
    }

    private void A05(int i, float f) {
        this.A0H = i;
        this.A0C = f;
        this.A0F = 1 << i;
        this.A0K = r1 * this.A0T.A04;
    }

    private void A06(Bundle bundle) {
        if (bundle == null || !bundle.containsKey("zoom")) {
            return;
        }
        float f = bundle.getInt("zoom");
        R1V r1v = this.A0T;
        A05((int) Math.min(Math.max(f, r1v.A01), r1v.A00), bundle.getFloat("scale"));
        double d = bundle.getDouble("xVisibleCenter");
        R1V r1v2 = this.A0T;
        this.A02 = d - ((r1v2.A06 - r1v2.A07) / (this.A0K << 1));
        double d2 = bundle.getDouble("yVisibleCenter");
        R1V r1v3 = this.A0T;
        this.A03 = d2 - ((r1v3.A08 - r1v3.A05) / (this.A0K << 1));
        this.A0B = bundle.getFloat("rotation");
        Matrix matrix = this.A0P;
        float f2 = this.A0C;
        matrix.setScale(f2, f2);
        matrix.postRotate(this.A0B);
        matrix.invert(this.A0Q);
        this.A0o = false;
    }

    public static void A07(AbstractC51389OsH abstractC51389OsH) {
        abstractC51389OsH.A0i = false;
        abstractC51389OsH.A0T.A0F.A05();
        if (abstractC51389OsH.A0k) {
            abstractC51389OsH.A0k = false;
            abstractC51389OsH.A0a.Cv4("pinch_to_zoom");
        }
    }

    public static void A08(AbstractC51389OsH abstractC51389OsH) {
        R1V r1v = abstractC51389OsH.A0T;
        C53923Qiy c53923Qiy = ((AbstractC51615OwL) r1v.A0I).A04;
        if (c53923Qiy.A03 == -1) {
            c53923Qiy.A03 = 1;
        }
        abstractC51389OsH.A0i = true;
        r1v.A06();
        RunnableC54726RKj runnableC54726RKj = abstractC51389OsH.A0Y;
        runnableC54726RKj.A05.removeCallbacks(runnableC54726RKj);
        runnableC54726RKj.A0D = false;
        runnableC54726RKj.A08 = false;
        runnableC54726RKj.A09 = true;
        runnableC54726RKj.A06.forceFinished(true);
        runnableC54726RKj.A01 = 0.0f;
        runnableC54726RKj.A00 = 0.0f;
    }

    public static void A09(AbstractC51389OsH abstractC51389OsH) {
        C53923Qiy c53923Qiy = ((AbstractC51615OwL) abstractC51389OsH.A0T.A0I).A04;
        if (c53923Qiy.A03 == -1) {
            c53923Qiy.A03 = 1;
        }
        RunnableC54726RKj runnableC54726RKj = abstractC51389OsH.A0Y;
        runnableC54726RKj.A05.removeCallbacks(runnableC54726RKj);
        runnableC54726RKj.A09 = false;
        runnableC54726RKj.A08 = true;
        runnableC54726RKj.A05.postOnAnimation(runnableC54726RKj);
    }

    public static boolean A0A(AbstractC51389OsH abstractC51389OsH, float f, float f2, float f3) {
        float f4 = abstractC51389OsH.A0C * f;
        int i = abstractC51389OsH.A0H;
        while (f4 > 2.0f) {
            f4 /= 2.0f;
            i++;
        }
        while (f4 < 1.0f) {
            f4 *= 2.0f;
            i--;
        }
        if (abstractC51389OsH.A0E((i + f4) - 1.0f, f2, f3)) {
            abstractC51389OsH.A0T.A04();
        }
        return abstractC51389OsH.A06 != 1.0f;
    }

    public double A0B(long j, double d) {
        double d2 = this.A01 * (this.A0K / j);
        double d3 = 1.0d - d2;
        return d < d2 ? d2 : d > d3 ? d3 : d;
    }

    public void A0C(double d, double d2) {
        this.A02 = A00(d);
        this.A03 = A0B(this.A0K, d2);
    }

    public void A0D(float f, float f2, float f3) {
        if (this.A0f) {
            C53938QjL c53938QjL = this.A0T.A0F;
            float[] fArr = this.A0l;
            c53938QjL.A08(fArr, f2, f3);
            float f4 = fArr[0];
            float f5 = fArr[1];
            Matrix matrix = this.A0P;
            matrix.postRotate(f - this.A0B, f2, f3);
            matrix.invert(this.A0Q);
            this.A0B = f % 360.0f;
            A03();
            A04(f2, f3, f4, f5);
        }
    }

    public boolean A0E(float f, float f2, float f3) {
        C53938QjL c53938QjL = this.A0T.A0F;
        float[] fArr = this.A0l;
        c53938QjL.A08(fArr, f2, f3);
        float f4 = fArr[0];
        float f5 = fArr[1];
        R1V r1v = this.A0T;
        float fMin = Math.min(Math.max(f, r1v.A01), r1v.A00);
        float f6 = (fMin % 1.0f) + 1.0f;
        int i = this.A0H;
        float f7 = f6 / this.A0C;
        this.A06 = f7;
        A05((int) fMin, f6);
        Matrix matrix = this.A0P;
        matrix.postScale(f7, f7, f2, f3);
        matrix.invert(this.A0Q);
        A03();
        A04(f2, f3, f4, f5);
        return this.A0H != i;
    }

    public final void D17(InterfaceC56082RvX interfaceC56082RvX) {
        if (interfaceC56082RvX == null) {
            interfaceC56082RvX = InterfaceC56082RvX.A00;
        }
        this.A0a = interfaceC56082RvX;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.A0W.A0o(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.A0W.A0n(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(985644278);
        super.onAttachedToWindow();
        if (this.A0T == null) {
            RuntimeException runtimeExceptionA0T = AnonymousClass001.A0T("MapView.onCreate() must be called!");
            C0DX.A0C(-512979122, iA06);
            throw runtimeExceptionA0T;
        }
        A01();
        this.A0L = System.nanoTime();
        if (!this.A0h) {
            C51622OwS c51622OwS = this.A0T.A0I.A02;
            ((R1Z) c51622OwS).A01.set(0L);
            ((AbstractC51635Owf) c51622OwS).A00.set(0L);
            ((AbstractC51635Owf) c51622OwS).A01.set(0L);
            this.A0h = true;
        }
        C0DX.A0C(-761523511, iA06);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.A0T.A03();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        InterfaceC50548OXz r1y;
        PorterDuffColorFilter porterDuffColorFilter;
        String strA00;
        int i;
        C53507QKs c53507QKs = this.A0U;
        final R1V r1v = new R1V();
        r1v.A0Y = new float[2];
        r1v.A0A = AbstractC36435HSq.A0T();
        r1v.A0W = false;
        r1v.A00 = 21.0f;
        r1v.A01 = 2.0f;
        r1v.A0U = AnonymousClass001.A0t();
        r1v.A0V = AnonymousClass001.A0t();
        r1v.A0E = this;
        Context context = getContext();
        Context applicationContext = context.getApplicationContext();
        r1v.A09 = applicationContext;
        C53938QjL c53938QjL = new C53938QjL();
        c53938QjL.A02 = new float[2];
        c53938QjL.A01 = new C53550QNp();
        c53938QjL.A00 = r1v;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1v.A0F = c53938QjL;
        C52776PtC c52776PtC = new C52776PtC();
        c52776PtC.A01 = true;
        c52776PtC.A00 = r1v;
        r1v.A0G = c52776PtC;
        Context applicationContext2 = applicationContext.getApplicationContext();
        AbstractC41948JsI.A02 = applicationContext2;
        AbstractC41948JsI.A00 = AbstractC36438HSt.A05(applicationContext2);
        int i2 = C18O.A08(applicationContext).densityDpi >= 320 ? 512 : 256;
        r1v.A04 = i2;
        C51622OwS c51622OwS = new C51622OwS();
        ((R1Z) c51622OwS).A01 = new AtomicLong(0L);
        ((R1Z) c51622OwS).A00 = i2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC51635Owf) c51622OwS).A00 = new AtomicLong(0L);
        ((AbstractC51635Owf) c51622OwS).A01 = new AtomicLong(0L);
        if (AbstractC51635Owf.A04.compareAndSet(false, true)) {
            NOh.A02(new C51631Owb(applicationContext, c51622OwS));
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51622OwS.A02 = "";
        int i3 = C18O.A08(applicationContext).densityDpi;
        int i4 = 320;
        if (i3 <= 320) {
            i4 = 250;
            if (i3 <= 250) {
                i4 = 72;
            }
        }
        c51622OwS.A00 = i4;
        c51622OwS.A01 = c53507QKs;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C53923Qiy c53923Qiy = C51634Owe.A06;
        if (c53923Qiy == null) {
            c53923Qiy = new C53923Qiy();
            C51634Owe.A06 = c53923Qiy;
        }
        C51634Owe c51634Owe = new C51634Owe(r1v);
        ((AbstractC51615OwL) c51634Owe).A02 = new QQ8();
        ((AbstractC51615OwL) c51634Owe).A03 = new C53550QNp();
        ((AbstractC51615OwL) c51634Owe).A05 = new int[2];
        ((AbstractC51615OwL) c51634Owe).A04 = c53923Qiy;
        ActivityManager activityManager = (ActivityManager) r1v.A09.getSystemService("activity");
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            if (memoryInfo.lowMemory || memoryInfo.availMem < 500000000 || memoryInfo.totalMem < 3000000000L) {
                C53997QlF.A0D = Bitmap.Config.RGB_565;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ((AbstractC53782Qb4) c51634Owe).A04 = true;
        ((AbstractC51621OwR) c51634Owe).A00 = c51622OwS;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c51634Owe.A01 = new Paint(3);
        c51634Owe.A00 = 1;
        ((AbstractC53782Qb4) c51634Owe).A03 = 0;
        c51634Owe.A02 = c51622OwS;
        c51622OwS.A03 = c51622OwS.A01.A08 ? "dark" : null;
        R1V r1v2 = ((AbstractC53782Qb4) c51634Owe).A08;
        c51634Owe.A03 = r1v2.A0E.A0b;
        ((AbstractC51615OwL) c51634Owe).A02 = new C51623OwT(c51634Owe);
        if (C51634Owe.A04 == null) {
            int i5 = r1v2.A04;
            int i6 = C18O.A08(r1v2.A09).densityDpi;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i5, i5, Bitmap.Config.ALPHA_8);
            C51634Owe.A04 = bitmapCreateBitmap;
            Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
            int i7 = i6 >= 320 ? 32 : 16;
            Paint paintA0U = AbstractC36435HSq.A0U();
            paintA0U.setColor(-7235677);
            float f = 0.0f;
            while (true) {
                float f2 = i5;
                if (f > f2) {
                    break;
                }
                if (f != 0.0f) {
                    i = 18;
                    if (f == f2) {
                        i = 44;
                    }
                }
                paintA0U.setAlpha(i);
                canvasA0S.drawLine(f, 0.0f, f, f2, paintA0U);
                float f3 = f - 1.0f;
                canvasA0S.drawLine(f3, 0.0f, f3, f2, paintA0U);
                canvasA0S.drawLine(0.0f, f, f2, f, paintA0U);
                canvasA0S.drawLine(0.0f, f3, f2, f3, paintA0U);
                f += i7;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1v.A08(c51634Owe);
        r1v.A0I = c51634Owe;
        C48993Nee c48993Nee = new C48993Nee();
        c48993Nee.A00 = context;
        try {
            QBM.A00(context);
            r1y = QBM.A00.AIX();
        } catch (C55158RbW e) {
            C53996QlE.A09.A04(e);
            r1y = new R1Y(c48993Nee);
            c48993Nee.A06 = false;
            c48993Nee.A05 = false;
        }
        c48993Nee.A04 = r1y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r1v.A0L = c48993Nee;
        InterfaceC55619Rlg interfaceC55619Rlg = new InterfaceC55619Rlg() { // from class: X.R1T
            @Override // p000X.InterfaceC55619Rlg
            public final void CGg(Location location) {
                R1V r1v3 = r1v;
                r1v3.A0E.invalidate();
                InterfaceC55619Rlg interfaceC55619Rlg2 = r1v3.A0C;
                if (interfaceC55619Rlg2 != null) {
                    interfaceC55619Rlg2.CGg(location);
                }
            }
        };
        c48993Nee.A02 = interfaceC55619Rlg;
        Location location = c48993Nee.A01;
        if (location != null && c48993Nee.A06) {
            interfaceC55619Rlg.CGg(location);
        }
        if (c53507QKs != null) {
            boolean z = c53507QKs.A07;
            R1V r1v3 = c52776PtC.A00;
            if (!z) {
                C51614OwK c51614OwK = r1v3.A0H;
                if (c51614OwK != null) {
                    r1v3.A0V.remove(c51614OwK);
                    r1v3.A0E.invalidate();
                    r1v3.A0H = null;
                }
            } else if (r1v3.A0H == null) {
                C51614OwK c51614OwK2 = new C51614OwK(r1v3);
                float f4 = ((AbstractC53782Qb4) c51614OwK2).A05;
                float f5 = f4 * 12.0f;
                c51614OwK2.A05 = f5;
                c51614OwK2.A00 = 0.4f * f4;
                c51614OwK2.A03 = f4 * 16.0f;
                c51614OwK2.A07 = f5;
                c51614OwK2.A08 = 4.8f * f4;
                c51614OwK2.A04 = 1.6f * f4;
                c51614OwK2.A06 = f4 * 44.0f;
                ((AbstractC53782Qb4) c51614OwK2).A03 = 5;
                ((AbstractC53782Qb4) c51614OwK2).A02 = 1.0f;
                int iCeil = (int) Math.ceil(r1 * 1.08f * 2.0f);
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(iCeil, iCeil, Bitmap.Config.ARGB_8888);
                c51614OwK2.A09 = bitmapCreateBitmap2;
                Canvas canvasA0S2 = AbstractC36435HSq.A0S(bitmapCreateBitmap2);
                float f6 = iCeil / 2.0f;
                float f7 = c51614OwK2.A04;
                float f8 = f6 - f7;
                float f9 = f7 + f6;
                RectF rectF = new RectF(f8, f8, f9, f9);
                float f10 = 1.08f * c51614OwK2.A03;
                RadialGradient radialGradient = new RadialGradient(f6, f6, f10, new int[]{570425344, 570425344, 0}, new float[]{0.9259259f, 0.9259259f, 1.0f}, Shader.TileMode.CLAMP);
                Path pathA0W = AbstractC36435HSq.A0W();
                Paint paint = new Paint(1);
                Paint.Style style = Paint.Style.FILL;
                paint.setStyle(style);
                paint.setShader(radialGradient);
                canvasA0S2.drawCircle(f6, f6, f10, paint);
                paint.reset();
                paint.setFlags(1);
                paint.setStyle(style);
                paint.setColor(-2046820353);
                canvasA0S2.drawCircle(f6, f6, c51614OwK2.A03, paint);
                paint.setStyle(Paint.Style.STROKE);
                paint.setColor(-6118750);
                paint.setStrokeWidth(c51614OwK2.A00);
                canvasA0S2.drawCircle(f6, f6, c51614OwK2.A03, paint);
                paint.setFlags(1);
                paint.setStyle(style);
                paint.setColor(-1365724);
                pathA0W.reset();
                pathA0W.moveTo(f6 - c51614OwK2.A08, f6);
                pathA0W.lineTo(f6 - c51614OwK2.A04, f6);
                pathA0W.addArc(rectF, 180.0f, 90.0f);
                pathA0W.lineTo(f6, f6 - c51614OwK2.A07);
                AbstractC36440HSv.A0o(canvasA0S2, paint, pathA0W, f6 - c51614OwK2.A08, f6);
                paint.setStyle(style);
                paint.setColor(-2811114);
                pathA0W.reset();
                pathA0W.moveTo(c51614OwK2.A08 + f6, f6);
                pathA0W.lineTo(c51614OwK2.A04 + f6, f6);
                pathA0W.addArc(rectF, 0.0f, -90.0f);
                pathA0W.lineTo(f6, f6 - c51614OwK2.A07);
                AbstractC36440HSv.A0o(canvasA0S2, paint, pathA0W, c51614OwK2.A08 + f6, f6);
                paint.setStyle(style);
                paint.setColor(-4013374);
                pathA0W.reset();
                pathA0W.moveTo(f6 - c51614OwK2.A08, f6);
                pathA0W.lineTo(f6 - c51614OwK2.A04, f6);
                pathA0W.addArc(rectF, 180.0f, -90.0f);
                pathA0W.lineTo(f6, c51614OwK2.A07 + f6);
                AbstractC36440HSv.A0o(canvasA0S2, paint, pathA0W, f6 - c51614OwK2.A08, f6);
                paint.setStyle(style);
                paint.setColor(-2434342);
                pathA0W.reset();
                pathA0W.moveTo(c51614OwK2.A08 + f6, f6);
                pathA0W.lineTo(c51614OwK2.A04 + f6, f6);
                pathA0W.addArc(rectF, 0.0f, 90.0f);
                pathA0W.lineTo(f6, c51614OwK2.A07 + f6);
                AbstractC36440HSv.A0o(canvasA0S2, paint, pathA0W, c51614OwK2.A08 + f6, f6);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                r1v3.A0H = c51614OwK2;
                r1v3.A08(c51614OwK2);
            }
            c52776PtC.A02 = c53507QKs.A09;
            c52776PtC.A03 = c53507QKs.A0A;
            c52776PtC.A04 = c53507QKs.A0B;
            r1v.A00 = Math.min(Math.max(c53507QKs.A00, 2.0f), 21.0f);
            r1v.A01 = Math.min(Math.max(c53507QKs.A01, 2.0f), 21.0f);
            int i8 = c53507QKs.A02;
            if (i8 != c51634Owe.A00) {
                c51634Owe.A00 = i8;
                if (i8 == 0) {
                    c51634Owe.A05(false);
                } else {
                    if (!((AbstractC53782Qb4) c51634Owe).A04) {
                        c51634Owe.A05(true);
                    }
                    C51622OwS c51622OwS2 = c51634Owe.A02;
                    if (i8 != 8) {
                        boolean z2 = c51622OwS2.A01.A08;
                        strA00 = i8 != 10 ? z2 ? "dark" : null : z2 ? "darkNoLabels" : AbstractC36434HSp.A00(MapboxConstants.ANIMATION_DURATION);
                    } else {
                        strA00 = c51622OwS2.A01.A08 ? "whatsapp_dark" : "whatsapp";
                    }
                    c51622OwS2.A03 = strA00;
                    r1v2.A03();
                    r1v2.A0E.invalidate();
                }
            }
            boolean z3 = c53507QKs.A08;
            Paint paint2 = c51634Owe.A01;
            if (z3) {
                porterDuffColorFilter = C51634Owe.A05;
                if (porterDuffColorFilter == null) {
                    porterDuffColorFilter = new PorterDuffColorFilter(-526345, PorterDuff.Mode.SRC_ATOP);
                    C51634Owe.A05 = porterDuffColorFilter;
                }
            } else {
                porterDuffColorFilter = null;
            }
            paint2.setColorFilter(porterDuffColorFilter);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0T = r1v;
        CameraPosition cameraPosition = this.A0U.A03;
        if (cameraPosition == null) {
            float f11 = r1v.A01;
            A05((int) f11, (f11 % 1.0f) + 1.0f);
        } else {
            float fMin = Math.min(Math.max(cameraPosition.A02, r1v.A01), r1v.A00);
            A05((int) fMin, (fMin % 1.0f) + 1.0f);
            LatLng latLng = cameraPosition.A03;
            if (latLng != null) {
                this.A02 = C53938QjL.A01(latLng.A01);
                this.A03 = C53938QjL.A00(latLng.A00);
            }
            this.A0B = cameraPosition.A00;
        }
        this.A0X = r1v.A0G;
        Matrix matrix = this.A0P;
        float f12 = this.A0C;
        matrix.setScale(f12, f12);
        matrix.postRotate(this.A0B);
        matrix.invert(this.A0Q);
        A06(bundle);
    }

    public final void onDestroy() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1407247971);
        super.onDetachedFromWindow();
        R1V r1v = this.A0T;
        C51619OwP c51619OwP = r1v.A0K;
        if (c51619OwP != null) {
            c51619OwP.A0A.A03();
            c51619OwP.A03();
        }
        r1v.A03();
        Vector vector = C53742Qa8.A02;
        NOh.A02(new C51626OwW());
        A02();
        C0DX.A0C(-1826184611, iA06);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        long jNanoTime = System.nanoTime();
        super.onDraw(canvas);
        canvas.drawColor(this.A0D);
        this.A0d = true;
        int size = this.A0T.A0V.size();
        for (int i = 0; i < size; i++) {
            AbstractC53782Qb4 abstractC53782Qb4 = (AbstractC53782Qb4) this.A0T.A0V.get(i);
            if (abstractC53782Qb4.A04) {
                abstractC53782Qb4.A08(canvas);
                if (abstractC53782Qb4 instanceof AbstractC51621OwR) {
                    this.A0d &= AnonymousClass001.A1O(((AbstractC51615OwL) abstractC53782Qb4).A00);
                }
            }
        }
        if (this.A0d) {
            R1V r1v = this.A0T;
            if (r1v.A0T != null) {
                r1v.A05();
            }
            if (this.A0h) {
                C51634Owe c51634Owe = this.A0T.A0I;
                C53996QlE.A0H.A05(new C55235Rd6(c51634Owe.A02, this.A0U.A06));
                this.A0h = false;
            }
        }
        long jNanoTime2 = System.nanoTime();
        String str = this.A0U.A06;
        C53996QlE.A0F.A02(jNanoTime2 - jNanoTime);
        if (this.A0I > 0) {
            C53996QlE.A0G.A05(new C55236Rd7(this, str, jNanoTime2));
            this.A0I = 0L;
        }
        if (this.A0L > 0) {
            C53996QlE.A0I.A05(new C55237Rd8(this, str, jNanoTime2));
            this.A0L = 0L;
        }
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z, int i, Rect rect) {
        int iA06 = C0DX.A06(-2084199073);
        super.onFocusChanged(z, i, rect);
        this.A0W.A0l(z, i, rect);
        C0DX.A0C(245355393, iA06);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ad A[LOOP:0: B:37:0x00ab->B:38:0x00ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c6  */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int size;
        long jNanoTime = System.nanoTime();
        super.onLayout(z, i, i2, i3, i4);
        this.A0G = getWidth();
        int height = getHeight();
        this.A0E = height;
        this.A04 = this.A0G / 2.0f;
        this.A05 = height / 2.0f;
        double dMax = Math.max(height, r4) * 1.0d;
        R1V r1v = this.A0T;
        this.A07 = (float) Math.ceil(Math.log((int) Math.ceil(dMax / r1v.A04)) / A0p);
        float fMax = Math.max(r1v.A01, r1v.A0E.A07);
        r1v.A01 = fMax;
        if ((this.A0H + this.A0C) - 1.0f < fMax) {
            A05((int) fMax, (fMax % 1.0f) + 1.0f);
            z2 = true;
        } else {
            z2 = false;
        }
        A03();
        if (this.A0g) {
            if (z2) {
            }
            size = this.A0T.A0V.size();
            for (int i5 = 0; i5 < size; i5++) {
                ((AbstractC53782Qb4) this.A0T.A0V.get(i5)).A04();
            }
            if (this.A0c != null) {
                NOh.A02.post(new C51627OwX(this));
            }
            AbstractC50864Ofz.A1N(C53996QlE.A0K, jNanoTime);
        }
        float f = (this.A0H + this.A0C) - 1.0f;
        R1V r1v2 = this.A0T;
        if (A0E(f, r1v2.A00(), r1v2.A01())) {
            this.A0T.A04();
        }
        A0C(this.A02, this.A03);
        float f2 = this.A0B;
        R1V r1v3 = this.A0T;
        A0D(f2, r1v3.A00(), r1v3.A01());
        this.A0g = true;
        this.A0T.A04();
        size = this.A0T.A0V.size();
        while (i5 < size) {
        }
        if (this.A0c != null) {
        }
        AbstractC50864Ofz.A1N(C53996QlE.A0K, jNanoTime);
    }

    public final void onLowMemory() {
        int size = this.A0T.A0V.size();
        for (int i = 0; i < size; i++) {
            this.A0T.A0V.get(i);
        }
        Vector vector = C53742Qa8.A02;
        NOh.A02(new C51626OwW());
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            if (bundle.containsKey("zoom")) {
                if (bundle.containsKey("parentBundle")) {
                    super.onRestoreInstanceState(bundle.getParcelable("parentBundle"));
                }
                A06(bundle);
                return;
            }
        }
        super.onRestoreInstanceState(parcelable);
    }

    public final void onSaveInstanceState(Bundle bundle) {
        if (this.A0o) {
            return;
        }
        double d = this.A02;
        R1V r1v = this.A0T;
        bundle.putDouble("xVisibleCenter", d + ((r1v.A06 - r1v.A07) / (this.A0K << 1)));
        double d2 = this.A03;
        R1V r1v2 = this.A0T;
        bundle.putDouble("yVisibleCenter", d2 + ((r1v2.A08 - r1v2.A05) / (this.A0K << 1)));
        bundle.putInt("zoom", this.A0H);
        bundle.putFloat("scale", this.A0C);
        bundle.putFloat("rotation", this.A0B);
        this.A0o = true;
    }

    public final void onStart() {
    }

    public final void onStop() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:271:0x0047, code lost:
    
        if (p000X.AbstractC165607oQ.A01(r7, r6.A0B) <= r11) goto L385;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0080 A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x00a0 A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x00bf A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x00c6 A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:301:0x00e2 A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0140 A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x014f A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:345:0x01ce A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:385:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x0434  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x044a A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:489:0x04a3 A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0508 A[Catch: all -> 0x0526, TryCatch #0 {all -> 0x0526, blocks: (B:264:0x000b, B:268:0x0032, B:270:0x003f, B:387:0x02c4, B:388:0x02d1, B:390:0x02d8, B:391:0x02ed, B:393:0x02f6, B:394:0x0303, B:396:0x0309, B:398:0x030f, B:399:0x0326, B:401:0x032a, B:508:0x0510, B:402:0x032f, B:404:0x0333, B:406:0x0339, B:408:0x033e, B:410:0x0350, B:412:0x0354, B:414:0x036d, B:415:0x036f, B:417:0x037b, B:421:0x0384, B:427:0x0396, B:429:0x03a7, B:431:0x03ab, B:439:0x03e4, B:441:0x03f3, B:432:0x03c3, B:433:0x03c5, B:435:0x03d0, B:436:0x03d4, B:438:0x03e1, B:444:0x03fb, B:446:0x0407, B:448:0x0416, B:464:0x0438, B:466:0x044a, B:468:0x0457, B:469:0x0462, B:470:0x0465, B:472:0x046a, B:474:0x046e, B:476:0x047f, B:478:0x0483, B:480:0x0489, B:484:0x0497, B:486:0x049d, B:501:0x04ff, B:502:0x0504, B:504:0x0508, B:507:0x050e, B:489:0x04a3, B:491:0x04a9, B:493:0x04d7, B:495:0x04e1, B:497:0x04e9, B:499:0x04f7, B:500:0x04fc, B:449:0x041f, B:420:0x0383, B:272:0x0049, B:275:0x0054, B:277:0x005e, B:279:0x0069, B:281:0x0076, B:284:0x0088, B:286:0x00a0, B:287:0x00a6, B:291:0x00c6, B:293:0x00d0, B:299:0x00de, B:301:0x00e2, B:303:0x00e6, B:305:0x00ec, B:306:0x00f3, B:308:0x00f7, B:297:0x00da, B:288:0x00bf, B:283:0x0080, B:310:0x00fe, B:312:0x010d, B:314:0x011a, B:315:0x012a, B:316:0x012f, B:318:0x0140, B:320:0x0146, B:321:0x014b, B:323:0x014f, B:325:0x0153, B:327:0x0159, B:329:0x015d, B:330:0x015f, B:331:0x0164, B:333:0x0168, B:334:0x016d, B:336:0x0173, B:338:0x017e, B:340:0x018b, B:342:0x0195, B:344:0x01ab, B:345:0x01ce, B:347:0x01d2, B:349:0x01d6, B:350:0x01e7, B:352:0x01f3, B:354:0x01f7, B:356:0x0201, B:358:0x0205, B:359:0x0215, B:361:0x0219, B:363:0x0223, B:364:0x0234, B:366:0x0238, B:368:0x0262, B:370:0x0270, B:373:0x0297, B:377:0x02a0, B:379:0x02a6, B:382:0x02af, B:384:0x02b5), top: B:514:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:517:0x00dd A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        R1V r1v;
        C53560QOb c53560QOb;
        InterfaceC55618Rlf r1r;
        AbstractC51389OsH abstractC51389OsH;
        AbstractC53782Qb4 abstractC53782Qb4;
        C51618OwO c51618OwO;
        VelocityTracker velocityTracker;
        int iA05;
        AbstractC53782Qb4 abstractC53782Qb42;
        boolean zA1T;
        boolean z;
        boolean z2;
        boolean z3;
        VelocityTracker velocityTracker2;
        AbstractC51389OsH abstractC51389OsH2;
        long j;
        int iA052 = C0DX.A05(-995886380);
        long jNanoTime = System.nanoTime();
        try {
            C52731PsP c52731PsP = this.A0Z;
            int actionMasked = motionEvent.getActionMasked();
            int pointerCount = motionEvent.getPointerCount();
            long eventTime = motionEvent.getEventTime();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int i = 0;
            if (c52731PsP.A0W) {
                if (actionMasked == 2 && pointerCount <= 1) {
                    float fA01 = AbstractC165607oQ.A01(x, c52731PsP.A0A);
                    float f = c52731PsP.A0H;
                    if (fA01 <= f) {
                    }
                }
                c52731PsP.A0W = false;
                NOh.A02.removeCallbacksAndMessages("longPressTimeout");
                if (actionMasked != 2) {
                }
            } else if (actionMasked != 2) {
                float x2 = 0.0f;
                float y2 = 0.0f;
                for (int i2 = 0; i2 < pointerCount; i2++) {
                    x2 += motionEvent.getX(i2);
                    y2 += motionEvent.getY(i2);
                }
                float f2 = pointerCount;
                float f3 = x2 / f2;
                float f4 = y2 / f2;
                float fHypot = 0.0f;
                for (int i3 = 0; i3 < pointerCount; i3++) {
                    fHypot += (float) Math.hypot(motionEvent.getX(i3) - f3, motionEvent.getY(i3) - f4);
                }
                float f5 = fHypot / f2;
                c52731PsP.A0C = f3;
                c52731PsP.A0D = f4;
                Matrix matrix = c52731PsP.A0M;
                if (matrix != null) {
                    float[] fArr = c52731PsP.A0X;
                    fArr[0] = f3;
                    fArr[1] = f4;
                    matrix.mapPoints(fArr);
                    f3 = fArr[0];
                    f4 = fArr[1];
                }
                float f6 = 1.0f;
                if (pointerCount != c52731PsP.A0G) {
                    c52731PsP.A02 = f5;
                    c52731PsP.A06 = 1.0f;
                    if (pointerCount > 1) {
                        c52731PsP.A05 = (float) Math.toDegrees(Math.atan2(y - motionEvent.getY(1), x - motionEvent.getX(1)));
                    }
                    VelocityTracker velocityTracker3 = c52731PsP.A0N;
                    if (velocityTracker3 != null) {
                        velocityTracker3.clear();
                    }
                } else {
                    float f7 = c52731PsP.A06;
                    if (pointerCount > 1) {
                        float f8 = c52731PsP.A02;
                        float f9 = f8 != 0.0f ? f5 / f8 : 1.0f;
                        float f10 = f9 / f7;
                        zA1T = C18O.A1T((AbstractC165607oQ.A01(f10, 1.0f) > 0.01d ? 1 : (AbstractC165607oQ.A01(f10, 1.0f) == 0.01d ? 0 : -1)));
                        if (c52731PsP.A0V) {
                            float degrees = (float) Math.toDegrees(Math.atan2(y - motionEvent.getY(1), x - motionEvent.getX(1)));
                            if (c52731PsP.A0G != pointerCount) {
                                c52731PsP.A05 = degrees;
                            }
                            float f11 = degrees - c52731PsP.A05;
                            if (f11 > 180.0f) {
                                f11 -= 360.0f;
                            } else if (f11 < -180.0f) {
                                f11 += 360.0f;
                            }
                            c52731PsP.A05 = degrees;
                            if (-30.0f < f11 && f11 < 30.0f) {
                                InterfaceC55526Rjr interfaceC55526Rjr = c52731PsP.A0O;
                                float f12 = c52731PsP.A07 * f11;
                                float f13 = c52731PsP.A0C;
                                float f14 = c52731PsP.A0D;
                                AbstractC51389OsH abstractC51389OsH3 = (AbstractC51389OsH) interfaceC55526Rjr;
                                if (abstractC51389OsH3.A0X.A02) {
                                    if (abstractC51389OsH3.A0j) {
                                        A08(abstractC51389OsH3);
                                        abstractC51389OsH3.A08 = f13;
                                        abstractC51389OsH3.A09 = f14;
                                        abstractC51389OsH3.A0D(abstractC51389OsH3.A0B + f12, f13, f14);
                                        RunnableC54726RKj runnableC54726RKj = abstractC51389OsH3.A0Y;
                                        runnableC54726RKj.A00 = f12;
                                        runnableC54726RKj.A02 = 0L;
                                        abstractC51389OsH3.invalidate();
                                    } else {
                                        float f15 = abstractC51389OsH3.A0A + f12;
                                        abstractC51389OsH3.A0A = f15;
                                        if (Math.abs(f15) > 8.0f) {
                                            abstractC51389OsH3.A0j = true;
                                        }
                                    }
                                }
                                c52731PsP.A0R = true;
                            }
                            if (Math.abs(f11) > 0.5d) {
                                j = 0;
                                c52731PsP.A0L = 0L;
                            } else {
                                j = 0;
                            }
                            if (AbstractC165607oQ.A01(f5, c52731PsP.A02) > c52731PsP.A0H) {
                                c52731PsP.A0L = j;
                            }
                            f6 = f10;
                            f7 = f9;
                        }
                    } else {
                        zA1T = false;
                    }
                    float f16 = f3 - c52731PsP.A03;
                    float f17 = f4 - c52731PsP.A04;
                    if (!c52731PsP.A0T) {
                        float fA012 = AbstractC165607oQ.A01(c52731PsP.A0C, c52731PsP.A0A);
                        float f18 = c52731PsP.A0H;
                        if (fA012 > f18 || AbstractC165607oQ.A01(c52731PsP.A0D, c52731PsP.A0B) > f18) {
                            z = true;
                            if (zA1T) {
                                z = false;
                                InterfaceC55526Rjr interfaceC55526Rjr2 = c52731PsP.A0O;
                                float f19 = 1.0f * f6;
                                float f20 = c52731PsP.A0C;
                                float f21 = c52731PsP.A0D;
                                abstractC51389OsH2 = (AbstractC51389OsH) interfaceC55526Rjr2;
                                if (abstractC51389OsH2.A0X.A04) {
                                    A08(abstractC51389OsH2);
                                    abstractC51389OsH2.A08 = f20;
                                    abstractC51389OsH2.A09 = f21;
                                    if (A0A(abstractC51389OsH2, f19, f20, f21)) {
                                        RunnableC54726RKj runnableC54726RKj2 = abstractC51389OsH2.A0Y;
                                        runnableC54726RKj2.A01 = f19 - 1.0f;
                                        runnableC54726RKj2.A03 = 0L;
                                        abstractC51389OsH2.A0k = true;
                                    }
                                    abstractC51389OsH2.invalidate();
                                }
                                c52731PsP.A06 = f7;
                                z2 = true;
                            }
                            z2 = false;
                        } else {
                            z = false;
                            if (zA1T) {
                                InterfaceC55526Rjr interfaceC55526Rjr22 = c52731PsP.A0O;
                                float f192 = 1.0f * f6;
                                float f202 = c52731PsP.A0C;
                                float f212 = c52731PsP.A0D;
                                abstractC51389OsH2 = (AbstractC51389OsH) interfaceC55526Rjr22;
                                if (abstractC51389OsH2.A0X.A04) {
                                }
                                c52731PsP.A06 = f7;
                                z2 = true;
                            }
                            z2 = false;
                        }
                    } else if (c52731PsP.A0S || (f16 == 0.0f && f17 == 0.0f)) {
                    }
                    c52731PsP.A0S = z2;
                    if (z) {
                        InterfaceC55526Rjr interfaceC55526Rjr3 = c52731PsP.A0O;
                        float f22 = c52731PsP.A0C;
                        float f23 = c52731PsP.A0D;
                        float f24 = c52731PsP.A09;
                        float f25 = f16 * f24;
                        float f26 = f24 * f17;
                        AbstractC51389OsH abstractC51389OsH4 = (AbstractC51389OsH) interfaceC55526Rjr3;
                        AbstractC53782Qb4 abstractC53782Qb43 = abstractC51389OsH4.A0V;
                        if (abstractC53782Qb43 == null || !(abstractC53782Qb43 instanceof C51618OwO)) {
                            if (abstractC51389OsH4.A0X.A03) {
                                abstractC51389OsH4.requestDisallowInterceptTouchEvent(true);
                                A08(abstractC51389OsH4);
                                double d = abstractC51389OsH4.A02;
                                long j2 = abstractC51389OsH4.A0K;
                                float f27 = j2;
                                abstractC51389OsH4.A02 = A00(d - (f25 / f27));
                                abstractC51389OsH4.A03 = abstractC51389OsH4.A0B(j2, abstractC51389OsH4.A03 - (f26 / f27));
                                abstractC51389OsH4.invalidate();
                                R1V r1v2 = abstractC51389OsH4.A0T;
                                if (!r1v2.A0U.isEmpty() && (Math.abs(f25) > 1.0f || Math.abs(f26) > 1.0f)) {
                                    long jUptimeMillis = SystemClock.uptimeMillis();
                                    if (jUptimeMillis - abstractC51389OsH4.A0J >= 200) {
                                        r1v2.A04();
                                        abstractC51389OsH4.A0J = jUptimeMillis;
                                    }
                                }
                                abstractC51389OsH4.A0e = true;
                            }
                            velocityTracker2 = c52731PsP.A0N;
                            if (velocityTracker2 != null) {
                                velocityTracker2.addMovement(motionEvent);
                            }
                            z3 = true;
                        } else {
                            C51618OwO c51618OwO2 = (C51618OwO) abstractC53782Qb43;
                            if (c51618OwO2.A0C) {
                                float f28 = c51618OwO2.A02;
                                float f29 = c51618OwO2.A03;
                                if (f22 >= f28 - f29 && f22 <= f28) {
                                    float f30 = c51618OwO2.A04;
                                    if (f23 < f30 || f23 > f30 + f29) {
                                    }
                                    velocityTracker2 = c52731PsP.A0N;
                                    if (velocityTracker2 != null) {
                                    }
                                    z3 = true;
                                }
                                c51618OwO2.A0C = false;
                                c51618OwO2.A03();
                                velocityTracker2 = c52731PsP.A0N;
                                if (velocityTracker2 != null) {
                                }
                                z3 = true;
                            }
                        }
                    } else {
                        z3 = false;
                    }
                    c52731PsP.A0T = z3;
                }
                c52731PsP.A03 = f3;
                c52731PsP.A04 = f4;
                c52731PsP.A0G = pointerCount;
            } else if (actionMasked == 0) {
                c52731PsP.A0T = false;
                c52731PsP.A0S = false;
                c52731PsP.A0R = false;
                if (!c52731PsP.A0U || eventTime - c52731PsP.A0I > c52731PsP.A0F) {
                    c52731PsP.A0U = false;
                    c52731PsP.A00 = x;
                    c52731PsP.A01 = y;
                    c52731PsP.A0I = eventTime;
                    c52731PsP.A0A = x;
                    c52731PsP.A0B = y;
                    c52731PsP.A0W = true;
                    NOh.A02.postAtTime(c52731PsP.A0P, "longPressTimeout", SystemClock.uptimeMillis() + c52731PsP.A0J);
                    velocityTracker = c52731PsP.A0N;
                    if (velocityTracker != null) {
                        c52731PsP.A0N = VelocityTracker.obtain();
                    } else {
                        velocityTracker.clear();
                    }
                    c52731PsP.A0N.addMovement(motionEvent);
                    AbstractC51389OsH abstractC51389OsH5 = (AbstractC51389OsH) c52731PsP.A0O;
                    abstractC51389OsH5.A0e = false;
                    abstractC51389OsH5.A0j = false;
                    abstractC51389OsH5.A0A = 0.0f;
                    List list = abstractC51389OsH5.A0T.A0V;
                    iA05 = AnonymousClass001.A05(list);
                    AbstractC53782Qb4 abstractC53782Qb44 = null;
                    while (true) {
                        if (iA05 >= 0) {
                            abstractC53782Qb42 = abstractC53782Qb44;
                            break;
                        }
                        abstractC53782Qb42 = (AbstractC53782Qb4) list.get(iA05);
                        if (abstractC53782Qb42.A04) {
                            int iA02 = abstractC53782Qb42.A02(x, y);
                            if (iA02 == 2) {
                                break;
                            }
                            if (iA02 > i) {
                                abstractC53782Qb44 = abstractC53782Qb42;
                                i = 1;
                            }
                        }
                        iA05--;
                    }
                    abstractC51389OsH5.A0V = abstractC53782Qb42;
                    if (abstractC53782Qb42 != null) {
                        if (abstractC53782Qb42 instanceof C51616OwM) {
                            C51616OwM c51616OwM = (C51616OwM) abstractC53782Qb42;
                            if (c51616OwM.A0O) {
                                c51616OwM.A0P = true;
                                c51616OwM.A03();
                            }
                        } else if (abstractC53782Qb42 instanceof C51618OwO) {
                            abstractC53782Qb42.A03();
                        }
                    }
                } else {
                    float fA013 = AbstractC165607oQ.A01(x, c52731PsP.A00);
                    float f31 = c52731PsP.A0E;
                    if (fA013 > f31 || AbstractC165607oQ.A01(y, c52731PsP.A01) > f31) {
                    }
                    c52731PsP.A0A = x;
                    c52731PsP.A0B = y;
                    c52731PsP.A0W = true;
                    NOh.A02.postAtTime(c52731PsP.A0P, "longPressTimeout", SystemClock.uptimeMillis() + c52731PsP.A0J);
                    velocityTracker = c52731PsP.A0N;
                    if (velocityTracker != null) {
                    }
                    c52731PsP.A0N.addMovement(motionEvent);
                    AbstractC51389OsH abstractC51389OsH52 = (AbstractC51389OsH) c52731PsP.A0O;
                    abstractC51389OsH52.A0e = false;
                    abstractC51389OsH52.A0j = false;
                    abstractC51389OsH52.A0A = 0.0f;
                    List list2 = abstractC51389OsH52.A0T.A0V;
                    iA05 = AnonymousClass001.A05(list2);
                    AbstractC53782Qb4 abstractC53782Qb442 = null;
                    while (true) {
                        if (iA05 >= 0) {
                        }
                        iA05--;
                    }
                    abstractC51389OsH52.A0V = abstractC53782Qb42;
                    if (abstractC53782Qb42 != null) {
                    }
                }
            } else if (actionMasked == 1) {
                c52731PsP.A0G = 0;
                if (eventTime - c52731PsP.A0L < ViewConfiguration.getTapTimeout()) {
                    AbstractC51389OsH abstractC51389OsH6 = (AbstractC51389OsH) c52731PsP.A0O;
                    A07(abstractC51389OsH6);
                    if (abstractC51389OsH6.A0X.A04) {
                        r1v = abstractC51389OsH6.A0T;
                        c53560QOb = new C53560QOb();
                        c53560QOb.A04 = -1.0f;
                        r1r = new R1Q(abstractC51389OsH6);
                        r1v.A07(c53560QOb, r1r, 200);
                    }
                    c52731PsP.A0U = !c52731PsP.A0U;
                    abstractC51389OsH = (AbstractC51389OsH) c52731PsP.A0O;
                    A07(abstractC51389OsH);
                    if (abstractC51389OsH.A0e && !abstractC51389OsH.A0Y.A08) {
                        abstractC51389OsH.A0T.A04();
                    }
                    abstractC53782Qb4 = abstractC51389OsH.A0V;
                    if (abstractC53782Qb4 != null) {
                        if (abstractC53782Qb4 instanceof C51616OwM) {
                            C51616OwM c51616OwM2 = (C51616OwM) abstractC53782Qb4;
                            if (c51616OwM2.A0O && c51616OwM2.A0P) {
                                c51616OwM2.A0P = false;
                                c51618OwO = c51616OwM2;
                                c51618OwO.A03();
                            }
                        } else if (abstractC53782Qb4 instanceof C51618OwO) {
                            C51618OwO c51618OwO3 = (C51618OwO) abstractC53782Qb4;
                            c51618OwO3.A0C = false;
                            c51618OwO = c51618OwO3;
                            c51618OwO.A03();
                        }
                    }
                } else if (!c52731PsP.A0U || eventTime - c52731PsP.A0I >= c52731PsP.A0F) {
                    if (c52731PsP.A0T || c52731PsP.A0W) {
                        if (eventTime - c52731PsP.A0K < ViewConfiguration.getDoubleTapTimeout()) {
                            if (c52731PsP.A0R) {
                                AbstractC51389OsH abstractC51389OsH7 = (AbstractC51389OsH) c52731PsP.A0O;
                                if (abstractC51389OsH7.A0X.A02 && abstractC51389OsH7.A0j) {
                                    abstractC51389OsH7.A0i = false;
                                    abstractC51389OsH7.A0Y.A0A = true;
                                    A09(abstractC51389OsH7);
                                    abstractC51389OsH7.A0a.Cv4("rotate");
                                }
                            }
                            if (c52731PsP.A0S) {
                                AbstractC51389OsH abstractC51389OsH8 = (AbstractC51389OsH) c52731PsP.A0O;
                                if (abstractC51389OsH8.A0X.A04) {
                                    abstractC51389OsH8.A0i = false;
                                    abstractC51389OsH8.A0Y.A0B = true;
                                    A09(abstractC51389OsH8);
                                    abstractC51389OsH8.A0a.Cv4("zoom");
                                }
                            }
                        }
                        if (c52731PsP.A0T) {
                            c52731PsP.A0N.addMovement(motionEvent);
                            c52731PsP.A0N.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                            float xVelocity = c52731PsP.A0N.getXVelocity();
                            float yVelocity = c52731PsP.A0N.getYVelocity();
                            if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= c52731PsP.A08) {
                                InterfaceC55526Rjr interfaceC55526Rjr4 = c52731PsP.A0O;
                                float f32 = c52731PsP.A09;
                                float f33 = xVelocity * f32;
                                float f34 = f32 * yVelocity;
                                AbstractC51389OsH abstractC51389OsH9 = (AbstractC51389OsH) interfaceC55526Rjr4;
                                if (abstractC51389OsH9.A0X.A03) {
                                    abstractC51389OsH9.A0i = false;
                                    RunnableC54726RKj runnableC54726RKj3 = abstractC51389OsH9.A0Y;
                                    runnableC54726RKj3.A06.fling(abstractC51389OsH9.A0G, abstractC51389OsH9.A0E, (int) f33, (int) f34, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                                    runnableC54726RKj3.A0C = true;
                                    A09(abstractC51389OsH9);
                                    abstractC51389OsH9.A0a.Cv4("pan");
                                }
                            }
                        }
                    } else {
                        NOh.A02.postAtTime(c52731PsP.A0Q, "clickTimeout", SystemClock.uptimeMillis() + c52731PsP.A0F);
                    }
                    c52731PsP.A0U = !c52731PsP.A0U;
                    abstractC51389OsH = (AbstractC51389OsH) c52731PsP.A0O;
                    A07(abstractC51389OsH);
                    if (abstractC51389OsH.A0e) {
                        abstractC51389OsH.A0T.A04();
                    }
                    abstractC53782Qb4 = abstractC51389OsH.A0V;
                    if (abstractC53782Qb4 != null) {
                    }
                } else {
                    float fA014 = AbstractC165607oQ.A01(x, c52731PsP.A00);
                    float f35 = c52731PsP.A0E;
                    if (fA014 < f35 && AbstractC165607oQ.A01(y, c52731PsP.A01) < f35) {
                        NOh.A02.removeCallbacksAndMessages("clickTimeout");
                        InterfaceC55526Rjr interfaceC55526Rjr5 = c52731PsP.A0O;
                        float f36 = c52731PsP.A00;
                        float f37 = c52731PsP.A01;
                        AbstractC51389OsH abstractC51389OsH10 = (AbstractC51389OsH) interfaceC55526Rjr5;
                        A07(abstractC51389OsH10);
                        if (abstractC51389OsH10.A0X.A04) {
                            Point point = new Point((int) f36, (int) f37);
                            r1v = abstractC51389OsH10.A0T;
                            c53560QOb = new C53560QOb();
                            c53560QOb.A04 = 1.0f;
                            c53560QOb.A05 = point.x;
                            c53560QOb.A06 = point.y;
                            r1r = new R1R(abstractC51389OsH10);
                            r1v.A07(c53560QOb, r1r, 200);
                        }
                    }
                    c52731PsP.A0U = !c52731PsP.A0U;
                    abstractC51389OsH = (AbstractC51389OsH) c52731PsP.A0O;
                    A07(abstractC51389OsH);
                    if (abstractC51389OsH.A0e) {
                    }
                    abstractC53782Qb4 = abstractC51389OsH.A0V;
                    if (abstractC53782Qb4 != null) {
                    }
                }
            } else if (actionMasked == 5) {
                c52731PsP.A0L = eventTime;
            } else if (actionMasked == 6) {
                if (pointerCount == 2) {
                    c52731PsP.A0K = eventTime;
                    if (!c52731PsP.A0V) {
                        c52731PsP.A0S = false;
                        c52731PsP.A0R = false;
                    }
                }
            } else if (actionMasked == 3) {
                c52731PsP.A0G = 0;
                VelocityTracker velocityTracker4 = c52731PsP.A0N;
                if (velocityTracker4 != null) {
                    velocityTracker4.recycle();
                    c52731PsP.A0N = null;
                }
            }
            AbstractC50864Ofz.A1N(C53996QlE.A0W, jNanoTime);
            C0DX.A0B(331451852, iA052);
            return true;
        } catch (Throwable th) {
            AbstractC50864Ofz.A1N(C53996QlE.A0W, jNanoTime);
            C0DX.A0B(-1976329213, iA052);
            throw th;
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        int iA06 = C0DX.A06(1534762860);
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            A01();
        } else {
            A02();
        }
        C0DX.A0C(1664356537, iA06);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        boolean z = this.A0o;
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (z) {
            return parcelableOnSaveInstanceState;
        }
        Bundle bundleA0G = C18N.A0G();
        onSaveInstanceState(bundleA0G);
        bundleA0G.putParcelable("parentBundle", parcelableOnSaveInstanceState);
        return bundleA0G;
    }
}
