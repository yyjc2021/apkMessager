package p000X;

import java.util.Arrays;

/* renamed from: X.10M, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C10M extends C10H {
    public static final boolean A0M(Object[] objArr, Object[] objArr2) {
        int length;
        boolean zEquals;
        if (objArr != objArr2) {
            if (objArr != null && objArr2 != null && (length = objArr.length) == objArr2.length) {
                for (int i = 0; i < length; i++) {
                    Object obj = objArr[i];
                    Object obj2 = objArr2[i];
                    if (obj != obj2) {
                        if (obj != null && obj2 != null) {
                            if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
                                zEquals = A0M((Object[]) obj, (Object[]) obj2);
                            } else if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                                zEquals = Arrays.equals((byte[]) obj, (byte[]) obj2);
                            } else if ((obj instanceof short[]) && (obj2 instanceof short[])) {
                                zEquals = Arrays.equals((short[]) obj, (short[]) obj2);
                            } else if ((obj instanceof int[]) && (obj2 instanceof int[])) {
                                zEquals = Arrays.equals((int[]) obj, (int[]) obj2);
                            } else if ((obj instanceof long[]) && (obj2 instanceof long[])) {
                                zEquals = Arrays.equals((long[]) obj, (long[]) obj2);
                            } else if ((obj instanceof float[]) && (obj2 instanceof float[])) {
                                zEquals = Arrays.equals((float[]) obj, (float[]) obj2);
                            } else if ((obj instanceof double[]) && (obj2 instanceof double[])) {
                                zEquals = Arrays.equals((double[]) obj, (double[]) obj2);
                            } else if ((obj instanceof char[]) && (obj2 instanceof char[])) {
                                zEquals = Arrays.equals((char[]) obj, (char[]) obj2);
                            } else if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
                                zEquals = Arrays.equals((boolean[]) obj, (boolean[]) obj2);
                            } else if ((obj instanceof C14720e4) && (obj2 instanceof C14720e4)) {
                                byte[] bArr = ((C14720e4) obj).A00;
                                byte[] bArr2 = ((C14720e4) obj2).A00;
                                if (bArr == null) {
                                    bArr = null;
                                }
                                if (bArr2 == null) {
                                    bArr2 = null;
                                }
                                zEquals = Arrays.equals(bArr, bArr2);
                            } else if ((obj instanceof C13740cL) && (obj2 instanceof C13740cL)) {
                                short[] sArr = ((C13740cL) obj).A00;
                                short[] sArr2 = ((C13740cL) obj2).A00;
                                if (sArr == null) {
                                    sArr = null;
                                }
                                if (sArr2 == null) {
                                    sArr2 = null;
                                }
                                zEquals = Arrays.equals(sArr, sArr2);
                            } else if ((obj instanceof C10920Sc) && (obj2 instanceof C10920Sc)) {
                                int[] iArr = ((C10920Sc) obj).A00;
                                int[] iArr2 = ((C10920Sc) obj2).A00;
                                if (iArr == null) {
                                    iArr = null;
                                }
                                if (iArr2 == null) {
                                    iArr2 = null;
                                }
                                zEquals = Arrays.equals(iArr, iArr2);
                            } else if ((obj instanceof C11840Vy) && (obj2 instanceof C11840Vy)) {
                                long[] jArr = ((C11840Vy) obj).A00;
                                long[] jArr2 = ((C11840Vy) obj2).A00;
                                if (jArr == null) {
                                    jArr = null;
                                }
                                if (jArr2 == null) {
                                    jArr2 = null;
                                }
                                zEquals = Arrays.equals(jArr, jArr2);
                            } else {
                                zEquals = obj.equals(obj2);
                            }
                            if (!zEquals) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
