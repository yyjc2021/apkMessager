package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.OkL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51115OkL extends AbstractC877546r {
    public static final C4AK A00;
    public static final ImmutableList A01;

    static {
        C275219w c275219w = AbstractC51114OkK.A04;
        A00 = new C36701iC(ImmutableList.m411of((Object) c275219w));
        A01 = ImmutableList.m417of((Object) c275219w, (Object) AbstractC51114OkK.A00, (Object) AbstractC51114OkK.A03, (Object) AbstractC51114OkK.A01, (Object) AbstractC51114OkK.A05, (Object) AbstractC51114OkK.A02, (Object) AbstractC51114OkK.A06);
    }

    public C51115OkL() {
        super(A00, A01, "saved_videos_analytics");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        C24750yX.A0G(sQLiteDatabase, 0);
        if (i < 2) {
            AbstractC058503g.A00(2033214477);
            sQLiteDatabase.execSQL("ALTER TABLE saved_videos_analytics ADD COLUMN watch_percentage INT");
            AbstractC058503g.A00(-1909280228);
        }
    }
}
