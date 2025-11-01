package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.voltron.runtime.ModuleApkUtil$ModuleResolver;
import java.io.File;

/* renamed from: X.0DU, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0DU {
    public static final boolean A01(Context context, String str) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(context, 1);
        String strA01 = ModuleApkUtil$ModuleResolver.A01(context, str);
        return strA01 != null && new File(strA01).exists();
    }

    public static final C0DW A00(Context context, String str) {
        C0DW c0dwA00 = ModuleApkUtil$ModuleResolver.A00(context, str);
        if (c0dwA00.A01 != null) {
            return c0dwA00;
        }
        try {
            context = context.createPackageContext(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
        }
        C24750yX.A0C(context);
        return ModuleApkUtil$ModuleResolver.A00(context, str);
    }
}
