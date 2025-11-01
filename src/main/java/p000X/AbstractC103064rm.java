package p000X;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.4rm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC103064rm {
    public static final C103074rn A00(SQLiteDatabase sQLiteDatabase, C4rR c4rR) {
        C24750yX.A0G(c4rR, 0);
        C24750yX.A0G(sQLiteDatabase, 1);
        C103074rn c103074rn = c4rR.A00;
        if (c103074rn != null && C24750yX.areEqual(c103074rn.A00, sQLiteDatabase)) {
            return c103074rn;
        }
        C103074rn c103074rn2 = new C103074rn(sQLiteDatabase);
        c4rR.A00 = c103074rn2;
        return c103074rn2;
    }
}
