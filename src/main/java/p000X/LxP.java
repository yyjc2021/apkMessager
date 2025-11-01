package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class LxP extends N3m implements InterfaceC50433OSm {
    public final EnumC46653MKf A00;
    public final String A01;
    public final /* synthetic */ MOG A02;
    public final /* synthetic */ NGU A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LxP(InterfaceC50433OSm interfaceC50433OSm, MOG mog, OYR oyr, NGU ngu, String str) {
        super(oyr, ngu, interfaceC50433OSm);
        this.A03 = ngu;
        this.A02 = mog;
        this.A00 = EnumC46653MKf.QUERY_PRODUCT_DETAILS;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC50433OSm
    public void CMj(NEj nEj, List list) {
        C24750yX.A0I(nEj, list);
        A03(new Nv2(nEj), new C29978E3t(nEj, list, 12));
    }
}
