package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.OAh */
/* loaded from: classes9.dex */
public final class RunnableC50043OAh implements Runnable {
    public static final String __redex_internal_original_name = "TabsDbHelper$updateTab$1";
    public final /* synthetic */ MQ4 A00;
    public final /* synthetic */ C46113Lqe A01;

    public RunnableC50043OAh(MQ4 mq4, C46113Lqe c46113Lqe) {
        this.A00 = mq4;
        this.A01 = c46113Lqe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabaseA0B = AbstractC44812L6r.A0B(this.A00.A01);
        C46113Lqe c46113Lqe = this.A01;
        ContentValues contentValuesA01 = c46113Lqe.A01();
        String str = c46113Lqe.A04;
        if (sQLiteDatabaseA0B.update("tabs_table", contentValuesA01, "tab_id = ?", new String[]{str}) <= 0) {
            AbstractC44815L6u.A1L("There was an error updating a tab in the Tabs database, tab_id: ", str);
        }
    }
}
