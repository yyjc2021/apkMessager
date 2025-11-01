package p000X;

import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.PanGesture;
import com.facebook.cameracore.mediapipeline.services.touch.implementation.RawTouchGesture;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.Gesture;
import com.facebook.cameracore.mediapipeline.services.touch.interfaces.TouchEvent;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TSB {
    public static final int A0L = ViewConfiguration.getLongPressTimeout();
    public static final int A0M = ViewConfiguration.getTapTimeout();
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public int A04;
    public Handler A05;
    public GestureDetector A06;
    public MotionEvent A07;
    public C58427TEv A08;
    public Boolean A09;
    public Boolean A0A;
    public Boolean A0B;
    public Boolean A0C;
    public Boolean A0D;
    public Float A0E;
    public Float A0F;
    public Float A0G;
    public Float A0H;
    public Runnable A0I;
    public Map A0J;
    public boolean A0K;

    public static void A00(TSB tsb, float f, float f2, float f3, float f4, long j) {
        C58427TEv c58427TEv = tsb.A08;
        TouchEvent touchEvent = new TouchEvent(f3, f4, j, TouchEvent.TouchEventType.UP, System.currentTimeMillis(), c58427TEv.A02, c58427TEv.A00, c58427TEv.A01);
        TVk tVk = c58427TEv.A03;
        TVk.A06(tVk, touchEvent);
        Map map = tVk.A0I;
        Number number = (Number) map.remove(Long.valueOf(j));
        if (number != null) {
            if (map.isEmpty() && TVk.A08(tVk, number.longValue())) {
                tVk.A0O.add(number);
                return;
            }
            RawTouchGesture rawTouchGesture = new RawTouchGesture(number.longValue(), f3, f4, Gesture.GestureState.ENDED, c58427TEv.A02, c58427TEv.A00, c58427TEv.A01);
            rawTouchGesture.translateX = f3 - f;
            rawTouchGesture.translateY = f4 - f2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TVk.A05(tVk, rawTouchGesture);
        }
    }

    public static void A01(TSB tsb, float f, float f2, long j) {
        C58427TEv c58427TEv = tsb.A08;
        TouchEvent touchEvent = new TouchEvent(f, f2, j, TouchEvent.TouchEventType.DOWN, System.currentTimeMillis(), c58427TEv.A02, c58427TEv.A00, c58427TEv.A01);
        TVk tVk = c58427TEv.A03;
        TVk.A06(tVk, touchEvent);
        Map map = tVk.A0I;
        Long lValueOf = Long.valueOf(j);
        if (map.containsKey(lValueOf)) {
            return;
        }
        long j2 = tVk.A03;
        tVk.A03 = 1 + j2;
        Map map2 = tVk.A0I;
        Long lValueOf2 = Long.valueOf(j2);
        map2.put(lValueOf, lValueOf2);
        tVk.A0K.put(lValueOf2, SUE.HIT_TESTING);
        RawTouchGesture rawTouchGesture = new RawTouchGesture(j2, f, f2, Gesture.GestureState.BEGAN, c58427TEv.A02, c58427TEv.A00, c58427TEv.A01);
        rawTouchGesture.translateX = 0.0f;
        rawTouchGesture.translateY = 0.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TVk.A05(tVk, rawTouchGesture);
    }

    public void A02(float f, float f2, float f3, float f4) {
        long jA00;
        Boolean bool = this.A0D;
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        float f5 = f - this.A02;
        this.A0E = Float.valueOf(f5);
        float f6 = f2 - this.A03;
        this.A0F = Float.valueOf(f6);
        Float fValueOf = this.A0G;
        if (fValueOf == null) {
            fValueOf = Float.valueOf(f3);
            this.A0G = fValueOf;
            this.A0H = Float.valueOf(f4);
        }
        C58427TEv c58427TEv = this.A08;
        float fFloatValue = fValueOf.floatValue();
        float fFloatValue2 = this.A0H.floatValue();
        TVk tVk = c58427TEv.A03;
        Map map = tVk.A0J;
        Gesture.GestureType gestureType = Gesture.GestureType.PAN;
        if (map.containsKey(gestureType)) {
            jA00 = AbstractC56225RyY.A0T(gestureType, map);
            if (TVk.A08(tVk, jA00)) {
                return;
            }
        } else {
            jA00 = TVk.A00(tVk, gestureType);
            PanGesture panGesture = new PanGesture(jA00, f5, f6, Gesture.GestureState.BEGAN, c58427TEv.A02, c58427TEv.A00, c58427TEv.A01);
            panGesture.translateX = f5 - fFloatValue;
            panGesture.translateY = f6 - fFloatValue2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            TVk.A05(tVk, panGesture);
        }
        PanGesture panGesture2 = new PanGesture(jA00, f5, f6, Gesture.GestureState.CHANGED, c58427TEv.A02, c58427TEv.A00, c58427TEv.A01);
        panGesture2.translateX = f5 - fFloatValue;
        panGesture2.translateY = f6 - fFloatValue2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TVk.A05(tVk, panGesture2);
    }
}
