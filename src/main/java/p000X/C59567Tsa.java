package p000X;

import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tsa, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59567Tsa implements Iterable, InterfaceC60094U7o, C0SI {
    public boolean A00;
    public boolean A01;
    public Map A02;
    public final C42121sv A03 = AbstractC56237Ryl.A03();

    public static boolean A00(C59567Tsa c59567Tsa, Object obj) {
        return c59567Tsa.A03.A06(obj);
    }

    public final Object A01(TS6 ts6) {
        Object objA04 = this.A03.A04(ts6);
        if (objA04 != null) {
            return objA04;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Key not present: ");
        sbA0k.append(ts6);
        throw AnonymousClass001.A0Q(" - consider getOrElse or getOrNull", sbA0k);
    }

    public final void A02(C59567Tsa c59567Tsa) {
        C42121sv c42121sv = c59567Tsa.A03;
        Object[] objArr = c42121sv.A03;
        Object[] objArr2 = c42121sv.A04;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128) {
                        int i3 = (i << 3) + i2;
                        Object obj = objArr[i3];
                        Object obj2 = objArr2[i3];
                        TS6 ts6 = (TS6) obj;
                        C42121sv c42121sv2 = this.A03;
                        Object objA04 = c42121sv2.A04(ts6);
                        C24750yX.A0K(ts6, "null cannot be cast to non-null type androidx.compose.ui.semantics.SemanticsPropertyKey<kotlin.Any?>");
                        Object objInvoke = ts6.A02.invoke(objA04, obj2);
                        if (objInvoke != null) {
                            c42121sv2.A0E(ts6, objInvoke);
                        }
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // p000X.InterfaceC60094U7o
    public void Cvk(TS6 ts6, Object obj) {
        if (obj instanceof TGV) {
            C42121sv c42121sv = this.A03;
            if (c42121sv.A06(ts6)) {
                Object objA04 = c42121sv.A04(ts6);
                C24750yX.A0K(objA04, "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>");
                TGV tgv = (TGV) objA04;
                TGV tgv2 = (TGV) obj;
                String str = tgv2.A00;
                if (str == null) {
                    str = tgv.A00;
                }
                C0RO c0ro = tgv2.A01;
                if (c0ro == null) {
                    c0ro = tgv.A01;
                }
                c42121sv.A0E(ts6, new TGV(str, c0ro));
                return;
            }
        }
        this.A03.A0E(ts6, obj);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C59567Tsa) {
                C59567Tsa c59567Tsa = (C59567Tsa) obj;
                if (!C24750yX.areEqual(this.A03, c59567Tsa.A03) || this.A01 != c59567Tsa.A01 || this.A00 != c59567Tsa.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AbstractC56782gY.A01(C18N.A06(this.A03), this.A01), this.A00);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Map map = this.A02;
        Map map2 = map;
        if (map == null) {
            C42121sv c42121sv = this.A03;
            C55021RXi c55021RXi = new C55021RXi();
            c55021RXi.A02 = c42121sv;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c55021RXi;
            map2 = c55021RXi;
        }
        return AnonymousClass001.A12(map2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[PHI: r12
      0x007b: PHI (r12v4 java.lang.String) = (r12v3 java.lang.String), (r12v5 java.lang.String) binds: [B:12:0x0042, B:19:0x0079] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = "";
        if (this.A01) {
            sbA0k.append("");
            sbA0k.append("mergeDescendants=true");
            str = ", ";
        }
        if (this.A00) {
            sbA0k.append(str);
            sbA0k.append("isClearingSemantics=true");
            str = ", ";
        }
        C42121sv c42121sv = this.A03;
        Object[] objArr = c42121sv.A03;
        Object[] objArr2 = c42121sv.A04;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                    for (int i2 = 0; i2 < iA06; i2++) {
                        if ((255 & j) < 128) {
                            int i3 = (i << 3) + i2;
                            Object obj = objArr[i3];
                            Object obj2 = objArr2[i3];
                            sbA0k.append(str);
                            sbA0k.append(((TS6) obj).A01);
                            sbA0k.append(" : ");
                            sbA0k.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (iA06 != 8) {
                        break;
                    }
                    if (i == length) {
                        break;
                    }
                    i++;
                }
            }
        }
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(AbstractC57414Sms.A00(this));
        sbA0k2.append("{ ");
        sbA0k2.append((Object) sbA0k);
        return AnonymousClass001.A0e(" }", sbA0k2);
    }
}
