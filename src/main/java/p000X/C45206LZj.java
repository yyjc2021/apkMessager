package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.LZj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45206LZj extends AbstractC88994Cz {
    public C45206LZj() {
        super(ImmutableList.m411of((Object) new LZc()), "tabs_schema", 11);
    }

    @Override // p000X.AbstractC88994Cz, p000X.C44x
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        C24750yX.A0G(sQLiteDatabase, 0);
        if (i >= 11) {
            super.A09(sQLiteDatabase, i, i2);
            return;
        }
        if (i >= 6) {
            if (i >= 7) {
                if (i >= 8) {
                    if (i >= 9) {
                        if (i < 10) {
                        }
                        String strA00 = AbstractC877546r.A00(AbstractC47631Mla.A06, "tabs_table");
                        AbstractC058503g.A00(622935275);
                        sQLiteDatabase.execSQL(strA00);
                        AbstractC058503g.A00(1245954008);
                        String strA002 = AbstractC877546r.A00(AbstractC47631Mla.A05, "tabs_table");
                        AbstractC058503g.A00(1486492326);
                        sQLiteDatabase.execSQL(strA002);
                        AbstractC058503g.A00(2070203799);
                    }
                    String strA003 = AbstractC877546r.A00(AbstractC47631Mla.A04, "tabs_table");
                    AbstractC058503g.A00(-501493128);
                    sQLiteDatabase.execSQL(strA003);
                    AbstractC058503g.A00(-1632707657);
                    String strA004 = AbstractC877546r.A00(AbstractC47631Mla.A06, "tabs_table");
                    AbstractC058503g.A00(622935275);
                    sQLiteDatabase.execSQL(strA004);
                    AbstractC058503g.A00(1245954008);
                    String strA0022 = AbstractC877546r.A00(AbstractC47631Mla.A05, "tabs_table");
                    AbstractC058503g.A00(1486492326);
                    sQLiteDatabase.execSQL(strA0022);
                    AbstractC058503g.A00(2070203799);
                }
                String strA005 = AbstractC877546r.A00(AbstractC47631Mla.A09, "tabs_table");
                AbstractC058503g.A00(-2110084843);
                sQLiteDatabase.execSQL(strA005);
                AbstractC058503g.A00(2136162383);
                String strA006 = AbstractC877546r.A00(AbstractC47631Mla.A00, "tabs_table");
                AbstractC058503g.A00(-174277738);
                sQLiteDatabase.execSQL(strA006);
                AbstractC058503g.A00(1053317450);
                String strA007 = AbstractC877546r.A00(AbstractC47631Mla.A01, "tabs_table");
                AbstractC058503g.A00(1993485377);
                sQLiteDatabase.execSQL(strA007);
                AbstractC058503g.A00(1684277690);
                String strA008 = AbstractC877546r.A00(AbstractC47631Mla.A0E, "tabs_table");
                AbstractC058503g.A00(-1251429391);
                sQLiteDatabase.execSQL(strA008);
                AbstractC058503g.A00(-870556432);
                String strA0032 = AbstractC877546r.A00(AbstractC47631Mla.A04, "tabs_table");
                AbstractC058503g.A00(-501493128);
                sQLiteDatabase.execSQL(strA0032);
                AbstractC058503g.A00(-1632707657);
                String strA0042 = AbstractC877546r.A00(AbstractC47631Mla.A06, "tabs_table");
                AbstractC058503g.A00(622935275);
                sQLiteDatabase.execSQL(strA0042);
                AbstractC058503g.A00(1245954008);
                String strA00222 = AbstractC877546r.A00(AbstractC47631Mla.A05, "tabs_table");
                AbstractC058503g.A00(1486492326);
                sQLiteDatabase.execSQL(strA00222);
                AbstractC058503g.A00(2070203799);
            }
            String strA03 = AbstractC877546r.A03(ImmutableList.m411of((Object) AbstractC47631Mla.A08), "tabs_table", "INDEX_PARENT_TAB_ID");
            AbstractC058503g.A00(-1022202867);
            sQLiteDatabase.execSQL(strA03);
            AbstractC058503g.A00(-1726969936);
            String strA0052 = AbstractC877546r.A00(AbstractC47631Mla.A09, "tabs_table");
            AbstractC058503g.A00(-2110084843);
            sQLiteDatabase.execSQL(strA0052);
            AbstractC058503g.A00(2136162383);
            String strA0062 = AbstractC877546r.A00(AbstractC47631Mla.A00, "tabs_table");
            AbstractC058503g.A00(-174277738);
            sQLiteDatabase.execSQL(strA0062);
            AbstractC058503g.A00(1053317450);
            String strA0072 = AbstractC877546r.A00(AbstractC47631Mla.A01, "tabs_table");
            AbstractC058503g.A00(1993485377);
            sQLiteDatabase.execSQL(strA0072);
            AbstractC058503g.A00(1684277690);
            String strA0082 = AbstractC877546r.A00(AbstractC47631Mla.A0E, "tabs_table");
            AbstractC058503g.A00(-1251429391);
            sQLiteDatabase.execSQL(strA0082);
            AbstractC058503g.A00(-870556432);
            String strA00322 = AbstractC877546r.A00(AbstractC47631Mla.A04, "tabs_table");
            AbstractC058503g.A00(-501493128);
            sQLiteDatabase.execSQL(strA00322);
            AbstractC058503g.A00(-1632707657);
            String strA00422 = AbstractC877546r.A00(AbstractC47631Mla.A06, "tabs_table");
            AbstractC058503g.A00(622935275);
            sQLiteDatabase.execSQL(strA00422);
            AbstractC058503g.A00(1245954008);
            String strA002222 = AbstractC877546r.A00(AbstractC47631Mla.A05, "tabs_table");
            AbstractC058503g.A00(1486492326);
            sQLiteDatabase.execSQL(strA002222);
            AbstractC058503g.A00(2070203799);
        }
        String strA009 = AbstractC877546r.A00(AbstractC47631Mla.A02, "tabs_table");
        AbstractC058503g.A00(748737325);
        sQLiteDatabase.execSQL(strA009);
        AbstractC058503g.A00(429447489);
        String strA0010 = AbstractC877546r.A00(AbstractC47631Mla.A0G, "tabs_table");
        AbstractC058503g.A00(1444855645);
        sQLiteDatabase.execSQL(strA0010);
        AbstractC058503g.A00(-1250149666);
        String strA0011 = AbstractC877546r.A00(AbstractC47631Mla.A08, "tabs_table");
        AbstractC058503g.A00(-1282422642);
        sQLiteDatabase.execSQL(strA0011);
        AbstractC058503g.A00(533089233);
        String strA032 = AbstractC877546r.A03(ImmutableList.m411of((Object) AbstractC47631Mla.A08), "tabs_table", "INDEX_PARENT_TAB_ID");
        AbstractC058503g.A00(-1022202867);
        sQLiteDatabase.execSQL(strA032);
        AbstractC058503g.A00(-1726969936);
        String strA00522 = AbstractC877546r.A00(AbstractC47631Mla.A09, "tabs_table");
        AbstractC058503g.A00(-2110084843);
        sQLiteDatabase.execSQL(strA00522);
        AbstractC058503g.A00(2136162383);
        String strA00622 = AbstractC877546r.A00(AbstractC47631Mla.A00, "tabs_table");
        AbstractC058503g.A00(-174277738);
        sQLiteDatabase.execSQL(strA00622);
        AbstractC058503g.A00(1053317450);
        String strA00722 = AbstractC877546r.A00(AbstractC47631Mla.A01, "tabs_table");
        AbstractC058503g.A00(1993485377);
        sQLiteDatabase.execSQL(strA00722);
        AbstractC058503g.A00(1684277690);
        String strA00822 = AbstractC877546r.A00(AbstractC47631Mla.A0E, "tabs_table");
        AbstractC058503g.A00(-1251429391);
        sQLiteDatabase.execSQL(strA00822);
        AbstractC058503g.A00(-870556432);
        String strA003222 = AbstractC877546r.A00(AbstractC47631Mla.A04, "tabs_table");
        AbstractC058503g.A00(-501493128);
        sQLiteDatabase.execSQL(strA003222);
        AbstractC058503g.A00(-1632707657);
        String strA004222 = AbstractC877546r.A00(AbstractC47631Mla.A06, "tabs_table");
        AbstractC058503g.A00(622935275);
        sQLiteDatabase.execSQL(strA004222);
        AbstractC058503g.A00(1245954008);
        String strA0022222 = AbstractC877546r.A00(AbstractC47631Mla.A05, "tabs_table");
        AbstractC058503g.A00(1486492326);
        sQLiteDatabase.execSQL(strA0022222);
        AbstractC058503g.A00(2070203799);
    }
}
