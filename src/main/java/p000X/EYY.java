package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EYY extends AbstractC877546r {
    public static final C4AK A00;
    public static final ImmutableList A01;
    public static final ImmutableList A02;

    static {
        C275219w c275219w = AbstractC33558Frc.A01;
        C36701iC c36701iC = new C36701iC(ImmutableList.m411of((Object) c275219w));
        A00 = c36701iC;
        A01 = ImmutableList.m412of((Object) c275219w, (Object) AbstractC33558Frc.A00);
        A02 = ImmutableList.m411of((Object) c36701iC);
    }

    public EYY() {
        super(A01, A02, "metainfo");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        if (i != 15) {
            super.A09(sQLiteDatabase, i, i2);
            return;
        }
        String strA00 = AbstractC76793hO.A00(113);
        String str = this.A00;
        String strA0Z = AbstractC10760Rg.A0Z(strA00, str);
        AbstractC058503g.A00(-1456719223);
        sQLiteDatabase.execSQL(strA0Z);
        AbstractC058503g.A00(-53089262);
        String strA0x = AbstractC10760Rg.A0x("INSERT INTO ", str, " SELECT * FROM ", "metainfo_tmp");
        AbstractC058503g.A00(1580730490);
        sQLiteDatabase.execSQL(strA0x);
        AbstractC058503g.A00(-155191233);
        AbstractC058503g.A00(-461115976);
        sQLiteDatabase.execSQL("DROP TABLE metainfo_tmp");
        AbstractC058503g.A00(1574915372);
    }
}
