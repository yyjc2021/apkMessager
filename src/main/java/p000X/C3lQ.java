package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3lQ, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C3lQ {
    public static Uri A00(Context context, int i) {
        Resources resources = context.getResources();
        return new Uri.Builder().scheme("android.resource").authority(resources.getResourcePackageName(i)).appendPath(resources.getResourceTypeName(i)).appendPath(resources.getResourceEntryName(i)).build();
    }

    public abstract Uri A01(Context context);

    public abstract C3lQ A02(float f, int i);

    public boolean A03(FbUserSession fbUserSession, C1288265b c1288265b) {
        return A04(c1288265b);
    }

    public abstract boolean A04(C1288265b c1288265b);

    public abstract boolean A05(C1288265b c1288265b, float f, int i);
}
