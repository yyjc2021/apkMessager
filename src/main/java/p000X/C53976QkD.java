package p000X;

import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.QkD, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53976QkD {
    public static C53492QJz A00(List list, int i) {
        return (C53492QJz) list.get(i);
    }

    public static final String A01(C53976QkD c53976QkD, List list, int i, int i2) {
        int i3;
        int i4;
        if (list.isEmpty() || i < 0 || i >= list.size() || i2 <= 0 || (i3 = i + i2) > list.size()) {
            return null;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        C53492QJz c53492QJzA00 = A00(list, i);
        mapA0w.put("f0", AbstractC16250gj.A1H(String.valueOf(c53492QJzA00.A03), String.valueOf(c53492QJzA00.A01), String.valueOf(c53492QJzA00.A02)));
        AnonymousClass001.A1E(DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY, mapA0w, 1);
        if (i2 > 1) {
            int i5 = i3 - 1;
            int i6 = i + 1;
            if (i6 <= i5) {
                while (true) {
                    int i7 = i5 - 1;
                    A00(list, i5).A03 -= A00(list, i7).A03;
                    A00(list, i5).A01 -= A00(list, i7).A01;
                    A00(list, i5).A02 -= A00(list, i7).A02;
                    A00(list, i5).A00 = A00(list, i7).A00 == -1 ? 0L : A00(list, i5).A00 - A00(list, i5 - 1).A00;
                    A00(list, i5).A04 = (A00(list, i5 + (-1)).A04 != -1 ? A00(list, i5).A04 - A00(list, i5 - 1).A04 : 0L) * 100;
                    A00(list, i5).A02 -= A00(list, i5).A01;
                    if (i5 == i6) {
                        break;
                    }
                    i5--;
                }
            }
            HashMap mapA0w2 = AnonymousClass001.A0w();
            int i8 = i6;
            while (true) {
                i4 = 0;
                if (i8 >= i3) {
                    break;
                }
                long j = A00(list, i8).A03;
                long j2 = A00(list, i8).A01;
                Long lValueOf = Long.valueOf(j);
                Object obj = mapA0w2.get(lValueOf);
                if (obj == null) {
                    obj = 0;
                    mapA0w2.put(lValueOf, obj);
                }
                AnonymousClass001.A1E(lValueOf, mapA0w2, AnonymousClass001.A01(obj) + 1);
                Long lValueOf2 = Long.valueOf(j2);
                Object obj2 = mapA0w2.get(lValueOf2);
                if (obj2 == null) {
                    obj2 = 0;
                    mapA0w2.put(lValueOf2, obj2);
                }
                AnonymousClass001.A1E(lValueOf2, mapA0w2, AnonymousClass001.A01(obj2) + 1);
                i8++;
            }
            Iterator itA10 = AnonymousClass001.A10(mapA0w2);
            long j3 = 3333;
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                long jA07 = AnonymousClass001.A07(entryA13.getKey());
                int iA0F = AbstractC50864Ofz.A0F(entryA13);
                if (i4 < iA0F) {
                    i4 = iA0F;
                    j3 = jA07;
                }
            }
            for (int i9 = i6; i9 < i3; i9++) {
                A00(list, i9).A03 -= j3;
                A00(list, i9).A01 -= j3;
            }
            mapA0w.put("baseDelta", Long.valueOf(j3));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            boolean z = false;
            while (i6 < i3) {
                C18N.A1R(arrayListA0t, A00(list, i6).A03);
                C18N.A1R(arrayListA0t, A00(list, i6).A01);
                C18N.A1R(arrayListA0t, A00(list, i6).A02);
                C18N.A1R(arrayListA0t2, A00(list, i6).A00);
                if (A00(list, i6).A00 != 0) {
                    z = true;
                }
                i6++;
            }
            mapA0w.put("fn", c53976QkD.A02(arrayListA0t));
            mapA0w.put("fAudio", c53976QkD.A02(arrayListA0t2));
            mapA0w.put("isSoundOn", Boolean.valueOf(z));
        }
        String strA0j = AbstractC44811L6q.A0j(mapA0w);
        return AbstractC44810L6p.A01(strA0j) > 900000 ? "{\"err\":\"SIZE_EXCEED_MAX_CAP\"}" : strA0j;
    }

    private final String A02(List list) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            long jA0L = AbstractC50864Ofz.A0L(ECI.A07(it));
            while (jA0L >= 128) {
                char c = (char) (((short) ((127 & jA0L) | 128)) & 65535);
                jA0L >>= 7;
                sbA0k.append(c);
            }
            sbA0k.append((char) (((short) jA0L) & 65535));
        }
        StringBuilder sbA0o = AnonymousClass001.A0o(C24750yX.A03(sbA0k));
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        StringBuilder sbA0k3 = AnonymousClass001.A0k();
        int length = sbA0o.length() % 3;
        if (length > 0) {
            while (length < 3) {
                sbA0k3.append('=');
                sbA0o.append((char) 0);
                length++;
            }
        }
        for (int i = 0; i < sbA0o.length(); i += 3) {
            int iCharAt = (sbA0o.charAt(i) << 16) + (sbA0o.charAt(i + 1) << '\b') + sbA0o.charAt(i + 2);
            int i2 = (iCharAt >> 18) & 63;
            int i3 = (iCharAt >> 12) & 63;
            int i4 = (iCharAt >> 6) & 63;
            int i5 = iCharAt & 63;
            String strA00 = AnonymousClass000.A00(92);
            sbA0k2.append(strA00.charAt(i2));
            sbA0k2.append(strA00.charAt(i3));
            sbA0k2.append(strA00.charAt(i4));
            sbA0k2.append(strA00.charAt(i5));
        }
        return AnonymousClass001.A0Z(sbA0k3, sbA0k2.substring(0, sbA0k2.length() - sbA0k3.length()), AnonymousClass001.A0k());
    }

    public final String A03(List list) {
        if (list == null) {
            return null;
        }
        return A01(this, list, 0, list.size());
    }
}
