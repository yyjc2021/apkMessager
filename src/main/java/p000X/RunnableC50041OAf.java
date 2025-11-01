package p000X;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.OAf */
/* loaded from: classes9.dex */
public final class RunnableC50041OAf implements Runnable {
    public static final String __redex_internal_original_name = "TabsDbHelper$deleteTab$1";
    public final /* synthetic */ MQ4 A00;
    public final /* synthetic */ String A01;

    public RunnableC50041OAf(MQ4 mq4, String str) {
        this.A00 = mq4;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabaseA0B = AbstractC44812L6r.A0B(this.A00.A01);
        String str = this.A01;
        if (sQLiteDatabaseA0B.delete("tabs_table", "tab_id = ?", new String[]{str}) <= 0) {
            AbstractC44815L6u.A1L("There was an error deleting a tab from the Tabs database, tab_id: ", str);
        }
    }
}
