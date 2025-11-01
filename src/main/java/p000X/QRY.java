package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QRY {
    public int A00;
    public C52554PpN A01;
    public C52554PpN A02;
    public Object A03;

    private Object A01(int i) {
        return this instanceof PLi ? new short[i] : this instanceof PLh ? new long[i] : this instanceof PLg ? new int[i] : this instanceof PLf ? new float[i] : this instanceof PLe ? new double[i] : this instanceof PLd ? new byte[i] : new boolean[i];
    }

    public Object A00() {
        C52554PpN c52554PpN = this.A02;
        if (c52554PpN != null) {
            this.A03 = c52554PpN.A02;
        }
        this.A02 = null;
        this.A01 = null;
        this.A00 = 0;
        Object obj = this.A03;
        return obj == null ? A01(12) : obj;
    }

    public Object A02(Object obj, int i) {
        int i2 = this.A00 + i;
        Object objA01 = A01(i2);
        int i3 = 0;
        for (C52554PpN c52554PpN = this.A01; c52554PpN != null; c52554PpN = c52554PpN.A01) {
            Object obj2 = c52554PpN.A02;
            int i4 = c52554PpN.A00;
            System.arraycopy(obj2, 0, objA01, i3, i4);
            i3 += i4;
        }
        System.arraycopy(obj, 0, objA01, i3, i);
        int i5 = i3 + i;
        if (i5 == i2) {
            return objA01;
        }
        throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i2, i5, "Should have gotten ", " entries, got "));
    }

    public final Object A03(Object obj, int i) {
        C52554PpN c52554PpN = new C52554PpN();
        c52554PpN.A02 = obj;
        c52554PpN.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (this.A01 == null) {
            this.A02 = c52554PpN;
            this.A01 = c52554PpN;
        } else {
            C52554PpN c52554PpN2 = this.A02;
            if (c52554PpN2.A01 != null) {
                throw AbstractC50863Ofy.A0g();
            }
            c52554PpN2.A01 = c52554PpN;
            this.A02 = c52554PpN;
        }
        this.A00 += i;
        int i2 = i + i;
        if (i >= 16384) {
            i2 = (i >> 2) + i;
        }
        return A01(i2);
    }
}
