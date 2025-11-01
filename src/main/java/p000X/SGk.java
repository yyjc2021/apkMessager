package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGk extends AbstractC878046y {
    public static final C57254Sjl A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C57254Sjl c57254Sjl = new C57254Sjl();
        c57254Sjl.A01 = c1AeA0D;
        Context contextA04 = ECJ.A04(c1AeA0D);
        c57254Sjl.A00 = contextA04;
        c57254Sjl.A02 = C27791Ba.A00(contextA04, 65621);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57254Sjl;
    }
}
