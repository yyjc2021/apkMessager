package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;

/* renamed from: X.0S1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0S1 extends AbstractC10790Rk {
    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Object A03(Intent intent, int i) {
        if (i != -1 || intent == null) {
            return null;
        }
        Uri data = intent.getData();
        return data == null ? AbstractC12100Xa.A0V(AbstractC10810Ro.A00(intent)) : data;
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Intent A02(Context context, Object obj) {
        return A00(context, (C48386N1y) obj);
    }

    public static Intent A00(Context context, C48386N1y c48386N1y) {
        Intent intentA08;
        String str;
        boolean zA0V = C24750yX.A0V(context, c48386N1y);
        if (AbstractC10870Rv.A01()) {
            intentA08 = AnonymousClass001.A08("android.provider.action.PICK_IMAGES");
            intentA08.setType(AbstractC10870Rv.A00(c48386N1y.A01()));
            str = "android.provider.extra.PICK_IMAGES_LAUNCH_TAB";
        } else {
            if (context.getPackageManager().resolveActivity(AnonymousClass001.A08("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) == null) {
                intentA08 = AnonymousClass001.A08("android.intent.action.OPEN_DOCUMENT");
                intentA08.setType(AbstractC10870Rv.A00(c48386N1y.A01()));
                if (intentA08.getType() == null) {
                    intentA08.setType("*/*");
                    intentA08.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                    return intentA08;
                }
                return intentA08;
            }
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(AnonymousClass001.A08("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
            if (resolveInfoResolveActivity == null) {
                throw AnonymousClass001.A0O();
            }
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            intentA08 = AnonymousClass001.A08("androidx.activity.result.contract.action.PICK_IMAGES");
            intentA08.setClassName(((PackageItemInfo) ((ComponentInfo) activityInfo).applicationInfo).packageName, ((PackageItemInfo) activityInfo).name);
            intentA08.setType(AbstractC10870Rv.A00(c48386N1y.A01()));
            str = "androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB";
        }
        intentA08.putExtra(str, zA0V ? 1 : 0);
        return intentA08;
    }
}
