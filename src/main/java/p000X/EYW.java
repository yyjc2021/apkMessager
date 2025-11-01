package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EYW extends AbstractC877546r {
    public static final C4AK A00;
    public static final ImmutableList A01;

    static {
        C275219w c275219w = AbstractC33628Fsn.A02;
        C275219w c275219w2 = AbstractC33628Fsn.A00;
        A01 = ImmutableList.m413of((Object) c275219w, (Object) c275219w2, (Object) AbstractC33628Fsn.A01);
        A00 = new C36701iC(ImmutableList.m412of((Object) c275219w, (Object) c275219w2));
    }

    public EYW() {
        super(A00, A01, "search_context_lines");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i < 10) {
            super.A09(sQLiteDatabase, i, i2);
        } else if (i < 11) {
            String strA00 = AbstractC877546r.A00(AbstractC33628Fsn.A01, "search_context_lines");
            AbstractC058503g.A00(-516465202);
            sQLiteDatabase.execSQL(strA00);
            AbstractC058503g.A00(-52018683);
        }
    }
}
