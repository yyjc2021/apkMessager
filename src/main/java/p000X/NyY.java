package p000X;

import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes9.dex */
public final class NyY implements InterfaceC162767jK {
    public final /* synthetic */ C119195jf A00;

    public NyY(C119195jf c119195jf) {
        this.A00 = c119195jf;
    }

    @Override // p000X.InterfaceC162767jK
    public ImmutableMap ACb() {
        C119195jf c119195jf = this.A00;
        ImmutableMap immutableMapM425of = ImmutableMap.m425of((Object) "isUncancelable", (Object) Boolean.toString(c119195jf.A00()), (Object) "isByPassSurfaceDelay", (Object) Boolean.toString(c119195jf.A00.A01.contains(QuickPromotionDefinition.Attribute.A03)));
        C24750yX.A0C(immutableMapM425of);
        return immutableMapM425of;
    }
}
