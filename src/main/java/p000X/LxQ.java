package p000X;

import java.util.List;

/* loaded from: classes9.dex */
public final class LxQ extends N3m implements InterfaceC50434OSn {
    public final EnumC46653MKf A00;
    public final /* synthetic */ NGU A01;
    public final /* synthetic */ EnumC46557MFk A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LxQ(InterfaceC50434OSn interfaceC50434OSn, OYR oyr, NGU ngu, EnumC46557MFk enumC46557MFk) {
        super(oyr, ngu, interfaceC50434OSn);
        this.A01 = ngu;
        this.A02 = enumC46557MFk;
        this.A00 = EnumC46653MKf.QUERY_PURCHASE_HISTORY;
    }

    @Override // p000X.InterfaceC50434OSn
    public void CNQ(NEj nEj, List list) {
        A03(Nv2.A00(nEj), new C29978E3t(nEj, list, 13));
    }
}
