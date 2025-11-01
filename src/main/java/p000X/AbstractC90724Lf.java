package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.base.Supplier;

/* renamed from: X.4Lf */
/* loaded from: classes3.dex */
public abstract class AbstractC90724Lf implements Supplier {
    public final C4F0 A00;

    public AbstractC90724Lf(C4F0 c4f0) {
        C24750yX.A0G(c4f0, 1);
        this.A00 = c4f0;
    }

    @Override // com.google.common.base.Supplier
    /* renamed from: AVx */
    public SQLiteDatabase get() {
        SQLiteDatabase sQLiteDatabase = this.A00.get();
        C24750yX.A0C(sQLiteDatabase);
        return sQLiteDatabase;
    }
}
