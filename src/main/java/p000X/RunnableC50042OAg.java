package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.OAg */
/* loaded from: classes9.dex */
public final class RunnableC50042OAg implements Runnable {
    public static final String __redex_internal_original_name = "TabsDbHelper$insertTab$1";
    public final /* synthetic */ MQ4 A00;
    public final /* synthetic */ C46113Lqe A01;

    public RunnableC50042OAg(MQ4 mq4, C46113Lqe c46113Lqe) {
        this.A00 = mq4;
        this.A01 = c46113Lqe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabaseA0B = AbstractC44812L6r.A0B(this.A00.A01);
        C46113Lqe c46113Lqe = this.A01;
        ContentValues contentValuesA01 = c46113Lqe.A01();
        AbstractC058503g.A00(-305205399);
        long jInsert = sQLiteDatabaseA0B.insert("tabs_table", "", contentValuesA01);
        AbstractC058503g.A00(-697788561);
        if (jInsert == -1) {
            AbstractC44815L6u.A1L("There was an error inserting a tab into the Tabs database, tab_id: ", c46113Lqe.A04);
        }
    }
}
