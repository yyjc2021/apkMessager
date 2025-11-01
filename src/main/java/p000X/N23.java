package p000X;

import com.facebook.cameracore.mediapipeline.services.weather.WeatherData;

/* loaded from: classes9.dex */
public final class N23 {
    public WeatherData A00;
    public Throwable A01;
    public boolean A02;

    public final String A00() {
        WeatherData weatherData = this.A00;
        if (weatherData == null) {
            return "";
        }
        String str = weatherData.currentConditionCode;
        if (str == null) {
            throw AnonymousClass001.A0O();
        }
        return str;
    }

    public final String A01() {
        float f;
        Integer numValueOf;
        WeatherData weatherData = this.A00;
        if (weatherData == null) {
            return "";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        boolean zAreEqual = C24750yX.areEqual(weatherData.preferredTempUnit, "F");
        WeatherData weatherData2 = this.A00;
        if (zAreEqual) {
            if (weatherData2 != null) {
                f = weatherData2.tempFahrenheit;
                numValueOf = Integer.valueOf((int) f);
            }
            numValueOf = null;
        } else {
            if (weatherData2 != null) {
                f = weatherData2.tempCelsius;
                numValueOf = Integer.valueOf((int) f);
            }
            numValueOf = null;
        }
        sbA0k.append(numValueOf);
        sbA0k.append('\u00b0');
        WeatherData weatherData3 = this.A00;
        sbA0k.append(weatherData3 != null ? weatherData3.preferredTempUnit : null);
        return C24750yX.A03(sbA0k);
    }
}
