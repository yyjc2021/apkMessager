package com.facebook.cameracore.mediapipeline.services.touch.interfaces;

/* loaded from: classes11.dex */
public abstract class Gesture {
    public final GestureState gestureState;

    /* renamed from: id */
    public final long f3502id;

    /* renamed from: x */
    public final float f3503x;

    /* renamed from: y */
    public final float f3504y;

    public enum GestureState {
        BEGAN,
        CHANGED,
        ENDED,
        CANCELLED,
        FAILED
    }

    public enum GestureType {
        TAP,
        PAN,
        PINCH,
        ROTATE,
        LONG_PRESS,
        RAW_TOUCH
    }

    public Gesture(long j, float f, float f2, GestureState gestureState, boolean z, float f3, float f4) {
        this.f3502id = j;
        this.gestureState = gestureState;
        if (z || f3 <= 0.0f || f4 <= 0.0f) {
            this.f3503x = f;
        } else {
            this.f3503x = (f * f3) / f4;
            f2 = (f2 * f4) / f3;
        }
        this.f3504y = f2;
    }

    public String getGestureStateName() {
        return this.gestureState.name();
    }

    public abstract GestureType getGestureType();

    public String getGestureTypeName() {
        return getGestureType().name();
    }
}
