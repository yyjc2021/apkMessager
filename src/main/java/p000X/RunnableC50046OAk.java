package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.OAk */
/* loaded from: classes9.dex */
public final class RunnableC50046OAk implements Runnable {
    public static final String __redex_internal_original_name = "TabsRepository$updateTab$1";
    public final /* synthetic */ C48699NLj A00;
    public final /* synthetic */ C46113Lqe A01;

    public RunnableC50046OAk(C48699NLj c48699NLj, C46113Lqe c46113Lqe) {
        this.A00 = c48699NLj;
        this.A01 = c46113Lqe;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48699NLj c48699NLj = this.A00;
        SQLiteDatabase sQLiteDatabaseA0B = AbstractC44812L6r.A0B(c48699NLj.A04);
        C46113Lqe c46113Lqe = this.A01;
        ContentValues contentValuesA01 = c46113Lqe.A01();
        String str = c46113Lqe.A04;
        if (sQLiteDatabaseA0B.update("tabs_table", contentValuesA01, "tab_id = ?", new String[]{str}) <= 0) {
            AbstractC44815L6u.A1L("There was an error updating a tab in the Tabs database, tab_id: ", str);
        }
        c48699NLj.A00.put(str, c46113Lqe);
    }
}
