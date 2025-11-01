package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.Choreographer;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.facebook.base.init.AsyncCirclesProgressIndicator;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0MW, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0MW extends SurfaceView implements SurfaceHolder.Callback2 {
    public int A00;
    public int A01;
    public int A02;
    public Handler A03;
    public Choreographer.FrameCallback A04;
    public SurfaceHolder A05;
    public boolean A06;
    public Thread A07;

    private synchronized void A00(int i) {
        if (this.A02 != i) {
            this.A03.obtainMessage(1, i, 0).sendToTarget();
            while (this.A02 != i) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    throw new AssertionError();
                }
            }
        }
    }

    public void A03() throws InterruptedException {
        synchronized (this) {
            Thread thread = this.A07;
            if (thread == null) {
                return;
            }
            while (this.A03 == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    throw new AssertionError();
                }
            }
            A00(0);
            this.A03.obtainMessage(0).sendToTarget();
            try {
                thread.join();
                synchronized (this) {
                    if (this.A03 != null) {
                        throw new AssertionError();
                    }
                    if (this.A07 != thread) {
                        Log.e("fb-AsyncView", "thread class member changed unexpectedly");
                    } else {
                        this.A07 = null;
                    }
                }
            } catch (InterruptedException e) {
                throw AnonymousClass001.A0J(e);
            }
        }
    }

    public synchronized void A04() {
        if (this.A07 == null) {
            Thread thread = new Thread() { // from class: X.0Fi
                public static final String __redex_internal_original_name = "AsyncView$1";

                {
                    super("AsyncView");
                }

                /* JADX WARN: Type inference failed for: r0v0, types: [X.0Fk] */
                public static ChoreographerFrameCallbackC08450Fk A00(final C0MW c0mw) {
                    return new Choreographer.FrameCallback() { // from class: X.0Fk
                        @Override // android.view.Choreographer.FrameCallback
                        public void doFrame(long j) {
                            C0MW c0mw2 = c0mw;
                            synchronized (c0mw2) {
                                C0MW.A02(c0mw2);
                                c0mw2.A06 = false;
                                if (c0mw2.A02 == 1) {
                                    SurfaceHolder surfaceHolder = c0mw2.A05;
                                    C0MW.A02(c0mw2);
                                    c0mw2.A05(surfaceHolder);
                                    if (c0mw2.A01 > 0) {
                                        c0mw2.A00++;
                                        c0mw2.notifyAll();
                                    }
                                }
                            }
                        }
                    };
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    final C0MW c0mw = this.A00;
                    synchronized (c0mw) {
                        Looper.prepare();
                        c0mw.A03 = new Handler() { // from class: X.0Fj
                            /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[Catch: all -> 0x0087, TryCatch #0 {, blocks: (B:4:0x0003, B:10:0x000d, B:12:0x001c, B:21:0x003e, B:34:0x006f, B:35:0x007d, B:13:0x0023, B:15:0x0027, B:17:0x002b, B:19:0x0032, B:20:0x003a, B:30:0x0062, B:33:0x0068, B:23:0x0044, B:25:0x0048, B:27:0x0056, B:29:0x005a, B:36:0x007e), top: B:42:0x0003 }] */
                            @Override // android.os.Handler
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public void handleMessage(Message message) {
                                C0MW c0mw2 = c0mw;
                                synchronized (c0mw2) {
                                    int i = message.what;
                                    if (i != 0) {
                                        if (i == 1) {
                                            int i2 = c0mw2.A02;
                                            if (i2 == 1) {
                                                if (message.arg1 == 0) {
                                                    C0MW.A02(c0mw2);
                                                    if (c0mw2.A06) {
                                                        A00(c0mw2.A04);
                                                        c0mw2.A06 = false;
                                                    }
                                                    c0mw2.A02 = message.arg1;
                                                } else {
                                                    int i3 = message.arg1;
                                                    if (i3 != 0 && i3 != 1) {
                                                        throw AnonymousClass001.A0J("unrecognized state");
                                                    }
                                                }
                                            } else if (i2 == 0 && message.arg1 == 1) {
                                                C0MW.A02(c0mw2);
                                                c0mw2.A02 = message.arg1;
                                                C0MW.A02(c0mw2);
                                                if (c0mw2.A02 == 1 && !c0mw2.A06) {
                                                    C0MW.A01(c0mw2.A04);
                                                    c0mw2.A06 = true;
                                                }
                                            }
                                        } else {
                                            if (i != 2) {
                                                throw AnonymousClass001.A0J(AnonymousClass001.A0Z(message, "unknown message ", AnonymousClass001.A0k()));
                                            }
                                            SurfaceHolder surfaceHolder = c0mw2.A05;
                                            System.nanoTime();
                                            C0MW.A02(c0mw2);
                                            c0mw2.A05(surfaceHolder);
                                            if (c0mw2.A01 > 0) {
                                                c0mw2.A00++;
                                            }
                                        }
                                        c0mw2.notifyAll();
                                    } else {
                                        Looper.myLooper().quit();
                                    }
                                }
                            }

                            @NeverInline
                            public static void A00(Choreographer.FrameCallback frameCallback) {
                                Choreographer.getInstance().removeFrameCallback(frameCallback);
                            }
                        };
                        c0mw.A04 = A00(c0mw);
                        final AsyncCirclesProgressIndicator asyncCirclesProgressIndicator = (AsyncCirclesProgressIndicator) c0mw;
                        C0MW.A02(asyncCirclesProgressIndicator);
                        final Handler handler = new Handler();
                        handler.post(new Runnable() { // from class: X.0Fl
                            public static final String __redex_internal_original_name = "AsyncCirclesProgressIndicator$1";

                            @Override // java.lang.Runnable
                            public void run() {
                                AsyncCirclesProgressIndicator asyncCirclesProgressIndicator2 = asyncCirclesProgressIndicator;
                                asyncCirclesProgressIndicator2.A00++;
                                C0MW.A02(asyncCirclesProgressIndicator2);
                                if (((C0MW) asyncCirclesProgressIndicator2).A02 == 1 && !((C0MW) asyncCirclesProgressIndicator2).A06) {
                                    C0MW.A01(((C0MW) asyncCirclesProgressIndicator2).A04);
                                    ((C0MW) asyncCirclesProgressIndicator2).A06 = true;
                                }
                                handler.postDelayed(this, 160L);
                            }
                        });
                        c0mw.notifyAll();
                    }
                    Looper.loop();
                    synchronized (c0mw) {
                        C0MW.A02(c0mw);
                        c0mw.A03 = null;
                        c0mw.A04 = null;
                    }
                }
            };
            this.A07 = thread;
            thread.start();
        }
    }

    public abstract void A05(SurfaceHolder surfaceHolder);

    @Override // android.view.SurfaceHolder.Callback
    public synchronized void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        A00(0);
        this.A05 = surfaceHolder;
        A00(1);
    }

    @Override // android.view.SurfaceHolder.Callback
    public synchronized void surfaceCreated(SurfaceHolder surfaceHolder) {
        A04();
        while (this.A03 == null) {
            try {
                wait();
            } catch (InterruptedException unused) {
                throw new AssertionError();
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public synchronized void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        A00(0);
        this.A03.removeMessages(2);
        this.A05 = null;
    }

    @Override // android.view.SurfaceHolder.Callback2
    public synchronized void surfaceRedrawNeeded(SurfaceHolder surfaceHolder) {
        this.A03.obtainMessage(2).sendToTarget();
        this.A01++;
        int i = this.A00;
        while (i == this.A00) {
            try {
                wait();
            } catch (InterruptedException e) {
                throw AnonymousClass001.A0J(e);
            }
        }
        this.A01--;
    }

    public static void A01(Choreographer.FrameCallback frameCallback) {
        Choreographer.getInstance().postFrameCallback(frameCallback);
    }

    public static final void A02(C0MW c0mw) {
        if (Thread.currentThread() != c0mw.A07) {
            throw AnonymousClass001.A0J("method called on wrong thread");
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-877390583);
        super.onAttachedToWindow();
        C0DX.A0C(-898155097, iA06);
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onDetachedFromWindow() throws InterruptedException {
        int iA06 = C0DX.A06(1318101975);
        A03();
        super.onDetachedFromWindow();
        C0DX.A0C(1632027957, iA06);
    }
}
