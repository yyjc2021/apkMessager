package p000X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* renamed from: X.0ys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24930ys implements SensorEventListener {
    public Sensor A00;
    public SensorManager A01;
    public AnonymousClass117 A02;
    public C25090zq A03;

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int i;
        AnonymousClass115 anonymousClass115;
        float[] fArr = sensorEvent.values;
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        boolean z = ((double) (((f * f) + (f2 * f2)) + (f3 * f3))) > 169.0d;
        long j = sensorEvent.timestamp;
        C25090zq c25090zq = this.A03;
        long j2 = j - 500000000;
        while (true) {
            i = c25090zq.A01;
            if (i < 4 || (anonymousClass115 = c25090zq.A03) == null || j2 - anonymousClass115.A00 <= 0) {
                break;
            }
            if (anonymousClass115.A02) {
                c25090zq.A00--;
            }
            c25090zq.A01 = i - 1;
            AnonymousClass115 anonymousClass1152 = anonymousClass115.A01;
            c25090zq.A03 = anonymousClass1152;
            if (anonymousClass1152 == null) {
                c25090zq.A02 = null;
            }
            C10Q c10q = c25090zq.A04;
            anonymousClass115.A01 = c10q.A00;
            c10q.A00 = anonymousClass115;
        }
        C10Q c10q2 = c25090zq.A04;
        AnonymousClass115 anonymousClass1153 = c10q2.A00;
        if (anonymousClass1153 == null) {
            anonymousClass1153 = new AnonymousClass115();
        } else {
            c10q2.A00 = anonymousClass1153.A01;
        }
        anonymousClass1153.A00 = j;
        anonymousClass1153.A02 = z;
        anonymousClass1153.A01 = null;
        AnonymousClass115 anonymousClass1154 = c25090zq.A02;
        if (anonymousClass1154 != null) {
            anonymousClass1154.A01 = anonymousClass1153;
        }
        c25090zq.A02 = anonymousClass1153;
        AnonymousClass115 anonymousClass1155 = c25090zq.A03;
        if (anonymousClass1155 == null) {
            c25090zq.A03 = anonymousClass1153;
            anonymousClass1155 = anonymousClass1153;
        }
        int i2 = i + 1;
        c25090zq.A01 = i2;
        if (z) {
            c25090zq.A00++;
        }
        if (anonymousClass1155 == null || j - anonymousClass1155.A00 < 250000000 || c25090zq.A00 < (i2 >> 1) + (i2 >> 2)) {
            return;
        }
        c25090zq.A00();
        this.A02.BS9();
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }
}
