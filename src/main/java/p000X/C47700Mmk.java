package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mmk */
/* loaded from: classes9.dex */
public final class C47700Mmk {
    public final C48137MuP A00;

    public C47700Mmk(Context context, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C48137MuP c48137MuP = new C48137MuP();
        c48137MuP.A01 = C1Y9.A02;
        c48137MuP.A02 = C1YE.A01;
        c48137MuP.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c48137MuP;
    }
}
