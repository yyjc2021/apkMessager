package p000X;

import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes7.dex */
public final class EYf extends AbstractC88994Cz {
    public EYf() {
        super(ImmutableList.m411of((Object) new EYT()), "call_logs_schema", 6);
    }

    @Override // p000X.C44x
    public void A06(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // p000X.AbstractC88994Cz, p000X.C44x
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        int i3;
        int i4 = i;
        C24750yX.A0G(sQLiteDatabase, 0);
        while (i4 < i2) {
            int i5 = i4 + 1;
            if (i4 != 1) {
                if (i4 == 2) {
                    AbstractC058503g.A00(-587325896);
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS call_log.sqlite");
                    AbstractC058503g.A00(1848849907);
                    AbstractC058503g.A00(521964716);
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS voicemail.sqlite");
                    i3 = -992427215;
                } else if (i4 == 3) {
                    C105364x8 c105364x8A01 = AbstractC105354x7.A01(new C38171l0("call_type", "5"), new C38171l0("call_type", "6"));
                    sQLiteDatabase.delete("user_table", c105364x8A01.A01(), c105364x8A01.A02());
                } else if (i4 == 4) {
                    AbstractC058503g.A00(-762661485);
                    sQLiteDatabase.execSQL("DELETE FROM  user_table");
                    i3 = -2126727441;
                } else if (i4 == 5) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("UPDATE user_table SET ");
                    sbA0k.append(AbstractC33638Fsx.A08);
                    String strA0e = AnonymousClass001.A0e(" = 1", sbA0k);
                    AbstractC058503g.A00(-1050542436);
                    sQLiteDatabase.execSQL(strA0e);
                    i3 = 1883921165;
                }
                AbstractC058503g.A00(i3);
            } else {
                C275219w c275219w = AbstractC33638Fsx.A08;
                String str = String.format(Locale.US, "PRAGMA table_info(%s)", Arrays.copyOf(new Object[]{"user_table"}, 1));
                C24750yX.A0C(str);
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery(str, null);
                C24750yX.A0C(cursorRawQuery);
                try {
                    int columnIndexOrThrow = cursorRawQuery.getColumnIndexOrThrow("name");
                    while (true) {
                        if (!cursorRawQuery.moveToNext()) {
                            cursorRawQuery.close();
                            String strA01 = AbstractC877546r.A01(c275219w, "user_table", 1);
                            AbstractC058503g.A00(-786937090);
                            sQLiteDatabase.execSQL(strA01);
                            AbstractC058503g.A00(-279601048);
                            AbstractC877546r.A06(sQLiteDatabase, ImmutableList.m420of((Object) AbstractC33638Fsx.A06, (Object) AbstractC33638Fsx.A09, (Object) AbstractC33638Fsx.A07, (Object) AbstractC33638Fsx.A03, (Object) AbstractC33638Fsx.A00, (Object) AbstractC33638Fsx.A02, (Object) AbstractC33638Fsx.A05, (Object) AbstractC33638Fsx.A01, (Object) AbstractC33638Fsx.A04, (Object) c275219w), ImmutableList.m410of(), "user_table");
                            break;
                        }
                        if ("seen_or_played".equals(cursorRawQuery.getString(columnIndexOrThrow))) {
                            break;
                        }
                    }
                } finally {
                    cursorRawQuery.close();
                }
            }
            i4 = i5;
        }
    }
}
