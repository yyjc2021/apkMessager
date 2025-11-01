package p000X;

import java.util.List;

/* loaded from: classes7.dex */
public final class H72 implements OVU {
    public final /* synthetic */ InterfaceC36332HOh A00;
    public final /* synthetic */ GKK A01;
    public final /* synthetic */ List A02;

    public H72(InterfaceC36332HOh interfaceC36332HOh, GKK gkk, List list) {
        this.A01 = gkk;
        this.A00 = interfaceC36332HOh;
        this.A02 = list;
    }

    @Override // p000X.OVU
    public final void onFailure(Exception exc) {
        C24750yX.A0G(exc, 0);
        InterfaceC36332HOh interfaceC36332HOh = this.A00;
        EnumC266816d enumC266816d = EnumC266816d.A08;
        List list = this.A02;
        C36174HHn c36174HHn = new C36174HHn("Unable to send token for validation", exc);
        AbstractC12100Xa.A0e(C24750yX.A07(enumC266816d), list);
        interfaceC36332HOh.C4i(c36174HHn);
    }
}
