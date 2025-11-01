package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZl extends AbstractC88994Cz {
    public static final ImmutableList A00 = ImmutableList.m411of((Object) new LZS());

    public LZl() {
        super(A00, "payment_pin", 1);
    }

    public static final LZl A00() {
        return new LZl();
    }

    @Override // p000X.C44x
    public void A06(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // p000X.AbstractC88994Cz, p000X.C44x
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        C4GG it = A00.iterator();
        while (it.hasNext()) {
            String strA0Z = AbstractC10760Rg.A0Z(AbstractC76793hO.A00(49), ((AbstractC877546r) it.next()).A00);
            AbstractC058503g.A00(964372216);
            sQLiteDatabase.execSQL(strA0Z);
            AbstractC058503g.A00(845519503);
        }
        A05(sQLiteDatabase);
    }
}
