package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.facebook.profilo.provider.qpl.QplEventsProvider;
import com.google.common.collect.ImmutableList;

/* loaded from: classes9.dex */
public final class LZd extends AbstractC877546r {
    public static final ImmutableList A00 = ImmutableList.m412of((Object) OZL.A01, (Object) OZL.A00);

    public LZd() {
        super(A00, ImmutableList.m411of((Object) new C36701iC(ImmutableList.m412of((Object) OZL.A01, (Object) OZL.A00))), QplEventsProvider.TAG_IDENTIFIER);
    }

    @Override // p000X.AbstractC877546r
    public void A08(SQLiteDatabase sQLiteDatabase) throws SQLException {
        AbstractC058503g.A00(-1869856658);
        sQLiteDatabase.execSQL("PRAGMA foreign_keys = ON");
        AbstractC058503g.A00(1381465299);
    }
}
