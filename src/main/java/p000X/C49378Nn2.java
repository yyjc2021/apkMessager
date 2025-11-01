package p000X;

/* renamed from: X.Nn2, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49378Nn2 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f2888$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C49378Nn2(Object obj, Object obj2, String str, int i) {
        this.f2888$t = i;
        this.A01 = obj;
        this.A02 = str;
        this.A00 = obj2;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        Object obj;
        Object obj2;
        if (this.f2888$t == 0) {
            if (interfaceC50532OXf != null) {
                ((OXO) this.A00).onSuccess();
                return;
            }
            C0NH c0nhA06 = C273418w.A06(((C48092MtV) this.A01).A02);
            String str = this.A02;
            c0nhA06.DBI("attribution_sdk:GraphQLAttributionEventsClient", AbstractC10760Rg.A0Z("GraphQL response is null for event ", str));
            ((OXO) this.A00).C4d(AbstractC10760Rg.A0Z("GraphQL response is null for event ", str), null);
            return;
        }
        Object obj3 = (InterfaceC50667OcL) interfaceC50532OXf.BAr();
        if (obj3 == null || (obj = (InterfaceC50666OcK) ((HT4) obj3).A0L(907368206, C46041LoU.class, -591529137)) == null || (obj2 = (InterfaceC50665OcJ) AbstractC12100Xa.A0X(AbstractC165607oQ.A0x((HT4) obj, C46040LoT.class, 354801055, 1928823790))) == null) {
            return;
        }
        NM7 nm7 = (NM7) this.A00;
        String str2 = this.A02;
        byte[] bArr = (byte[]) this.A01;
        NM7.A01(nm7, str2, bArr != null ? AbstractC44810L6p.A0v(bArr) : null, null, new C22373AkZ(C24750yX.areEqual(((HT4) obj2).A0t(-934426595), "success") ? "registered" : "failed", 43));
    }
}
