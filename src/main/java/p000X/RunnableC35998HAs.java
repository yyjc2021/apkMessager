package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import redex.C$StoreFenceHelper;

/* renamed from: X.HAs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35998HAs implements Runnable {
    public static final String __redex_internal_original_name = "EditHistoryDBHelper$loadRecentSearchesFromDBSync$1";
    public final /* synthetic */ C32751Fas A00;

    public RunnableC35998HAs(C32751Fas c32751Fas) {
        this.A00 = c32751Fas;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C32751Fas c32751Fas = this.A00;
        C33888Fxd c33888Fxd = c32751Fas.A03;
        if (c33888Fxd != null) {
            C30376EKi c30376EKi = (C30376EKi) C273418w.A0D(c32751Fas.A01);
            C18O.A12(c30376EKi.A00);
            String[] strArr = AbstractC33635Fsu.A04;
            SQLiteDatabase sQLiteDatabase = c30376EKi.A04.get();
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(AbstractC33641Ft2.A0P);
            Cursor cursorQuery = sQLiteDatabase.query("recent_search_items", strArr, null, null, null, null, AnonymousClass001.A0e(" desc", sbA0k), null);
            try {
                ImmutableList.Builder builder = ImmutableList.builder();
                while (cursorQuery.moveToNext()) {
                    C34181GBe c34181GBeA00 = C30376EKi.A00(cursorQuery);
                    cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("most_recent_pick_time_ms"));
                    AbstractC33641Ft2.A0O.A01(cursorQuery);
                    AbstractC33641Ft2.A0V.A00(cursorQuery);
                    FT7 ft7 = new FT7();
                    ft7.A00 = c34181GBeA00;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) ft7);
                }
                ImmutableList immutableListBuild = builder.build();
                cursorQuery.close();
                C24750yX.A0C(immutableListBuild);
                EVm eVm = c33888Fxd.A00;
                eVm.A04 = immutableListBuild;
                C273418w.A0E(eVm.A0D).execute(new RunnableC35999HAt(eVm));
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                        throw th;
                    } catch (Throwable th2) {
                        Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        throw th;
                    }
                }
                throw th;
            }
        }
    }
}
