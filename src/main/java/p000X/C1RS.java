package p000X;

/* renamed from: X.1RS, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1RS {
    public C1PK A00;
    public C1MV A01;
    public C1MQ A02;

    public /* bridge */ /* synthetic */ void A00(Object obj, String str, String[] strArr) {
        C066006y c066006yA0C = ((C06T) obj).A0C(str);
        int length = strArr.length;
        boolean[] zArr = new boolean[length];
        for (int i = 0; i < length; i++) {
            zArr[i] = Boolean.parseBoolean(strArr[i]);
        }
        for (int i2 = 0; i2 < length; i2++) {
            C066006y.A00(c066006yA0C, Boolean.valueOf(zArr[i2]));
        }
    }

    public /* bridge */ /* synthetic */ void A01(Object obj, String str, String[] strArr) {
        C066006y c066006yA0C = ((C06T) obj).A0C(str);
        int length = strArr.length;
        double[] dArr = new double[length];
        for (int i = 0; i < length; i++) {
            dArr[i] = Double.parseDouble(strArr[i]);
        }
        for (int i2 = 0; i2 < length; i2++) {
            C066006y.A00(c066006yA0C, Double.valueOf(dArr[i2]));
        }
    }

    public /* bridge */ /* synthetic */ void A02(Object obj, String str, String[] strArr) {
        C066006y c066006yA0C = ((C06T) obj).A0C(str);
        int length = strArr.length;
        long[] jArr = new long[length];
        for (int i = 0; i < length; i++) {
            jArr[i] = Long.parseLong(strArr[i]);
        }
        for (int i2 = 0; i2 < length; i2++) {
            C066006y.A00(c066006yA0C, Long.valueOf(jArr[i2]));
        }
    }
}
