package p000X;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import com.facebook.cameracore.mediapipeline.dataproviders.motion.implementation.MotionDataSourceWrapper;
import com.facebook.cameracore.mediapipeline.services.weather.AltitudeData;
import com.facebook.native_bridge.NativeDataPromise;
import com.facebook.smartcapture.docauth.CaptureState;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S1M implements SensorEventListener {

    /* renamed from: $t */
    public final int f3303$t;
    public final Object A00;

    public S1M(Object obj, int i) {
        this.f3303$t = i;
        this.A00 = obj;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        C58795Tcn c58795Tcn;
        WeakReference weakReference;
        QFn qFn;
        switch (this.f3303$t) {
            case 0:
                C58795Tcn c58795Tcn2 = (C58795Tcn) this.A00;
                synchronized (c58795Tcn2) {
                    if (c58795Tcn2.A04 && (sensorEvent.sensor.getType() == 11 || sensorEvent.sensor.getType() == 15 || sensorEvent.sensor.getType() == 20)) {
                        float[] fArr = c58795Tcn2.A0R;
                        SensorManager.getRotationMatrixFromVector(fArr, sensorEvent.values);
                        int rotation = c58795Tcn2.A0M.getDefaultDisplay().getRotation();
                        float[] fArr2 = c58795Tcn2.A0S;
                        int i = 129;
                        int i2 = 3;
                        if (rotation == 1) {
                            i = 3;
                            i2 = 129;
                        } else if (rotation != 2) {
                            i = 1;
                            if (rotation == 3) {
                                i = 131;
                                i2 = 1;
                            }
                        } else {
                            i2 = 131;
                        }
                        SensorManager.remapCoordinateSystem(fArr, i, i2, fArr2);
                        float[] fArr3 = c58795Tcn2.A0T;
                        fArr3[0] = fArr2[0];
                        fArr3[1] = fArr2[2];
                        fArr3[2] = -fArr2[1];
                        fArr3[3] = 0.0f;
                        fArr3[4] = fArr2[8];
                        fArr3[5] = fArr2[10];
                        fArr3[6] = -fArr2[9];
                        fArr3[7] = 0.0f;
                        fArr3[8] = -fArr2[4];
                        fArr3[9] = -fArr2[6];
                        fArr3[10] = fArr2[5];
                        fArr3[11] = 0.0f;
                        fArr3[12] = 0.0f;
                        fArr3[13] = 0.0f;
                        fArr3[14] = 0.0f;
                        fArr3[15] = 1.0f;
                        if (!c58795Tcn2.A05) {
                            float[] fArr4 = sensorEvent.values;
                            if (fArr4[0] != 0.0f || fArr4[1] != 0.0f || fArr4[2] != 0.0f) {
                                SensorManager.getOrientation(fArr3, new float[3]);
                                c58795Tcn2.A00 = (float) Math.toDegrees(r1[2]);
                                c58795Tcn2.A05 = true;
                            }
                        }
                        Matrix.rotateM(fArr3, 0, c58795Tcn2.A00, 0.0f, 1.0f, 0.0f);
                        Matrix.invertM(fArr3, 0, fArr3, 0);
                        c58795Tcn2.A02 = sensorEvent.timestamp;
                        C58795Tcn.A00(c58795Tcn2);
                    }
                }
                return;
            case 1:
                C58795Tcn c58795Tcn3 = (C58795Tcn) this.A00;
                synchronized (c58795Tcn3) {
                    if (c58795Tcn3.A04 && sensorEvent.sensor.getType() == 1) {
                        float[] fArr5 = c58795Tcn3.A0P;
                        float[] fArr6 = sensorEvent.values;
                        fArr5[0] = fArr6[0];
                        fArr5[1] = fArr6[1];
                        fArr5[2] = fArr6[2];
                        c58795Tcn3.A02 = sensorEvent.timestamp;
                    }
                }
                return;
            case 2:
                c58795Tcn = (C58795Tcn) this.A00;
                synchronized (c58795Tcn) {
                    if (c58795Tcn.A04 && sensorEvent.sensor.getType() == 9) {
                        float[] fArr7 = c58795Tcn.A0Q;
                        float[] fArr8 = sensorEvent.values;
                        fArr7[0] = fArr8[0];
                        fArr7[1] = fArr8[1];
                        fArr7[2] = fArr8[2];
                        c58795Tcn.A02 = sensorEvent.timestamp;
                        break;
                    }
                }
                break;
            case 3:
                c58795Tcn = (C58795Tcn) this.A00;
                synchronized (c58795Tcn) {
                    if (c58795Tcn.A04 && sensorEvent.sensor.getType() == 4) {
                        float[] fArr9 = c58795Tcn.A0U;
                        float[] fArr10 = sensorEvent.values;
                        fArr9[0] = fArr10[0];
                        fArr9[1] = fArr10[1];
                        fArr9[2] = fArr10[2];
                        c58795Tcn.A02 = sensorEvent.timestamp;
                        break;
                    }
                }
                break;
            case 4:
                Iterator it = ((C58795Tcn) this.A00).A0O.iterator();
                while (it.hasNext()) {
                    ((MotionDataSourceWrapper) it.next()).onRawSensorMeasurementChanged(EnumC56717STa.A00, sensorEvent.values, sensorEvent.timestamp);
                }
                return;
            case 5:
                Iterator it2 = ((C58795Tcn) this.A00).A0O.iterator();
                while (it2.hasNext()) {
                    ((MotionDataSourceWrapper) it2.next()).onRawSensorMeasurementChanged(EnumC56717STa.A01, sensorEvent.values, sensorEvent.timestamp);
                }
                return;
            case 6:
                Iterator it3 = ((C58795Tcn) this.A00).A0O.iterator();
                while (it3.hasNext()) {
                    ((MotionDataSourceWrapper) it3.next()).onRawSensorMeasurementChanged(EnumC56717STa.A02, sensorEvent.values, sensorEvent.timestamp);
                }
                return;
            case 7:
                C49182Nio c49182Nio = (C49182Nio) this.A00;
                float f = sensorEvent.values[0];
                if (c49182Nio.A06.isEmpty()) {
                    return;
                }
                double d = c49182Nio.A00;
                if (d != -1.0d) {
                    float altitude = SensorManager.getAltitude((float) d, f);
                    String str = c49182Nio.A06;
                    AltitudeData altitudeData = new AltitudeData();
                    altitudeData.altitudeMeters = altitude;
                    altitudeData.altitudeFeet = altitude / 0.3048f;
                    altitudeData.preferredAltitudeUnit = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c49182Nio.A01 = altitudeData;
                    NativeDataPromise nativeDataPromise = c49182Nio.A04;
                    if (nativeDataPromise == null || !c49182Nio.A07) {
                        return;
                    }
                    c49182Nio.A07 = false;
                    nativeDataPromise.setValue(altitudeData);
                    return;
                }
                return;
            default:
                C24750yX.A0G(sensorEvent, 0);
                TDJ tdj = (TDJ) this.A00;
                float[] fArr11 = tdj.A04;
                float fA01 = 0.0f;
                int i3 = 0;
                do {
                    float f2 = fArr11[i3] * 0.8f;
                    float[] fArr12 = sensorEvent.values;
                    float f3 = f2 + (fArr12[i3] * 0.19999999f);
                    fArr11[i3] = f3;
                    fA01 += AbstractC165607oQ.A01(fArr12[i3], f3);
                    i3++;
                } while (i3 < 3);
                boolean z = fA01 < 0.65f;
                if (z != tdj.A02 && (weakReference = tdj.A01) != null && (qFn = (QFn) weakReference.get()) != null) {
                    R8C r8c = qFn.A00;
                    InterfaceC55868RrM interfaceC55868RrM = (InterfaceC55868RrM) r8c.A0I.get();
                    if (r8c.A04 == CaptureState.HOLDING_STEADY && interfaceC55868RrM != null) {
                        interfaceC55868RrM.D4i(z);
                    }
                }
                tdj.A02 = z;
                return;
        }
    }
}
