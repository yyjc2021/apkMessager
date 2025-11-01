package p000X;

import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import com.google.common.collect.ImmutableList;

/* renamed from: X.4tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C103874tS extends AbstractC877546r {
    public static final ImmutableList A00;
    public static final String A01;

    static {
        C275219w c275219w = AbstractC103884tT.A0J;
        C275219w c275219w2 = AbstractC103884tT.A0A;
        C275219w c275219w3 = AbstractC103884tT.A0F;
        C275219w c275219w4 = AbstractC103884tT.A0G;
        C275219w c275219w5 = AbstractC103884tT.A0Y;
        C275219w c275219w6 = AbstractC103884tT.A0D;
        C275219w c275219w7 = AbstractC103884tT.A0h;
        C275219w c275219w8 = AbstractC103884tT.A08;
        C275219w c275219w9 = AbstractC103884tT.A0I;
        C275219w c275219w10 = AbstractC103884tT.A0g;
        C275219w c275219w11 = AbstractC103884tT.A07;
        C275219w c275219w12 = AbstractC103884tT.A0H;
        C275219w[] c275219wArr = new C275219w[36];
        System.arraycopy(new C275219w[]{AbstractC103884tT.A09, AbstractC103884tT.A0T, AbstractC103884tT.A0S, AbstractC103884tT.A0b, AbstractC103884tT.A00, AbstractC103884tT.A0e, AbstractC103884tT.A0U, AbstractC103884tT.A0B, AbstractC103884tT.A0j, AbstractC103884tT.A0k, AbstractC103884tT.A0i, AbstractC103884tT.A0Z, AbstractC103884tT.A0N, AbstractC103884tT.A0C, AbstractC103884tT.A05, AbstractC103884tT.A06, AbstractC103884tT.A0V, AbstractC103884tT.A0Q, AbstractC103884tT.A0c, AbstractC103884tT.A0M, AbstractC103884tT.A01, AbstractC103884tT.A0X, AbstractC103884tT.A0K, AbstractC103884tT.A02, AbstractC103884tT.A0R, AbstractC103884tT.A0E, AbstractC103884tT.A0W}, 0, c275219wArr, 0, 27);
        System.arraycopy(new C275219w[]{AbstractC103884tT.A0l, AbstractC103884tT.A0P, AbstractC103884tT.A03, AbstractC103884tT.A0L, AbstractC103884tT.A04, AbstractC103884tT.A0d, AbstractC103884tT.A0O, AbstractC103884tT.A0f, AbstractC103884tT.A0a}, 0, c275219wArr, 27, 9);
        A00 = ImmutableList.m422of(c275219w, c275219w2, c275219w3, c275219w4, c275219w5, c275219w6, c275219w7, c275219w8, c275219w9, c275219w10, c275219w11, c275219w12, c275219wArr);
        A01 = AbstractC877546r.A03(ImmutableList.m411of((Object) c275219w3), "contacts", "contact_index_by_fbid");
    }

    public C103874tS() {
        super(A00, "contacts");
    }

    @Override // p000X.AbstractC877546r
    public void A07(SQLiteDatabase sQLiteDatabase) throws SQLException {
        super.A07(sQLiteDatabase);
        String str = A01;
        AbstractC058503g.A00(1549497997);
        sQLiteDatabase.execSQL(str);
        AbstractC058503g.A00(1383916523);
    }
}
