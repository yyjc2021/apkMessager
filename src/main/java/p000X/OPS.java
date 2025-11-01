package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OPS extends C0RQ implements Function1 {
    public static final OPS A00 = new OPS();

    public OPS() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context contextA02 = AbstractC44811L6q.A02(obj);
        C49066Nfw c49066Nfw = new C49066Nfw();
        c49066Nfw.A00 = contextA02;
        c49066Nfw.A01 = new NGe();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49066Nfw;
    }
}
