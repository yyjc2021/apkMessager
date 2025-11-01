package p000X;

import android.content.Context;
import java.util.BitSet;
import java.util.HashMap;

/* renamed from: X.Cav */
/* loaded from: classes6.dex */
public abstract class AbstractC26286Cav {
    public static final void A00(Context context, String str, String str2) {
        boolean zA0Q = C24750yX.A0Q(0, context, str);
        C24750yX.A0G(str2, 2);
        LAo lAoA00 = AbstractC44889LAi.A00(context, AbstractC93764aE.A08(context));
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        mapA0w.put("surface", str);
        bitSetA1D.set(zA0Q ? 1 : 0);
        mapA0w.put("mechanism", str2);
        bitSetA1D.set(0);
        if (bitSetA1D.nextClearBit(0) < 2) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        AbstractC165637oT.A0s(null, "com.bloks.www.avatar.bridges.expose_on_entrypoint_click", mapA0w, mapA0w2).A00(context, lAoA00);
    }
}
