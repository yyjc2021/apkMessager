package com.facebook.msys.mci;

import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.C1518578q;
import p000X.C18O;
import p000X.C1RM;

/* loaded from: classes4.dex */
public final class JQLResultSet implements CQLResultSet {
    public static final JQLResultSet A0D = new JQLResultSet(null, null, null, null, 0, 0, 0, 0, 0, 0, 0, 0, null, null, null, null, null, null, null);
    public final int A00;
    public final C1518578q A01;
    public final short A02;
    public final short A03;
    public final short A04;
    public final short A05;
    public final short A06;
    public final short A07;
    public final byte[] A08;
    public final short[] A09;
    public final short A0A;
    public final short[] A0B;
    public final short[] A0C;

    public JQLResultSet(byte[] bArr, short[] sArr, short[] sArr2, short[] sArr3, short s, short s2, short s3, short s4, short s5, short s6, short s7, int i, int[] iArr, long[] jArr, double[] dArr, boolean[] zArr, boolean[] zArr2, Object[] objArr, Map map) {
        this.A08 = bArr;
        this.A09 = sArr;
        this.A0B = sArr2;
        this.A0C = sArr3;
        this.A03 = s;
        this.A05 = s2;
        this.A06 = s3;
        this.A04 = s4;
        this.A02 = s5;
        this.A0A = s6;
        this.A07 = s7;
        this.A00 = i;
        C1518578q c1518578q = new C1518578q();
        c1518578q.A02 = iArr;
        c1518578q.A03 = jArr;
        c1518578q.A01 = dArr;
        c1518578q.A05 = zArr;
        c1518578q.A06 = zArr2;
        c1518578q.A04 = objArr;
        c1518578q.A00 = map;
        this.A01 = c1518578q;
    }

    private void A00(int i, int i2, byte b) {
        C1RM.A01(C18O.A1S(i));
        C1RM.A01(i < this.A00);
        C1RM.A01(C18O.A1S(i2));
        C1RM.A01(i2 < this.A03);
        C1RM.A01(AnonymousClass001.A1P((byte) (this.A08[i2] & 63), b));
    }

    private boolean A01(int i, int i2) {
        byte b = this.A08[i2];
        if (((byte) (b & 63)) > 4) {
            return C1518578q.A00(this, i, i2) == null;
        }
        if ((b & (-128)) == 0) {
            return this.A01.A06[(i * this.A0A) + this.A0B[i2]];
        }
        return false;
    }

    public static JQLResultSet emptyResultSet() {
        return A0D;
    }

    @NeverInline
    public JQLResultSet A02(String str, int i) {
        Map map = this.A01.A00;
        if (map != null) {
            return (JQLResultSet) map.get(AbstractC10760Rg.A0E(i, "::", str));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x004b A[SYNTHETIC] */
    @Override // com.facebook.msys.mci.CQLResultSet
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean allRowsEqual(CQLResultSet cQLResultSet) {
        int length;
        boolean zEquals;
        if (cQLResultSet != this) {
            if (cQLResultSet instanceof JQLResultSet) {
                JQLResultSet jQLResultSet = (JQLResultSet) cQLResultSet;
                if (this.A00 == jQLResultSet.A00 && Arrays.equals(this.A08, jQLResultSet.A08)) {
                    C1518578q c1518578q = this.A01;
                    Object[] objArr = c1518578q.A04;
                    C1518578q c1518578q2 = jQLResultSet.A01;
                    Object[] objArr2 = c1518578q2.A04;
                    if (objArr != objArr2) {
                        if (objArr != null && objArr2 != null && objArr2.length == (length = objArr.length)) {
                            for (int i = 0; i < length; i++) {
                                Object obj = objArr[i];
                                Object obj2 = objArr2[i];
                                if (obj != obj2) {
                                    if (obj != null) {
                                        if (obj instanceof boolean[]) {
                                            if (obj2 instanceof boolean[]) {
                                                zEquals = Arrays.equals((boolean[]) obj, (boolean[]) obj2);
                                                if (zEquals) {
                                                    continue;
                                                }
                                            }
                                        } else if (obj instanceof byte[]) {
                                            if (obj2 instanceof byte[]) {
                                                zEquals = Arrays.equals((byte[]) obj, (byte[]) obj2);
                                                if (zEquals) {
                                                }
                                            }
                                        } else if (obj instanceof char[]) {
                                            if (obj2 instanceof char[]) {
                                                zEquals = Arrays.equals((char[]) obj, (char[]) obj2);
                                                if (zEquals) {
                                                }
                                            }
                                        } else if (obj instanceof double[]) {
                                            if (obj2 instanceof double[]) {
                                                zEquals = Arrays.equals((double[]) obj, (double[]) obj2);
                                                if (zEquals) {
                                                }
                                            }
                                        } else if (obj instanceof float[]) {
                                            if (obj2 instanceof float[]) {
                                                zEquals = Arrays.equals((float[]) obj, (float[]) obj2);
                                                if (zEquals) {
                                                }
                                            }
                                        } else if (obj instanceof int[]) {
                                            if (obj2 instanceof int[]) {
                                                zEquals = Arrays.equals((int[]) obj, (int[]) obj2);
                                                if (zEquals) {
                                                }
                                            }
                                        } else if (obj instanceof long[]) {
                                            if (obj2 instanceof long[]) {
                                                zEquals = Arrays.equals((long[]) obj, (long[]) obj2);
                                                if (zEquals) {
                                                }
                                            }
                                        } else if (!(obj instanceof short[])) {
                                            if (!(obj instanceof Object[])) {
                                                zEquals = obj.equals(obj2);
                                            } else if (obj2 instanceof Object[]) {
                                                zEquals = Arrays.deepEquals((Object[]) obj, (Object[]) obj2);
                                            }
                                            if (zEquals) {
                                            }
                                        } else if (obj2 instanceof short[]) {
                                            zEquals = Arrays.equals((short[]) obj, (short[]) obj2);
                                            if (zEquals) {
                                            }
                                        }
                                    }
                                    if (!(obj instanceof JQLResultSet) || !(obj2 instanceof JQLResultSet) || !((JQLResultSet) obj).allRowsEqual((JQLResultSet) obj2)) {
                                        return false;
                                    }
                                }
                            }
                        }
                    }
                    if (Arrays.equals(c1518578q.A02, c1518578q2.A02) && Arrays.equals(c1518578q.A03, c1518578q2.A03) && Arrays.equals(c1518578q.A01, c1518578q2.A01) && Arrays.equals(c1518578q.A05, c1518578q2.A05) && Arrays.equals(c1518578q.A06, c1518578q2.A06)) {
                        Map map = c1518578q.A00;
                        Map map2 = c1518578q2.A00;
                        if (map != map2) {
                            if (map != null && map2 != null && map.size() == map2.size()) {
                                Iterator itA12 = AnonymousClass001.A12(map);
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    JQLResultSet jQLResultSet2 = (JQLResultSet) map2.get(entryA13.getKey());
                                    if (jQLResultSet2 == null || !((JQLResultSet) entryA13.getValue()).allRowsEqual(jQLResultSet2)) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public long allRowsHashCode() {
        long jAllRowsHashCode;
        Object[] objArr;
        boolean[] zArr;
        boolean[] zArr2;
        double[] dArr;
        long[] jArr;
        int[] iArr;
        if (this.A05 <= 0 || (iArr = this.A01.A02) == null) {
            jAllRowsHashCode = 0;
        } else {
            jAllRowsHashCode = 0;
            for (int i : iArr) {
                jAllRowsHashCode = (jAllRowsHashCode * 31) + i;
            }
        }
        if (this.A06 > 0 && (jArr = this.A01.A03) != null) {
            for (long j : jArr) {
                jAllRowsHashCode = (jAllRowsHashCode * 31) + j;
            }
        }
        if (this.A04 > 0 && (dArr = this.A01.A01) != null) {
            for (double d : dArr) {
                jAllRowsHashCode = (jAllRowsHashCode * 31) + Double.doubleToLongBits(d);
            }
        }
        if (this.A02 > 0 && (zArr2 = this.A01.A05) != null) {
            for (boolean z : zArr2) {
                long j2 = jAllRowsHashCode * 31;
                int i2 = 1237;
                if (z) {
                    i2 = 1231;
                }
                jAllRowsHashCode = j2 + i2;
            }
        }
        if (this.A0A > 0 && (zArr = this.A01.A06) != null) {
            for (boolean z2 : zArr) {
                long j3 = jAllRowsHashCode * 31;
                int i3 = 1237;
                if (z2) {
                    i3 = 1231;
                }
                jAllRowsHashCode = j3 + i3;
            }
        }
        if (this.A07 > 0 && (objArr = this.A01.A04) != null) {
            for (Object obj : objArr) {
                jAllRowsHashCode = (jAllRowsHashCode * 31) + AnonymousClass001.A00(obj);
            }
        }
        Map map = this.A01.A00;
        if (map != null) {
            Iterator itA12 = AnonymousClass001.A12(map);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                jAllRowsHashCode = (jAllRowsHashCode * 31) + (entryA13.getValue() == null ? 0L : ((JQLResultSet) entryA13.getValue()).allRowsHashCode());
            }
        }
        return jAllRowsHashCode;
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public byte[] getBlob(int i, int i2) {
        A00(i, i2, (byte) 6);
        return (byte[]) C1518578q.A00(this, i, i2);
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public boolean getBoolean(int i, int i2) {
        A00(i, i2, (byte) 4);
        return this.A01.A05[(i * this.A02) + this.A09[i2]];
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public CQLResultSet getChildResultSet(int i, int i2) {
        A00(i, i2, (byte) 7);
        return (CQLResultSet) C1518578q.A00(this, i, i2);
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public int getCount() {
        return this.A00;
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public double getDouble(int i, int i2) {
        A00(i, i2, (byte) 3);
        return this.A01.A01[(i * this.A04) + this.A09[i2]];
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public int getInteger(int i, int i2) {
        A00(i, i2, (byte) 1);
        return this.A01.A02[(i * this.A05) + this.A09[i2]];
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public long getLong(int i, int i2) {
        A00(i, i2, (byte) 2);
        return this.A01.A03[(i * this.A06) + this.A09[i2]];
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public Boolean getNullableBoolean(int i, int i2) {
        A00(i, i2, (byte) 4);
        if (A01(i, i2)) {
            return null;
        }
        return Boolean.valueOf(this.A01.A05[(i * this.A02) + this.A09[i2]]);
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public Double getNullableDouble(int i, int i2) {
        A00(i, i2, (byte) 3);
        if (A01(i, i2)) {
            return null;
        }
        return Double.valueOf(this.A01.A01[(i * this.A04) + this.A09[i2]]);
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public Integer getNullableInteger(int i, int i2) {
        A00(i, i2, (byte) 1);
        if (A01(i, i2)) {
            return null;
        }
        return Integer.valueOf(this.A01.A02[(i * this.A05) + this.A09[i2]]);
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public Long getNullableLong(int i, int i2) {
        A00(i, i2, (byte) 2);
        if (A01(i, i2)) {
            return null;
        }
        return Long.valueOf(this.A01.A03[(i * this.A06) + this.A09[i2]]);
    }

    @Override // com.facebook.msys.mci.CQLResultSet
    public String getString(int i, int i2) {
        A00(i, i2, (byte) 5);
        return (String) C1518578q.A00(this, i, i2);
    }
}
