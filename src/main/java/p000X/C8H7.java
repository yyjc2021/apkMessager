package p000X;

import com.facebook.rtc.views.omnigrid.GridLayoutConfigForLayoutInput;
import com.facebook.rtc.views.omnigrid.GridLayoutInput;
import com.facebook.rtc.views.omnigrid.GridLayoutInputItem;
import com.facebook.rtc.views.omnigrid.GridSelfViewLocation;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.8H7 */
/* loaded from: classes5.dex */
public abstract class C8H7 {
    /* JADX WARN: Removed duplicated region for block: B:117:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C8H8 A00(GridLayoutInput gridLayoutInput) {
        Integer num;
        Integer num2;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C02M.A05("computeDefaultLayout", -1596681157);
        try {
            List<GridLayoutInputItem> list = gridLayoutInput.items;
            int i = gridLayoutInput.width;
            int i2 = gridLayoutInput.height;
            int i3 = 0;
            boolean zA1W = AbstractC165627oS.A1W(i2, i);
            int size = list.size();
            int i4 = size == 2 ? 1 : 2;
            int iMin = size == 2 ? 2 : Math.min((size + 1) / 2, 4);
            if (!zA1W) {
                i4 = iMin;
            }
            int iCeil = (int) Math.ceil(size / i4);
            int iMin2 = Math.min(iCeil, zA1W ? 4 : 2);
            GridLayoutConfigForLayoutInput gridLayoutConfigForLayoutInput = gridLayoutInput.config;
            int i5 = gridLayoutConfigForLayoutInput.verticalSpacing;
            int i6 = gridLayoutConfigForLayoutInput.horizontalSpacing;
            int i7 = iCeil > iMin2 ? 2 : 0;
            if (i5 == 0 && i6 == 0) {
                num = 0;
                num2 = C0RG.A0C;
            } else {
                num = null;
                num2 = C0RG.A00;
            }
            int i8 = i4 - 1;
            int i9 = (((i - gridLayoutConfigForLayoutInput.leftPadding) - gridLayoutConfigForLayoutInput.rightPadding) - (i6 * i8)) / i4;
            int i10 = size > 8 ? gridLayoutConfigForLayoutInput.itemHeightOffset : 0;
            int i11 = gridLayoutConfigForLayoutInput.topPadding;
            int i12 = ((((i2 - i10) - i11) - gridLayoutConfigForLayoutInput.bottomPadding) - ((iMin2 - 1) * i5)) / iMin2;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (size < 8) {
                z = list.size() % 2 == 1;
            }
            for (GridLayoutInputItem gridLayoutInputItem : list) {
                int i13 = i3 + 1;
                if (i3 == AnonymousClass001.A05(list) && zA1W) {
                    z2 = true;
                    if (!z) {
                    }
                } else {
                    z2 = false;
                }
                if (i3 != i8 || zA1W) {
                    z3 = zA1W;
                    z4 = false;
                } else {
                    z3 = false;
                    z4 = true;
                    if (!z) {
                    }
                }
                int i14 = i3 % i4;
                int i15 = gridLayoutConfigForLayoutInput.leftPadding;
                int i16 = gridLayoutConfigForLayoutInput.horizontalSpacing;
                int i17 = i15 + ((i9 + i16) * i14);
                int i18 = i17 + i9;
                if (z2) {
                    i18 = (i9 * 2) + i17 + i16;
                }
                arrayListA0t.add(new C189998xD(new C51033Oir(i17, i11, i18, z4 ? (i12 * 2) + i11 + gridLayoutConfigForLayoutInput.verticalSpacing : i11 + i12), z2 ? C0RG.A0N : i14 == 0 ? C0RG.A0C : i14 == i8 ? C0RG.A0Y : C0RG.A0u, num2, 0, gridLayoutInputItem.f3823id, false));
                if (i3 == list.size() - 1) {
                    i11 += i12;
                } else if (i14 == i8) {
                    i11 += gridLayoutConfigForLayoutInput.verticalSpacing + i12;
                }
                i3 = i13;
                zA1W = z3;
            }
            int i19 = i11 + gridLayoutConfigForLayoutInput.bottomPadding;
            if (i19 > i2) {
                i19 += gridLayoutConfigForLayoutInput.bottomInset;
            }
            Integer num3 = C0RG.A01;
            C8H8 c8h8 = new C8H8(null, GridSelfViewLocation.TOP_RIGHT, num3, num3, num, arrayListA0t, null, i, i19, i7, true);
            C02M.A00(317391288);
            return c8h8;
        } catch (Throwable th) {
            C02M.A00(1881868461);
            throw th;
        }
    }
}
