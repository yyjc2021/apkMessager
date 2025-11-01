package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class LxR extends N3m implements InterfaceC50435OSo {
    public final EnumC46653MKf A00;
    public final /* synthetic */ MOH A01;
    public final /* synthetic */ NGU A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LxR(InterfaceC50435OSo interfaceC50435OSo, MOH moh, OYR oyr, NGU ngu) {
        super(oyr, ngu, interfaceC50435OSo);
        this.A02 = ngu;
        this.A01 = moh;
        this.A00 = EnumC46653MKf.QUERY_PURCHASES;
    }

    @Override // p000X.InterfaceC50435OSo
    public void CNZ(NEj nEj, List list) {
        C24750yX.A0I(nEj, list);
        A03(new Nv2(nEj), new C29978E3t(nEj, list, 14));
    }
}
