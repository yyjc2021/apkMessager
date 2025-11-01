package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmn */
/* loaded from: classes9.dex */
public final class C47703Mmn {
    public final MS6 A00;

    public C47703Mmn(Context context, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        MS6 ms6 = new MS6();
        ms6.A01 = C1Y9.A02;
        ms6.A02 = C1YE.A01;
        ms6.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = ms6;
    }
}
