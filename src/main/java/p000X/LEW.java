package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class LEW {
    public final Context A00;

    public LEW(Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
    }

    private final LFE A00() {
        LFE lfe = new LFE(this.A00);
        if (lfe.isAvailableOnDevice()) {
            return lfe;
        }
        return null;
    }

    public final OYZ A01(boolean z) throws PackageManager.NameNotFoundException {
        Object objNewInstance;
        String string;
        LFE lfeA00;
        if (Build.VERSION.SDK_INT >= 34 && ((lfeA00 = A00()) != null || !z)) {
            return lfeA00;
        }
        Context context = this.A00;
        PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 132);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ServiceInfo[] serviceInfoArr = packageInfo.services;
        if (serviceInfoArr != null) {
            for (ServiceInfo serviceInfo : serviceInfoArr) {
                if (((PackageItemInfo) serviceInfo).metaData != null && (string = ((PackageItemInfo) serviceInfo).metaData.getString("androidx.credentials.CREDENTIAL_PROVIDER_KEY")) != null) {
                    arrayListA0t.add(string);
                }
            }
        }
        List listA0m = AbstractC12100Xa.A0m(arrayListA0t);
        if (!listA0m.isEmpty()) {
            Iterator it = listA0m.iterator();
            OYZ oyz = null;
            while (it.hasNext()) {
                try {
                    objNewInstance = Class.forName((String) it.next()).getConstructor(Context.class).newInstance(context);
                } catch (Throwable unused) {
                }
                if (objNewInstance == null) {
                    C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type androidx.credentials.CredentialProvider");
                    throw C0RU.createAndThrow();
                }
                OYZ oyz2 = (OYZ) objNewInstance;
                if (!oyz2.isAvailableOnDevice()) {
                    continue;
                } else if (oyz == null) {
                    oyz = oyz2;
                }
            }
            return oyz;
        }
        return null;
    }
}
