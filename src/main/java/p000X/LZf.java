package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZf extends AbstractC877546r {
    public static final C275219w A00;
    public static final C275219w A01;
    public static final C4AK A02;
    public static final ImmutableList A03;
    public static final String A04;

    static {
        C275219w c275219wA0R = AbstractC93734aB.A0R("creation_time", "INTEGER");
        A00 = c275219wA0R;
        C275219w c275219wA0R2 = AbstractC93734aB.A0R("transaction_id", "INTEGER");
        A01 = c275219wA0R2;
        A02 = AbstractC44811L6q.A06(c275219wA0R2);
        A03 = ImmutableList.m412of((Object) c275219wA0R, (Object) c275219wA0R2);
        A04 = AbstractC877546r.A04(ImmutableList.m411of((Object) AbstractC10760Rg.A0Z("creation_time", " DESC")), "recent_incoming_transactions", "incoming_transactions_creation_time_index");
    }

    public LZf() {
        super(A02, A03, "recent_incoming_transactions");
    }

    @Override // p000X.AbstractC877546r
    public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.A07(sQLiteDatabase);
        String str = A04;
        AbstractC058503g.A00(905620326);
        sQLiteDatabase.execSQL(str);
        AbstractC058503g.A00(1459221764);
    }
}
