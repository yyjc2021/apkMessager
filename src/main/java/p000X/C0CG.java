package p000X;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;

/* renamed from: X.0CG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0CG {
    public final Sensor A00;
    public final SensorEventListener A01;

    public C0CG(SensorEventListener sensorEventListener, Sensor sensor) {
        this.A01 = sensorEventListener;
        this.A00 = sensor;
    }
}
