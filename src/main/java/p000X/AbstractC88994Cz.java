package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC88994Cz extends C44x {
    public final ImmutableList A00;

    public AbstractC88994Cz(ImmutableList immutableList, String str, int i) {
        super(str, i);
        this.A00 = immutableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C44x
    public void A08(SQLiteDatabase sQLiteDatabase) {
        ImmutableList immutableList = this.A00;
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC877546r) immutableList.get(i)).A08(sQLiteDatabase);
        }
        AbstractC058503g.A00(244469499);
        sQLiteDatabase.execSQL("PRAGMA synchronous=OFF");
        AbstractC058503g.A00(461448166);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C44x
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ImmutableList immutableList = this.A00;
        int size = immutableList.size();
        for (int i3 = 0; i3 < size; i3++) {
            ((AbstractC877546r) immutableList.get(i3)).A09(sQLiteDatabase, i, i2);
        }
    }
}
