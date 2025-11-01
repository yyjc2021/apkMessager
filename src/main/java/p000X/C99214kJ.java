package p000X;

import android.content.Context;
import android.location.LocationManager;
import android.location.LocationProvider;
import android.os.Build;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.4kJ */
/* loaded from: classes4.dex */
public final class C99214kJ {
    public static final String[] A03 = {"gps", "network"};
    public final LocationManager A00;
    public final boolean A01;
    public final Context A02;

    @NeverInline
    public C99214kJ(Context context, LocationManager locationManager, boolean z) {
        this.A02 = context;
        this.A00 = locationManager;
        this.A01 = z;
    }

    public static Integer A00(C99214kJ c99214kJ, Integer num, Set set, Set set2, boolean z) {
        LocationProvider provider;
        Integer num2;
        LocationManager locationManager;
        String[] strArr = A03;
        Integer num3 = null;
        for (int i = 0; i < 2; i++) {
            String str = strArr[i];
            if (str != null) {
                try {
                    try {
                        locationManager = c99214kJ.A00;
                    } catch (IllegalArgumentException | IllegalStateException | NullPointerException unused) {
                        provider = null;
                    }
                } catch (SecurityException e) {
                    AbstractC19000nL.A00(C99214kJ.class, "Security exception while checking provider state for %s", e, str);
                    num2 = C0RG.A00;
                }
                if (locationManager == null) {
                    Preconditions.checkNotNull(locationManager);
                    throw C0RU.createAndThrow();
                }
                provider = locationManager.getProvider(str);
                if (provider == null) {
                    num2 = C0RG.A01;
                } else if (provider.getPowerRequirement() == 3 && num != C0RG.A0C) {
                    num2 = C0RG.A01;
                } else if (!provider.hasMonetaryCost() || c99214kJ.A01) {
                    LocationManager locationManager2 = c99214kJ.A00;
                    if (locationManager2 != null) {
                        num2 = !locationManager2.isProviderEnabled(str) ? C0RG.A0C : z ? c99214kJ.A01("android.permission.ACCESS_COARSE_LOCATION") ? C0RG.A0N : C0RG.A00 : c99214kJ.A01("android.permission.ACCESS_FINE_LOCATION") ? C0RG.A0N : C0RG.A00;
                    } else {
                        Preconditions.checkNotNull(locationManager2);
                    }
                } else {
                    num2 = C0RG.A01;
                }
                if (num2 == C0RG.A0N) {
                    if (set != null) {
                        set.add(str);
                    }
                } else if (num2 == C0RG.A0C && set2 != null) {
                    set2.add(str);
                }
                if (num3 == null || num3.compareTo(num2) < 0) {
                    num3 = num2;
                }
            } else {
                Preconditions.checkNotNull(str);
            }
            throw C0RU.createAndThrow();
        }
        return num3 == null ? C0RG.A01 : num3;
    }

    private boolean A01(String str) {
        try {
            return this.A02.checkCallingOrSelfPermission(str) == 0;
        } catch (Throwable th) {
            AbstractC19000nL.A00(C99214kJ.class, "Permission check failed for permission: %s", th, str);
            return false;
        }
    }

    public C112915Rb A02(Integer num, boolean z) {
        if (!A01("android.permission.ACCESS_COARSE_LOCATION") && !A01("android.permission.ACCESS_FINE_LOCATION")) {
            Integer num2 = C0RG.A00;
            return new C112915Rb(num2, num2, new HashSet(), new HashSet());
        }
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Integer numA00 = A00(this, num, hashSet, hashSet2, z);
        Integer num3 = C0RG.A0N;
        if (numA00 != num3) {
            num3 = C0RG.A00;
        } else if (Build.VERSION.SDK_INT < 29) {
            num3 = C0RG.A01;
        } else if (!A01("android.permission.ACCESS_BACKGROUND_LOCATION")) {
            num3 = C0RG.A0C;
        }
        return new C112915Rb(numA00, num3, hashSet, hashSet2);
    }

    public Integer A03() {
        return (A01("android.permission.ACCESS_COARSE_LOCATION") || A01("android.permission.ACCESS_FINE_LOCATION")) ? !C18O.A1U(Build.VERSION.SDK_INT, 29) ? C0RG.A01 : A01("android.permission.ACCESS_BACKGROUND_LOCATION") ? C0RG.A0N : C0RG.A0C : C0RG.A00;
    }

    public Integer A04() {
        return A00(this, C0RG.A0C, null, null, false);
    }

    public boolean A05() {
        C112915Rb c112915RbA02 = A02(C0RG.A0C, false);
        Integer num = c112915RbA02.A01;
        Integer num2 = C0RG.A0N;
        if (num != num2) {
            return false;
        }
        Integer num3 = c112915RbA02.A00;
        return num3 == C0RG.A01 || num3 == num2;
    }
}
