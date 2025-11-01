package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.7J0 */
/* loaded from: classes4.dex */
public abstract class C7J0 extends AbstractC878046y {
    public static final C59P A00(C45U c45u) {
        C1Ae c1AeA0D = AbstractC93764aE.A0D(c45u);
        C59P c59p = new C59P();
        c59p.A01 = c1AeA0D;
        Context context = (Context) AbstractC93744aC.A0f(c1AeA0D, 66026);
        c59p.A00 = context;
        c59p.A02 = C27791Ba.A00(context, 68367);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59p;
    }
}
