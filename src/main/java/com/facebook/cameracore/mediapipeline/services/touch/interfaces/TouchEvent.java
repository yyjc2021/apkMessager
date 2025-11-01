package com.facebook.cameracore.mediapipeline.services.touch.interfaces;

/* loaded from: classes11.dex */
public class TouchEvent {
    public final TouchEventType eventType;

    /* renamed from: id */
    public final long f3505id;
    public final long time;

    /* renamed from: x */
    public final float f3506x;

    /* renamed from: y */
    public final float f3507y;

    public enum TouchEventType {
        DOWN,
        UP,
        MOVE,
        CANCEL
    }

    public TouchEvent(float f, float f2, long j, TouchEventType touchEventType, long j2, boolean z, float f3, float f4) {
        this.f3505id = j;
        this.eventType = touchEventType;
        this.time = j2;
        if (z || f3 <= 0.0f || f4 <= 0.0f) {
            this.f3506x = f;
        } else {
            this.f3506x = (f * f3) / f4;
            f2 = (f2 * f4) / f3;
        }
        this.f3507y = f2;
    }

    public String getTouchEventTypeName() {
        return this.eventType.name();
    }
}
