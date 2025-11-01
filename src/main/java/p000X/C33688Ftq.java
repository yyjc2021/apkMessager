package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftq */
/* loaded from: classes7.dex */
public final class C33688Ftq {
    public final C32824Fcr A00;

    public C33688Ftq(Context context, C100924nV c100924nV, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C32824Fcr c32824Fcr = new C32824Fcr();
        c32824Fcr.A01 = C1Y9.A02;
        c32824Fcr.A06 = C1YE.A01;
        c32824Fcr.A00 = context;
        c32824Fcr.A02 = c100924nV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c32824Fcr;
    }
}
