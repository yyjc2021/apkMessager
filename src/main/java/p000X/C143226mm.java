package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143226mm extends AbstractC877546r {
    public static final ImmutableList A00;

    static {
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) new C275219w("id", "TEXT"));
        C24750yX.A0C(immutableListM411of);
        A00 = immutableListM411of;
    }

    public C143226mm() {
        super(A00, ImmutableList.m410of(), "sticker_tags_ranking_id");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
