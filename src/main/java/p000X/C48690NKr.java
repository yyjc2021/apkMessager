package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import com.facebook.growth.model.Birthday;
import com.facebook.growth.model.DeviceOwnerData;
import com.facebook.growth.model.FullName;
import com.google.common.base.Preconditions;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.NKr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48690NKr {
    public static final String[] A05 = {"display_name", "mimetype", "data1", "data1", "data2", "data1", "data3", "data2", "data5"};
    public static final String[] A06 = {"vnd.android.cursor.item/email_v2", "vnd.android.cursor.item/contact_event", "vnd.android.cursor.item/phone_v2", "vnd.android.cursor.item/name"};
    public ContentResolver A00;
    public Context A01;
    public DateFormat A02;
    public Set A03;
    public DateFormat[] A04;

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b1, code lost:
    
        monitor-enter(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b2, code lost:
    
        r0 = r5.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0013, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static DeviceOwnerData A00(Cursor cursor, C48690NKr c48690NKr) throws ParseException {
        DateFormat dateFormat;
        Date date;
        Birthday birthday;
        if (cursor == null || cursor.getCount() <= 0) {
            return null;
        }
        DeviceOwnerData deviceOwnerData = new DeviceOwnerData();
        int columnIndex = cursor.getColumnIndex("mimetype");
        while (cursor.moveToNext()) {
            String string = cursor.getString(columnIndex);
            Preconditions.checkNotNull(string);
            if (string.equals("vnd.android.cursor.item/name")) {
                String strA0T = AbstractC44811L6q.A0T(cursor, "data2");
                String strA0T2 = AbstractC44811L6q.A0T(cursor, "data5");
                String strA0T3 = AbstractC44811L6q.A0T(cursor, "data3");
                String strA0T4 = AbstractC44811L6q.A0T(cursor, "display_name");
                FullName fullName = new FullName();
                fullName.A01 = strA0T;
                fullName.A03 = strA0T2;
                fullName.A02 = strA0T3;
                fullName.A00 = strA0T4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (deviceOwnerData) {
                    deviceOwnerData.A04.add(fullName);
                }
            } else if (string.equals("vnd.android.cursor.item/phone_v2")) {
                String strA0T5 = AbstractC44811L6q.A0T(cursor, "data1");
                synchronized (deviceOwnerData) {
                    deviceOwnerData.A05.add(strA0T5);
                }
                if (birthday == null) {
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    int i = calendar.get(5);
                    int i2 = calendar.get(2);
                    int i3 = dateFormat != c48690NKr.A02 ? calendar.get(1) : 0;
                    Birthday birthday2 = new Birthday();
                    birthday2.A00 = i;
                    birthday2.A01 = i2;
                    birthday2.A02 = i3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    synchronized (deviceOwnerData) {
                        deviceOwnerData.A00 = birthday2;
                    }
                } else {
                    continue;
                }
            } else if (string.equals("vnd.android.cursor.item/email_v2")) {
                deviceOwnerData.A03(AbstractC44811L6q.A0T(cursor, "data1"));
            } else if (string.equals("vnd.android.cursor.item/contact_event") && cursor.getInt(cursor.getColumnIndex("data2")) == 3) {
                String strA0T6 = AbstractC44811L6q.A0T(cursor, "data1");
                DateFormat[] dateFormatArr = c48690NKr.A04;
                int length = dateFormatArr.length;
                int i4 = 0;
                while (true) {
                    if (i4 < length) {
                        dateFormat = dateFormatArr[i4];
                        try {
                            date = dateFormat.parse(strA0T6);
                        } catch (ParseException unused) {
                        }
                        if (date != null) {
                            break;
                        }
                        i4++;
                    }
                }
            }
        }
        return deviceOwnerData;
    }

    public static ArrayList A01(Uri uri, C48690NKr c48690NKr, String str, String[] strArr, String[] strArr2) {
        Cursor cursorA01 = null;
        try {
            cursorA01 = C09J.A01(c48690NKr.A00, uri, str, null, strArr, strArr2, 567096895);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (cursorA01 != null && cursorA01.getCount() > 0) {
                while (cursorA01.moveToNext()) {
                    long j = cursorA01.getLong(0);
                    Set set = c48690NKr.A03;
                    Long lValueOf = Long.valueOf(j);
                    if (!set.contains(lValueOf)) {
                        set.add(lValueOf);
                        Cursor cursorA012 = null;
                        try {
                            ContentResolver contentResolver = c48690NKr.A00;
                            Uri uri2 = ContactsContract.Data.CONTENT_URI;
                            String[] strArr3 = A05;
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("contact_id = '");
                            sbA0k.append(j);
                            sbA0k.append("' AND (");
                            sbA0k.append("mimetype = ? OR mimetype = ? OR mimetype = ? OR mimetype = ?");
                            cursorA012 = C09J.A01(contentResolver, uri2, AnonymousClass001.A0e(")", sbA0k), "is_primary DESC", strArr3, A06, -1146761826);
                            DeviceOwnerData deviceOwnerDataA00 = A00(cursorA012, c48690NKr);
                            if (deviceOwnerDataA00 != null) {
                                arrayListA0t.add(deviceOwnerDataA00);
                            }
                            if (cursorA012 != null) {
                                cursorA012.close();
                            }
                        } finally {
                        }
                    }
                }
            }
            return arrayListA0t;
        } finally {
            if (cursorA01 != null) {
                cursorA01.close();
            }
        }
    }
}
