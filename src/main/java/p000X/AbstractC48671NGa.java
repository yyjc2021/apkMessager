package p000X;

import android.content.Context;
import android.hardware.GeomagneticField;
import android.location.Geocoder;
import android.location.Location;
import com.facebook.cameracore.mediapipeline.dataproviders.location.implementation.LocationDataProviderImpl;
import com.facebook.cameracore.mediapipeline.dataproviders.location.interfaces.LocationData;
import com.facebook.native_bridge.NativeDataPromise;
import com.facebook.proxygen.LigerSamplePolicy;
import redex.C$StoreFenceHelper;

/* renamed from: X.NGa */
/* loaded from: classes9.dex */
public abstract class AbstractC48671NGa {
    public static final C48202Mvr A0C;
    public Context A00;
    public Geocoder A01;
    public LocationDataProviderImpl A02;
    public InterfaceC50445OTa A03;
    public OWR A04;
    public C48202Mvr A05;
    public NNS A06;
    public NPn A07;
    public NativeDataPromise A08;
    public String A09;
    public boolean A0A;
    public GeomagneticField A0B;

    static {
        Integer num = C0RG.A01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A0C = new C48202Mvr(null, num, null, 10000L, 50.0f, 0.6666667f, 0, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, false, false, false, false, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static LocationData A00(AbstractC48671NGa abstractC48671NGa, C48673NGf c48673NGf) {
        double dFloatValue;
        double dFloatValue2;
        double dFloatValue3;
        double declination = 0.0d;
        double dFloatValue4 = c48673NGf.A02() != null ? c48673NGf.A02().floatValue() : 0.0d;
        double dDoubleValue = c48673NGf.A01() != null ? c48673NGf.A01().doubleValue() : 0.0d;
        Location location = c48673NGf.A00;
        if (!location.hasVerticalAccuracy() || Float.valueOf(location.getVerticalAccuracyMeters()) == null) {
            dFloatValue = 0.0d;
        } else {
            dFloatValue = (location.hasVerticalAccuracy() ? Float.valueOf(location.getVerticalAccuracyMeters()) : null).floatValue();
        }
        if (!location.hasBearing() || Float.valueOf(location.getBearing()) == null) {
            dFloatValue2 = 0.0d;
        } else {
            dFloatValue2 = (location.hasBearing() ? Float.valueOf(location.getBearing()) : null).floatValue();
        }
        if (!location.hasBearing() || Float.valueOf(location.getBearingAccuracyDegrees()) == null) {
            dFloatValue3 = 0.0d;
        } else {
            dFloatValue3 = (location.hasBearing() ? Float.valueOf(location.getBearingAccuracyDegrees()) : null).floatValue();
        }
        long jLongValue = c48673NGf.A03() == null ? 0L : c48673NGf.A03().longValue();
        GeomagneticField geomagneticField = abstractC48671NGa.A0B;
        if (geomagneticField != null) {
            declination = geomagneticField.getDeclination();
        } else if (dFloatValue4 > 0.0d) {
            geomagneticField = new GeomagneticField((float) location.getLatitude(), (float) location.getLongitude(), (float) dFloatValue4, jLongValue);
            abstractC48671NGa.A0B = geomagneticField;
            declination = geomagneticField.getDeclination();
        }
        return new LocationData(true, location.getLatitude(), location.getLongitude(), dFloatValue4, dDoubleValue, dFloatValue, dFloatValue2, dFloatValue3, 0.0d, 0.0d + declination, 0.0d, declination, jLongValue / 1000.0d);
    }

    public abstract Class A01();

    public void A02() {
        if (this.A04 == null && A03()) {
            C49544NqL c49544NqL = new C49544NqL(this);
            this.A04 = c49544NqL;
            try {
                this.A07.A0C(c49544NqL, this.A05, A01().getName(), MJh.A03);
            } catch (IllegalStateException e) {
                C18960nH.A05(A01(), "Failed to request location updates", e);
            }
        }
    }

    public abstract boolean A03();
}
