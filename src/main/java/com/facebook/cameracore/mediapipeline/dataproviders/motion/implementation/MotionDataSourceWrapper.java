package com.facebook.cameracore.mediapipeline.dataproviders.motion.implementation;

import android.hardware.Sensor;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.opengl.Matrix;
import android.os.Handler;
import com.facebook.jni.HybridData;
import p000X.C0CC;
import p000X.C0CD;
import p000X.C0OL;
import p000X.C24750yX;
import p000X.C58795Tcn;
import p000X.C8E9;
import p000X.EnumC56717STa;
import p000X.InterfaceC55532Rjx;

/* loaded from: classes11.dex */
public class MotionDataSourceWrapper {
    public final InterfaceC55532Rjx mDataSource;
    public final HybridData mHybridData = initHybrid();
    public boolean mIsAlive = true;

    public MotionDataSourceWrapper(InterfaceC55532Rjx interfaceC55532Rjx) {
        this.mDataSource = interfaceC55532Rjx;
        ((C58795Tcn) interfaceC55532Rjx).A0O.add(this);
    }

    public static void A00(Sensor sensor, SensorEventListener sensorEventListener, SensorManager sensorManager, Handler handler, int i) {
        if (sensorManager.registerListener(sensorEventListener, sensor, i, handler)) {
            C0CD c0cd = C0CC.A00;
            C24750yX.A0F(sensorEventListener);
            c0cd.A05(sensorEventListener, sensor);
        }
    }

    private native HybridData initHybrid();

    private native void setData(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, long j);

    private native void setRawSensorResult(int i, float[] fArr, long j);

    public void destroy() {
        this.mIsAlive = false;
        this.mHybridData.resetNative();
    }

    public int getExecutionMode() {
        return 1 - ((C58795Tcn) this.mDataSource).A0N.intValue() != 0 ? 0 : 1;
    }

    public boolean hasRawData() {
        C58795Tcn c58795Tcn = (C58795Tcn) this.mDataSource;
        return (c58795Tcn.A09 == null && c58795Tcn.A0A == null && c58795Tcn.A0B == null) ? false : true;
    }

    public boolean isSensorAvailable(int i) {
        Sensor sensor;
        C58795Tcn c58795Tcn = (C58795Tcn) this.mDataSource;
        if (i == 0) {
            sensor = c58795Tcn.A0D;
        } else if (i == 1) {
            sensor = c58795Tcn.A07;
        } else if (i == 2) {
            sensor = c58795Tcn.A08;
        } else {
            if (i != 3) {
                return false;
            }
            sensor = c58795Tcn.A0C;
        }
        return sensor != null;
    }

    public void onDataChanged(float[] fArr, float[] fArr2, float[] fArr3, float[] fArr4, long j) {
        if (this.mIsAlive) {
            setData(fArr, fArr2, fArr3, fArr4, j);
        }
    }

    public void onRawSensorMeasurementChanged(EnumC56717STa enumC56717STa, float[] fArr, long j) {
        if (this.mIsAlive) {
            setRawSensorResult(enumC56717STa.mCppValue, fArr, j);
        }
    }

    public void start() {
        C58795Tcn c58795Tcn = (C58795Tcn) this.mDataSource;
        synchronized (c58795Tcn) {
            if (!c58795Tcn.A04) {
                c58795Tcn.A04 = true;
                c58795Tcn.A05 = false;
                int iIntValue = c58795Tcn.A0N.intValue();
                if (iIntValue == 0) {
                    SensorManager sensorManager = c58795Tcn.A0L;
                    if (sensorManager != null) {
                        Handler handlerA00 = c58795Tcn.A03;
                        if (handlerA00 == null) {
                            handlerA00 = C8E9.A00(null, C8E9.A02, "SensorMotionDataSource", 0);
                            c58795Tcn.A03 = handlerA00;
                        }
                        c58795Tcn.A01 = 2;
                        Sensor sensor = c58795Tcn.A0D;
                        if (sensor != null) {
                            A00(sensor, c58795Tcn.A0K, sensorManager, handlerA00, c58795Tcn.A06);
                        }
                        Sensor sensor2 = c58795Tcn.A07;
                        if (sensor2 != null) {
                            A00(sensor2, c58795Tcn.A0E, sensorManager, c58795Tcn.A03, c58795Tcn.A06);
                        }
                        Sensor sensor3 = c58795Tcn.A08;
                        if (sensor3 != null) {
                            A00(sensor3, c58795Tcn.A0F, sensorManager, c58795Tcn.A03, c58795Tcn.A06);
                        }
                        Sensor sensor4 = c58795Tcn.A0C;
                        if (sensor4 != null) {
                            A00(sensor4, c58795Tcn.A0J, sensorManager, c58795Tcn.A03, c58795Tcn.A06);
                        }
                        Sensor sensor5 = c58795Tcn.A09;
                        if (sensor5 != null) {
                            A00(sensor5, c58795Tcn.A0G, sensorManager, c58795Tcn.A03, c58795Tcn.A06);
                        }
                        Sensor sensor6 = c58795Tcn.A0A;
                        if (sensor6 != null) {
                            A00(sensor6, c58795Tcn.A0H, sensorManager, c58795Tcn.A03, c58795Tcn.A06);
                        }
                        Sensor sensor7 = c58795Tcn.A0B;
                        if (sensor7 != null) {
                            A00(sensor7, c58795Tcn.A0I, sensorManager, c58795Tcn.A03, c58795Tcn.A06);
                        }
                    }
                } else if (iIntValue == 1) {
                    Matrix.setIdentityM(c58795Tcn.A0T, 0);
                    Matrix.setIdentityM(c58795Tcn.A0R, 0);
                    Matrix.setIdentityM(c58795Tcn.A0S, 0);
                    float[] fArr = c58795Tcn.A0P;
                    float[] fArr2 = C58795Tcn.A0V;
                    fArr[0] = fArr2[0];
                    fArr[1] = fArr2[1];
                    fArr[2] = fArr2[2];
                    float[] fArr3 = c58795Tcn.A0Q;
                    float[] fArr4 = C58795Tcn.A0W;
                    fArr3[0] = fArr4[0];
                    fArr3[1] = fArr4[1];
                    fArr3[2] = fArr4[2];
                    float[] fArr5 = c58795Tcn.A0U;
                    float[] fArr6 = C58795Tcn.A0X;
                    fArr5[0] = fArr6[0];
                    fArr5[1] = fArr6[1];
                    fArr5[2] = fArr6[2];
                    c58795Tcn.A01 = 0;
                    C58795Tcn.A00(c58795Tcn);
                }
            }
        }
    }

    public void stop() {
        C58795Tcn c58795Tcn = (C58795Tcn) this.mDataSource;
        synchronized (c58795Tcn) {
            if (c58795Tcn.A04) {
                int iIntValue = c58795Tcn.A0N.intValue();
                if (iIntValue == 0) {
                    SensorManager sensorManager = c58795Tcn.A0L;
                    if (sensorManager != null) {
                        if (c58795Tcn.A0D != null) {
                            C0OL.A00(c58795Tcn.A0K, sensorManager);
                        }
                        if (c58795Tcn.A07 != null) {
                            C0OL.A00(c58795Tcn.A0E, sensorManager);
                        }
                        if (c58795Tcn.A08 != null) {
                            C0OL.A00(c58795Tcn.A0F, sensorManager);
                        }
                        if (c58795Tcn.A0C != null) {
                            C0OL.A00(c58795Tcn.A0J, sensorManager);
                        }
                        if (c58795Tcn.A09 != null) {
                            C0OL.A00(c58795Tcn.A0G, sensorManager);
                        }
                        if (c58795Tcn.A0A != null) {
                            C0OL.A00(c58795Tcn.A0H, sensorManager);
                        }
                        if (c58795Tcn.A0B != null) {
                            C0OL.A00(c58795Tcn.A0I, sensorManager);
                        }
                        Handler handler = c58795Tcn.A03;
                        if (handler != null) {
                            C8E9.A01(handler, false, false);
                            c58795Tcn.A03 = null;
                        }
                    }
                } else if (iIntValue == 1) {
                    c58795Tcn.A00 = 0.0f;
                    int i = 0;
                    c58795Tcn.A05 = false;
                    do {
                        c58795Tcn.A0T[i] = 0.0f;
                        c58795Tcn.A0R[i] = 0.0f;
                        c58795Tcn.A0S[i] = 0.0f;
                        i++;
                    } while (i < 16);
                    int i2 = 0;
                    do {
                        c58795Tcn.A0P[i2] = 0.0f;
                        c58795Tcn.A0Q[i2] = 0.0f;
                        c58795Tcn.A0U[i2] = 0.0f;
                        i2++;
                    } while (i2 < 3);
                }
                c58795Tcn.A04 = false;
                c58795Tcn.A05 = false;
                c58795Tcn.A0O.clear();
            }
        }
    }
}
