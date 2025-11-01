package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class SGt extends AbstractC878046y {
    @NeverInline
    public static final C57162ShS A00(Object obj) {
        Context contextA0C = AbstractC165647oU.A0C(obj);
        C57162ShS c57162ShS = new C57162ShS();
        c57162ShS.A00 = contextA0C;
        c57162ShS.A03 = AnonymousClass001.A0t();
        c57162ShS.A02 = AnonymousClass001.A0t();
        c57162ShS.A01 = AbstractC36435HSq.A0Y();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c57162ShS;
    }
}
