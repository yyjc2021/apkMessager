package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes11.dex */
public final class SAz extends AbstractC877546r {
    public static final ImmutableList A00 = ImmutableList.m420of((Object) UBL.A09, (Object) UBL.A00, (Object) UBL.A03, (Object) UBL.A02, (Object) UBL.A04, (Object) UBL.A07, (Object) UBL.A01, (Object) UBL.A08, (Object) UBL.A05, (Object) UBL.A06);

    public SAz() {
        super(A00, "edges");
    }

    @Override // p000X.AbstractC877546r
    public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.A07(sQLiteDatabase);
        AbstractC058503g.A00(-1158223716);
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS idx_sessions_sorted;");
        AbstractC058503g.A00(-738485730);
        String strA12 = AbstractC10760Rg.A12("CREATE INDEX idx_sessions_sorted ON edges(", "session_id", ", ", "sort_key", ");");
        AbstractC058503g.A00(-622318751);
        sQLiteDatabase.execSQL(strA12);
        AbstractC058503g.A00(-782216663);
        AbstractC058503g.A00(-237900712);
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS idx_user_sessions_sorted;");
        AbstractC058503g.A00(2132743899);
        String strA15 = AbstractC10760Rg.A15("CREATE INDEX idx_user_sessions_sorted ON edges(", "session_id", ", ", "user_id", ", ", "sort_key", ");");
        AbstractC058503g.A00(-9219446);
        sQLiteDatabase.execSQL(strA15);
        AbstractC058503g.A00(658141710);
    }

    @Override // p000X.AbstractC877546r
    public void A08(SQLiteDatabase sQLiteDatabase) throws SQLException {
        AbstractC058503g.A00(-492099935);
        sQLiteDatabase.execSQL("PRAGMA synchronous=OFF;");
        AbstractC058503g.A00(-129081877);
    }
}
