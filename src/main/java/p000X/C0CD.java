package p000X;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.os.SystemClock;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0CD, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0CD extends C0Kd {
    public volatile boolean A03 = true;
    public final ArrayList A02 = new ArrayList();
    public final C0SJ A00 = new C0SJ(0);
    public final C0CE A01 = new C0CE(true);

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0CE(false);
    }

    public synchronized void A05(SensorEventListener sensorEventListener, Sensor sensor) {
        if (this.A03) {
            this.A02.add(new C0CG(sensorEventListener, sensor));
            C0SJ c0sj = this.A00;
            C0CH c0ch = (C0CH) c0sj.get(sensor);
            if (c0ch == null) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C0CH c0ch2 = new C0CH();
                c0ch2.A01 = jElapsedRealtime;
                c0ch2.A00 = 1;
                c0sj.put(sensor, c0ch2);
            } else {
                c0ch.A00++;
            }
        }
    }

    public synchronized void A06(SensorEventListener sensorEventListener, Sensor sensor) {
        int i;
        if (this.A03) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Iterator it = this.A02.iterator();
            while (it.hasNext()) {
                C0CG c0cg = (C0CG) it.next();
                if (sensorEventListener == c0cg.A01 && (sensor == null || sensor == c0cg.A00)) {
                    it.remove();
                    C0SJ c0sj = this.A00;
                    Sensor sensor2 = c0cg.A00;
                    C0CH c0ch = (C0CH) c0sj.get(sensor2);
                    if (c0ch != null && (i = c0ch.A00) != 0) {
                        if (i > 1) {
                            c0ch.A00 = i - 1;
                        } else {
                            c0sj.remove(sensor2);
                            int type = sensor2.getType();
                            C0CE c0ce = this.A01;
                            C0CF c0cf = (C0CF) c0ce.sensorConsumption.get(type, null);
                            if (c0cf == null) {
                                c0cf = new C0CF();
                                c0ce.sensorConsumption.put(type, c0cf);
                            }
                            long j = jElapsedRealtime - c0ch.A01;
                            c0cf.activeTimeMs += j;
                            c0ce.total.activeTimeMs += j;
                            double power = ((sensor2.getPower() * j) / 3600.0d) / 1000.0d;
                            c0cf.powerMah += power;
                            c0ce.total.powerMah += power;
                            if (sensor2.isWakeUpSensor()) {
                                c0cf.wakeUpTimeMs += j;
                                c0ce.total.wakeUpTimeMs += j;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0CE c0ce = (C0CE) abstractC14600ds;
        synchronized (this) {
            AbstractC14690e1.A00(c0ce);
            if (!this.A03) {
                return false;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            c0ce.A0A(this.A01);
            C0SJ c0sj = this.A00;
            int size = c0sj.size();
            for (int i = 0; i < size; i++) {
                Sensor sensor = (Sensor) c0sj.A04(i);
                C0CH c0ch = (C0CH) c0sj.A06(i);
                if (c0ch.A00 > 0) {
                    long j = jElapsedRealtime - c0ch.A01;
                    double power = ((sensor.getPower() * j) / 3600.0d) / 1000.0d;
                    C0CF c0cf = c0ce.total;
                    c0cf.activeTimeMs += j;
                    c0cf.powerMah += power;
                    boolean zIsWakeUpSensor = sensor.isWakeUpSensor();
                    if (zIsWakeUpSensor) {
                        c0ce.total.wakeUpTimeMs += j;
                    }
                    if (c0ce.isAttributionEnabled) {
                        int type = sensor.getType();
                        SparseArray sparseArray = c0ce.sensorConsumption;
                        C0CF c0cf2 = (C0CF) sparseArray.get(type);
                        if (c0cf2 == null) {
                            c0cf2 = new C0CF();
                            sparseArray.put(type, c0cf2);
                        }
                        c0cf2.activeTimeMs += j;
                        c0cf2.powerMah += power;
                        if (zIsWakeUpSensor) {
                            c0cf2.wakeUpTimeMs += j;
                        }
                    }
                }
            }
            return true;
        }
    }
}
