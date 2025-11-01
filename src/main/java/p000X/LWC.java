package p000X;

import android.database.Cursor;
import java.io.Closeable;
import java.util.Set;

/* loaded from: classes9.dex */
public final class LWC extends SA9 implements Closeable {
    public Cursor A00;

    @Override // p000X.SA9
    public /* bridge */ /* synthetic */ Object A00() throws IllegalArgumentException {
        Cursor cursor = this.A00;
        if (cursor.isBeforeFirst()) {
            cursor.moveToNext();
        }
        while (true) {
            Cursor cursor2 = this.A00;
            if (cursor2.isAfterLast() || cursor2.getInt(cursor2.getColumnIndexOrThrow("deleted")) == 0) {
                break;
            }
            cursor2.moveToNext();
        }
        if (cursor.isAfterLast()) {
            super.A00 = C0RG.A0C;
            return null;
        }
        Cursor cursor3 = this.A00;
        int columnIndexOrThrow = cursor3.getColumnIndexOrThrow("contact_id");
        String strValueOf = String.valueOf(cursor3.getLong(columnIndexOrThrow));
        NFO nfo = new NFO(strValueOf);
        while (true) {
            Cursor cursor4 = this.A00;
            if (!cursor4.isAfterLast() && cursor4.getInt(cursor4.getColumnIndexOrThrow("deleted")) != 0) {
                cursor4.moveToNext();
            } else {
                if (cursor3.isAfterLast() || !String.valueOf(cursor3.getLong(columnIndexOrThrow)).equals(strValueOf)) {
                    return nfo;
                }
                String strA0m = AbstractC93744aC.A0m(this.A00, "mimetype");
                if ("vnd.android.cursor.item/phone_v2".equals(strA0m)) {
                    String strA0m2 = AbstractC93744aC.A0m(this.A00, "data1");
                    Cursor cursor5 = this.A00;
                    cursor5.getInt(cursor5.getColumnIndexOrThrow("data2"));
                    if (strA0m2 != null && !strA0m2.isEmpty()) {
                        Set set = nfo.A07;
                        if (!set.contains(strA0m2)) {
                            set.add(strA0m2);
                            nfo.A06.add(new MMX());
                        }
                    }
                } else if ("vnd.android.cursor.item/email_v2".equals(strA0m)) {
                    String strA0m3 = AbstractC93744aC.A0m(this.A00, "data1");
                    if (strA0m3 != null && !strA0m3.isEmpty()) {
                        nfo.A05.add(strA0m3);
                    }
                } else if ("vnd.android.cursor.item/name".equals(strA0m)) {
                    nfo.A01 = AbstractC93744aC.A0m(this.A00, "data1");
                    nfo.A02 = AbstractC93744aC.A0m(this.A00, "data2");
                    nfo.A03 = AbstractC93744aC.A0m(this.A00, "data3");
                }
                if (!cursor3.moveToNext()) {
                    return nfo;
                }
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00.close();
    }
}
