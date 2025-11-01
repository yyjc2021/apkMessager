package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JV0 {
    public final synchronized void A00(Context context, JAD jad) {
        JV4 jv4 = AbstractC39659Isn.A02;
        C39657Isl c39657Isl = new C39657Isl(context, jad.A00);
        c39657Isl.A01 = jad;
        c39657Isl.A00 = EnumC39955Ixc.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        jv4.A00(null, c39657Isl);
    }
}
