package p000X;

import android.database.sqlite.SQLiteDatabase;

/* renamed from: X.5kr */
/* loaded from: classes4.dex */
public final class C119815kr {
    public C44n A00;
    public C273418w A01;
    public C273418w A02;
    public C119835kt A03;
    public String A04;
    public String A05;
    public String A06;

    public final void A00() {
        SQLiteDatabase sQLiteDatabase = this.A03.get();
        C24750yX.A0C(sQLiteDatabase);
        C44n c44n = this.A00;
        sQLiteDatabase.delete("units", c44n.A01(), c44n.A02());
    }
}
