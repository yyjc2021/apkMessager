package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import com.spotify.sdk.android.auth.browser.RedirectUriReceiverActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.O5y */
/* loaded from: classes9.dex */
public final class C49961O5y implements InterfaceC50546OXw {
    public Context A00;
    public C46821MRl A01;
    public NRB A02;
    public boolean A03 = false;
    public Uri A04;

    public static void A00(C49961O5y c49961O5y) {
        Context context = c49961O5y.A00;
        if (context.getPackageManager().checkPermission(AnonymousClass000.A00(112), context.getPackageName()) != 0) {
            Log.e("BrowserAuthHandler", "Missing INTERNET permission");
        }
        c49961O5y.A00.startActivity(new Intent("android.intent.action.VIEW", c49961O5y.A04));
        c49961O5y.A03 = true;
    }

    @Override // p000X.InterfaceC50546OXw
    public boolean BVW() {
        return this.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0129  */
    @Override // p000X.InterfaceC50546OXw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean DBh(Activity activity, AuthorizationRequest authorizationRequest) {
        PackageManager packageManager;
        this.A00 = activity;
        this.A04 = authorizationRequest.A00();
        Context context = this.A00;
        String str = authorizationRequest.A03;
        PackageManager packageManager2 = context.getPackageManager();
        Intent intent = new Intent("android.intent.action.VIEW", authorizationRequest.A00());
        String strA00 = AbstractC93724aA.A00(122);
        Intent intentAddCategory = intent.addCategory(strA00);
        ResolveInfo resolveInfoResolveActivity = packageManager2.resolveActivity(intentAddCategory, 0);
        String str2 = null;
        String str3 = resolveInfoResolveActivity != null ? ((PackageItemInfo) resolveInfoResolveActivity.activityInfo).packageName : null;
        List<ResolveInfo> listQueryIntentActivities = packageManager2.queryIntentActivities(intentAddCategory, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (ResolveInfo resolveInfo : listQueryIntentActivities) {
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.setAction("android.support.customtabs.action.CustomTabsService");
            intentA03.setPackage(((PackageItemInfo) resolveInfo.activityInfo).packageName);
            if (packageManager2.resolveService(intentA03, 0) != null) {
                arrayListA0t.add(((PackageItemInfo) resolveInfo.activityInfo).packageName);
            }
        }
        if (arrayListA0t.size() == 1) {
            str2 = (String) arrayListA0t.get(0);
        } else if (arrayListA0t.size() > 1) {
            if (!TextUtils.isEmpty(str3) && arrayListA0t.contains(str3)) {
                str2 = str3;
            }
        }
        if (str.startsWith("http") || str.startsWith("https") || TextUtils.isEmpty(str2) || (packageManager = context.getPackageManager()) == null) {
            str2 = "";
        } else {
            Intent intentA032 = AbstractC76803hP.A03();
            intentA032.setAction("android.intent.action.VIEW");
            intentA032.addCategory(AbstractC93724aA.A00(293));
            intentA032.addCategory(strA00);
            AbstractC44814L6t.A11(intentA032, str);
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intentA032, 64).iterator();
            while (it.hasNext()) {
                if (RedirectUriReceiverActivity.class.getName().equals(((PackageItemInfo) it.next().activityInfo).name)) {
                    break;
                }
            }
            str2 = "";
        }
        boolean zIsEmpty = TextUtils.isEmpty(str2);
        Context context2 = this.A00;
        if (context2.getPackageManager().checkPermission(AnonymousClass000.A00(112), context2.getPackageName()) != 0) {
            Log.e("BrowserAuthHandler", "Missing INTERNET permission");
        }
        if (zIsEmpty) {
            A00(this);
            return true;
        }
        NRB nrb = new NRB(authorizationRequest, this);
        this.A02 = nrb;
        Context context3 = this.A00;
        nrb.A00 = context3.getApplicationContext();
        Intent intentA08 = AnonymousClass001.A08("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str2)) {
            intentA08.setPackage(str2);
        }
        context3.bindService(intentA08, nrb, 33);
        return true;
    }

    @Override // p000X.InterfaceC50546OXw
    public void stop() {
        NRB nrb = this.A02;
        if (nrb != null) {
            this.A00.unbindService(nrb);
            this.A01 = null;
            this.A02 = null;
        }
        this.A00 = null;
        this.A03 = false;
    }
}
