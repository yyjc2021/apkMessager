package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OPR extends C0RQ implements Function1 {
    public static final OPR A00 = new OPR();

    public OPR() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context contextA02 = AbstractC44811L6q.A02(obj);
        C49065Nfv c49065Nfv = new C49065Nfv();
        c49065Nfv.A00 = contextA02;
        c49065Nfv.A01 = new NGe();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49065Nfv;
    }
}
