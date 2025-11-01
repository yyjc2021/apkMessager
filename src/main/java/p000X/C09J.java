package p000X;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;

/* renamed from: X.09J, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C09J {
    public static ContentProviderClient A00(ContentResolver contentResolver, Uri uri, int i) {
        C09K.A00(C0RG.A00, uri != null ? uri.getAuthority() : null, i);
        return contentResolver.acquireUnstableContentProviderClient(uri);
    }

    public static Cursor A01(ContentResolver contentResolver, Uri uri, String str, String str2, String[] strArr, String[] strArr2, int i) {
        C09K.A00(C0RG.A01, uri != null ? uri.getAuthority() : null, i);
        return contentResolver.query(uri, strArr, str, strArr2, str2);
    }
}
