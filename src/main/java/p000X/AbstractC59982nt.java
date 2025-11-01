package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.2nt */
/* loaded from: classes2.dex */
public abstract class AbstractC59982nt {
    public static final ArrayList A00 = AbstractC16250gj.A1D(new C061204t("8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M"), new C061204t("fOg8G3Hz1XL-0EyNQMXLEP915th9nfb71T8EaMKQUFM"), new C061204t("GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA"));

    public static final boolean A00(Context context, boolean z) {
        C07740Cb c07740CbA02 = null;
        try {
            try {
                c07740CbA02 = AbstractC08370Ex.A02(context, "com.android.vending", 134217728);
            } catch (SecurityException unused) {
            }
        } catch (PackageManager.NameNotFoundException | RuntimeException unused2) {
        }
        if (c07740CbA02 != null) {
            if (!z) {
                return true;
            }
            C0H5 c0h5A03 = C0H5.A03(c07740CbA02, AnonymousClass001.A0x(), false);
            ArrayList arrayList = A00;
            if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                return false;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (c0h5A03.A05.contains(it.next())) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }
}
