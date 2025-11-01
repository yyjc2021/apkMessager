package p000X;

import android.database.sqlite.SQLiteProgram;

/* renamed from: X.4rt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C103124rt implements InterfaceC165547oB {
    public final SQLiteProgram A00;

    public C103124rt(SQLiteProgram sQLiteProgram) {
        C24750yX.A0G(sQLiteProgram, 1);
        this.A00 = sQLiteProgram;
    }

    @Override // p000X.InterfaceC165547oB
    public void ABk(int i, byte[] bArr) {
        C24750yX.A0G(bArr, 1);
        this.A00.bindBlob(i, bArr);
    }

    @Override // p000X.InterfaceC165547oB
    public void ABm(int i, double d) {
        this.A00.bindDouble(i, d);
    }

    @Override // p000X.InterfaceC165547oB
    public void ABr(int i, long j) {
        this.A00.bindLong(i, j);
    }

    @Override // p000X.InterfaceC165547oB
    public void ABs(int i) {
        this.A00.bindNull(i);
    }

    @Override // p000X.InterfaceC165547oB
    public void ABw(int i, String str) {
        C24750yX.A0G(str, 1);
        this.A00.bindString(i, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00.close();
    }
}
