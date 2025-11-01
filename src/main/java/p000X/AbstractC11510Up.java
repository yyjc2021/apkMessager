package p000X;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.0Up, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC11510Up {
    public static Map A00 = Collections.synchronizedMap(new WeakHashMap());

    public static float A00(VelocityTracker velocityTracker, int i) {
        if (Build.VERSION.SDK_INT >= 34) {
            return AbstractC11500Uo.A00(velocityTracker, i);
        }
        if (i == 1) {
            return velocityTracker.getYVelocity();
        }
        C11520Uq c11520Uq = (C11520Uq) A00.get(velocityTracker);
        if (c11520Uq == null || i != 26) {
            return 0.0f;
        }
        return c11520Uq.A00;
    }

    public static void A01(MotionEvent motionEvent, VelocityTracker velocityTracker) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT >= 34 || motionEvent.getSource() != 4194304) {
            return;
        }
        Map map = A00;
        if (!map.containsKey(velocityTracker)) {
            map.put(velocityTracker, new C11520Uq());
        }
        C11520Uq c11520Uq = (C11520Uq) map.get(velocityTracker);
        long eventTime = motionEvent.getEventTime();
        int i = c11520Uq.A02;
        if (i != 0 && eventTime - c11520Uq.A04[c11520Uq.A01] > 40) {
            c11520Uq.A02 = 0;
            i = 0;
            c11520Uq.A00 = 0.0f;
        }
        int i2 = (c11520Uq.A01 + 1) % 20;
        c11520Uq.A01 = i2;
        if (i != 20) {
            c11520Uq.A02 = i + 1;
        }
        c11520Uq.A03[i2] = motionEvent.getAxisValue(26);
        c11520Uq.A04[c11520Uq.A01] = eventTime;
    }
}
