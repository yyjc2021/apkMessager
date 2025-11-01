package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import p000X.AbstractC08990Hv;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C48903Ncz;
import p000X.LBA;

/* loaded from: classes9.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(File file) {
        boolean z = true;
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            z = false;
            if (fileArrListFiles != null) {
                boolean z2 = true;
                for (File file2 : fileArrListFiles) {
                    if (A00(file2)) {
                        boolean z3 = z2;
                        z2 = true;
                        if (!z3) {
                            z2 = false;
                        }
                    }
                }
                return z2;
            }
        } else {
            file.delete();
        }
        return z;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        Bundle extras;
        C48903Ncz c48903Ncz;
        int iMyPid;
        Object obj;
        int i;
        LBA lba;
        final C48903Ncz c48903Ncz2;
        final Object obj2;
        final int i2;
        int i3;
        int iA01 = C0DX.A01(-1193999392);
        if (intent == null) {
            i3 = -541436934;
        } else {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                AbstractC08990Hv.A00(context, new C48903Ncz(this), new LBA(0), true);
            } else if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                    if ("WRITE_SKIP_FILE".equals(string)) {
                        lba = new LBA(0);
                        c48903Ncz2 = new C48903Ncz(this);
                        try {
                            AbstractC08990Hv.A01(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                            obj2 = null;
                            i2 = 10;
                            lba.execute(new Runnable() { // from class: X.0Ya
                                public static final String __redex_internal_original_name = "ProfileInstaller$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c48903Ncz2.CQX(i2, obj2);
                                }
                            });
                        } catch (PackageManager.NameNotFoundException e) {
                            final int i4 = 7;
                            lba.execute(new Runnable() { // from class: X.0Ya
                                public static final String __redex_internal_original_name = "ProfileInstaller$$ExternalSyntheticLambda0";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c48903Ncz2.CQX(i4, e);
                                }
                            });
                        }
                    } else if ("DELETE_SKIP_FILE".equals(string)) {
                        lba = new LBA(0);
                        c48903Ncz2 = new C48903Ncz(this);
                        AnonymousClass001.A0F(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                        obj2 = null;
                        i2 = 11;
                        lba.execute(new Runnable() { // from class: X.0Ya
                            public static final String __redex_internal_original_name = "ProfileInstaller$$ExternalSyntheticLambda0";

                            @Override // java.lang.Runnable
                            public final void run() {
                                c48903Ncz2.CQX(i2, obj2);
                            }
                        });
                    }
                }
            } else {
                if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                    c48903Ncz = new C48903Ncz(this);
                    iMyPid = Process.myPid();
                } else if ("androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) && (extras = intent.getExtras()) != null) {
                    String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
                    c48903Ncz = new C48903Ncz(this);
                    if ("DROP_SHADER_CACHE".equals(string2)) {
                        obj = null;
                        i = 15;
                        if (A00(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
                            i = 14;
                        }
                        c48903Ncz.CQX(i, obj);
                    } else if ("SAVE_PROFILE".equals(string2)) {
                        iMyPid = extras.getInt("EXTRA_PID", Process.myPid());
                    } else {
                        c48903Ncz.CQX(16, null);
                    }
                }
                obj = null;
                Process.sendSignal(iMyPid, 10);
                i = 12;
                c48903Ncz.CQX(i, obj);
            }
            i3 = 773008244;
        }
        C0DX.A0D(i3, iA01, intent);
    }
}
