package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import java.util.TreeSet;

/* renamed from: X.2mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59542mx {
    public static C59542mx A02;
    public static final Set A03;
    public static final String[] A04;
    public final Context A00;
    public final boolean A01;

    static {
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        A03 = treeSet;
        A04 = new String[]{"android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"};
        treeSet.add("com.instagram.android");
    }

    public C59542mx(Context context) {
        this.A01 = !A03.contains(context.getApplicationContext().getPackageName());
        this.A00 = context.getApplicationContext();
    }

    public static synchronized C59542mx A00(Context context) {
        C59542mx c59542mx;
        c59542mx = A02;
        if (c59542mx == null) {
            c59542mx = new C59542mx(context);
            A02 = c59542mx;
        }
        return c59542mx;
    }

    @NeverInline
    public boolean A01() {
        String[] strArr = A04;
        int i = 0;
        do {
            try {
                if (this.A00.checkCallingOrSelfPermission(strArr[i]) == 0) {
                    return true;
                }
            } catch (Throwable th) {
                C18960nH.A0H("GeoApiAppPermissionChecker", "Runtime exception in accessing OS permissions [%s]", th);
            }
            i++;
        } while (i < 2);
        return false;
    }

    public boolean A02() {
        try {
            return this.A00.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0;
        } catch (Throwable th) {
            C18960nH.A0H("GeoApiAppPermissionChecker", "Runtime exception in accessing OS permissions [%s]", th);
            return false;
        }
    }
}
