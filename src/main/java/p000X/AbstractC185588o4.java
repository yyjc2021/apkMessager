package p000X;

import android.content.res.Resources;
import android.net.Uri;

/* renamed from: X.8o4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC185588o4 {
    public static final Uri A00(Resources resources, int i) {
        Uri uriBuild = new Uri.Builder().scheme("android.resource").authority(resources.getResourcePackageName(i)).appendPath(resources.getResourceTypeName(i)).appendPath(resources.getResourceEntryName(i)).build();
        C24750yX.A0C(uriBuild);
        return uriBuild;
    }
}
