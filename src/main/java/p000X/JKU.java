package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKU {
    public final J42 A00;

    public JKU(Context context, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        J42 j42 = new J42();
        j42.A01 = C1Y9.A02;
        j42.A02 = C1YE.A01;
        j42.A00 = context;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = j42;
    }
}
