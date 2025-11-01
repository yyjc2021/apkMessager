package p000X;

import android.content.Context;
import android.view.View;
import java.util.List;

/* renamed from: X.5mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC120805mj {
    public static final Integer A00(C41681s6 c41681s6, EnumC120715ma enumC120715ma, C120755me c120755me, List list, int i) {
        int i2;
        C24750yX.A0G(list, 2);
        C24750yX.A0G(enumC120715ma, 3);
        C24750yX.A0G(c120755me, 4);
        int size = View.MeasureSpec.getSize(i);
        int size2 = list.size();
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        int iA00 = C0CS.A00(context, AbstractC120815mk.A00);
        int iOrdinal = enumC120715ma.ordinal();
        if (iOrdinal == 0) {
            i2 = size2 != 2 ? size2 != 3 ? AbstractC120815mk.A02 : 14 : AbstractC120815mk.A03;
        } else {
            if (iOrdinal != 1) {
                throw AnonymousClass002.A05(enumC120715ma, AnonymousClass000.A00(283), AnonymousClass001.A0k());
            }
            i2 = AbstractC120815mk.A01;
        }
        int iA002 = (size - (iA00 * 2)) - ((size2 - 1) * C0CS.A00(context, i2));
        int size3 = list.size();
        int[] iArr = new int[size3];
        C44301x5 c44301x5 = new C44301x5();
        int size4 = list.size();
        for (int i3 = 0; i3 < size4; i3++) {
            ((C1GB) list.get(i3)).measure(c41681s6, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
            iArr[i3] = c44301x5.A01;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < size3; i5++) {
            i4 += iArr[i5];
        }
        if (i4 <= iA002) {
            if (enumC120715ma == EnumC120715ma.A02) {
                return C0RG.A0C;
            }
            int i6 = iA002 / size3;
            for (int i7 = 0; i7 < size3; i7++) {
                if (iArr[i7] <= i6) {
                }
            }
            return C0RG.A00;
        }
        return C0RG.A01;
    }
}
