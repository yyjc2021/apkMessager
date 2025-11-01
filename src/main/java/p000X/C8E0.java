package p000X;

import android.content.pm.ActivityInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.Comparator;

/* renamed from: X.8E0, reason: invalid class name */
/* loaded from: classes5.dex */
public abstract class C8E0 {
    public static final Uri A00;
    public static final Uri A01;
    public static final Comparator A02;

    static {
        Uri uriBuild = new Uri.Builder().scheme("market").authority("details").build();
        C24750yX.A0C(uriBuild);
        A01 = uriBuild;
        Uri uriBuild2 = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").build();
        C24750yX.A0C(uriBuild2);
        A00 = uriBuild2;
        A02 = new Comparator() { // from class: X.8E1
            @Override // java.util.Comparator
            public /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
                ResolveInfo resolveInfo = (ResolveInfo) obj2;
                ActivityInfo activityInfo = ((ResolveInfo) obj).activityInfo;
                if (activityInfo == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str = ((PackageItemInfo) activityInfo).packageName;
                ActivityInfo activityInfo2 = resolveInfo.activityInfo;
                if (activityInfo2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str2 = ((PackageItemInfo) activityInfo2).packageName;
                C24750yX.A0B(str2);
                return str.compareTo(str2);
            }
        };
    }
}
