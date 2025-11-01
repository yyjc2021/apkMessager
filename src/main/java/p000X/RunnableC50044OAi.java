package p000X;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.OAi */
/* loaded from: classes9.dex */
public final class RunnableC50044OAi implements Runnable {
    public static final String __redex_internal_original_name = "TabsRepository$deleteTab$1";
    public final /* synthetic */ C48699NLj A00;
    public final /* synthetic */ String A01;

    public RunnableC50044OAi(C48699NLj c48699NLj, String str) {
        this.A00 = c48699NLj;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C48699NLj c48699NLj = this.A00;
        SQLiteDatabase sQLiteDatabaseA0B = AbstractC44812L6r.A0B(c48699NLj.A04);
        String str = this.A01;
        if (sQLiteDatabaseA0B.delete("tabs_table", "tab_id = ?", new String[]{str}) <= 0) {
            AbstractC44815L6u.A1L("There was an error deleting a tab from the Tabs database, tab_id: ", str);
        }
        c48699NLj.A00.remove(str);
        C48699NLj.A00(c48699NLj);
    }
}
