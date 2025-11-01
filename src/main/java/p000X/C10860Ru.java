package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.provider.MediaStore;
import redex.C$StoreFenceHelper;

/* renamed from: X.0Ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C10860Ru extends AbstractC10790Rk {
    public int A00;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
    @Override // p000X.AbstractC10790Rk
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public Intent A02(Context context, C48386N1y c48386N1y) {
        Intent intentA08;
        String str;
        ?? A0Q = C24750yX.A0Q(0, context, c48386N1y);
        if (AbstractC10870Rv.A01()) {
            intentA08 = AnonymousClass001.A08("android.provider.action.PICK_IMAGES");
            intentA08.setType(AbstractC10870Rv.A00(c48386N1y.A01()));
            int iMin = Math.min(this.A00, c48386N1y.A00());
            if (iMin <= A0Q || iMin > MediaStore.getPickImagesMaxLimit()) {
                throw AnonymousClass001.A0L("Max items must be greater than 1 and lesser than or equal to MediaStore.getPickImagesMaxLimit()");
            }
            intentA08.putExtra("android.provider.extra.PICK_IMAGES_MAX", iMin);
            intentA08.putExtra("android.provider.extra.PICK_IMAGES_LAUNCH_TAB", A0Q == true ? 1 : 0);
            str = "android.provider.extra.PICK_IMAGES_IN_ORDER";
        } else {
            if (context.getPackageManager().resolveActivity(AnonymousClass001.A08("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112) == null) {
                Intent intentA082 = AnonymousClass001.A08("android.intent.action.OPEN_DOCUMENT");
                intentA082.setType(AbstractC10870Rv.A00(c48386N1y.A01()));
                intentA082.putExtra("android.intent.extra.ALLOW_MULTIPLE", (boolean) A0Q);
                if (intentA082.getType() == null) {
                    intentA082.setType("*/*");
                    intentA082.putExtra("android.intent.extra.MIME_TYPES", new String[]{"image/*", "video/*"});
                }
                return intentA082;
            }
            ResolveInfo resolveInfoResolveActivity = context.getPackageManager().resolveActivity(AnonymousClass001.A08("androidx.activity.result.contract.action.PICK_IMAGES"), 1114112);
            if (resolveInfoResolveActivity == null) {
                throw AnonymousClass001.A0O();
            }
            ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
            intentA08 = AnonymousClass001.A08("androidx.activity.result.contract.action.PICK_IMAGES");
            intentA08.setClassName(((PackageItemInfo) ((ComponentInfo) activityInfo).applicationInfo).packageName, ((PackageItemInfo) activityInfo).name);
            intentA08.setType(AbstractC10870Rv.A00(c48386N1y.A01()));
            int iMin2 = Math.min(this.A00, c48386N1y.A00());
            if (iMin2 <= A0Q) {
                throw AnonymousClass001.A0L("Max items must be greater than 1");
            }
            intentA08.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_MAX", iMin2);
            intentA08.putExtra("androidx.activity.result.contract.extra.PICK_IMAGES_LAUNCH_TAB", A0Q == true ? 1 : 0);
            str = "androidx.activity.result.contract.extra.PICK_IMAGES_IN_ORDER";
        }
        intentA08.putExtra(str, false);
        return intentA08;
    }

    @Override // p000X.AbstractC10790Rk
    public /* bridge */ /* synthetic */ Object A03(Intent intent, int i) {
        return (i != -1 || intent == null) ? C17700kr.A00 : AbstractC10810Ro.A00(intent);
    }

    public C10860Ru() {
        int iA00 = C0Rt.A00();
        this.A00 = iA00;
        if (iA00 <= 1) {
            throw AnonymousClass001.A0L("Max items must be higher than 1");
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
