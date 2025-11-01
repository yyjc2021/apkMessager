package p000X;

import android.database.CursorWrapper;
import com.facebook.common.stringformat.StringFormatUtil;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.HhX, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37038HhX extends CursorWrapper {
    public Map A00;

    @Override // android.database.CursorWrapper, android.database.Cursor
    public int getColumnIndex(String str) {
        if (this.A00 == null) {
            this.A00 = AnonymousClass001.A0w();
            String[] columnNames = getColumnNames();
            for (int i = 0; i < columnNames.length; i++) {
                Map map = this.A00;
                String str2 = columnNames[i];
                String lowerCase = str2.toLowerCase(Locale.US);
                int iLastIndexOf = lowerCase.lastIndexOf(46);
                if (iLastIndexOf != -1) {
                    C18960nH.A0B(C37038HhX.class, "requesting column name with table name -- %s", str2);
                    lowerCase = lowerCase.substring(iLastIndexOf + 1);
                }
                C18N.A1N(lowerCase, map, i);
            }
        }
        Map map2 = this.A00;
        String lowerCase2 = str.toLowerCase(Locale.US);
        int iLastIndexOf2 = lowerCase2.lastIndexOf(46);
        if (iLastIndexOf2 != -1) {
            C18960nH.A0B(C37038HhX.class, "requesting column name with table name -- %s", str);
            lowerCase2 = lowerCase2.substring(iLastIndexOf2 + 1);
        }
        Number numberA0m = C18N.A0m(lowerCase2, map2);
        if (numberA0m != null) {
            return numberA0m.intValue();
        }
        return -1;
    }

    @Override // android.database.CursorWrapper, android.database.Cursor
    public int getColumnIndexOrThrow(String str) {
        int columnIndex = getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("column '%s' does not exist", str));
    }
}
