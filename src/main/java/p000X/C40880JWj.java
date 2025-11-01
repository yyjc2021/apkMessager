package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.drawable.Drawable;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.JWj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40880JWj {
    public final PackageManager A00;
    public final Context A01;
    public final boolean A02;
    public final boolean A03;

    public C40880JWj(Context context, PackageManager packageManager, boolean z, boolean z2) {
        C24750yX.A0G(packageManager, 2);
        this.A01 = context;
        this.A00 = packageManager;
        this.A02 = z;
        this.A03 = z2;
    }

    public final List A00() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (AbstractC31971Xk.A00(this.A01)) {
            return C17700kr.A00;
        }
        Intent intent = new Intent(AbstractC93724aA.A00(292), MediaStore.Images.Media.INTERNAL_CONTENT_URI);
        intent.setType(this.A03 ? "*/*" : this.A02 ? "image/*" : "image/jpeg");
        PackageManager packageManager = this.A00;
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
        C24750yX.A0C(listQueryIntentActivities);
        Iterator<ResolveInfo> it = listQueryIntentActivities.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ResolveInfo next = it.next();
            ActivityInfo activityInfo = next.activityInfo;
            String str = ((PackageItemInfo) activityInfo).packageName;
            if ("com.google.android.apps.photos".equals(str)) {
                intent.setComponent(new ComponentName(str, ((PackageItemInfo) activityInfo).name));
                Drawable drawableLoadIcon = next.loadIcon(packageManager);
                C24750yX.A0C(drawableLoadIcon);
                C40193J4h c40193J4h = new C40193J4h();
                c40193J4h.A02 = "Google Photos";
                c40193J4h.A00 = intent;
                c40193J4h.A01 = drawableLoadIcon;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c40193J4h);
                break;
            }
        }
        return AbstractC12100Xa.A0m(arrayListA0t);
    }
}
