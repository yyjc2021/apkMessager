package p000X;

import androidx.room.coroutines.PooledConnectionImpl;

/* renamed from: X.Nd7 */
/* loaded from: classes9.dex */
public final class C48906Nd7 implements InterfaceC44831L7o {
    public final long A00;
    public final InterfaceC44831L7o A01;
    public final /* synthetic */ PooledConnectionImpl A02;

    public C48906Nd7(PooledConnectionImpl pooledConnectionImpl, InterfaceC44831L7o interfaceC44831L7o) {
        C24750yX.A0G(interfaceC44831L7o, 2);
        this.A02 = pooledConnectionImpl;
        this.A01 = interfaceC44831L7o;
        this.A00 = A00();
    }

    public static long A00() {
        return Thread.currentThread().getId();
    }

    public static boolean A01(C48906Nd7 c48906Nd7) {
        return c48906Nd7.A02.A01.get();
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABk(int i, byte[] bArr) {
        String str;
        C24750yX.A0G(bArr, 1);
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                this.A01.ABk(i, bArr);
                return;
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABm(int i, double d) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                this.A01.ABm(i, d);
                return;
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABr(int i, long j) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                this.A01.ABr(i, j);
                return;
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABs(int i) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                this.A01.ABs(i);
                return;
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public void ABy(int i, String str) {
        String str2;
        C24750yX.A0G(str, 1);
        if (A01(this)) {
            str2 = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                this.A01.ABy(i, str);
                return;
            }
            str2 = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public /* synthetic */ boolean Ac8() {
        return getLong(0) != 0;
    }

    @Override // p000X.InterfaceC44831L7o
    public String BIV(int i) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                return this.A01.BIV(i);
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public boolean DD4() {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                return this.A01.DD4();
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o, java.lang.AutoCloseable
    public void close() {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                this.A01.close();
                return;
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public byte[] getBlob(int i) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                return this.A01.getBlob(i);
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public int getColumnCount() {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                return this.A01.getColumnCount();
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public String getColumnName(int i) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                return this.A01.getColumnName(i);
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public double getDouble(int i) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                return this.A01.getDouble(i);
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public long getLong(int i) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                return this.A01.getLong(i);
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public boolean isNull(int i) {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                return this.A01.isNull(i);
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44831L7o
    public void reset() {
        String str;
        if (A01(this)) {
            str = "Statement is recycled";
        } else {
            if (this.A00 == A00()) {
                this.A01.reset();
                return;
            }
            str = "Attempted to use statement on a different thread";
        }
        AbstractC103134ru.A01(str);
        throw C0RU.createAndThrow();
    }
}
