package p000X;

import android.location.Location;
import android.location.LocationManager;
import android.os.Build;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Preconditions;
import com.google.common.collect.EvictingQueue;

/* loaded from: classes9.dex */
public final class NNS {
    public static final String[] A08 = {"gps", "network"};
    public LocationManager A00;
    public C99214kJ A01;
    public C48673NGf A02;
    public C48308Mz1 A03;
    public C59522mu A04;
    public MWP A05;
    public LightweightQuickPerformanceLogger A06;
    public EvictingQueue A07;

    /* JADX WARN: Removed duplicated region for block: B:165:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C48673NGf A00(NNS nns, String str, MJh mJh, float f, long j, boolean z) {
        boolean z2;
        String str2;
        String str3;
        boolean zA1X;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2;
        boolean zA1U = C18O.A1U(Build.VERSION.SDK_INT, 29);
        int i = 0;
        Preconditions.checkArgument(C18O.A1T((j > 0L ? 1 : (j == 0L ? 0 : -1))));
        Preconditions.checkArgument(C18O.A1T((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1))));
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = nns.A06;
        if (lightweightQuickPerformanceLogger3 != null) {
            lightweightQuickPerformanceLogger3.markerStart(794441906);
        }
        Long lValueOf = Long.valueOf(j);
        if (lValueOf != null && (lightweightQuickPerformanceLogger2 = nns.A06) != null) {
            lightweightQuickPerformanceLogger2.markerAnnotate(794441906, "age_limit_ms", lValueOf.longValue());
        }
        if (Float.valueOf(f) != null && (lightweightQuickPerformanceLogger = nns.A06) != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(794441906, "accuracy_limit_meters", r1.floatValue());
        }
        nns.A02("run_foreground_check", zA1U);
        nns.A01("caller_context", str);
        nns.A01("pdp_client_caller", mJh.callerName);
        nns.A02("is_called_from_location_manager", z);
        Location location = null;
        Integer numA00 = C99214kJ.A00(nns.A01, C0RG.A0C, null, null, true);
        nns.A01("location_status_state", AbstractC47171Mdb.A00(numA00));
        boolean zA1S = AnonymousClass001.A1S(nns.A05);
        nns.A02("minimize_location_access", zA1S);
        if (nns.A05 != null) {
            String strBGU = ((MobileConfigUnsafeContext) C1CO.A08()).BGU(C1DO.A0A, 36873621383807141L);
            if (strBGU == null || strBGU.isEmpty()) {
                z2 = false;
            } else {
                String[] strArrSplit = strBGU.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
                for (String str4 : strArrSplit) {
                    if (str4.equalsIgnoreCase(str)) {
                        z2 = true;
                        break;
                    }
                }
                z2 = false;
            }
        }
        nns.A02("should_allow_access_to_os_cache", z2);
        if (numA00 != C0RG.A0N) {
            str3 = "approximate location status not okay";
        } else {
            MWP mwp = nns.A05;
            if (mwp != null) {
                synchronized (mwp) {
                    zA1X = C18N.A1X(C1CO.A08(), 36310671429796995L);
                }
                if (!zA1X) {
                    C48673NGf c48673NGf = nns.A02;
                    if (zA1U) {
                        boolean zA08 = C19510oB.A08();
                        nns.A02("is_app_in_foreground", zA08);
                        if (zA08) {
                            if (c48673NGf != null) {
                                C48308Mz1 c48308Mz1 = nns.A03;
                                if (c48308Mz1.A01(c48673NGf) <= j && c48673NGf.A02() != null && c48673NGf.A02().floatValue() <= f) {
                                    if (!zA1S || z2) {
                                        location = new Location(c48673NGf.A00);
                                    } else {
                                        Boolean boolA0q = AbstractC22353AkE.A0q(z);
                                        Long lValueOf2 = Long.valueOf(c48308Mz1.A01(c48673NGf));
                                        C59522mu c59522mu = nns.A04;
                                        if (c59522mu != null) {
                                            c59522mu.A00.A00("reportGeoApiInternalUse", new RunnableC73943aI(c59522mu, boolA0q, lValueOf2, "FBLocationCache", "internalGetLastLocation", str, "Cache", "FacebookLocationProvider"));
                                        }
                                        str2 = "minimize location access and should not allow access to OS cache";
                                    }
                                }
                            }
                            LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger4 = nns.A06;
                            if (lightweightQuickPerformanceLogger4 != null) {
                                lightweightQuickPerformanceLogger4.markerPoint(794441906, "access OS cache");
                            }
                            String[] strArr = A08;
                            boolean z3 = false;
                            do {
                                String str5 = strArr[i];
                                try {
                                    LocationManager locationManager = nns.A00;
                                    Preconditions.checkNotNull(locationManager);
                                    Location locationA00 = AbstractC12440a2.A00(locationManager, str5);
                                    if (AbstractC47172Mdc.A00(locationA00)) {
                                        C48308Mz1 c48308Mz12 = nns.A03;
                                        long elapsedRealtimeNanos = locationA00.getElapsedRealtimeNanos();
                                        if (((elapsedRealtimeNanos == 0 || Long.valueOf(elapsedRealtimeNanos) == null) ? c48308Mz12.A00.now() - locationA00.getTime() : (((c48308Mz12.A01.now() * 1000000) - elapsedRealtimeNanos) + 500000) / 1000000) <= j && locationA00.getAccuracy() <= f && (location == null || location.getTime() < locationA00.getTime())) {
                                            location = locationA00;
                                            z3 = true;
                                        }
                                    }
                                } catch (IllegalArgumentException | SecurityException unused) {
                                }
                                i++;
                            } while (i < 2);
                            nns.A02("updated_from_os_cache", z3);
                            c48673NGf = location == null ? null : new C48673NGf(new Location(location));
                            nns.A05(c48673NGf, str);
                            Boolean boolA0q2 = AbstractC22353AkE.A0q(z);
                            Long lValueOf3 = c48673NGf != null ? Long.valueOf(nns.A03.A01(c48673NGf)) : null;
                            C59522mu c59522mu2 = nns.A04;
                            if (c59522mu2 != null) {
                                c59522mu2.A00.A00("reportGeoApiInternalUse", new RunnableC73943aI(c59522mu2, boolA0q2, lValueOf3, "FBLocationCache", "internalGetLastLocation", str, "Cache", "AndroidPlatformLocationProvider"));
                            }
                        } else {
                            MWP mwp2 = nns.A05;
                            if (mwp2 == null || str == null || !mwp2.A00(str)) {
                                str2 = "app in background. returning saved location";
                            } else {
                                str3 = "product in background holdout";
                            }
                        }
                        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger5 = nns.A06;
                        if (lightweightQuickPerformanceLogger5 != null) {
                            lightweightQuickPerformanceLogger5.markerAnnotate(794441906, "end_reason", str2);
                        }
                    }
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger6 = nns.A06;
                    if (lightweightQuickPerformanceLogger6 != null) {
                        lightweightQuickPerformanceLogger6.markerEnd(794441906, (short) 2);
                    }
                    return c48673NGf;
                }
                str3 = "user or product in LS holdout";
            }
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger7 = nns.A06;
        if (lightweightQuickPerformanceLogger7 != null) {
            lightweightQuickPerformanceLogger7.markerAnnotate(794441906, "end_reason", str3);
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger8 = nns.A06;
        if (lightweightQuickPerformanceLogger8 == null) {
            return null;
        }
        lightweightQuickPerformanceLogger8.markerEnd(794441906, (short) 3);
        return null;
    }

    private void A01(String str, String str2) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        if (str2 == null || (lightweightQuickPerformanceLogger = this.A06) == null) {
            return;
        }
        lightweightQuickPerformanceLogger.markerAnnotate(794441906, str, str2);
    }

    private void A02(String str, boolean z) {
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = this.A06;
        if (lightweightQuickPerformanceLogger != null) {
            lightweightQuickPerformanceLogger.markerAnnotate(794441906, str, z);
        }
    }

    public C48673NGf A03(String str, MJh mJh) {
        return A00(this, str, mJh, Float.MAX_VALUE, Long.MAX_VALUE, false);
    }

    public C48673NGf A04(String str, MJh mJh, long j) {
        return A00(this, str, mJh, Float.MAX_VALUE, j, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(C48673NGf c48673NGf, String str) {
        String str2;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger;
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.A06;
        if (lightweightQuickPerformanceLogger2 != null) {
            lightweightQuickPerformanceLogger2.markerStart(794430333);
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A06;
        if (lightweightQuickPerformanceLogger3 != null && str != null) {
            lightweightQuickPerformanceLogger3.markerAnnotate(794430333, "caller_context", str);
        }
        short s = 3;
        if (c48673NGf == null) {
            str2 = "new location is null";
        } else {
            C48673NGf c48673NGf2 = this.A02;
            if (c48673NGf2 == null || c48673NGf2.A03() == null || (c48673NGf.A03() != null && c48673NGf.A03().longValue() > c48673NGf2.A03().longValue())) {
                this.A02 = c48673NGf;
                s = 2;
                lightweightQuickPerformanceLogger = this.A06;
                if (lightweightQuickPerformanceLogger == null) {
                    lightweightQuickPerformanceLogger.markerEnd(794430333, s);
                    return;
                }
                return;
            }
            str2 = "saved location is newer";
        }
        LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger4 = this.A06;
        if (lightweightQuickPerformanceLogger4 != null) {
            lightweightQuickPerformanceLogger4.markerAnnotate(794430333, "end_reason", str2);
        }
        lightweightQuickPerformanceLogger = this.A06;
        if (lightweightQuickPerformanceLogger == null) {
        }
    }
}
