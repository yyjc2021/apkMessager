package p000X;

import android.graphics.Rect;
import android.graphics.Region;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TUF {
    public static final TNO A00 = new TNO(0.0f, 0.0f, 10.0f, 10.0f);

    public static final C56373S3s A00(C201459hE c201459hE) {
        C56373S3s c56373S3s;
        int i;
        C0T6.A01("getAllUncoveredSemanticsNodesToIntObjectMap", -1028676887);
        try {
            C58572TUr c58572TUrA00 = c201459hE.A00();
            C58734Tbl c58734Tbl = c58572TUrA00.A04;
            if (!c58734Tbl.A0Y.A06.A0L || c58734Tbl.A0F == null) {
                c56373S3s = AbstractC57733SuH.A00;
                C24750yX.A0K(c56373S3s, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.emptyIntObjectMap>");
                i = -1546427519;
            } else {
                c56373S3s = new C56373S3s(48);
                C58735Tbm c58735Tbm = new C58735Tbm();
                TN4 tn4A00 = AbstractC57429Sn8.A00(c58572TUrA00.A05());
                c58735Tbm.A00.set(tn4A00.A01, tn4A00.A03, tn4A00.A02, tn4A00.A00);
                A01(c56373S3s, c58572TUrA00, c58572TUrA00, c58735Tbm, new C58735Tbm());
                i = 2034244767;
            }
            C0T6.A00(i);
            return c56373S3s;
        } catch (Throwable th) {
            C0T6.A00(1072788070);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C56373S3s c56373S3s, C58572TUr c58572TUr, C58572TUr c58572TUr2, U6E u6e, U6E u6e2) {
        boolean z;
        TNO tnoBeX;
        TN4 tn4;
        C58734Tbl c58734Tbl;
        C58734Tbl c58734Tbl2 = c58572TUr2.A04;
        if (c58734Tbl2.A0Y.A06.A0L) {
            z = c58734Tbl2.A0F == null;
        }
        Region region = ((C58735Tbm) u6e).A00;
        if (!region.isEmpty() || c58572TUr2.A02 == c58572TUr.A02) {
            if (!z || c58572TUr2.A01) {
                U6A u6aA01 = C58572TUr.A01(c58572TUr2);
                if (u6aA01 == null) {
                    tnoBeX = c58734Tbl2.A0a.A05.A0i();
                } else {
                    AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) u6aA01).A03;
                    boolean zA1S = AnonymousClass001.A1S(AbstractC58467THl.A01(c58572TUr2.A05, AbstractC58316T9g.A0A));
                    if (abstractC58722TbZ.A03.A09) {
                        S7C s7cA03 = TVU.A03(abstractC58722TbZ);
                        tnoBeX = !zA1S ? AbstractC58464THi.A01(s7cA03).BeX(s7cA03, true) : s7cA03.A0i();
                    } else {
                        tnoBeX = TNO.A04;
                    }
                }
                TN4 tn4A00 = AbstractC57429Sn8.A00(tnoBeX);
                Region region2 = ((C58735Tbm) u6e2).A00;
                int i = tn4A00.A01;
                int i2 = tn4A00.A03;
                int i3 = tn4A00.A02;
                int i4 = tn4A00.A00;
                region2.set(i, i2, i3, i4);
                int i5 = c58572TUr2.A02;
                if (i5 == c58572TUr.A02) {
                    i5 = -1;
                }
                if (!region2.op(region, Region.Op.INTERSECT)) {
                    if (c58572TUr2.A01) {
                        C58572TUr c58572TUrA09 = c58572TUr2.A09();
                        tn4 = AbstractC57429Sn8.A00((c58572TUrA09 == null || (c58734Tbl = c58572TUrA09.A04) == null || !c58734Tbl.A0Y.A06.A0L) ? A00 : c58572TUrA09.A05());
                    } else {
                        if (i5 != -1) {
                            return;
                        }
                        Rect bounds = region2.getBounds();
                        tn4 = new TN4(bounds.left, bounds.top, bounds.right, bounds.bottom);
                    }
                    C57129Sey c57129Sey = new C57129Sey();
                    c57129Sey.A00 = c58572TUr2;
                    c57129Sey.A01 = tn4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c56373S3s.A06(i5, c57129Sey);
                    return;
                }
                Rect bounds2 = region2.getBounds();
                TN4 tn42 = new TN4(bounds2.left, bounds2.top, bounds2.right, bounds2.bottom);
                C57129Sey c57129Sey2 = new C57129Sey();
                c57129Sey2.A00 = c58572TUr2;
                c57129Sey2.A01 = tn42;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c56373S3s.A06(i5, c57129Sey2);
                List listA0A = c58572TUr2.A0A(false, true);
                for (int size = listA0A.size() - 1; -1 < size; size--) {
                    if (!C59567Tsa.A00(((C58572TUr) listA0A.get(size)).A08(), T9h.A0L)) {
                        A01(c56373S3s, c58572TUr, (C58572TUr) listA0A.get(size), u6e, u6e2);
                    }
                }
                if (A03(c58572TUr2)) {
                    region.op(i, i2, i3, i4, Region.Op.DIFFERENCE);
                }
            }
        }
    }

    public static final boolean A02(C58572TUr c58572TUr) {
        S7C s7cA07 = c58572TUr.A07();
        if (s7cA07 != null && s7cA07.A0v()) {
            return true;
        }
        C59567Tsa c59567Tsa = c58572TUr.A05;
        TS6 ts6 = T9h.A0A;
        C42121sv c42121sv = c59567Tsa.A03;
        return c42121sv.A06(ts6) || c42121sv.A06(T9h.A0E);
    }

    public static final boolean A03(C58572TUr c58572TUr) {
        if (A02(c58572TUr)) {
            return false;
        }
        C59567Tsa c59567Tsa = c58572TUr.A05;
        if (c59567Tsa.A01) {
            return true;
        }
        C42121sv c42121sv = c59567Tsa.A03;
        Object[] objArr = c42121sv.A03;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                int iA06 = 8 - AbstractC56224RyX.A06(i, length);
                for (int i2 = 0; i2 < iA06; i2++) {
                    if ((255 & j) < 128 && ((TS6) AbstractC56224RyX.A0g(objArr, i, i2)).A00) {
                        return true;
                    }
                    j >>= 8;
                }
                if (iA06 != 8) {
                    return false;
                }
            }
            if (i == length) {
                return false;
            }
            i++;
        }
    }
}
