package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.4pK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C101864pK {
    public final Map A00 = new LinkedHashMap();

    public final C101854pJ A00() {
        C101854pJ c101854pJ = new C101854pJ(this.A00);
        AbstractC101874pL.A01(c101854pJ);
        return c101854pJ;
    }

    public final void A01(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            C24750yX.A0G(str, 0);
            Map map2 = this.A00;
            if (value == null) {
                value = null;
            } else {
                C08O c08o = new C08O(value.getClass());
                if (!c08o.equals(new C08O(Boolean.TYPE)) && !c08o.equals(new C08O(Byte.TYPE)) && !c08o.equals(new C08O(Integer.TYPE)) && !c08o.equals(new C08O(Long.TYPE)) && !c08o.equals(new C08O(Float.TYPE)) && !c08o.equals(new C08O(Double.TYPE)) && !c08o.equals(new C08O(String.class)) && !AbstractC93744aC.A1U(Boolean[].class, c08o) && !AbstractC93744aC.A1U(Byte[].class, c08o) && !AbstractC93744aC.A1U(Integer[].class, c08o) && !AbstractC93744aC.A1U(Long[].class, c08o) && !AbstractC93744aC.A1U(Float[].class, c08o) && !AbstractC93744aC.A1U(Double[].class, c08o) && !AbstractC93744aC.A1U(String[].class, c08o)) {
                    if (AbstractC93744aC.A1U(boolean[].class, c08o)) {
                        boolean[] zArr = (boolean[]) value;
                        int length = zArr.length;
                        Boolean[] boolArr = new Boolean[length];
                        for (int i = 0; i < length; i++) {
                            boolArr[i] = Boolean.valueOf(zArr[i]);
                        }
                        value = boolArr;
                    } else if (AbstractC93744aC.A1U(byte[].class, c08o)) {
                        byte[] bArr = (byte[]) value;
                        int length2 = bArr.length;
                        Byte[] bArr2 = new Byte[length2];
                        for (int i2 = 0; i2 < length2; i2++) {
                            bArr2[i2] = Byte.valueOf(bArr[i2]);
                        }
                        value = bArr2;
                    } else if (AbstractC93744aC.A1U(int[].class, c08o)) {
                        int[] iArr = (int[]) value;
                        int length3 = iArr.length;
                        Integer[] numArr = new Integer[length3];
                        for (int i3 = 0; i3 < length3; i3++) {
                            numArr[i3] = Integer.valueOf(iArr[i3]);
                        }
                        value = numArr;
                    } else if (AbstractC93744aC.A1U(long[].class, c08o)) {
                        long[] jArr = (long[]) value;
                        int length4 = jArr.length;
                        Long[] lArr = new Long[length4];
                        for (int i4 = 0; i4 < length4; i4++) {
                            lArr[i4] = Long.valueOf(jArr[i4]);
                        }
                        value = lArr;
                    } else if (AbstractC93744aC.A1U(float[].class, c08o)) {
                        float[] fArr = (float[]) value;
                        int length5 = fArr.length;
                        Float[] fArr2 = new Float[length5];
                        for (int i5 = 0; i5 < length5; i5++) {
                            fArr2[i5] = Float.valueOf(fArr[i5]);
                        }
                        value = fArr2;
                    } else {
                        if (!AbstractC93744aC.A1U(double[].class, c08o)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Key ");
                            sbA0k.append(str);
                            throw AnonymousClass002.A05(c08o, " has invalid type ", sbA0k);
                        }
                        double[] dArr = (double[]) value;
                        int length6 = dArr.length;
                        Double[] dArr2 = new Double[length6];
                        for (int i6 = 0; i6 < length6; i6++) {
                            dArr2[i6] = Double.valueOf(dArr[i6]);
                        }
                        value = dArr2;
                    }
                }
            }
            map2.put(str, value);
        }
    }
}
