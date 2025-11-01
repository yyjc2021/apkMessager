package p000X;

import java.lang.reflect.Array;
import java.util.List;

/* renamed from: X.QjD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53933QjD {
    public int A00;
    public Object[] A01;
    public C78113k1 A02;
    public C78113k1 A03;

    public static void A00(C53933QjD c53933QjD) {
        C78113k1 c78113k1 = c53933QjD.A03;
        if (c78113k1 != null) {
            c53933QjD.A01 = (Object[]) c78113k1.A01;
        }
        c53933QjD.A03 = null;
        c53933QjD.A02 = null;
        c53933QjD.A00 = 0;
    }

    public static final void A01(C53933QjD c53933QjD, Object obj, Object[] objArr, int i, int i2) {
        int i3 = 0;
        for (C78113k1 c78113k1 = c53933QjD.A02; c78113k1 != null; c78113k1 = c78113k1.A00) {
            Object[] objArr2 = (Object[]) c78113k1.A01;
            int length = objArr2.length;
            System.arraycopy(objArr2, 0, obj, i3, length);
            i3 += length;
        }
        System.arraycopy(objArr, 0, obj, i3, i2);
        int i4 = i3 + i2;
        if (i4 != i) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i, i4, "Should have gotten ", " entries, got "));
        }
    }

    public void A02(List list, Object[] objArr, int i) {
        int i2;
        C78113k1 c78113k1 = this.A02;
        while (true) {
            i2 = 0;
            if (c78113k1 == null) {
                break;
            }
            Object[] objArr2 = (Object[]) c78113k1.A01;
            int length = objArr2.length;
            while (i2 < length) {
                list.add(objArr2[i2]);
                i2++;
            }
            c78113k1 = c78113k1.A00;
        }
        while (i2 < i) {
            list.add(objArr[i2]);
            i2++;
        }
        A00(this);
    }

    public Object[] A03() {
        A00(this);
        Object[] objArr = this.A01;
        if (objArr != null) {
            return objArr;
        }
        Object[] objArr2 = new Object[12];
        this.A01 = objArr2;
        return objArr2;
    }

    public Object[] A04(Object[] objArr) {
        C78113k1 c78113k1 = new C78113k1(null, objArr);
        if (this.A02 == null) {
            this.A03 = c78113k1;
            this.A02 = c78113k1;
        } else {
            C78113k1 c78113k12 = this.A03;
            if (c78113k12.A00 != null) {
                throw AbstractC50863Ofy.A0g();
            }
            c78113k12.A00 = c78113k1;
            this.A03 = c78113k1;
        }
        int length = objArr.length;
        this.A00 += length;
        if (length < 16384) {
            length += length;
        } else if (length < 262144) {
            length += length >> 2;
        }
        return new Object[length];
    }

    public Object[] A05(Object[] objArr, int i) {
        A00(this);
        Object[] objArr2 = this.A01;
        if (objArr2 == null || objArr2.length < i) {
            objArr2 = new Object[Math.max(12, i)];
            this.A01 = objArr2;
        }
        System.arraycopy(objArr, 0, objArr2, 0, i);
        return this.A01;
    }

    public Object[] A06(Object[] objArr, int i, Class cls) {
        int i2 = this.A00 + i;
        Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) cls, i2);
        A01(this, objArr2, objArr, i2, i);
        A00(this);
        return objArr2;
    }
}
