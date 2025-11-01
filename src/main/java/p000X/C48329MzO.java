package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.ContactsContract;
import redex.C$StoreFenceHelper;

/* renamed from: X.MzO, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48329MzO {
    public static final String[] A02 = {"_id", "contact_id", "deleted", "mimetype", "data1", "data2", "data3"};
    public Context A00;
    public TGX A01;

    public LWC A00() {
        Context context = this.A00;
        if (context.checkCallingOrSelfPermission("android.permission.READ_CONTACTS") != 0) {
            return null;
        }
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Uri uri = ContactsContract.RawContactsEntity.CONTENT_URI;
            String[] strArr = A02;
            C09K.A00(C0RG.A01, uri.getAuthority(), 0);
            Cursor cursorQuery = contentResolver.query(uri, strArr, null, null, "contact_id");
            if (cursorQuery == null) {
                return null;
            }
            try {
                LWC lwc = new LWC();
                lwc.A00 = cursorQuery;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return lwc;
            } catch (Exception unused) {
                cursorQuery.close();
                Bundle bundle = new Bundle(1);
                bundle.putString("failure_reason", "contacts_iterator_cursor_null");
                this.A01.A02(bundle);
                return null;
            }
        } catch (Exception unused2) {
        }
    }
}
