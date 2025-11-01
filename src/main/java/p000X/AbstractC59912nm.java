package p000X;

import com.google.common.base.Objects;

/* renamed from: X.2nm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC59912nm {
    public static int A00(Object table, int index) {
        return table instanceof byte[] ? ((byte[]) table)[index] & 255 : table instanceof short[] ? ((short[]) table)[index] & 65535 : ((int[]) table)[index];
    }

    public static int A01(Object key, Object value, Object mask, int[] table, Object[] entries, Object[] keys, int values) {
        int i;
        int i2;
        int iA02 = C1AH.A02(key);
        int i3 = iA02 & values;
        int iA00 = A00(mask, i3);
        if (iA00 != 0) {
            int i4 = values ^ (-1);
            int i5 = iA02 & i4;
            int i6 = -1;
            while (true) {
                i = iA00 - 1;
                i2 = table[i];
                if ((i2 & i4) != i5 || !Objects.equal(key, entries[i]) || (keys != null && !Objects.equal(value, keys[i]))) {
                    iA00 = i2 & values;
                    if (iA00 == 0) {
                        break;
                    }
                    i6 = i;
                } else {
                    break;
                }
            }
            int i7 = i2 & values;
            if (i6 == -1) {
                A03(i3, i7, mask);
                return i;
            }
            table[i6] = (table[i6] & i4) | (i7 & values);
            return i;
        }
        return -1;
    }

    public static Object A02(int buckets) {
        if (buckets < 2 || buckets > 1073741824 || Integer.highestOneBit(buckets) != buckets) {
            throw AbstractC10760Rg.A03("must be power of 2 between 2^1 and 2^30: ", buckets);
        }
        return buckets <= 256 ? new byte[buckets] : buckets <= 65536 ? new short[buckets] : new int[buckets];
    }

    public static void A03(int table, int index, Object entry) {
        if (entry instanceof byte[]) {
            ((byte[]) entry)[table] = (byte) index;
        } else if (entry instanceof short[]) {
            ((short[]) entry)[table] = (short) index;
        } else {
            ((int[]) entry)[table] = index;
        }
    }
}
