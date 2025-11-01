package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class E27 extends C0RQ implements Function1 {
    public static final E27 A00 = new E27();

    public E27() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Context context = (Context) obj;
        C24750yX.A0G(context, 0);
        Object systemService = context.getSystemService(AnonymousClass000.A00(67));
        C24750yX.A0K(systemService, C18M.A00(513));
        return systemService;
    }
}
