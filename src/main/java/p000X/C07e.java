package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Array;

/* renamed from: X.07e, reason: invalid class name */
/* loaded from: classes.dex */
public final class C07e {
    public int A00;
    public long A01;
    public Object[] A02;
    public final int A03;
    public final int A04;
    public final C0Js A05;
    public final int A06;
    public final C0LH A07;
    public final Class A08;

    public synchronized Object A01() {
        Object objAJB;
        int i = this.A00;
        if (i > 0) {
            int i2 = i - 1;
            this.A00 = i2;
            Object[] objArr = this.A02;
            objAJB = objArr[i2];
            objArr[i2] = null;
        } else {
            objAJB = this.A07.AJB();
        }
        this.A07.Boy(objAJB);
        return objAJB;
    }

    public synchronized void A02(Object obj) {
        long jNow = this.A05.now();
        int i = this.A00;
        int i2 = this.A03;
        if (i < i2 * 2) {
            this.A01 = jNow;
        }
        if (jNow - this.A01 > 60000) {
            int length = this.A02.length;
            int iMax = Math.max(length - i2, this.A04);
            if (iMax != length) {
                A00(iMax);
            }
        }
        this.A07.COl(obj);
        int i3 = this.A00;
        int i4 = this.A06;
        if (i3 < i4) {
            int i5 = i3 + 1;
            int length2 = this.A02.length;
            if (i5 > length2) {
                A00(Math.min(i4, length2 + i2));
            }
            Object[] objArr = this.A02;
            int i6 = this.A00;
            this.A00 = i6 + 1;
            objArr[i6] = obj;
        }
    }

    @NeverInline
    private void A00(int i) {
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.A08, i);
        Object[] objArr2 = this.A02;
        System.arraycopy(objArr2, 0, objArr, 0, Math.min(objArr2.length, i));
        this.A02 = objArr;
        this.A00 = Math.min(this.A00, i);
    }

    public C07e(C0LH c0lh, C0Js c0Js, Class cls, int i, int i2, int i3) {
        this.A08 = cls;
        int iMax = Math.max(i, 0);
        this.A04 = iMax;
        this.A06 = Math.max(iMax, i2);
        this.A03 = Math.max(i3, 1);
        this.A07 = c0lh;
        this.A05 = c0Js;
        this.A02 = (Object[]) Array.newInstance((Class<?>) cls, iMax);
    }
}
