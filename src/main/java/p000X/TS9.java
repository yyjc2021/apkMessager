package p000X;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator$DisplayingDisappearingItemsElement;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TS9 {
    public UBO A00;
    public UCW A01;
    public final C42121sv A02;
    public final UCC A03;
    public final List A04;
    public final C2JQ A05;
    public final List A06;
    public final List A07;
    public final List A08;
    public final List A09;

    public TS9() {
        long[] jArr = AbstractC42111su.A00;
        this.A02 = new C42121sv(6);
        C2JQ c2jq = C2JP.A00;
        this.A05 = new C2JQ(6);
        this.A09 = AnonymousClass001.A0t();
        this.A08 = AnonymousClass001.A0t();
        this.A07 = AnonymousClass001.A0t();
        this.A06 = AnonymousClass001.A0t();
        this.A04 = AnonymousClass001.A0t();
        LazyLayoutItemAnimator$DisplayingDisappearingItemsElement lazyLayoutItemAnimator$DisplayingDisappearingItemsElement = new LazyLayoutItemAnimator$DisplayingDisappearingItemsElement();
        lazyLayoutItemAnimator$DisplayingDisappearingItemsElement.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = lazyLayoutItemAnimator$DisplayingDisappearingItemsElement;
    }

    public static void A00(AbstractC56237Ryl abstractC56237Ryl, TZO tzo) {
        C24750yX.A0F(abstractC56237Ryl.A04(tzo.A0E));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(TS9 ts9) {
        C42121sv c42121sv = ts9.A02;
        if (c42121sv.A01 != 0) {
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
                                throw AnonymousClass001.A0R("animations");
                            }
                            j >>= 8;
                        }
                        if (iA06 != 8) {
                            break;
                        } else if (i == length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            c42121sv.A0B();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A02(UBO ubo, List list, int i, int i2, boolean z, boolean z2) {
        boolean z3;
        UBO ubo2 = this.A00;
        this.A00 = ubo;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            TZO tzo = (TZO) ((U7O) list.get(i3));
            int size2 = tzo.A0F.size();
            for (int i4 = 0; i4 < size2; i4++) {
                ((TUX) tzo.A0F.get(i4)).B4Q();
            }
        }
        C42121sv c42121sv = this.A02;
        if (c42121sv.A01 == 0) {
            A01(this);
            return;
        }
        AbstractC12100Xa.A0V(list);
        if (!z) {
            z3 = z2 ? false : true;
        }
        Object[] objArr = c42121sv.A03;
        long[] jArr = c42121sv.A02;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i5 = 0;
            while (true) {
                long j = jArr[i5];
                if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA09 = AbstractC56224RyX.A09(i5, length);
                    for (int i6 = 0; i6 < iA09; i6++) {
                        if ((j & 255) < 128) {
                            this.A05.A0C(AbstractC56224RyX.A0g(objArr, i5, i6));
                        }
                        j >>= 8;
                    }
                    if (iA09 != 8) {
                        break;
                    } else if (i5 == length) {
                        break;
                    } else {
                        i5++;
                    }
                }
            }
        }
        int size3 = list.size();
        for (int i7 = 0; i7 < size3; i7++) {
            U7O u7o = (U7O) list.get(i7);
            TZO tzo2 = (TZO) u7o;
            this.A05.A0D(tzo2.A0E);
            int size4 = tzo2.A0F.size();
            for (int i8 = 0; i8 < size4; i8++) {
                ((TUX) tzo2.A0F.get(i8)).B4Q();
            }
            c42121sv.A0A(((TZO) u7o).A0E);
        }
        int[] iArr = new int[1];
        if (z3 && ubo2 != null) {
            List list2 = this.A09;
            if (!list2.isEmpty()) {
                if (list2.size() > 1) {
                    C0VB.A02(list2, new C59753Two(ubo2, 2));
                }
                if (0 < list2.size()) {
                    U7O u7o2 = (U7O) list2.get(0);
                    A00(c42121sv, (TZO) u7o2);
                    u7o2.B35(0);
                    throw AnonymousClass001.A0R("animations");
                }
                Arrays.fill(iArr, 0, 1, 0);
            }
            List list3 = this.A08;
            if (!list3.isEmpty()) {
                if (list3.size() > 1) {
                    C0VB.A02(list3, new C59753Two(ubo2, 0));
                }
                if (0 < list3.size()) {
                    U7O u7o3 = (U7O) list3.get(0);
                    A00(c42121sv, (TZO) u7o3);
                    u7o3.B35(0);
                    throw AnonymousClass001.A0R("animations");
                }
                Arrays.fill(iArr, 0, 1, 0);
            }
        }
        C2JQ c2jq = this.A05;
        Object[] objArr2 = c2jq.A03;
        long[] jArr2 = c2jq.A02;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i9 = 0;
            while (true) {
                long j2 = jArr2[i9];
                if ((((j2 ^ (-1)) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int iA092 = AbstractC56224RyX.A09(i9, length2);
                    for (int i10 = 0; i10 < iA092; i10++) {
                        if ((j2 & 255) < 128) {
                            c42121sv.A04(AbstractC56224RyX.A0g(objArr2, i9, i10));
                        }
                        j2 >>= 8;
                    }
                    if (iA092 != 8) {
                        break;
                    } else if (i9 == length2) {
                        break;
                    } else {
                        i9++;
                    }
                }
            }
        }
        List list4 = this.A07;
        if (!list4.isEmpty()) {
            if (list4.size() > 1) {
                C0VB.A02(list4, new C59753Two(ubo, 3));
            }
            int size5 = list4.size();
            for (int i11 = 0; i11 < size5; i11++) {
                U7O u7o4 = (U7O) list4.get(i11);
                TZO tzo3 = (TZO) u7o4;
                A00(c42121sv, tzo3);
                int i12 = tzo3.A07;
                int iMax = 0;
                for (int i13 = 0; i13 < i12; i13 = 1) {
                    int i14 = iArr[i13] + tzo3.A03;
                    iArr[i13] = i14;
                    iMax = Math.max(iMax, i14);
                }
                if (!z) {
                    throw AnonymousClass001.A0R("layoutMinOffset");
                }
                U7O u7o5 = (U7O) AbstractC12100Xa.A0U(list);
                long jB35 = u7o5.B35(0);
                TZO tzo4 = (TZO) u7o4;
                tzo4.A00(((int) (((TZO) u7o5).A0G ? jB35 & KeyPairVersion.UINT32MAX : jB35 >> 32)) - iMax, i, i2);
                if (z3) {
                    A00(c42121sv, tzo4);
                    throw AnonymousClass001.A0R("animations");
                }
            }
            Arrays.fill(iArr, 0, 1, 0);
        }
        List list5 = this.A06;
        if (!list5.isEmpty()) {
            if (list5.size() > 1) {
                C0VB.A02(list5, new C59753Two(ubo, 1));
            }
            int size6 = list5.size();
            for (int i15 = 0; i15 < size6; i15++) {
                U7O u7o6 = (U7O) list5.get(i15);
                TZO tzo5 = (TZO) u7o6;
                A00(c42121sv, tzo5);
                int i16 = tzo5.A07;
                int iMax2 = 0;
                for (int i17 = 0; i17 < i16; i17 = 1) {
                    int i18 = iArr[i17] + tzo5.A03;
                    iArr[i17] = i18;
                    iMax2 = Math.max(iMax2, i18);
                }
                if (!z) {
                    throw AnonymousClass001.A0R("layoutMaxOffset");
                }
                U7O u7o7 = (U7O) AbstractC12100Xa.A0W(list);
                long jB352 = u7o7.B35(0);
                TZO tzo6 = (TZO) u7o7;
                TZO tzo7 = (TZO) u7o6;
                tzo7.A00(((((int) (tzo6.A0G ? jB352 & KeyPairVersion.UINT32MAX : jB352 >> 32)) + tzo6.A03) - tzo7.A03) + iMax2, i, i2);
                if (z3) {
                    A00(c42121sv, tzo7);
                    throw AnonymousClass001.A0R("animations");
                }
            }
        }
        Collections.reverse(list4);
        list.addAll(0, list4);
        list.addAll(list5);
        this.A09.clear();
        this.A08.clear();
        list4.clear();
        list5.clear();
        c2jq.A06();
    }
}
