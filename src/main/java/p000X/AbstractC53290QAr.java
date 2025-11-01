package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Vibrator;
import redex.C$StoreFenceHelper;

/* renamed from: X.QAr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53290QAr {
    public static final void A00(Context context) {
        if (QZT.A02 == null) {
            QZT qzt = new QZT();
            qzt.A00 = context;
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                int iCheckPermission = packageManager.checkPermission(AbstractC22351AkC.A00(128), context.getPackageName());
                if (Integer.valueOf(iCheckPermission) != null && iCheckPermission == 0) {
                    Object systemService = context.getSystemService("vibrator");
                    C24750yX.A0K(systemService, C18M.A00(13));
                    qzt.A01 = (Vibrator) systemService;
                }
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            QZT.A02 = qzt;
        }
    }
}
