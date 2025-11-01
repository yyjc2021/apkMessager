package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Parcel;
import com.facebook.common.build.BuildConstants;
import java.io.File;
import java.io.IOException;

/* renamed from: X.0eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC15220eu {
    public static byte[] A00(Context context, File file, String str) throws IOException {
        File canonicalFile = file.getCanonicalFile();
        Parcel parcelObtain = Parcel.obtain();
        try {
            if (BuildConstants.A01() == 0 || BuildConstants.A01() == 1) {
                parcelObtain.writeString(canonicalFile.getPath());
                parcelObtain.writeLong(canonicalFile.lastModified());
                PackageManager packageManager = context.getPackageManager();
                int i = 0;
                if (packageManager != null) {
                    try {
                        i = packageManager.getPackageInfo(context.getPackageName(), 0).versionCode;
                    } catch (PackageManager.NameNotFoundException | RuntimeException unused) {
                    }
                }
                parcelObtain.writeInt(i);
            }
            parcelObtain.writeLong(BuildConstants.A01());
            parcelObtain.writeString(str);
            return parcelObtain.marshall();
        } finally {
            parcelObtain.recycle();
        }
    }
}
