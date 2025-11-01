package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OPQ extends C0RQ implements Function1 {
    public static final OPQ A00 = new OPQ();

    public OPQ() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context contextA02 = AbstractC44811L6q.A02(obj);
        C49067Nfx c49067Nfx = new C49067Nfx();
        c49067Nfx.A00 = contextA02;
        c49067Nfx.A01 = new NGe();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49067Nfx;
    }
}
