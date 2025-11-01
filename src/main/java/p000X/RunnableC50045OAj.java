package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.OAj */
/* loaded from: classes9.dex */
public final class RunnableC50045OAj implements Runnable {
    public static final String __redex_internal_original_name = "TabsRepository$insertTab$1";
    public final /* synthetic */ C48699NLj A00;
    public final /* synthetic */ C46113Lqe A01;

    public RunnableC50045OAj(C48699NLj c48699NLj, C46113Lqe c46113Lqe) {
        this.A00 = c48699NLj;
        this.A01 = c46113Lqe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48699NLj c48699NLj = this.A00;
        SQLiteDatabase sQLiteDatabaseA0B = AbstractC44812L6r.A0B(c48699NLj.A04);
        C46113Lqe c46113Lqe = this.A01;
        ContentValues contentValuesA01 = c46113Lqe.A01();
        AbstractC058503g.A00(196197116);
        long jInsert = sQLiteDatabaseA0B.insert("tabs_table", "", contentValuesA01);
        AbstractC058503g.A00(1455917571);
        if (jInsert == -1) {
            AbstractC44815L6u.A1L("There was an error inserting a tab into the Tabs database, tab_id: ", c46113Lqe.A04);
        }
        c48699NLj.A00.put(c46113Lqe.A04, c46113Lqe);
    }
}
