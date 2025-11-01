package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class N9C {
    public static final String[] A00 = {"_id", "contact_id", "deleted", "mimetype", "data1", "data2", "data3"};

    public static NF2 A00(Context context, OV5 ov5, String str) {
        if (context.checkCallingOrSelfPermission("android.permission.READ_CONTACTS") != 0) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = ContactsContract.RawContactsEntity.CONTENT_URI;
        String[] strArr = A00;
        C09K.A00(C0RG.A01, uri.getAuthority(), 0);
        Cursor cursorQuery = contentResolver.query(uri, strArr, null, null, "contact_id");
        if (cursorQuery == null) {
            return null;
        }
        NF2 nf2 = new NF2();
        nf2.A00 = cursorQuery;
        nf2.A01 = ov5;
        nf2.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nf2;
    }
}
