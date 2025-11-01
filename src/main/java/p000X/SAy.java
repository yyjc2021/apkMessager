package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes11.dex */
public final class SAy extends AbstractC877546r {
    public static final ImmutableList A00 = ImmutableList.m420of((Object) UBK.A09, (Object) UBK.A05, (Object) UBK.A06, (Object) UBK.A07, (Object) UBK.A00, (Object) UBK.A03, (Object) UBK.A02, (Object) UBK.A04, (Object) UBK.A08, (Object) UBK.A01);

    public SAy() {
        super(A00, "chunks");
    }

    @Override // p000X.AbstractC877546r
    public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.A07(sQLiteDatabase);
        AbstractC058503g.A00(164245875);
        sQLiteDatabase.execSQL("DROP INDEX IF EXISTS idx_chunk_sessions_sorted;");
        AbstractC058503g.A00(-1910963267);
        String strA12 = AbstractC10760Rg.A12("CREATE INDEX idx_chunk_sessions_sorted ON chunks(", "session_id", ", ", "sort_key", ");");
        AbstractC058503g.A00(-918608436);
        sQLiteDatabase.execSQL(strA12);
        AbstractC058503g.A00(1231693893);
    }
}
