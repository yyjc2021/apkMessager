package p000X;

/* loaded from: classes7.dex */
public final class EWm extends C45I {
    public final /* synthetic */ long A00;
    public final /* synthetic */ U9Z A01;
    public final /* synthetic */ C34422GQo A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public EWm(U9Z u9z, C34422GQo c34422GQo, String str, String str2, long j) {
        this.A02 = c34422GQo;
        this.A00 = j;
        this.A04 = str;
        this.A03 = str2;
        this.A01 = u9z;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        C30333EIp c30333EIp = (C30333EIp) obj;
        if (!C0RG.A0N.equals(c30333EIp.A03)) {
            U9Z u9z = this.A01;
            AnonymousClass066.A00(u9z);
            u9z.onFailure(ECF.A1I("Upload not successful"));
            return;
        }
        C34422GQo c34422GQo = this.A02;
        long j = this.A00;
        String str = this.A04;
        String str2 = this.A03;
        String str3 = c30333EIp.A05;
        C34422GQo.A02(c34422GQo.A00, this.A01, c34422GQo, str, str2, str3, j);
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        U9Z u9z = this.A01;
        AnonymousClass066.A00(u9z);
        u9z.onFailure(th);
    }
}
