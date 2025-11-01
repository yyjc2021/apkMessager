package p000X;

import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import java.lang.ref.WeakReference;

/* loaded from: classes11.dex */
public final class TDJ {
    public SensorManager A00;
    public WeakReference A01;
    public boolean A02;
    public final float[] A04 = new float[3];
    public final SensorEventListener A03 = new S1M(this, 8);
}
