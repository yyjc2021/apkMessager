package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.DUs, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28324DUs implements InterfaceC90334Jk {
    public static final C28324DUs A00 = new C28324DUs();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        C65182xJ c65182xJ = new C65182xJ(context, null);
        C37313HnJ c37313HnJ = new C37313HnJ(context);
        c37313HnJ.A00 = c65182xJ;
        c37313HnJ.addView(c65182xJ);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37313HnJ;
    }
}
