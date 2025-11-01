package p000X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* loaded from: classes7.dex */
public abstract class GM1 {
    public static final ArrayList A00(ContentResolver contentResolver, Uri uri) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Cursor cursorA01 = C09J.A01(contentResolver, uri, null, null, new String[]{"_id"}, null, -54674803);
        if (cursorA01 != null) {
            int columnIndex = cursorA01.getColumnIndex("_id");
            if (columnIndex >= 0) {
                while (cursorA01.moveToNext()) {
                    C18N.A1R(arrayListA0t, cursorA01.getLong(columnIndex));
                }
            }
            cursorA01.close();
        }
        return arrayListA0t;
    }

    public static final LinkedHashSet A01(ContentResolver contentResolver) {
        Cursor cursorA01 = C09J.A01(contentResolver, MediaStore.Files.getContentUri("external"), GEM.A00(), null, new String[]{"_id"}, null, 1644748906);
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        if (cursorA01 != null) {
            int columnIndex = cursorA01.getColumnIndex("_id");
            if (columnIndex >= 0) {
                while (cursorA01.moveToNext()) {
                    linkedHashSetA1B.add(Long.valueOf(cursorA01.getLong(columnIndex)));
                }
            }
            cursorA01.close();
        }
        return linkedHashSetA1B;
    }

    public static final boolean A02(InterfaceC165107nL interfaceC165107nL) {
        if (interfaceC165107nL.BRh(AbstractC22351AkC.A00(0))) {
            return false;
        }
        return interfaceC165107nL.BRh("android.permission.READ_MEDIA_IMAGES") || interfaceC165107nL.BRh("android.permission.READ_MEDIA_VIDEO");
    }
}
