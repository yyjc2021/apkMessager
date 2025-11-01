package p000X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IYD extends KBN implements InterfaceC44553KyZ {
    public static final String[] A00 = {"image/jpeg", "image/png", "image/gif"};
    public static final String[] A01 = {"_id", "_data", "datetaken", "mini_thumb_magic", "orientation", "title", "mime_type", "date_modified"};

    public IYD(ContentResolver contentResolver, Uri uri, Uri uri2, String str, int i) {
        String[] strArr;
        C17340kF c17340kF = new C17340kF(512);
        this.A04 = c17340kF;
        this.A06 = false;
        this.A00 = i;
        this.A03 = uri;
        this.A05 = str;
        this.A01 = contentResolver;
        String[] strArr2 = A01;
        String str2 = str == null ? "(mime_type in (?, ?, ?))" : "(mime_type in (?, ?, ?)) AND bucket_id = ?";
        String[] strArr3 = A00;
        if (str != null) {
            strArr = new String[4];
            System.arraycopy(strArr3, 0, strArr, 0, 3);
            strArr[3] = str;
        } else {
            strArr = strArr3;
        }
        String str3 = this.A00 == 1 ? " ASC" : " DESC";
        Cursor cursorQuery = MediaStore.Images.Media.query(contentResolver, uri, strArr2, str2, strArr, AbstractC10760Rg.A0x("case ifnull(datetaken,0) when 0 then date_modified*1000 else datetaken end", str3, ", _id", str3));
        this.A02 = cursorQuery;
        if (cursorQuery == null) {
            C18960nH.A03(KBN.class, "createCursor returns null.");
        }
        C17340kF.A00(c17340kF, -1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = uri2;
    }
}
