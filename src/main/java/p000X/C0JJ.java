package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import java.util.UUID;

/* renamed from: X.0JJ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0JJ {
    public static C0JJ A05;
    public static final String[] A06;
    public static final Object A07;
    public final Context A02;
    public final Object A03 = new Object();
    public String A01 = null;
    public boolean A00 = false;
    public volatile boolean A04 = false;

    static {
        boolean z = Build.VERSION.SDK_INT <= 30;
        String[] strArr = new String[3];
        A06 = strArr;
        strArr[0] = z ? "zyte_v9.prof" : "zyte_v7.prof";
        strArr[1] = "zyte.prof";
        strArr[2] = "art_pgo_input.txt";
        A07 = new Object();
    }

    public static C0JJ A00(Context context) {
        C0JJ c0jj;
        C0JJ c0jj2 = A05;
        if (c0jj2 != null) {
            return c0jj2;
        }
        synchronized (A07) {
            if (context == null) {
                AnonymousClass066.A00(context);
                throw C0RU.createAndThrow();
            }
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            c0jj = new C0JJ(context);
            A05 = c0jj;
        }
        return c0jj;
    }

    public static String A01(C0JJ c0jj) {
        String string;
        String str = c0jj.A01;
        if (str != null) {
            return str;
        }
        Context context = c0jj.A02;
        PackageManager packageManager = context.getPackageManager();
        String packageName = context.getPackageName();
        try {
            string = packageManager.getPackageInfo(packageName, 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            string = UUID.randomUUID().toString();
            Log.e("PGOProfileUtil", String.format("Could not find package name %s. Using UUID: %s", packageName, string), e);
        }
        String str2 = String.format("%s_AV%d_%s%s", "art_pgo_profile", Integer.valueOf(Build.VERSION.SDK_INT), string == null ? null : string.replace('.', '_'), ".prof");
        c0jj.A01 = str2;
        return str2;
    }

    public C0JJ(Context context) {
        this.A02 = context;
    }
}
