package p000X;

import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.TransactionTooLargeException;
import com.facebook.analytics2.logger.legacy.uploader.AlarmBasedUploadService;
import java.util.Arrays;

/* renamed from: X.4ck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95094ck {
    public static C95094ck A02;
    public static final String A03 = AlarmBasedUploadService.class.getName();
    public final Context A00;
    public volatile String A01;

    public C95094ck(Context context) {
        this.A00 = context;
    }

    public static synchronized C95094ck A00(Context context) {
        C95094ck c95094ck;
        c95094ck = A02;
        if (c95094ck == null) {
            c95094ck = new C95094ck(context.getApplicationContext());
            A02 = c95094ck;
        }
        return c95094ck;
    }

    public boolean A01() {
        String str;
        String str2;
        ServiceInfo[] serviceInfoArr;
        String strA00 = AbstractC056202d.A00();
        synchronized (this) {
            if (this.A01 == null) {
                String str3 = A03;
                String str4 = null;
                try {
                    Context context = this.A00;
                    serviceInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 516).services;
                } catch (PackageManager.NameNotFoundException e) {
                    C18960nH.A0M("UploadServiceProcessUtil", "Package %s cannot  be found!", e, this.A00.getPackageName());
                } catch (RuntimeException e2) {
                    Throwable cause = e2;
                    while (cause.getCause() != null) {
                        cause = cause.getCause();
                    }
                    if (cause instanceof DeadObjectException) {
                        str2 = "DeadObjectException when trying to get package manager from context";
                    } else {
                        if (!(cause instanceof TransactionTooLargeException)) {
                            throw e2;
                        }
                        str2 = "TransactionTooLargeException Exception when trying to get package manager from context";
                    }
                    C18960nH.A0H("UploadServiceProcessUtil", str2, e2);
                }
                if (serviceInfoArr != null) {
                    for (ServiceInfo serviceInfo : serviceInfoArr) {
                        if (((PackageItemInfo) serviceInfo).name.equals(str3)) {
                            str4 = ((ComponentInfo) serviceInfo).processName;
                            break;
                        }
                    }
                    C18960nH.A0N("UploadServiceProcessUtil", "Unable to find the UploadService! Services registered: %s", Arrays.deepToString(serviceInfoArr));
                    this.A01 = str4;
                } else {
                    C18960nH.A0N("UploadServiceProcessUtil", "Unable to find the UploadService! Services registered: %s", Arrays.deepToString(serviceInfoArr));
                    this.A01 = str4;
                }
            }
            str = this.A01;
        }
        if (str == null) {
            return false;
        }
        return str.equals(strA00);
    }
}
