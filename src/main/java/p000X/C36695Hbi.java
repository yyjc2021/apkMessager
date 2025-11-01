package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Hbi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36695Hbi implements C0RO, Function0 {

    /* renamed from: $t */
    public final int f2167$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public C36695Hbi(int i, Object obj, Object obj2, Object obj3) {
        this.f2167$t = i;
        this.A00 = obj3;
        this.A01 = obj;
        this.A02 = obj2;
    }

    public static HTZ A00(InterfaceC44570Kyq interfaceC44570Kyq, InterfaceC44481KxN interfaceC44481KxN, HTZ htz) {
        HTZ htzA8w = interfaceC44481KxN.A8w(interfaceC44570Kyq, htz);
        boolean zA02 = AbstractC36540HXt.A02(htzA8w);
        C24750yX.A0G(htzA8w, 0);
        int i = htzA8w.A05;
        boolean zA0R = AbstractC33121bL.A0R(i);
        HashSet hashSet = new HashSet();
        if (zA0R) {
            AnonymousClass001.A1J(hashSet, htzA8w.A04);
        }
        int[] iArrBGb = AbstractC36539HXs.A00().BGb(i);
        for (int i2 = 0; i2 < iArrBGb.length; i2++) {
            HTZ htzB0l = htzA8w.B0l(iArrBGb[i2]);
            if (htzB0l != null) {
                HTZ htzA00 = A00(htzA8w.A01, interfaceC44481KxN, htzB0l);
                if (htzA00 != htzB0l) {
                    if (htzA8w == htz) {
                        htzA8w = htz.A07();
                    }
                    htzA8w.A06.put(iArrBGb[i2], htzA00);
                }
                int i3 = htzA00.A00;
                zA02 |= (i3 & 1) != 0;
                zA0R |= (i3 & 2) != 0;
                Set setEmptySet = htzA00.A03;
                if (setEmptySet == null) {
                    setEmptySet = Collections.emptySet();
                }
                if (!setEmptySet.isEmpty()) {
                    hashSet.addAll(setEmptySet);
                }
            }
        }
        int[] iArrB6T = AbstractC36539HXs.A00().B6T(htzA8w.A05);
        boolean z = false;
        for (int i4 = 0; i4 < iArrB6T.length; i4++) {
            List listAeZ = htzA8w.AeZ(iArrB6T[i4]);
            List arrayList = listAeZ;
            for (int i5 = 0; i5 < listAeZ.size(); i5++) {
                HTZ htz2 = (HTZ) listAeZ.get(i5);
                if (htz2 != null) {
                    HTZ htzA002 = A00(htzA8w.A01, interfaceC44481KxN, htz2);
                    if (htzA002 != htz2) {
                        if (arrayList == listAeZ) {
                            arrayList = new ArrayList(listAeZ);
                        }
                        arrayList.set(i5, htzA002);
                    }
                    int i6 = htzA002.A00;
                    zA02 |= (i6 & 1) != 0;
                    zA0R |= (i6 & 2) != 0;
                    z |= htzA002.A05 == 16851;
                    Set setEmptySet2 = htzA002.A03;
                    if (setEmptySet2 == null) {
                        setEmptySet2 = Collections.emptySet();
                    }
                    if (!setEmptySet2.isEmpty()) {
                        hashSet.addAll(setEmptySet2);
                    }
                }
            }
            if (arrayList != listAeZ) {
                if (htzA8w == htz) {
                    htzA8w = htz.A07();
                }
                htzA8w.A06.put(iArrB6T[i4], arrayList);
            }
        }
        if (htzA8w != htz) {
            int i7 = htzA8w.A00;
            int i8 = i7 & (-2);
            if (zA02) {
                i8 = i7 | 1;
            }
            htzA8w.A00 = i8;
            int i9 = i8 & (-3);
            if (zA0R) {
                i9 = i8 | 2;
            }
            htzA8w.A00 = i9;
            if (hashSet.isEmpty()) {
                hashSet = null;
            }
            htzA8w.A03 = hashSet;
            int i10 = htzA8w.A00;
            int i11 = i10 & (-5);
            if (z) {
                i11 = i10 | 4;
            }
            htzA8w.A00 = i11;
        }
        interfaceC44481KxN.CcU(htzA8w);
        return htzA8w;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (this.f2167$t != 0) {
            return A00((InterfaceC44570Kyq) this.A01, (InterfaceC44481KxN) this.A02, (HTZ) this.A00);
        }
        C118825ig c118825ig = (C118825ig) this.A01;
        HTZ htz = (HTZ) ((L02) this.A02);
        Object objA1F = HY0.A00().A03.A1F(c118825ig, htz);
        return objA1F == null ? HY0.A00().A07.A0A(c118825ig, htz) : objA1F;
    }
}
