package p000X;

import android.content.res.Resources;
import android.net.Uri;

/* renamed from: X.9gB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C200989gB {
    public Resources A00;
    public C8o0 A01;

    public final String A00() {
        C185568o1 c185568o1 = this.A01.A06;
        Uri uri = c185568o1.A01;
        if (uri != null) {
            return String.valueOf(uri);
        }
        int i = c185568o1.A00;
        Uri.Builder builderScheme = new Uri.Builder().scheme("android.resource");
        Resources resources = this.A00;
        return C24750yX.A03(builderScheme.authority(resources.getResourcePackageName(i)).appendPath(resources.getResourceTypeName(i)).appendPath(resources.getResourceEntryName(i)).build());
    }
}
