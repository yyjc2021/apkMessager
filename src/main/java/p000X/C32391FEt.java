package p000X;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.FEt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32391FEt extends H08 {
    public static final C58942lE A03 = ECF.A0z("asMap", (byte) 12, 1);
    public static final C58942lE A04 = ECF.A0z("asString", (byte) 11, 2);
    public static final C58942lE A02 = ECF.A0z("asLong", (byte) 10, 3);
    public static final C58942lE A00 = ECH.A0X("asBinary", (byte) 11);
    public static final C58942lE A01 = ECH.A0Y("asBoolean", (byte) 2);
    public static final Map A05 = AnonymousClass001.A0w();

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00ba, code lost:
    
        r5[r2] = r5[r4];
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0140, code lost:
    
        r5[r1] = r5[r3];
        r3 = r3 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null) {
                if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = (byte[]) obj2;
                    if (bArr != null) {
                        return Arrays.equals(bArr, bArr2);
                    }
                    if (bArr2 == null) {
                    }
                } else {
                    if ((obj.getClass() == obj2.getClass() && ((obj instanceof String) || (obj instanceof Boolean) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Double) || (obj instanceof Float))) || (obj instanceof InterfaceC36431HSl)) {
                        return obj.equals(obj2);
                    }
                    if (obj instanceof InterfaceC24470xs) {
                        if (((InterfaceC24470xs) obj).getValue() == ((InterfaceC24470xs) obj2).getValue()) {
                            return true;
                        }
                    } else if ((obj instanceof Map) && (obj2 instanceof Map)) {
                        Map map = (Map) obj;
                        Map map2 = (Map) obj2;
                        if (map != map2) {
                            if (map != null && map.size() == map2.size()) {
                                Map.Entry[] entryArr = (Map.Entry[]) map.entrySet().toArray(new Map.Entry[map.size()]);
                                Iterator itA12 = AnonymousClass001.A12(map2);
                                int i = 0;
                                while (itA12.hasNext()) {
                                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                                    int i2 = i;
                                    while (i2 < entryArr.length) {
                                        if (!A00(entryArr[i2].getKey(), entryA13.getKey()) || !A00(entryArr[i2].getValue(), entryA13.getValue())) {
                                            i2++;
                                        }
                                    }
                                }
                            }
                        }
                    } else if ((obj instanceof List) && (obj2 instanceof List)) {
                        List list = (List) obj;
                        List list2 = (List) obj2;
                        if (list != list2) {
                            if (list != null && list.size() == list2.size()) {
                                Iterator it = list.iterator();
                                Iterator it2 = list2.iterator();
                                while (it.hasNext() && it2.hasNext()) {
                                    if (!GTE.A0C(it.next(), it2.next())) {
                                        return false;
                                    }
                                }
                            }
                        }
                    } else {
                        if (!(obj instanceof Set) || !(obj2 instanceof Set)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("Don't know how to compare ");
                            sbA0k.append(obj);
                            sbA0k.append(" and ");
                            sbA0k.append(obj2);
                            throw new IllegalAccessError(AnonymousClass001.A0e(" which is odd, because nothing should be calling me on types I don't understand", sbA0k));
                        }
                        Set set = (Set) obj;
                        Set set2 = (Set) obj2;
                        if (set != set2) {
                            if (set != null && set.size() == set2.size()) {
                                Object[] array = set.toArray(new Object[set.size()]);
                                int i3 = 0;
                                for (Object obj3 : set2) {
                                    int i4 = i3;
                                    while (i4 < array.length) {
                                        if (A00(array[i4], obj3)) {
                                            break;
                                        }
                                        i4++;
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

    public boolean equals(Object obj) {
        H08 h08;
        if (!(obj instanceof C32391FEt) || (h08 = (H08) obj) == null || getClass() != h08.getClass()) {
            return false;
        }
        if (h08 == this) {
            return true;
        }
        if (this.setField_ != h08.setField_) {
            return false;
        }
        Object obj2 = this.value_;
        Object obj3 = h08.value_;
        if (obj2 == null) {
            return obj3 == null;
        }
        if (obj3 != null) {
            return A00(obj2, obj3);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 1) {
            return A03;
        }
        if (i == 2) {
            return A04;
        }
        if (i == 3) {
            return A02;
        }
        if (i == 4) {
            return A00;
        }
        if (i == 5) {
            return A01;
        }
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}
