package p000X;

import android.hardware.Camera;
import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import android.util.SparseArray;

/* renamed from: X.0Il */
/* loaded from: classes.dex */
public final class C09090Il extends C0Kd {
    public long A00;
    public long A01;
    public final SparseArray A03 = new SparseArray();
    public final SparseArray A04 = new SparseArray();
    public boolean A02 = true;

    public static synchronized long A00(SparseArray sparseArray, int i) {
        long jLongValue;
        long jUptimeMillis = SystemClock.uptimeMillis();
        Long l = (Long) sparseArray.get(i);
        if (l != null) {
            jLongValue = jUptimeMillis - l.longValue();
            sparseArray.remove(i);
        } else {
            AbstractC09940Nm.A00("CameraMetricsCollector", "Stopped recording details for a camera that hasn't been added yet", null);
            jLongValue = 0;
        }
        return jLongValue;
    }

    public static synchronized void A01(SparseArray sparseArray, int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (sparseArray.get(i) == null) {
            sparseArray.append(i, Long.valueOf(jUptimeMillis));
        }
    }

    public static void A02(Object obj) {
        if (!(obj instanceof Camera) && !(obj instanceof CameraDevice)) {
            throw AnonymousClass001.A0L("Must pass in a Camera or a CameraDevice");
        }
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ AbstractC14600ds A03() {
        return new C0Ij();
    }

    @Override // p000X.C0Kd
    public /* bridge */ /* synthetic */ boolean A04(AbstractC14600ds abstractC14600ds) {
        C0Ij c0Ij = (C0Ij) abstractC14600ds;
        synchronized (this) {
            AbstractC14690e1.A00(c0Ij);
            if (!this.A02) {
                return false;
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j = this.A00;
            SparseArray sparseArray = this.A03;
            int size = sparseArray.size();
            long jLongValue = 0;
            for (int i = 0; i < size; i++) {
                jLongValue += jUptimeMillis - ((Long) sparseArray.valueAt(i)).longValue();
            }
            c0Ij.cameraOpenTimeMs = j + jLongValue;
            long j2 = this.A01;
            SparseArray sparseArray2 = this.A04;
            int size2 = sparseArray2.size();
            long jLongValue2 = 0;
            for (int i2 = 0; i2 < size2; i2++) {
                jLongValue2 += jUptimeMillis - ((Long) sparseArray2.valueAt(i2)).longValue();
            }
            c0Ij.cameraPreviewTimeMs = j2 + jLongValue2;
            return true;
        }
    }
}
