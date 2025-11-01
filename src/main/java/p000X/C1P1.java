package p000X;

import java.util.ArrayList;

/* renamed from: X.1P1, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1P1 {
    public final Object[] A03;
    public int A01 = 0;
    public int A02 = 0;
    public int A00 = 0;

    public C1P1(int i) {
        this.A03 = new Object[i];
    }

    public synchronized int A00() {
        return this.A01;
    }

    public synchronized Object A01() {
        Object obj;
        int i = this.A01;
        if (i <= 0) {
            throw AnonymousClass001.A0P("Underflow");
        }
        Object[] objArr = this.A03;
        int i2 = this.A02;
        obj = objArr[i2];
        objArr[i2] = null;
        this.A02 = (i2 + 1) % objArr.length;
        this.A01 = i - 1;
        return obj;
    }

    public synchronized Object A02(int i) {
        int i2;
        Object[] objArr;
        if (this.A01 <= i) {
            throw new IndexOutOfBoundsException();
        }
        i2 = i + this.A02;
        objArr = this.A03;
        return objArr[i2 % objArr.length];
    }

    public synchronized ArrayList A03() {
        ArrayList arrayListA0u;
        arrayListA0u = AnonymousClass001.A0u(A00());
        for (int i = 0; i < this.A01; i++) {
            arrayListA0u.add(A02(i));
        }
        return arrayListA0u;
    }

    public synchronized void A04(Object obj) {
        Object[] objArr = this.A03;
        int length = objArr.length;
        if (length != 0) {
            try {
                if (this.A01 == length && !A05()) {
                    A01();
                }
                int i = this.A01;
                if (i >= length) {
                    throw AnonymousClass001.A0P("Overflow");
                }
                int i2 = this.A00;
                objArr[i2] = obj;
                this.A00 = (i2 + 1) % length;
                this.A01 = i + 1;
            } catch (Throwable th) {
            }
        }
    }

    public synchronized boolean A05() {
        return this.A01 == 0;
    }
}
