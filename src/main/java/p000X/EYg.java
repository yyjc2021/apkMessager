package p000X;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EYg extends AbstractC88994Cz {
    public final C34590Gc1 A00;

    public EYg() {
        super(ImmutableList.m417of((Object) new EYX(), (Object) new EYZ(), (Object) new C30622EYa(), (Object) new EYV(), (Object) new C30623EYb(), (Object) new EYU(), (Object) new EYW()), "search_db_cache", 28);
        this.A00 = (C34590Gc1) AbstractC272018e.A05(99428);
    }

    @Override // p000X.AbstractC88994Cz, p000X.C44x
    public void A08(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.A08(sQLiteDatabase);
        if (sQLiteDatabase.isReadOnly()) {
            return;
        }
        AbstractC058503g.A00(-1274471838);
        sQLiteDatabase.execSQL("PRAGMA foreign_keys=ON;");
        AbstractC058503g.A00(1507280231);
    }

    @Override // p000X.AbstractC88994Cz, p000X.C44x
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) throws SQLException {
        int i3;
        super.A09(sQLiteDatabase, i, i2);
        FbUserSession fbUserSessionA01 = C1BN.A01();
        C18N.A1I(C18P.A0V(this.A00.A00), C34590Gc1.A01, false);
        if (i < 2 || i > 5 || i2 < 6) {
            return;
        }
        AbstractC272018e.A05(164278);
        GJV gjv = (GJV) AbstractC272018e.A05(99296);
        AbstractC058503g.A01(sQLiteDatabase, 113290060);
        try {
            try {
                Cursor cursorRawQuery = sQLiteDatabase.rawQuery("SELECT fbid, item_type, display_name, first_name, last_name, picture_url, most_recent_pick_time_ms, total_pick_count FROM recent_search_metadata INNER JOIN search_items ON fbid = recent_search_fbid WHERE total_pick_count NOT NULL AND total_pick_count > 0", null);
                try {
                    AbstractC50880OgH abstractC50880OgHA03 = GT2.A03(cursorRawQuery, sQLiteDatabase);
                    cursorRawQuery.moveToPosition(-1);
                    int columnIndex = cursorRawQuery.getColumnIndex("fbid");
                    int columnIndex2 = cursorRawQuery.getColumnIndex("item_type");
                    int columnIndex3 = cursorRawQuery.getColumnIndex("display_name");
                    int columnIndex4 = cursorRawQuery.getColumnIndex("first_name");
                    int columnIndex5 = cursorRawQuery.getColumnIndex("last_name");
                    int columnIndex6 = cursorRawQuery.getColumnIndex("picture_url");
                    int columnIndex7 = cursorRawQuery.getColumnIndex("most_recent_pick_time_ms");
                    int columnIndex8 = cursorRawQuery.getColumnIndex("total_pick_count");
                    ContentValues contentValuesA0A = AbstractC93734aB.A0A();
                    while (cursorRawQuery.moveToNext()) {
                        String string = cursorRawQuery.getString(columnIndex);
                        int i4 = cursorRawQuery.getInt(columnIndex2);
                        String strA00 = i4 == EnumC32503FMv.A09.dbValue ? AbstractC33285Fmz.A00(ImmutableList.copyOf(abstractC50880OgHA03.AWR(string))) : null;
                        contentValuesA0A.put("fbid", string);
                        C18N.A1B(contentValuesA0A, "item_type", i4);
                        contentValuesA0A.put("display_name", cursorRawQuery.getString(columnIndex3));
                        contentValuesA0A.put("first_name", cursorRawQuery.getString(columnIndex4));
                        contentValuesA0A.put("last_name", cursorRawQuery.getString(columnIndex5));
                        contentValuesA0A.put("picture_url", cursorRawQuery.getString(columnIndex6));
                        contentValuesA0A.put("group_participants_blob", strA00);
                        C18N.A1B(contentValuesA0A, "most_recent_pick_time_ms", cursorRawQuery.getInt(columnIndex7));
                        contentValuesA0A.put("most_recent_pick_rank_section", XplatRemoteAsset.UNKNOWN);
                        C18N.A1B(contentValuesA0A, "total_pick_count", cursorRawQuery.getInt(columnIndex8));
                        AbstractC058503g.A00(-1790027266);
                        sQLiteDatabase.insertWithOnConflict("recent_search_items", null, contentValuesA0A, 5);
                        AbstractC058503g.A00(-489956100);
                        C30376EKi.A01(sQLiteDatabase, fbUserSessionA01, GT2.A02(cursorRawQuery, abstractC50880OgHA03), gjv);
                    }
                    sQLiteDatabase.setTransactionSuccessful();
                    cursorRawQuery.close();
                    i3 = -987537624;
                } catch (Throwable th) {
                    if (cursorRawQuery != null) {
                        try {
                            cursorRawQuery.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    throw th;
                }
            } catch (Exception e) {
                C18960nH.A0S("RecentSearchDbMigrator", e, "Encountered an exception migrating recent searches");
                i3 = -652730727;
            }
            AbstractC058503g.A03(sQLiteDatabase, i3);
            String strA0Z = AbstractC10760Rg.A0Z(AbstractC76793hO.A00(49), "recent_search_metadata");
            AbstractC058503g.A00(-34282884);
            sQLiteDatabase.execSQL(strA0Z);
            AbstractC058503g.A00(353063685);
        } catch (Throwable th3) {
            AbstractC058503g.A03(sQLiteDatabase, 2078380936);
            throw th3;
        }
    }
}
