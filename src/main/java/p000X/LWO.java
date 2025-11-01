package p000X;

import android.database.Cursor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LWO extends HG7 {
    public int A00;
    public int A01;

    @Override // p000X.HG7
    public /* bridge */ /* synthetic */ Object A00(Cursor cursor) {
        long j = cursor.getLong(this.A01);
        String string = cursor.getString(this.A00);
        MYf mYf = new MYf();
        mYf.A00 = j;
        mYf.A01 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mYf;
    }
}
