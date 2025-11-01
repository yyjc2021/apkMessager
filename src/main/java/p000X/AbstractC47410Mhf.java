package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mhf, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47410Mhf {
    public static final MX3 A00(CharSequence charSequence, List list) {
        C24750yX.A0G(list, 1);
        MX3 mx3 = new MX3();
        mx3.A00 = charSequence;
        mx3.A01 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mx3;
    }
}
