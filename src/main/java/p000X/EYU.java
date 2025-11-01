package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EYU extends AbstractC877546r {
    public static final C4AK A00;
    public static final ImmutableList A01;

    static {
        C275219w c275219w = AbstractC33606FsO.A00;
        C275219w c275219w2 = AbstractC33606FsO.A01;
        A01 = ImmutableList.m412of((Object) c275219w, (Object) c275219w2);
        A00 = new C36701iC(ImmutableList.m412of((Object) c275219w, (Object) c275219w2));
    }

    public EYU() {
        super(A00, A01, "click_stream_tokens");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i < 8) {
            super.A09(sQLiteDatabase, i, i2);
        }
    }
}
