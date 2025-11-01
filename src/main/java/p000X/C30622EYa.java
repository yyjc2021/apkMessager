package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EYa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30622EYa extends AbstractC877546r {
    public static final C4AK A00;
    public static final C4AK A01;
    public static final ImmutableList A02;
    public static final String A03;

    static {
        C275219w c275219w = AbstractC33607FsQ.A01;
        C275219w c275219w2 = AbstractC33607FsQ.A00;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) c275219w, (Object) c275219w2);
        A02 = immutableListM412of;
        A01 = new C36701iC(immutableListM412of);
        A00 = new C112875Qx(ImmutableList.m411of((Object) c275219w2), ImmutableList.m411of((Object) Ft1.A0A), "search_items", "ON DELETE CASCADE");
        A03 = AbstractC877546r.A03(ImmutableList.m412of((Object) c275219w2, (Object) c275219w), "name_index", "fbid_token_index");
    }

    public C30622EYa() {
        super(A02, ImmutableList.m412of((Object) A01, (Object) A00), "name_index");
    }

    @Override // p000X.AbstractC877546r
    public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.A07(sQLiteDatabase);
        String str = A03;
        AbstractC058503g.A00(-2059303099);
        sQLiteDatabase.execSQL(str);
        AbstractC058503g.A00(322466298);
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i < 4) {
            super.A09(sQLiteDatabase, i, i2);
        }
    }
}
