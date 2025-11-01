package p000X;

import androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: X.Tsc */
/* loaded from: classes11.dex */
public final class C59569Tsc implements Iterable, C0SI {
    public static final C59569Tsc A04 = new C59569Tsc(null, 0, 0, 0);
    public final long A00;
    public final long A01;
    public final long A02;
    public final long[] A03;

    public C59569Tsc(long[] jArr, long j, long j2, long j3) {
        this.A02 = j;
        this.A01 = j2;
        this.A00 = j3;
        this.A03 = jArr;
    }

    public static final int A00(long[] jArr, long j) {
        int length = jArr.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            long j2 = jArr[i2];
            if (j > j2) {
                i = i2 + 1;
            } else {
                if (j >= j2) {
                    return i2;
                }
                length = i2 - 1;
            }
        }
        return -(i + 1);
    }

    public final C59569Tsc A01(long j) {
        long[] jArr;
        int iA00;
        long j2;
        long j3;
        long[] jArr2;
        long j4 = this.A00;
        long j5 = j - j4;
        int iA01 = C24750yX.A01(j5, 0L);
        if (iA01 >= 0 && C24750yX.A01(j5, 64L) < 0) {
            long j6 = 1 << ((int) j5);
            long j7 = this.A01;
            if ((j7 & j6) != 0) {
                j2 = this.A02;
                j3 = j7 & (j6 ^ (-1));
                jArr2 = this.A03;
            }
            return this;
        }
        if (C24750yX.A01(j5, 64L) >= 0 && C24750yX.A01(j5, 128L) < 0) {
            long j8 = 1 << (((int) j5) - 64);
            long j9 = this.A02;
            if ((j9 & j8) != 0) {
                j2 = j9 & (j8 ^ (-1));
                j3 = this.A01;
                jArr2 = this.A03;
            }
        } else if (iA01 < 0 && (jArr = this.A03) != null && (iA00 = A00(jArr, j)) >= 0) {
            j2 = this.A02;
            j3 = this.A01;
            int length = jArr.length - 1;
            if (length == 0) {
                jArr2 = null;
            } else {
                jArr2 = new long[length];
                if (iA00 > 0) {
                    System.arraycopy(jArr, 0, jArr2, 0, iA00);
                }
                if (iA00 < length) {
                    int i = iA00 + 1;
                    System.arraycopy(jArr, i, jArr2, iA00, (length + 1) - i);
                }
            }
        }
        return this;
        return new C59569Tsc(jArr2, j2, j3, j4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:155:0x0131, code lost:
    
        if (r19 == false) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0133, code lost:
    
        r12 = r8.A00;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0135, code lost:
    
        if (r12 == 0) goto L161;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0137, code lost:
    
        r13 = new long[r12];
        r7 = r8.A01;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x013c, code lost:
    
        if (r6 >= r12) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x013e, code lost:
    
        r13[r6] = r7[r6];
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0145, code lost:
    
        r13 = r28.A03;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0156, code lost:
    
        return new p000X.C59569Tsc(r13, r22, r4, r2).A02(r29);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C59569Tsc A02(long j) {
        long j2;
        long j3;
        long[] jArr;
        C56374S3t c56374S3t = null;
        long j4 = this.A00;
        long j5 = j - j4;
        if (C24750yX.A01(j5, 0L) >= 0 && C24750yX.A01(j5, 64L) < 0) {
            long j6 = 1 << ((int) j5);
            long j7 = this.A01;
            if ((j7 & j6) == 0) {
                j2 = this.A02;
                j3 = j7 | j6;
                jArr = this.A03;
            }
            return this;
        }
        if (C24750yX.A01(j5, 64L) >= 0 && C24750yX.A01(j5, 128L) < 0) {
            long j8 = 1 << (((int) j5) - 64);
            long j9 = this.A02;
            if ((j9 & j8) == 0) {
                j2 = j9 | j8;
                j3 = this.A01;
                jArr = this.A03;
            }
        } else if (C24750yX.A01(j5, 128L) < 0) {
            long[] jArr2 = this.A03;
            if (jArr2 == null) {
                j2 = this.A02;
                j3 = this.A01;
                jArr = new long[]{j};
            } else {
                int iA00 = A00(jArr2, j);
                if (iA00 < 0) {
                    int i = -(iA00 + 1);
                    int length = jArr2.length + 1;
                    long[] jArr3 = new long[length];
                    System.arraycopy(jArr2, 0, jArr3, 0, i);
                    System.arraycopy(jArr2, i, jArr3, i + 1, (length - 1) - i);
                    jArr3[i] = j;
                    return new C59569Tsc(jArr3, this.A02, this.A01, j4);
                }
            }
        } else if (!A05(j)) {
            long j10 = this.A02;
            long j11 = this.A01;
            long j12 = ((1 + j) / 64) * 64;
            if (C24750yX.A01(j12, 0L) < 0) {
                j12 = 9223372036854775680L;
            }
            boolean z = false;
            while (true) {
                if (C24750yX.A01(j4, j12) >= 0) {
                    j12 = j4;
                    break;
                }
                if (j11 != 0) {
                    if (!z) {
                        long[] jArr4 = this.A03;
                        z = true;
                        if (jArr4 != null) {
                            long[] jArrCopyOf = Arrays.copyOf(jArr4, jArr4.length);
                            int length2 = jArrCopyOf.length;
                            c56374S3t = new C56374S3t();
                            long[] jArrCopyOf2 = length2 == 0 ? AbstractC42171t9.A00 : new long[length2];
                            c56374S3t.A01 = jArrCopyOf2;
                            int i2 = c56374S3t.A00;
                            if (i2 < 0 || i2 > i2) {
                                break;
                            }
                            if (length2 != 0) {
                                int i3 = i2 + length2;
                                int length3 = jArrCopyOf2.length;
                                if (length3 < i3) {
                                    jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, Math.max(i3, (length3 * 3) / 2));
                                    C24750yX.A0C(jArrCopyOf2);
                                    c56374S3t.A01 = jArrCopyOf2;
                                }
                                int i4 = c56374S3t.A00;
                                if (i2 != i4) {
                                    System.arraycopy(jArrCopyOf2, i2, jArrCopyOf2, length2 + i2, i4 - i2);
                                }
                                System.arraycopy(jArrCopyOf, 0, jArrCopyOf2, i2, length2);
                                c56374S3t.A00 += length2;
                            }
                        } else {
                            c56374S3t = new C56374S3t();
                            c56374S3t.A01 = new long[16];
                        }
                    }
                    int i5 = 0;
                    do {
                        if ((j11 & (1 << i5)) != 0) {
                            c56374S3t.A00(i5 + j4);
                        }
                        i5++;
                    } while (i5 < 64);
                }
                if (j10 == 0) {
                    j11 = 0;
                    break;
                }
                j4 += 64;
                j11 = j10;
                j10 = 0;
            }
            THX.A01("");
            throw C0RU.createAndThrow();
        }
        return this;
        return new C59569Tsc(jArr, j2, j3, j4);
    }

    public final C59569Tsc A03(C59569Tsc c59569Tsc) {
        C59569Tsc c59569TscA01;
        C59569Tsc c59569Tsc2 = A04;
        if (c59569Tsc == c59569Tsc2) {
            return this;
        }
        if (this == c59569Tsc2) {
            return c59569Tsc2;
        }
        long j = c59569Tsc.A00;
        long j2 = this.A00;
        if (j == j2) {
            long[] jArr = c59569Tsc.A03;
            long[] jArr2 = this.A03;
            if (jArr == jArr2) {
                return new C59569Tsc(jArr2, (c59569Tsc.A02 ^ (-1)) & this.A02, ((-1) ^ c59569Tsc.A01) & this.A01, j2);
            }
        }
        long[] jArr3 = c59569Tsc.A03;
        int i = 0;
        if (jArr3 != null) {
            c59569TscA01 = this;
            for (long j3 : jArr3) {
                c59569TscA01 = c59569TscA01.A01(j3);
            }
        } else {
            c59569TscA01 = this;
        }
        long j4 = c59569Tsc.A01;
        if (j4 != 0) {
            int i2 = 0;
            do {
                if ((j4 & (1 << i2)) != 0) {
                    c59569TscA01 = c59569TscA01.A01(j + i2);
                }
                i2++;
            } while (i2 < 64);
        }
        long j5 = c59569Tsc.A02;
        if (j5 == 0) {
            return c59569TscA01;
        }
        do {
            if ((j5 & (1 << i)) != 0) {
                c59569TscA01 = c59569TscA01.A01(j + i + 64);
            }
            i++;
        } while (i < 64);
        return c59569TscA01;
    }

    public final C59569Tsc A04(C59569Tsc c59569Tsc) {
        C59569Tsc c59569TscA02;
        C59569Tsc c59569TscA022 = c59569Tsc;
        C59569Tsc c59569Tsc2 = A04;
        if (c59569TscA022 == c59569Tsc2) {
            return this;
        }
        if (this != c59569Tsc2) {
            long j = c59569TscA022.A00;
            long j2 = this.A00;
            if (j == j2) {
                long[] jArr = c59569TscA022.A03;
                long[] jArr2 = this.A03;
                if (jArr == jArr2) {
                    return new C59569Tsc(jArr2, c59569TscA022.A02 | this.A02, c59569TscA022.A01 | this.A01, j2);
                }
            }
            int i = 0;
            if (this.A03 != null) {
                long[] jArr3 = c59569TscA022.A03;
                if (jArr3 != null) {
                    c59569TscA02 = this;
                    for (long j3 : jArr3) {
                        c59569TscA02 = c59569TscA02.A02(j3);
                    }
                } else {
                    c59569TscA02 = this;
                }
                long j4 = c59569TscA022.A01;
                if (j4 != 0) {
                    int i2 = 0;
                    do {
                        if ((j4 & (1 << i2)) != 0) {
                            c59569TscA02 = c59569TscA02.A02(j + i2);
                        }
                        i2++;
                    } while (i2 < 64);
                }
                long j5 = c59569TscA022.A02;
                if (j5 == 0) {
                    return c59569TscA02;
                }
                do {
                    if ((j5 & (1 << i)) != 0) {
                        c59569TscA02 = c59569TscA02.A02(j + i + 64);
                    }
                    i++;
                } while (i < 64);
                return c59569TscA02;
            }
            long j6 = this.A01;
            if (j6 != 0) {
                int i3 = 0;
                do {
                    if ((j6 & (1 << i3)) != 0) {
                        c59569TscA022 = c59569TscA022.A02(j2 + i3);
                    }
                    i3++;
                } while (i3 < 64);
            }
            long j7 = this.A02;
            if (j7 != 0) {
                do {
                    if ((j7 & (1 << i)) != 0) {
                        c59569TscA022 = c59569TscA022.A02(j2 + i + 64);
                    }
                    i++;
                } while (i < 64);
            }
        }
        return c59569TscA022;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0024 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A05(long j) {
        long[] jArr;
        long j2;
        long j3;
        long j4 = j - this.A00;
        int iA01 = C24750yX.A01(j4, 0L);
        if (iA01 >= 0 && C24750yX.A01(j4, 64L) < 0) {
            j2 = 1 << ((int) j4);
            j3 = this.A01;
        } else {
            if (C24750yX.A01(j4, 64L) < 0 || C24750yX.A01(j4, 128L) >= 0) {
                return iA01 <= 0 && (jArr = this.A03) != null && A00(jArr, j) >= 0;
            }
            j2 = 1 << (((int) j4) - 64);
            j3 = this.A02;
        }
        if ((j2 & j3) == 0) {
            return false;
        }
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return C0KN.A0E(new SnapshotIdSet$iterator$1(this, null));
    }

    public String toString() {
        String string = super.toString();
        ArrayList arrayListA1R = AnonymousClass177.A1R(this);
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayListA1R.add(String.valueOf(AnonymousClass001.A07(it.next())));
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "");
        int size = arrayListA1R.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object string2 = arrayListA1R.get(i2);
            i++;
            if (i > 1) {
                sbA0k.append((CharSequence) ", ");
            }
            if (string2 == null || (string2 instanceof CharSequence)) {
                sbA0k.append((CharSequence) string2);
            } else if (string2 instanceof Character) {
                sbA0k.append(((Character) string2).charValue());
            } else {
                string2 = string2.toString();
                sbA0k.append((CharSequence) string2);
            }
        }
        sbA0k.append((CharSequence) "");
        return AbstractC10760Rg.A0l(string, " [", sbA0k.toString(), ']');
    }
}
