package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DVB implements InterfaceC90334Jk {
    public static final DVB A00 = new DVB();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        CEq cEq = new CEq(context);
        cEq.A00 = AnonymousClass016.A00(C0RG.A0C, new C22688Apo(39, context, cEq));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return cEq;
    }
}
