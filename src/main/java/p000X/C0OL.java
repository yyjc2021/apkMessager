package p000X;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0OL, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0OL {
    @NeverInline
    public static void A00(SensorEventListener sensorEventListener, SensorManager sensorManager) {
        C0CD c0cd = C0CC.A00;
        if (sensorEventListener == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        c0cd.A06(sensorEventListener, null);
        sensorManager.unregisterListener(sensorEventListener);
    }

    public static boolean A01(Sensor sensor, SensorEventListener sensorEventListener, SensorManager sensorManager, int i) {
        boolean zRegisterListener = sensorManager.registerListener(sensorEventListener, sensor, i);
        if (zRegisterListener) {
            C0CD c0cd = C0CC.A00;
            C24750yX.A0F(sensorEventListener);
            C24750yX.A0F(sensor);
            c0cd.A05(sensorEventListener, sensor);
        }
        return zRegisterListener;
    }
}
