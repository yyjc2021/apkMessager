package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZc extends AbstractC877546r {
    public static final ImmutableList A00 = ImmutableList.m422of(AbstractC47631Mla.A0B, AbstractC47631Mla.A0C, AbstractC47631Mla.A0F, AbstractC47631Mla.A0D, AbstractC47631Mla.A0G, AbstractC47631Mla.A0A, AbstractC47631Mla.A03, AbstractC47631Mla.A02, AbstractC47631Mla.A07, AbstractC47631Mla.A0H, AbstractC47631Mla.A08, AbstractC47631Mla.A09, AbstractC47631Mla.A00, AbstractC47631Mla.A01, AbstractC47631Mla.A0E, AbstractC47631Mla.A04, AbstractC47631Mla.A06, AbstractC47631Mla.A05);

    public LZc() {
        super(A00, "tabs_table");
    }

    @Override // p000X.AbstractC877546r
    public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        C24750yX.A0G(sQLiteDatabase, 0);
        super.A07(sQLiteDatabase);
        String strA03 = AbstractC877546r.A03(ImmutableList.m411of((Object) AbstractC47631Mla.A0B), "tabs_table", "INDEX_TAB_ID");
        AbstractC058503g.A00(-1239927170);
        sQLiteDatabase.execSQL(strA03);
        AbstractC058503g.A00(-1301250252);
    }
}
