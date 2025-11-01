package p000X;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;

/* renamed from: X.7Tk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC155987Tk {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(Context context, Uri uri) {
        if (AnonymousClass001.A1Q(uri, "content")) {
            Cursor cursorA01 = C09J.A01(context.getContentResolver(), uri, null, null, null, null, -502970481);
            if (cursorA01 != null) {
                try {
                    String string = cursorA01.moveToFirst() ? cursorA01.getString(cursorA01.getColumnIndex("_display_name")) : null;
                    if (cursorA01 != null) {
                    }
                    if (string != null) {
                        return string;
                    }
                } finally {
                    cursorA01.close();
                }
            }
        }
        File fileA0G = AnonymousClass001.A0G(uri.getPath());
        try {
            return URLDecoder.decode(fileA0G.getName(), "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return fileA0G.getName();
        }
    }
}
