package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143276mr extends AbstractC877546r {
    public static final ImmutableList A00;
    public static final C4AK A01;

    static {
        C275219w c275219w = AbstractC143286ms.A00;
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) c275219w, (Object) AbstractC143286ms.A02, (Object) AbstractC143286ms.A01);
        C24750yX.A0C(immutableListM413of);
        A00 = immutableListM413of;
        A01 = new C36701iC(ImmutableList.m411of((Object) c275219w));
    }

    public C143276mr() {
        super(A01, A00, "sticker_suggestions_rule_model");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
