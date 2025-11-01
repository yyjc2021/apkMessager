package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Cic, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C26729Cic {
    public final C27299CsE A00;

    public C26729Cic(Context context, Integer num, String str) {
        if (!str.equals(AbstractC93724aA.A00(868))) {
            throw C18P.A0h(str);
        }
        C27299CsE c27299CsE = new C27299CsE();
        c27299CsE.A01 = C1Y9.A02;
        c27299CsE.A02 = C1YE.A01;
        c27299CsE.A00 = context;
        c27299CsE.A03 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c27299CsE;
    }
}
