package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.common.build.BuildConstants;
import com.facebook.common.jobscheduler.compat.GcmTaskServiceCompat;
import com.facebook.common.jobscheduler.compat.JobServiceCompat;

/* renamed from: X.3p3 */
/* loaded from: classes3.dex */
public final class C80863p3 {
    public static C80863p3 A05;
    public static C80863p3 A06;
    public boolean A00;
    public final Context A01;
    public final SparseArray A02 = new SparseArray();
    public final Class A03;
    public final String A04;

    public C80863p3(Context context, int i) throws PackageManager.NameNotFoundException, C80873p5 {
        String str;
        int i2;
        RuntimeException runtimeExceptionA0T;
        RuntimeException runtimeExceptionA0T2;
        this.A01 = context;
        if (i != 0) {
            this.A03 = GcmTaskServiceCompat.class;
            str = "com.google.android.gms.permission.BIND_NETWORK_TASK_SERVICE";
        } else {
            this.A03 = JobServiceCompat.class;
            str = "android.permission.BIND_JOB_SERVICE";
        }
        this.A04 = str;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(((PackageItemInfo) context.getApplicationInfo()).packageName, 4740);
            int i3 = packageInfo.versionCode;
            int iA00 = BuildConstants.A00();
            if (i3 != iA00) {
                C18960nH.A0P("ServiceInfoParser", "Version Codes do not match!packageManager: %d buildConstant: %d updatedPackageManager: %d", Integer.valueOf(i3), Integer.valueOf(iA00), Integer.valueOf(context.createPackageContext(context.getPackageName(), 0).getPackageManager().getPackageInfo(((PackageItemInfo) context.getApplicationInfo()).packageName, 4740).versionCode));
                this.A00 = true;
            } else {
                this.A00 = false;
            }
            ServiceInfo[] serviceInfoArr = packageInfo.services;
            if (serviceInfoArr != null) {
                for (ServiceInfo serviceInfo : serviceInfoArr) {
                    if (this.A04.equals(serviceInfo.permission)) {
                        try {
                            SparseArray sparseArray = this.A02;
                            Class cls = this.A03;
                            synchronized (C80863p3.class) {
                                Bundle bundle = ((PackageItemInfo) serviceInfo).metaData;
                                if (bundle == null || (i2 = bundle.getInt("com.facebook.common.jobscheduler.compat.jobIds")) == 0) {
                                    throw new C80873p5(AbstractC10760Rg.A0x("Service ", ((PackageItemInfo) serviceInfo).name, " is missing meta key ", "com.facebook.common.jobscheduler.compat.jobIds"));
                                }
                                try {
                                    TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(i2);
                                    for (int i4 = 0; i4 < typedArrayObtainTypedArray.length(); i4++) {
                                        try {
                                            int resourceId = typedArrayObtainTypedArray.getResourceId(i4, 0);
                                            if (resourceId != 0) {
                                                try {
                                                    if (sparseArray.get(resourceId) == null) {
                                                        Class<?> cls2 = Class.forName(((PackageItemInfo) serviceInfo).name);
                                                        if (cls.isAssignableFrom(cls2)) {
                                                            sparseArray.put(resourceId, cls2);
                                                        } else {
                                                            runtimeExceptionA0T2 = AnonymousClass001.A0T(AbstractC10760Rg.A0x("Service class of ", cls2.getName(), " is not assignable to:  ", cls.getName()));
                                                        }
                                                    } else {
                                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                                        sbA0k.append("Duplicate jobId: ");
                                                        sbA0k.append(String.valueOf(resourceId));
                                                        sbA0k.append(" detected for class: ");
                                                        sbA0k.append(sparseArray.get(resourceId));
                                                        sbA0k.append(" and ");
                                                        runtimeExceptionA0T2 = AnonymousClass001.A0T(AnonymousClass001.A0e(((PackageItemInfo) serviceInfo).name, sbA0k));
                                                    }
                                                    throw runtimeExceptionA0T2;
                                                } catch (ClassNotFoundException e) {
                                                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                                                    sbA0k2.append("Unable to resolve service class ");
                                                    sbA0k2.append(((PackageItemInfo) serviceInfo).name);
                                                    sbA0k2.append(" class_loader: ");
                                                    boolean z = true;
                                                    for (ClassLoader classLoader = C80863p3.class.getClassLoader(); classLoader != null; classLoader = classLoader.getParent()) {
                                                        if (z) {
                                                            z = false;
                                                        } else {
                                                            sbA0k2.append("->");
                                                        }
                                                        sbA0k2.append(classLoader.getClass().getCanonicalName());
                                                    }
                                                    runtimeExceptionA0T = new RuntimeException(sbA0k2.toString(), e);
                                                }
                                            } else {
                                                runtimeExceptionA0T = AnonymousClass001.A0T("value not found");
                                            }
                                            throw runtimeExceptionA0T;
                                        } catch (Throwable th) {
                                            typedArrayObtainTypedArray.recycle();
                                            throw th;
                                        }
                                    }
                                    typedArrayObtainTypedArray.recycle();
                                } catch (Resources.NotFoundException e2) {
                                    throw new RuntimeException(e2);
                                }
                            }
                        } catch (C80873p5 e3) {
                            C18960nH.A0F("ServiceInfoParser", e3.toString());
                        }
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e4) {
            throw new RuntimeException(e4);
        }
    }

    public static synchronized C80863p3 A00(Context context, int i) {
        C80863p3 c80863p3;
        if (i != 0) {
            c80863p3 = A05;
            if (c80863p3 == null) {
                c80863p3 = new C80863p3(context.getApplicationContext(), 1);
                A05 = c80863p3;
            }
        } else {
            c80863p3 = A06;
            if (c80863p3 == null) {
                c80863p3 = new C80863p3(context.getApplicationContext(), 0);
                A06 = c80863p3;
            }
        }
        return c80863p3;
    }
}
