package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;

/* renamed from: X.46r */
/* loaded from: classes3.dex */
public abstract class AbstractC877546r {
    public final String A00;
    public final ImmutableList A01;
    public final ImmutableList A02;

    public AbstractC877546r(ImmutableList immutableList, ImmutableList immutableList2, String str) {
        this.A00 = str;
        this.A01 = immutableList;
        this.A02 = immutableList2;
    }

    public static String A00(C275219w c275219w, String str) {
        return AbstractC10760Rg.A13("ALTER TABLE ", str, " ADD COLUMN ", c275219w.A00, " ", c275219w.A01);
    }

    public static String A01(C275219w c275219w, String str, int i) {
        StringBuilder sb = new StringBuilder("ALTER TABLE ");
        sb.append(str);
        sb.append(" ADD COLUMN ");
        sb.append(c275219w.A00);
        sb.append(" ");
        sb.append(c275219w.A01);
        sb.append(" DEFAULT ");
        sb.append(i);
        return sb.toString();
    }

    public static String A02(ImmutableList immutableList, ImmutableList immutableList2, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" ");
        sb.append(str);
        sb.append(" (");
        sb.append(new Joiner(", ").join(new C36721iF(C275219w.A02, immutableList)));
        if (immutableList2 != null && !immutableList2.isEmpty()) {
            sb.append(", ");
            sb.append(new Joiner(", ").join(new C36721iF(AbstractC51167OlJ.A00, immutableList2)));
        }
        sb.append(")");
        return sb.toString();
    }

    public static String A03(ImmutableList immutableList, String str, String str2) {
        return A05(str, str2, new Joiner(", ").join(new C36721iF(C275219w.A03, immutableList)));
    }

    public static String A04(ImmutableList immutableList, String str, String str2) {
        return A05(str, str2, new Joiner(", ").join(immutableList));
    }

    public static String A05(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str.length() + 41 + str2.length() + str3.length());
        sb.append("CREATE");
        sb.append(" INDEX IF NOT EXISTS ");
        sb.append(str2);
        sb.append(" ON ");
        sb.append(str);
        sb.append(" (");
        sb.append(str3);
        sb.append(")");
        return sb.toString();
    }

    public static void A06(SQLiteDatabase sQLiteDatabase, ImmutableList immutableList, ImmutableList immutableList2, String str) {
        String strA0Z = AbstractC10760Rg.A0Z(str, "_temp");
        String strJoin = new Joiner(", ").join(new C36721iF(C275219w.A03, immutableList));
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("INSERT INTO %s SELECT %s FROM %s", strA0Z, strJoin, str);
        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("INSERT INTO %s SELECT %s FROM %s", str, strJoin, strA0Z);
        String strA02 = A02(immutableList, immutableList2, strA0Z, "CREATE TEMPORARY TABLE");
        AbstractC058503g.A00(-1149920851);
        sQLiteDatabase.execSQL(strA02);
        AbstractC058503g.A00(-1785752329);
        AbstractC058503g.A00(850764554);
        sQLiteDatabase.execSQL(strLocaleSafe);
        AbstractC058503g.A00(251701695);
        String strA0Z2 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", str);
        AbstractC058503g.A00(-2016946717);
        sQLiteDatabase.execSQL(strA0Z2);
        AbstractC058503g.A00(1712495344);
        String strA022 = A02(immutableList, immutableList2, str, "CREATE TABLE");
        AbstractC058503g.A00(857230874);
        sQLiteDatabase.execSQL(strA022);
        AbstractC058503g.A00(-816686386);
        AbstractC058503g.A00(500927114);
        sQLiteDatabase.execSQL(strLocaleSafe2);
        AbstractC058503g.A00(-500326047);
        String strA0Z3 = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", strA0Z);
        AbstractC058503g.A00(-1662462568);
        sQLiteDatabase.execSQL(strA0Z3);
        AbstractC058503g.A00(831759200);
    }

    public void A07(SQLiteDatabase sQLiteDatabase) {
        String strA02 = A02(this.A01, this.A02, this.A00, "CREATE TABLE");
        AbstractC058503g.A00(112597731);
        sQLiteDatabase.execSQL(strA02);
        AbstractC058503g.A00(-1177953716);
    }

    public void A08(SQLiteDatabase sQLiteDatabase) {
    }

    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        String strA0Z = AbstractC10760Rg.A0Z("DROP TABLE IF EXISTS ", this.A00);
        AbstractC058503g.A00(497723133);
        sQLiteDatabase.execSQL(strA0Z);
        AbstractC058503g.A00(-1942166866);
        A07(sQLiteDatabase);
    }

    public AbstractC877546r(C4AK c4ak, ImmutableList immutableList, String str) {
        this(immutableList, ImmutableList.m411of((Object) c4ak), str);
    }

    public AbstractC877546r(ImmutableList immutableList, String str) {
        this.A00 = str;
        this.A01 = immutableList;
        this.A02 = null;
    }
}
