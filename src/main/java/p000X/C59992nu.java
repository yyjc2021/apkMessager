package p000X;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.Signature;
import android.os.Bundle;
import android.os.Handler;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.2nu */
/* loaded from: classes2.dex */
public final class C59992nu {
    public final ContentResolver A00;
    public final Context A01;
    public final C60362oY A02;
    public final C60342oW A03;

    public C59992nu(ContentResolver contentResolver, Context context, Handler handler, C60342oW c60342oW) {
        this.A03 = c60342oW;
        this.A00 = contentResolver;
        this.A01 = context;
        this.A02 = new C60362oY(contentResolver, context, handler);
    }

    public static Bundle A00(Bundle bundle, C59992nu c59992nu, String str) throws PackageManager.NameNotFoundException {
        Signature[] signatureArr;
        Signature signature;
        PackageManager packageManager = c59992nu.A01.getPackageManager();
        if (packageManager == null) {
            throw new SecurityException("PackageManager not available for client verification");
        }
        String str2 = AbstractC60162oB.A01;
        ProviderInfo providerInfoResolveContentProvider = packageManager.resolveContentProvider(str2, 0);
        if (providerInfoResolveContentProvider == null) {
            throw new SecurityException(String.format(null, "Failed resolving provider info (%s)", str2));
        }
        String str3 = ((PackageItemInfo) providerInfoResolveContentProvider).packageName;
        if (!"com.facebook.appmanager".equals(str3)) {
            throw new SecurityException(String.format(null, "Invalid provider package name %s", str3));
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(str3, 64);
            if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length == 1 && (signature = signatureArr[0]) != null) {
                if (!signature.equals(AbstractC60082o3.A01) && !signature.equals(AbstractC60082o3.A00) && !signature.equals(AbstractC60082o3.A02)) {
                    throw new SecurityException("Provider package signature does not match");
                }
                ContentProviderClient contentProviderClientA00 = C09J.A00(c59992nu.A00, AbstractC60162oB.A00, 1135733613);
                if (contentProviderClientA00 == null) {
                    throw AnonymousClass001.A0P("Failed to acquire modules provider.");
                }
                try {
                    return contentProviderClientA00.call(str, null, bundle);
                } finally {
                    contentProviderClientA00.release();
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        throw new SecurityException("Missing provider package signature");
    }

    public static void A01(Bundle bundle, C59992nu c59992nu) throws Throwable {
        if (bundle == null) {
            throw new NullPointerException();
        }
        Bundle bundle2 = bundle.getBundle("exception");
        if (bundle2 != null) {
            throw D3O.A00(c59992nu.A03.A00(bundle2));
        }
    }

    public static boolean A02(Context context, PackageManager packageManager) {
        int length;
        C60152oA c60152oAA00 = new C60002nv(context, packageManager).A00();
        if (!C0RG.A01.equals(c60152oAA00.A02) || !c60152oAA00.A06 || !c60152oAA00.A05) {
            return false;
        }
        try {
            ProviderInfo[] providerInfoArr = packageManager.getPackageInfo("com.facebook.appmanager", 8).providers;
            if (providerInfoArr == null || (length = providerInfoArr.length) == 0) {
                return false;
            }
            int i = 0;
            do {
                ProviderInfo providerInfo = providerInfoArr[i];
                if (AbstractC60162oB.A01.equals(providerInfo.authority)) {
                    return ((ComponentInfo) providerInfo).exported;
                }
                i++;
            } while (i < length);
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    public long A03(List list, boolean z) throws Throwable {
        Integer num = C0RG.A01;
        HashSet hashSetA0y = C18N.A0y(list);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putStringArrayList("module_names", AnonymousClass001.A0v(hashSetA0y));
        bundleA0G.putBoolean("deferred", z);
        bundleA0G.putInt("pending_user_action_handling_type", AbstractC47267MfG.A00(num));
        Bundle bundleA00 = A00(bundleA0G, this, "install");
        A01(bundleA00, this);
        return bundleA00.getLong("session_id", -1L);
    }

    public void A04(InterfaceC75903e2 interfaceC75903e2) {
        C60362oY c60362oY = this.A02;
        List list = c60362oY.A02;
        synchronized (list) {
            if (list.isEmpty()) {
                ContentResolver contentResolver = c60362oY.A00;
                Context context = c60362oY.A01;
                context.getPackageName();
                contentResolver.registerContentObserver(AbstractC60162oB.A00.buildUpon().appendPath(context.getPackageName()).appendPath("sessions").build(), true, c60362oY);
            }
            list.add(interfaceC75903e2);
        }
    }
}
