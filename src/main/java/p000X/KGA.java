package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KGA implements InterfaceC90334Jk {
    public static final KGA A00 = new KGA();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        C42704KHy c42704KHy = new C42704KHy();
        C39143IhH c39143IhH = new C39143IhH(context, null, 0);
        c39143IhH.A02 = null;
        c39143IhH.A04 = c42704KHy;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c39143IhH;
    }
}
