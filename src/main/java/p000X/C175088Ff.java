package p000X;

import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.os.Looper;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.8Ff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C175088Ff {
    public static final C175088Ff A0N = new C175088Ff();
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public SurfaceTexture A04;
    public C8L2 A05;
    public A73 A06;
    public C54057QnH A07;
    public String A0A;
    public boolean A0B;
    public FutureTask A0D;
    public volatile Camera A0J;
    public volatile boolean A0K;
    public volatile boolean A0L;
    public volatile boolean A0M;
    public InterfaceC22015AeD A08 = null;
    public boolean A0C = false;
    public Runnable A09 = null;
    public final Object A0I = new Object();
    public final Object A0H = new Object();
    public final Object A0F = new Object();
    public final CopyOnWriteArraySet A0G = new CopyOnWriteArraySet();
    public final Camera.ErrorCallback A0E = new C175098Fg(this);

    public static int A00(C8L2 c8l2, int i) {
        int i2 = 0;
        if (i != 0) {
            if (i == 1) {
                i2 = 90;
            } else if (i == 2) {
                i2 = 180;
            } else if (i == 3) {
                i2 = 270;
            }
        }
        C8L2 c8l22 = C8L2.FRONT;
        C8L2.A00(c8l2);
        Camera.CameraInfo cameraInfo = c8l2.mCameraInfo;
        if (cameraInfo == null) {
            cameraInfo = C8L2.A00;
        }
        int i3 = cameraInfo.orientation;
        return (c8l2 == c8l22 ? 360 - ((i3 + i2) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) : (i3 - i2) + HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH;
    }

    public static void A01(C175088Ff c175088Ff) {
        if (c175088Ff.A0J != null) {
            c175088Ff.A0K = false;
            Camera camera = c175088Ff.A0J;
            synchronized (c175088Ff.A0H) {
                c175088Ff.A0J = null;
            }
            C54057QnH c54057QnH = c175088Ff.A07;
            synchronized (c54057QnH) {
                c54057QnH.A06 = null;
            }
            synchronized (c175088Ff.A0F) {
                if (c175088Ff.A0L) {
                    C0R8.A02(camera);
                    c175088Ff.A0L = false;
                }
            }
            C0R8.A00(camera);
        }
    }

    public static void A02(C175088Ff c175088Ff) {
        synchronized (c175088Ff.A0H) {
            if (c175088Ff.A0J != null) {
                if (!c175088Ff.A07()) {
                    throw new C21678AWa(c175088Ff, "Failed to detect auto-focus support.");
                }
                if (c175088Ff.A07.A0E()) {
                    c175088Ff.A0J.cancelAutoFocus();
                }
            }
        }
    }

    public static void A03(C175088Ff c175088Ff, C54057QnH c54057QnH, int i, int i2) {
        if (!c175088Ff.A07()) {
            throw new C21678AWa(c175088Ff, "Failed to detect auto-focus support.");
        }
        if (c175088Ff.A07.A0E()) {
            Runnable runnable = c175088Ff.A09;
            if (runnable != null) {
                C8L6.A01.removeCallbacks(runnable);
            }
            if (c175088Ff.A0B) {
                A02(c175088Ff);
                c175088Ff.A0B = false;
            }
            c175088Ff.A0B = true;
            c175088Ff.A0J.autoFocus(new A72(c175088Ff, c54057QnH, i, i2));
        }
    }

    public static void A04(C175088Ff c175088Ff, boolean z) {
        synchronized (c175088Ff.A0I) {
            C54057QnH c54057QnH = c175088Ff.A07;
            if (c54057QnH != null) {
                c54057QnH.A0D(z);
            }
        }
    }

    public int A05() {
        int zoom;
        if (!A07()) {
            throw new C21678AWa(this, "Failed to get current zoom level");
        }
        C54057QnH c54057QnH = this.A07;
        synchronized (c54057QnH) {
            zoom = c54057QnH.A00.getZoom();
        }
        return zoom;
    }

    public void A06(InterfaceC22097Aff interfaceC22097Aff) {
        FutureTask futureTask = this.A0D;
        if (futureTask != null && !futureTask.isDone()) {
            C8L6.A01(interfaceC22097Aff, this.A0D);
            return;
        }
        this.A0M = true;
        ThreadPoolExecutor threadPoolExecutor = C8L6.A04;
        synchronized (C8L6.class) {
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw AnonymousClass001.A0T("Background tasks may only be terminated on the UI thread");
            }
            HashSet hashSet = C8L6.A03;
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                C8L6.A04.remove((Runnable) it.next());
            }
            hashSet.clear();
            HashSet hashSet2 = C8L6.A02;
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                FutureTask futureTask2 = (FutureTask) it2.next();
                futureTask2.cancel(false);
                C8L6.A00.remove(futureTask2);
            }
            hashSet2.clear();
            C8L6.A00.shutdown();
            try {
                C8L6.A00.awaitTermination(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
            }
            C8L6.A00 = C8L6.A00();
        }
        if (A07()) {
            if (!A07()) {
                throw new C21678AWa(this, "Failed to set flash mode.");
            }
            C54057QnH c54057QnH = this.A07;
            if (c54057QnH != null) {
                c54057QnH.A09("off");
            }
        }
        FutureTask futureTask3 = new FutureTask(new CallableC187768sW(this, 2));
        this.A0D = futureTask3;
        C8L6.A02(interfaceC22097Aff, futureTask3);
    }

    @NeverInline
    public boolean A07() {
        return this.A0J != null && this.A0K;
    }

    public Object clone() throws CloneNotSupportedException {
        super.clone();
        throw new CloneNotSupportedException();
    }
}
