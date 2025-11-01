package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.5Kn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C111455Kn {
    public static final Uri A01;
    public static final Uri A02;
    public static final String[] A03;
    public final C273418w A00 = C273518x.A00(131194);

    static {
        Uri uriBuild = new Uri.Builder().scheme("market").authority("details").build();
        C24750yX.A0C(uriBuild);
        A02 = uriBuild;
        Uri uriBuild2 = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").build();
        C24750yX.A0C(uriBuild2);
        A01 = uriBuild2;
        A03 = new String[]{"com.android.vending", SignInWithGoogleFetchHelper.PROVIDER_PACKAGE, "com.google.market"};
    }

    public static final Intent A00(Uri uri, String str, String str2, String str3, String str4) {
        Uri.Builder builderAppendQueryParameter = uri.buildUpon().appendQueryParameter("id", str);
        if (str2 != null && str2.length() != 0) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("utm_source=");
            sbA0k.append(str2);
            if (str3 != null && str3.length() != 0) {
                sbA0k.append("&");
                sbA0k.append("utm_campaign=");
                sbA0k.append(str3);
            }
            if (str4 != null && str4.length() != 0) {
                sbA0k.append("&");
                sbA0k.append("utm_medium=");
                sbA0k.append(str4);
            }
            builderAppendQueryParameter.appendQueryParameter("referrer", sbA0k.toString());
        }
        return new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build());
    }

    public static final Intent A01(C111455Kn c111455Kn, String str, String str2, String str3, String str4, boolean z) {
        List<ResolveInfo> listA0t;
        String str5;
        String str6;
        Intent intentA00 = A00(A02, str, str2, str3, str4);
        if (!z) {
            intentA00.addFlags(268435456);
        }
        C1BN.A0A();
        if (C18N.A1X(C1CO.A08(), 36314515423371801L)) {
            intentA00.addFlags(67108864);
        }
        ActivityInfo activityInfoA02 = c111455Kn.A02(intentA00);
        if (activityInfoA02 != null && (str5 = ((PackageItemInfo) activityInfoA02).packageName) != null && (str6 = ((PackageItemInfo) activityInfoA02).name) != null) {
            Intent component = intentA00.setComponent(new ComponentName(str5, str6));
            C24750yX.A0C(component);
            return component;
        }
        try {
            listA0t = ((PackageManager) C273418w.A0D(c111455Kn.A00)).queryIntentActivities(intentA00, 65536);
            C24750yX.A0C(listA0t);
        } catch (RuntimeException unused) {
            listA0t = AnonymousClass001.A0t();
        }
        return !(listA0t.isEmpty() ^ true) ? A00(A01, str, str2, str3, null) : intentA00;
    }

    private final ActivityInfo A02(Intent intent) {
        List<ResolveInfo> listA0t;
        try {
            listA0t = ((PackageManager) C273418w.A0D(this.A00)).queryIntentActivities(intent, 65536);
            C24750yX.A0C(listA0t);
        } catch (RuntimeException unused) {
            listA0t = AnonymousClass001.A0t();
        }
        Iterator<ResolveInfo> it = listA0t.iterator();
        while (it.hasNext()) {
            ActivityInfo activityInfo = it.next().activityInfo;
            if (activityInfo != null && "com.android.vending".equals(((PackageItemInfo) activityInfo).packageName)) {
                return activityInfo;
            }
        }
        return null;
    }

    public static final void A03(Activity activity, C111455Kn c111455Kn, String str, String str2, String str3, String str4, int i) {
        Intent intentA01 = A01(c111455Kn, str, str2, str3, str4, true);
        intentA01.putExtra("callerId", "com.facebook.katana");
        intentA01.putExtra("overlay", true);
        ((C10E) ((C06I) C272118f.A01(3)).A07.get()).A0A(activity, intentA01, i);
    }

    @NeverInline
    public static final void A04(Context context, C111455Kn c111455Kn, String str, String str2, String str3, String str4) {
        ((C10E) ((C06I) C272118f.A01(3)).A07.get()).A0B(context, A01(c111455Kn, str, str2, str3, str4, false));
    }

    public static final boolean A05(PackageManager packageManager, String str) {
        C24750yX.A0G(str, 1);
        if (packageManager == null) {
            return false;
        }
        try {
            return packageManager.getApplicationInfo(str, 0).enabled;
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        } catch (RuntimeException e) {
            if (e.getMessage() == null || !"Package manager has died".equals(e.getMessage())) {
                throw e;
            }
            return false;
        }
    }

    @NeverInline
    public final void A06(Context context, String str) {
        C24750yX.A0G(context, 0);
        A04(context, this, str, null, null, null);
    }

    public final void A07(Context context, String str, String str2, String str3, String str4) {
        A04(context, this, str, str2, str3, str4);
    }

    @NeverInline
    public final boolean A08() {
        String[] strArr = A03;
        int i = 0;
        while (!A05((PackageManager) C273418w.A0D(this.A00), strArr[i])) {
            i++;
            if (i >= 3) {
                return false;
            }
        }
        return true;
    }

    @NeverInline
    public final boolean A09() {
        return A02(A00(A02, "foo", null, null, null)) != null;
    }
}
