package p000X;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import redex.C$StoreFenceHelper;

/* renamed from: X.4W8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4W8 implements U82 {
    public static C4W8 A01;
    public SQLiteOpenHelper A00;

    public static C4W8 A00(Context context) {
        C4W8 c4w8 = A01;
        if (c4w8 != null) {
            return c4w8;
        }
        C4WA c4wa = new C4WA();
        C4W9 c4w9 = new C4W9();
        C4LC c4lc = new C4LC();
        C47Y c47yAih = c4wa.Aih();
        final C4OC c4oc = new C4OC(context, "location_sharing.db", null, 4);
        c4oc.A01 = new U82() { // from class: X.4W7
            @Override // p000X.U82
            public SQLiteDatabase AVx() {
                return c4oc.A00;
            }
        };
        c4oc.A04 = c47yAih;
        c4oc.A05 = c4wa;
        c4oc.A02 = c4w9;
        c4oc.A03 = c4lc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C4W8 c4w82 = new C4W8();
        c4w82.A00 = c4oc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = c4w82;
        return c4w82;
    }

    @Override // p000X.U82
    public SQLiteDatabase AVx() {
        return this.A00.getWritableDatabase();
    }
}
