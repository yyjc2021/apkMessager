package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EYZ extends AbstractC877546r {
    public static final C4AK A00;
    public static final C4AK A01;
    public static final ImmutableList A02;

    static {
        C275219w c275219w = FsP.A00;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) c275219w, (Object) FsP.A01);
        A02 = immutableListM412of;
        A01 = new C36701iC(immutableListM412of);
        A00 = new C112875Qx(ImmutableList.m411of((Object) c275219w), ImmutableList.m411of((Object) Ft1.A0A), "search_items", "ON DELETE CASCADE");
    }

    public EYZ() {
        super(A02, ImmutableList.m412of((Object) A01, (Object) A00), "group_participants");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i < 1) {
            super.A09(sQLiteDatabase, i, i2);
        }
    }
}
