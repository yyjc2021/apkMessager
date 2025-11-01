package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.MmU */
/* loaded from: classes9.dex */
public final class C47684MmU {
    public final MS4 A00;

    public C47684MmU(Context context, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MS4 ms4 = new MS4();
        ms4.A01 = C1Y9.A02;
        ms4.A02 = C1YE.A01;
        ms4.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = ms4;
    }
}
