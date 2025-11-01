package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OPP extends C0RQ implements Function1 {
    public static final OPP A00 = new OPP();

    public OPP() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context contextA02 = AbstractC44811L6q.A02(obj);
        C49064Nfu c49064Nfu = new C49064Nfu();
        c49064Nfu.A00 = contextA02;
        c49064Nfu.A01 = new NGe();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49064Nfu;
    }
}
