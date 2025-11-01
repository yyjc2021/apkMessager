package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6mk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143206mk extends AbstractC877546r {
    public static final C4AK A00;
    public static final ImmutableList A01;

    static {
        C275219w c275219w = AbstractC143216ml.A02;
        ImmutableList immutableListM416of = ImmutableList.m416of((Object) c275219w, (Object) AbstractC143216ml.A04, (Object) AbstractC143216ml.A00, (Object) AbstractC143216ml.A03, (Object) AbstractC143216ml.A01, (Object) AbstractC143216ml.A05);
        C24750yX.A0C(immutableListM416of);
        A01 = immutableListM416of;
        A00 = new C36701iC(ImmutableList.m411of((Object) c275219w));
    }

    public C143206mk() {
        super(A01, ImmutableList.m411of((Object) A00), "sticker_tags");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
