package p000X;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G10 {
    public final GIL A00;
    public final Map A01;

    public G10() {
        int i;
        GIL gil = (GIL) AbstractC272018e.A05(99424);
        this.A00 = gil;
        this.A01 = AnonymousClass001.A0w();
        ECF.A0M(gil.A00).A09("SearchContextLineStoreHelper must not be called on the main thread");
        ImmutableList.Builder builder = ImmutableList.builder();
        SQLiteDatabase sQLiteDatabase = gil.A01.get();
        try {
            try {
                AbstractC058503g.A01(sQLiteDatabase, -1521602707);
                Cursor cursorQuery = sQLiteDatabase.query("search_context_lines", GIL.A02, null, null, null, null, null);
                while (cursorQuery.moveToNext()) {
                    String strA01 = AbstractC33628Fsn.A02.A01(cursorQuery);
                    String strA012 = AbstractC33628Fsn.A00.A01(cursorQuery);
                    String strA013 = AbstractC33628Fsn.A01.A01(cursorQuery);
                    FXu fXu = new FXu();
                    fXu.A02 = strA01;
                    fXu.A00 = strA012;
                    fXu.A01 = strA013;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builder.add((Object) fXu);
                }
                sQLiteDatabase.setTransactionSuccessful();
                i = -16104109;
            } catch (Exception e) {
                C18960nH.A0J("SearchContextLineStoreHelper", "#getContextLineResults Exception when getting getContextLineResults", e);
                i = 1252151465;
            }
            AbstractC058503g.A03(sQLiteDatabase, i);
            C4GG it = builder.build().iterator();
            while (it.hasNext()) {
                FXu fXu2 = (FXu) it.next();
                this.A01.put(fXu2.A02, fXu2);
            }
        } catch (Throwable th) {
            AbstractC058503g.A03(sQLiteDatabase, 770938827);
            throw th;
        }
    }
}
