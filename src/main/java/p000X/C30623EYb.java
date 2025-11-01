package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EYb, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30623EYb extends AbstractC877546r {
    public static final C4AK A00;
    public static final C4AK A01;
    public static final ImmutableList A02;
    public static final String A03;

    static {
        C275219w c275219w = AbstractC33608FsR.A01;
        C275219w c275219w2 = AbstractC33608FsR.A00;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) c275219w, (Object) c275219w2);
        A02 = immutableListM412of;
        A01 = new C36701iC(immutableListM412of);
        A00 = new C112875Qx(ImmutableList.m411of((Object) c275219w2), ImmutableList.m411of((Object) AbstractC33641Ft2.A09), "recent_search_items", "ON DELETE CASCADE");
        A03 = AbstractC877546r.A03(ImmutableList.m412of((Object) c275219w2, (Object) c275219w), "recent_search_name_index", "recent_search_fbid_token_index");
    }

    public C30623EYb() {
        super(A02, ImmutableList.m412of((Object) A01, (Object) A00), "recent_search_name_index");
    }

    @Override // p000X.AbstractC877546r
    public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.A07(sQLiteDatabase);
        String str = A03;
        AbstractC058503g.A00(-170956902);
        sQLiteDatabase.execSQL(str);
        AbstractC058503g.A00(-956448935);
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i < 6) {
            super.A09(sQLiteDatabase, i, i2);
        }
    }
}
