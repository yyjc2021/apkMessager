package p000X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.provider.DocumentsContract;
import android.provider.MediaStore;

/* renamed from: X.0CP, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0CP {
    public static final Uri A00 = Uri.withAppendedPath(ContactsContract.AUTHORITY_URI, "display_photo");

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A01(ContentResolver contentResolver, Uri uri) {
        String strA0Z;
        String[] strArr;
        int columnIndexOrThrow;
        Uri uri2 = uri;
        String type = contentResolver.getType(uri);
        String string = null;
        if (A02(uri)) {
            if (type != null) {
                boolean z = type.startsWith("video/");
                if ("com.android.providers.media.documents".equals(uri.getAuthority())) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    if (documentId != null) {
                        uri2 = z ? MediaStore.Video.Media.EXTERNAL_CONTENT_URI : MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        if (uri2 != null) {
                            strA0Z = AbstractC10760Rg.A0Z("_id", "=?");
                            strArr = new String[]{documentId.split(":")[1]};
                        } else {
                            C0CO.A02(uri2);
                        }
                    } else {
                        C0CO.A02(documentId);
                    }
                    throw C0RU.createAndThrow();
                }
                strA0Z = null;
                strArr = null;
                Cursor cursorA01 = C09J.A01(contentResolver, uri2, strA0Z, null, new String[]{"_data"}, strArr, 2127354494);
                if (cursorA01 != null) {
                    try {
                        if (cursorA01.moveToFirst() && (columnIndexOrThrow = cursorA01.getColumnIndexOrThrow("_data")) != -1) {
                            string = cursorA01.getString(columnIndexOrThrow);
                        }
                    } finally {
                        cursorA01.close();
                    }
                }
                if (cursorA01 != null) {
                }
            }
        } else if (A03(uri)) {
            return uri.getPath();
        }
        return string;
    }

    public static Uri A00(int i) {
        return new Uri.Builder().scheme("res").path(String.valueOf(i)).build();
    }

    public static boolean A02(Uri uri) {
        return "content".equals(uri == null ? null : uri.getScheme());
    }

    public static boolean A03(Uri uri) {
        return "file".equals(uri == null ? null : uri.getScheme());
    }

    public static boolean A04(Uri uri) {
        String scheme = uri == null ? null : uri.getScheme();
        return "https".equals(scheme) || "http".equals(scheme);
    }
}
