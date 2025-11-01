package p000X;

import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6mn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143236mn extends AbstractC877546r {
    public static final C4AK A00;
    public static final ImmutableList A01;

    static {
        C275219w c275219w = AbstractC143246mo.A00;
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) c275219w);
        C24750yX.A0C(immutableListM411of);
        A01 = immutableListM411of;
        A00 = new C36701iC(ImmutableList.m411of((Object) c275219w));
    }

    public C143236mn() {
        super(A00, A01, "closed_download_preview_sticker_packs");
    }

    @Override // p000X.AbstractC877546r
    public void A09(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
