package p000X;

/* renamed from: X.Nmp, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49365Nmp implements InterfaceC50456OTm {
    public final /* synthetic */ C48092MtV A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ OXO A02;

    public C49365Nmp(C48092MtV c48092MtV, String str, OXO oxo) {
        this.A00 = c48092MtV;
        this.A01 = str;
        this.A02 = oxo;
    }

    @Override // p000X.InterfaceC50456OTm
    public final void BUl(Throwable th) {
        C0NH c0nhA06 = C273418w.A06(this.A00.A02);
        String str = this.A01;
        c0nhA06.softReport("attribution_sdk:GraphQLAttributionEventsClient", AbstractC10760Rg.A0Z("GraphQL error for event ", str), th);
        this.A02.C4d(AbstractC10760Rg.A0Z("GraphQL error for event ", str), th);
    }
}
