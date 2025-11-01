package p000X;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.services.weather.AltitudeData;
import com.facebook.cameracore.mediapipeline.services.weather.WeatherData;
import com.facebook.cameracore.mediapipeline.services.weather.WeatherServiceDataSource;
import com.facebook.inject.FbInjector;
import com.facebook.native_bridge.NativeDataPromise;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Nio */
/* loaded from: classes9.dex */
public final class C49182Nio implements WeatherServiceDataSource {
    public double A00;
    public AltitudeData A01;
    public WeatherData A02;
    public InterfaceC50446OTb A03;
    public NativeDataPromise A04;
    public NativeDataPromise A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public final SensorEventListener A0A;
    public final SensorManager A0B;
    public final C0M4 A0C;
    public final C0M4 A0D;
    public final Context A0E;

    public C49182Nio() {
        Context contextA00 = FbInjector.A00();
        this.A0E = contextA00;
        this.A0C = C271818c.A00(16959);
        this.A0D = ECK.A0N();
        this.A0A = new S1M(this, 7);
        this.A06 = "";
        this.A00 = -1.0d;
        this.A08 = false;
        this.A07 = false;
        this.A0B = (SensorManager) contextA00.getSystemService("sensor");
    }

    public C2AH A00(FbUserSession fbUserSession) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C45538Lfa.class, null, "FBInspirationWeatherQuery", null, "fbandroid", null, -173434778, 0, 624461162L, 624461162L, false, true));
        c84793wtA0F.A0C(300L);
        c84793wtA0F.A0B(300L);
        AbstractC93734aB.A1N(c84793wtA0F, 2593870367348076L);
        SettableFuture settableFutureA06 = c1obA02.A06(c84793wtA0F);
        return ECI.A0o(this.A0C, new L7T(this, 8), settableFutureA06);
    }

    @Override // com.facebook.cameracore.mediapipeline.services.weather.WeatherServiceDataSource
    public void getAltitude(NativeDataPromise nativeDataPromise) {
        if (!this.A09) {
            this.A09 = true;
            this.A07 = true;
            SensorManager sensorManager = this.A0B;
            C0OL.A01(sensorManager.getDefaultSensor(6), this.A0A, sensorManager, 3);
        }
        this.A04 = nativeDataPromise;
        if (this.A02 == null && !this.A08) {
            FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(this.A0E);
            this.A08 = true;
            C2AH c2ahA00 = A00(fbUserSessionA0N);
            C1E6.A0C(this.A0C, LFk.A00(this, 6), c2ahA00);
        }
        AltitudeData altitudeData = this.A01;
        if (altitudeData == null || !this.A07) {
            return;
        }
        this.A07 = false;
        this.A04.setValue(altitudeData);
    }

    @Override // com.facebook.cameracore.mediapipeline.services.weather.WeatherServiceDataSource
    public void getWeather(NativeDataPromise nativeDataPromise) {
        if (!this.A09) {
            this.A09 = true;
            this.A07 = true;
            SensorManager sensorManager = this.A0B;
            C0OL.A01(sensorManager.getDefaultSensor(6), this.A0A, sensorManager, 3);
        }
        this.A05 = nativeDataPromise;
        if (this.A08) {
            return;
        }
        WeatherData weatherData = this.A02;
        if (weatherData != null) {
            nativeDataPromise.setValue(weatherData);
            return;
        }
        FbUserSession fbUserSessionA0N = AbstractC22358AkJ.A0N(this.A0E);
        this.A08 = true;
        C2AH c2ahA00 = A00(fbUserSessionA0N);
        C1E6.A0C(this.A0C, LFk.A00(this, 6), c2ahA00);
    }

    @Override // com.facebook.cameracore.mediapipeline.services.weather.WeatherServiceDataSource
    public void stop() {
        this.A09 = false;
        C0OL.A00(this.A0A, this.A0B);
    }
}
