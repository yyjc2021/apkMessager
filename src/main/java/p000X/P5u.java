package p000X;

import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P5u extends SurfaceHolderCallbackC54152QxE implements ViewTreeObserver.OnGlobalLayoutListener {
    public static ViewTreeObserver A0E;
    public Surface A00;
    public SurfaceControl A01;
    public Function0 A02;
    public SurfaceControl A03;
    public SurfaceControl A04;
    public Double A05;
    public Integer A06;
    public Integer A07;
    public Integer A08;
    public Integer A09;
    public final InterfaceC55712RnD A0A;
    public final Handler A0B;
    public final SurfaceView A0C;
    public final InterfaceC56177RxH A0D;

    public P5u(Handler handler, SurfaceControl surfaceControl, SurfaceView surfaceView, InterfaceC55869RrO interfaceC55869RrO, C50968Oho c50968Oho, InterfaceC55712RnD interfaceC55712RnD, InterfaceC56177RxH interfaceC56177RxH) {
        C24750yX.A0G(surfaceView, 3);
        super.A01 = interfaceC55869RrO;
        super.A02 = c50968Oho;
        super.A03 = interfaceC56177RxH;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = surfaceView;
        this.A01 = surfaceControl;
        this.A0D = interfaceC56177RxH;
        this.A0B = handler;
        this.A0A = interfaceC55712RnD;
    }

    private final void A01() {
        ViewGroup.LayoutParams layoutParams = this.A0C.getLayoutParams();
        if (layoutParams != null) {
            Integer num = this.A07;
            Integer num2 = this.A06;
            Double d = this.A05;
            if (d != null) {
                if (num != null && num2 != null) {
                    int iIntValue = num.intValue();
                    if (AbstractC36435HSq.A0D(layoutParams.height, num2.intValue()) <= 5 && AbstractC36435HSq.A0D(layoutParams.width, iIntValue) <= 5) {
                        return;
                    }
                }
                this.A07 = Integer.valueOf(layoutParams.width);
                this.A06 = Integer.valueOf(layoutParams.height);
                A02(this, d, super.A02.A05);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0056 A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:3:0x0008, B:6:0x0015, B:8:0x0021, B:9:0x0027, B:11:0x002b, B:12:0x0031, B:14:0x0035, B:16:0x003d, B:20:0x004c, B:22:0x0056, B:30:0x006e, B:31:0x0080, B:33:0x0084, B:35:0x008a, B:37:0x008e, B:43:0x009a, B:45:0x009e, B:47:0x00a6, B:54:0x00c1, B:56:0x00c8, B:58:0x00d1, B:60:0x00d9, B:62:0x00ee, B:63:0x00f3, B:50:0x00b3, B:17:0x0040, B:18:0x0045), top: B:70:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:3:0x0008, B:6:0x0015, B:8:0x0021, B:9:0x0027, B:11:0x002b, B:12:0x0031, B:14:0x0035, B:16:0x003d, B:20:0x004c, B:22:0x0056, B:30:0x006e, B:31:0x0080, B:33:0x0084, B:35:0x008a, B:37:0x008e, B:43:0x009a, B:45:0x009e, B:47:0x00a6, B:54:0x00c1, B:56:0x00c8, B:58:0x00d1, B:60:0x00d9, B:62:0x00ee, B:63:0x00f3, B:50:0x00b3, B:17:0x0040, B:18:0x0045), top: B:70:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b3 A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:3:0x0008, B:6:0x0015, B:8:0x0021, B:9:0x0027, B:11:0x002b, B:12:0x0031, B:14:0x0035, B:16:0x003d, B:20:0x004c, B:22:0x0056, B:30:0x006e, B:31:0x0080, B:33:0x0084, B:35:0x008a, B:37:0x008e, B:43:0x009a, B:45:0x009e, B:47:0x00a6, B:54:0x00c1, B:56:0x00c8, B:58:0x00d1, B:60:0x00d9, B:62:0x00ee, B:63:0x00f3, B:50:0x00b3, B:17:0x0040, B:18:0x0045), top: B:70:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb A[PHI: r0
      0x00bb: PHI (r0v23 boolean) = (r0v10 boolean), (r0v29 boolean) binds: [B:51:0x00b9, B:48:0x00af] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c8 A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:3:0x0008, B:6:0x0015, B:8:0x0021, B:9:0x0027, B:11:0x002b, B:12:0x0031, B:14:0x0035, B:16:0x003d, B:20:0x004c, B:22:0x0056, B:30:0x006e, B:31:0x0080, B:33:0x0084, B:35:0x008a, B:37:0x008e, B:43:0x009a, B:45:0x009e, B:47:0x00a6, B:54:0x00c1, B:56:0x00c8, B:58:0x00d1, B:60:0x00d9, B:62:0x00ee, B:63:0x00f3, B:50:0x00b3, B:17:0x0040, B:18:0x0045), top: B:70:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d9 A[Catch: all -> 0x0108, TryCatch #0 {all -> 0x0108, blocks: (B:3:0x0008, B:6:0x0015, B:8:0x0021, B:9:0x0027, B:11:0x002b, B:12:0x0031, B:14:0x0035, B:16:0x003d, B:20:0x004c, B:22:0x0056, B:30:0x006e, B:31:0x0080, B:33:0x0084, B:35:0x008a, B:37:0x008e, B:43:0x009a, B:45:0x009e, B:47:0x00a6, B:54:0x00c1, B:56:0x00c8, B:58:0x00d1, B:60:0x00d9, B:62:0x00ee, B:63:0x00f3, B:50:0x00b3, B:17:0x0040, B:18:0x0045), top: B:70:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(P5u p5u, Double d, Integer num) {
        int i;
        int i2;
        Integer num2;
        boolean zAreEqual;
        int i3;
        Integer num3;
        ViewGroup viewGroup;
        C02M.A05("GrootControlSurfaceViewListenerImpl.reparent", -493340913);
        try {
            if (p5u.A01.isValid()) {
                SurfaceView surfaceView = p5u.A0C;
                SurfaceControl surfaceControl = surfaceView.getSurfaceControl();
                C50968Oho c50968Oho = ((SurfaceHolderCallbackC54152QxE) p5u).A02;
                int width = c50968Oho.A0Z ? surfaceView.getLayoutParams().width : surfaceView.getWidth();
                int height = c50968Oho.A0Z ? surfaceView.getLayoutParams().height : surfaceView.getHeight();
                if (c50968Oho.A0b) {
                    ViewParent parent = surfaceView.getParent();
                    if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null) {
                        i3 = 1744061134;
                    } else {
                        width = viewGroup.getWidth();
                        height = viewGroup.getHeight();
                        if (d != null) {
                            p5u.A05 = Double.valueOf(d.doubleValue());
                        }
                        if (width > 0 || height <= 0 || num == null || d == null) {
                            i = 0;
                            i2 = 0;
                        } else {
                            int[] iArrA00 = AbstractC203979mI.A00(d.doubleValue(), width, height, num.intValue(), c50968Oho.A0E);
                            i2 = iArrA00[0];
                            i = iArrA00[1];
                        }
                        num2 = p5u.A09;
                        if ((num2 != null || i2 != num2.intValue() || (num3 = p5u.A08) == null || i != num3.intValue()) && i2 != 0) {
                            boolean z = i == 0;
                            if (c50968Oho.A0X) {
                                if (C24750yX.areEqual(surfaceControl, p5u.A04)) {
                                    zAreEqual = true;
                                    if (C24750yX.areEqual(p5u.A01, p5u.A03)) {
                                        if (z) {
                                            i3 = -2114131946;
                                        }
                                    }
                                    C53775Qar c53775Qar = new C53775Qar(c50968Oho);
                                    if (!zAreEqual) {
                                        c53775Qar.A04(p5u.A01, surfaceControl);
                                        if (c50968Oho.A0X) {
                                            p5u.A04 = surfaceControl;
                                            p5u.A03 = p5u.A01;
                                        }
                                    }
                                    if (!z) {
                                        p5u.A09 = Integer.valueOf(i2);
                                        p5u.A08 = Integer.valueOf(i);
                                        c53775Qar.A03(p5u.A01, i2, i);
                                        if (c50968Oho.A0K) {
                                            ((SurfaceHolderCallbackC54152QxE) p5u).A01.D6O(i2, i);
                                        }
                                    }
                                    c53775Qar.A05(p5u.A01, true);
                                    c53775Qar.A01(p5u.A01);
                                    i3 = -1727549949;
                                }
                                zAreEqual = false;
                                C53775Qar c53775Qar2 = new C53775Qar(c50968Oho);
                                if (!zAreEqual) {
                                }
                                if (!z) {
                                }
                                c53775Qar2.A05(p5u.A01, true);
                                c53775Qar2.A01(p5u.A01);
                                i3 = -1727549949;
                            } else {
                                zAreEqual = C24750yX.areEqual(surfaceControl, p5u.A01);
                                if (!zAreEqual) {
                                    C53775Qar c53775Qar22 = new C53775Qar(c50968Oho);
                                    if (!zAreEqual) {
                                    }
                                    if (!z) {
                                    }
                                    c53775Qar22.A05(p5u.A01, true);
                                    c53775Qar22.A01(p5u.A01);
                                    i3 = -1727549949;
                                }
                            }
                        }
                    }
                } else {
                    if (d != null) {
                    }
                    if (width > 0) {
                        i = 0;
                        i2 = 0;
                        num2 = p5u.A09;
                        if (num2 != null) {
                            if (i == 0) {
                            }
                            if (c50968Oho.A0X) {
                            }
                        } else {
                            if (i == 0) {
                            }
                            if (c50968Oho.A0X) {
                            }
                        }
                    }
                }
            } else {
                i3 = -1308420180;
            }
            C02M.A00(i3);
        } catch (Throwable th) {
            C02M.A00(644162033);
            throw th;
        }
    }

    public final void A04() {
        C02M.A05("GrootControlSurfaceViewListenerImpl.surfaceDestroyed", -1817980355);
        try {
            C50968Oho c50968Oho = super.A02;
            if (c50968Oho.A0W) {
                C02M.A05("GrootControlSurfaceViewListenerImpl.detachSurfaceControl", 1176656503);
                try {
                    C53775Qar c53775Qar = new C53775Qar(super.A02);
                    c53775Qar.A04(this.A01, null);
                    c53775Qar.A03(this.A01, 0, 0);
                    c53775Qar.A05(this.A01, false);
                    c53775Qar.A02(this.A01);
                    c53775Qar.A01(this.A01);
                    C02M.A00(1245868800);
                    InterfaceC56177RxH interfaceC56177RxH = this.A0D;
                    if (interfaceC56177RxH != null) {
                        interfaceC56177RxH.ByP(super.A00);
                    }
                    this.A09 = null;
                    this.A08 = null;
                    this.A07 = null;
                    this.A06 = null;
                } catch (Throwable th) {
                    C02M.A00(1573849403);
                    throw th;
                }
            } else {
                if (!c50968Oho.A07) {
                    Surface surface = super.A00;
                    if (surface != null) {
                        A03(surface);
                    }
                    super.A00 = null;
                    InterfaceC55712RnD interfaceC55712RnD = this.A0A;
                    if (interfaceC55712RnD != null) {
                        interfaceC55712RnD.D56(null);
                    }
                }
                new C55261ReD(this).invoke();
            }
            if (c50968Oho.A08) {
                if (c50968Oho.A0B) {
                    ViewTreeObserver viewTreeObserver = A0E;
                    if (viewTreeObserver != null) {
                        viewTreeObserver.removeOnGlobalLayoutListener(this);
                    }
                } else {
                    this.A0C.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
            if (c50968Oho.A0d && c50968Oho.A0B) {
                A0E = null;
            }
            C02M.A00(-110161528);
        } catch (Throwable th2) {
            C02M.A00(190062690);
            throw th2;
        }
    }

    public final void A05(SurfaceControl surfaceControl) {
        this.A01 = surfaceControl;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        A01();
    }

    @Override // p000X.SurfaceHolderCallbackC54152QxE, android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        C24750yX.A0G(surfaceHolder, 0);
        C02M.A05("GrootControlSurfaceViewListenerImpl.surfaceChanged", -72859773);
        try {
            super.surfaceChanged(surfaceHolder, i, i2, i3);
            if (super.A02.A0U) {
                A01();
            }
            C02M.A00(60403078);
        } catch (Throwable th) {
            C02M.A00(-2121292464);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0098 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:3:0x000c, B:5:0x0012, B:7:0x0016, B:9:0x0021, B:8:0x001e, B:11:0x002b, B:13:0x002f, B:15:0x0036, B:17:0x003e, B:19:0x0042, B:21:0x0052, B:23:0x0057, B:25:0x005b, B:26:0x005e, B:28:0x0062, B:29:0x0069, B:31:0x006d, B:33:0x0073, B:35:0x0077, B:36:0x007b, B:38:0x0083, B:39:0x0086, B:41:0x008a, B:43:0x008e, B:44:0x0091, B:46:0x0098, B:47:0x009a, B:49:0x00a3, B:51:0x00b0, B:52:0x00b7), top: B:62:0x000c, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a3 A[Catch: all -> 0x00d1, TryCatch #0 {all -> 0x00d1, blocks: (B:3:0x000c, B:5:0x0012, B:7:0x0016, B:9:0x0021, B:8:0x001e, B:11:0x002b, B:13:0x002f, B:15:0x0036, B:17:0x003e, B:19:0x0042, B:21:0x0052, B:23:0x0057, B:25:0x005b, B:26:0x005e, B:28:0x0062, B:29:0x0069, B:31:0x006d, B:33:0x0073, B:35:0x0077, B:36:0x007b, B:38:0x0083, B:39:0x0086, B:41:0x008a, B:43:0x008e, B:44:0x0091, B:46:0x0098, B:47:0x009a, B:49:0x00a3, B:51:0x00b0, B:52:0x00b7), top: B:62:0x000c, inners: #1 }] */
    @Override // p000X.SurfaceHolderCallbackC54152QxE, android.view.SurfaceHolder.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        InterfaceC55870RrP interfaceC55870RrP;
        Double d;
        int i;
        Surface surface;
        Surface surface2;
        C24750yX.A0G(surfaceHolder, 0);
        C02M.A05("GrootControlSurfaceViewListenerImpl.surfaceCreated", -1589674046);
        try {
            C50968Oho c50968Oho = super.A02;
            if (c50968Oho.A0S) {
                Handler handler = this.A0B;
                if (handler != null) {
                    handler.post(new ROE(surfaceHolder));
                } else {
                    surfaceHolder.getSurface().release();
                }
            }
            if (c50968Oho.A0Y && (surface = super.A00) != null && surface.isValid() && this.A01.isValid() && (surface2 = super.A00) != null) {
                try {
                    super.A01.D56(surface2);
                    A02(this, c50968Oho.A04, c50968Oho.A05);
                    InterfaceC56177RxH interfaceC56177RxH = this.A0D;
                    if (interfaceC56177RxH != null) {
                        interfaceC56177RxH.ByO();
                    }
                    i = -659046772;
                } catch (Exception e) {
                    InterfaceC56177RxH interfaceC56177RxH2 = this.A0D;
                    if (interfaceC56177RxH2 != null) {
                        interfaceC56177RxH2.ByQ(e);
                    }
                }
            } else {
                Surface surface3 = this.A00;
                Surface surface4 = surface3;
                if (surface3 == null) {
                    surface4 = new Surface(this.A01);
                }
                Object objInvoke = surface4;
                if (c50968Oho.A0P) {
                    boolean zIsValid = surface4.isValid();
                    objInvoke = surface4;
                    if (!zIsValid) {
                        Function0 function0 = this.A02;
                        objInvoke = surface4;
                        if (function0 != null) {
                            objInvoke = function0.invoke();
                        }
                    }
                }
                Surface surface5 = (Surface) objInvoke;
                super.A00 = surface5;
                InterfaceC55712RnD interfaceC55712RnD = this.A0A;
                if (interfaceC55712RnD != null) {
                    interfaceC55712RnD.D56(surface5);
                }
                if (this.A00 != null) {
                    interfaceC55870RrP = super.A03;
                    if (interfaceC55870RrP != null) {
                        interfaceC55870RrP.CYb(surface5);
                    }
                    this.A00 = null;
                    d = c50968Oho.A04;
                    if (d == null) {
                        d = this.A05;
                    }
                    A02(this, d, c50968Oho.A05);
                    if (c50968Oho.A08) {
                        SurfaceView surfaceView = this.A0C;
                        surfaceView.getViewTreeObserver().addOnGlobalLayoutListener(this);
                        if (c50968Oho.A0B) {
                            A0E = surfaceView.getViewTreeObserver();
                        }
                    }
                    i = 1831791043;
                } else {
                    C24750yX.A0G(surface5, 0);
                    super.A00 = surface5;
                    super.A01.D56(surface5);
                    interfaceC55870RrP = super.A03;
                    if (interfaceC55870RrP != null) {
                        interfaceC55870RrP.CYb(surface5);
                    }
                    this.A00 = null;
                    d = c50968Oho.A04;
                    if (d == null) {
                    }
                    A02(this, d, c50968Oho.A05);
                    if (c50968Oho.A08) {
                    }
                    i = 1831791043;
                }
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1147929758);
            throw th;
        }
    }

    @Override // p000X.SurfaceHolderCallbackC54152QxE, android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        A04();
    }
}
