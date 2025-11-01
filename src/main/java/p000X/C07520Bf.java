package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.facebook.resources.compat.RedexResourcesCompat;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.0Bf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C07520Bf {
    public VelocityTracker A03;
    public float A04;
    public final Context A05;
    public final C0KK A06;
    public int A00 = -1;
    public int A02 = -1;
    public int A01 = -1;
    public final int[] A07 = {Integer.MAX_VALUE, 0};

    public static int A02(Resources resources, InterfaceC60096U7q interfaceC60096U7q, int i, int i2) {
        int dimensionPixelSize;
        return i != -1 ? (i == 0 || (dimensionPixelSize = resources.getDimensionPixelSize(i)) < 0) ? i2 : dimensionPixelSize : interfaceC60096U7q.AWH().intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(Context context, final ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 34) {
            return C0V1.A00(viewConfiguration, i, i2, i3);
        }
        InputDevice device = InputDevice.getDevice(i);
        if (device != null) {
            z = device.getMotionRange(i2, i3) != null;
        }
        if (!z) {
            return Integer.MIN_VALUE;
        }
        Resources resources = context.getResources();
        int identifier = (i3 == 4194304 && i2 == 26) ? RedexResourcesCompat.getIdentifier(resources, "config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android") : -1;
        viewConfiguration.getClass();
        return A02(resources, new InterfaceC60096U7q() { // from class: X.0Uz
            @Override // p000X.InterfaceC60096U7q
            public final Integer AWH() {
                return Integer.valueOf(viewConfiguration.getScaledMaximumFlingVelocity());
            }
        }, identifier, Integer.MIN_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A01(Context context, final ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 34) {
            return C0V1.A01(viewConfiguration, i, i2, i3);
        }
        InputDevice device = InputDevice.getDevice(i);
        if (device != null) {
            z = device.getMotionRange(i2, i3) != null;
        }
        if (!z) {
            return Integer.MAX_VALUE;
        }
        Resources resources = context.getResources();
        int identifier = (i3 == 4194304 && i2 == 26) ? RedexResourcesCompat.getIdentifier(resources, "config_viewMinRotaryEncoderFlingVelocity", "dimen", "android") : -1;
        viewConfiguration.getClass();
        return A02(resources, new InterfaceC60096U7q() { // from class: X.0V0
            @Override // p000X.InterfaceC60096U7q
            public final Integer AWH() {
                return Integer.valueOf(viewConfiguration.getScaledMinimumFlingVelocity());
            }
        }, identifier, Integer.MAX_VALUE);
    }

    public void A03(MotionEvent motionEvent, int i) {
        boolean z;
        long j;
        int source = motionEvent.getSource();
        int deviceId = motionEvent.getDeviceId();
        if (this.A02 == source && this.A01 == deviceId && this.A00 == i) {
            z = false;
        } else {
            Context context = this.A05;
            int[] iArr = this.A07;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            iArr[0] = A01(context, viewConfiguration, motionEvent.getDeviceId(), i, motionEvent.getSource());
            iArr[1] = A00(context, viewConfiguration, motionEvent.getDeviceId(), i, motionEvent.getSource());
            this.A02 = source;
            this.A01 = deviceId;
            this.A00 = i;
            z = true;
        }
        int[] iArr2 = this.A07;
        if (iArr2[0] == Integer.MAX_VALUE) {
            VelocityTracker velocityTracker = this.A03;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.A03 = null;
                return;
            }
            return;
        }
        VelocityTracker velocityTrackerObtain = this.A03;
        if (velocityTrackerObtain == null) {
            velocityTrackerObtain = VelocityTracker.obtain();
            this.A03 = velocityTrackerObtain;
        }
        AbstractC11510Up.A01(motionEvent, velocityTrackerObtain);
        velocityTrackerObtain.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, Float.MAX_VALUE);
        C11520Uq c11520Uq = (C11520Uq) AbstractC11510Up.A00.get(velocityTrackerObtain);
        if (c11520Uq != null) {
            int i2 = c11520Uq.A02;
            float fSqrt = 0.0f;
            if (i2 >= 2) {
                int i3 = c11520Uq.A01;
                int i4 = ((i3 + 20) - (i2 - 1)) % 20;
                long[] jArr = c11520Uq.A04;
                long j2 = jArr[i3];
                while (true) {
                    j = jArr[i4];
                    if (j2 - j <= 100) {
                        break;
                    }
                    i2--;
                    c11520Uq.A02 = i2;
                    i4 = (i4 + 1) % 20;
                }
                if (i2 >= 2) {
                    if (i2 == 2) {
                        int i5 = (i4 + 1) % 20;
                        if (j != jArr[i5]) {
                            fSqrt = c11520Uq.A03[i5] / (r0 - j);
                        }
                    } else {
                        int i6 = 0;
                        float fAbs = 0.0f;
                        for (int i7 = 0; i7 < i2 - 1; i7++) {
                            int i8 = i7 + i4;
                            int i9 = (i8 + 1) % 20;
                            if (jArr[i9] != jArr[i8 % 20]) {
                                i6++;
                                float fSqrt2 = (fAbs < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
                                float f = c11520Uq.A03[i9] / (jArr[i9] - r17);
                                fAbs += (f - fSqrt2) * Math.abs(f);
                                if (i6 == 1) {
                                    fAbs *= 0.5f;
                                }
                            }
                        }
                        fSqrt = (fAbs < 0.0f ? -1.0f : 1.0f) * ((float) Math.sqrt(Math.abs(fAbs) * 2.0f));
                    }
                }
            }
            float f2 = fSqrt * 1000.0f;
            c11520Uq.A00 = f2;
            float fAbs2 = Math.abs(Float.MAX_VALUE);
            float f3 = -fAbs2;
            if (f2 < f3) {
                c11520Uq.A00 = f3;
            } else if (f2 > fAbs2) {
                c11520Uq.A00 = fAbs2;
            }
        }
        float fA00 = AbstractC11510Up.A00(velocityTrackerObtain, i);
        C0KK c0kk = this.A06;
        float fBBo = fA00 * c0kk.BBo();
        float fSignum = Math.signum(fBBo);
        if (z || (fSignum != Math.signum(this.A04) && fSignum != 0.0f)) {
            c0kk.DDG();
        }
        if (Math.abs(fBBo) >= iArr2[0]) {
            float fMax = Math.max(-r2, Math.min(fBBo, iArr2[1]));
            this.A04 = c0kk.DC0(fMax) ? fMax : 0.0f;
        }
    }

    public C07520Bf(Context context, C0KK c0kk) {
        this.A05 = context;
        this.A06 = c0kk;
    }
}
