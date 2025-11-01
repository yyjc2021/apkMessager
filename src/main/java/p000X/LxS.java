package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class LxS extends N3m implements InterfaceC50437OSq {
    public final EnumC46653MKf A00;
    public final String A01;
    public final /* synthetic */ C47886Mpw A02;
    public final /* synthetic */ NGU A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LxS(C47886Mpw c47886Mpw, InterfaceC50437OSq interfaceC50437OSq, OYR oyr, NGU ngu) {
        super(oyr, ngu, interfaceC50437OSq);
        this.A02 = c47886Mpw;
        this.A03 = ngu;
        this.A00 = EnumC46653MKf.QUERY_SKU_DETAILS;
        List list = c47886Mpw.A01;
        C24750yX.A0C(list);
        this.A01 = (String) AbstractC12100Xa.A0V(list);
    }

    @Override // p000X.InterfaceC50437OSq
    public void CUr(NEj nEj, List list) {
        A03(Nv2.A00(nEj), new C29978E3t(nEj, list, 15));
    }
}
