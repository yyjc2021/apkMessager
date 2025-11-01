package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.LZk */
/* loaded from: classes9.dex */
public final class C45207LZk extends AbstractC88994Cz {
    public static final ImmutableList A00 = ImmutableList.m421of(new LZb(), new LZa(), new LZe(), new LZf(), new C45204LZg(), new LZT(), new LZY(), new LZU(), new LZV(), new LZX(), new LZW());

    public C45207LZk() {
        super(A00, "payments", 28);
    }

    @Override // p000X.C44x
    public void A06(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // p000X.AbstractC88994Cz, p000X.C44x
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        C4GG it = A00.iterator();
        while (it.hasNext()) {
            String strA0Z = AbstractC10760Rg.A0Z(AbstractC76793hO.A00(49), ((AbstractC877546r) it.next()).A00);
            AbstractC058503g.A00(1311127991);
            sQLiteDatabase.execSQL(strA0Z);
            AbstractC058503g.A00(-297729384);
        }
        A05(sQLiteDatabase);
    }
}
