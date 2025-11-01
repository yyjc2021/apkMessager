package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;

/* loaded from: classes5.dex */
public final class AA8 implements C4G2 {
    public final /* synthetic */ C209399xV A00;
    public final /* synthetic */ C175488Hc A01;
    public final /* synthetic */ C208199uW A02;
    public final /* synthetic */ boolean A03;

    public AA8(C209399xV c209399xV, C175488Hc c175488Hc, C208199uW c208199uW, boolean z) {
        this.A01 = c175488Hc;
        this.A00 = c209399xV;
        this.A03 = z;
        this.A02 = c208199uW;
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCM(Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        C24750yX.A0G(th, 1);
        C175488Hc c175488Hc = this.A01;
        if (C175488Hc.A03(c175488Hc)) {
            ((C35261ff) C273418w.A0D(c175488Hc.A0D)).A01(AbstractC10760Rg.A1C("rtc_msqrd_graphql_query_montage.fail.", th));
            C208199uW c208199uW = this.A02;
            FbUserSession fbUserSession = c175488Hc.A05;
            c208199uW.A02 = C273418w.A01(c208199uW.A08) - c208199uW.A01;
            c208199uW.A0C = false;
            c208199uW.A0B = th.getMessage();
            C208199uW.A00(fbUserSession, c208199uW);
        }
        c175488Hc.A02 = false;
        C273418w.A0E(c175488Hc.A0T).execute(new APN(c175488Hc));
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CCl(Object obj, Object obj2) {
        C21065A0w c21065A0w = (C21065A0w) obj2;
        C24750yX.A0G(c21065A0w, 1);
        C175488Hc c175488Hc = this.A01;
        List list = C175488Hc.A0a;
        if (!((C208539va) C273418w.A0D(c175488Hc.A0H)).A00()) {
            C1928898c.A02((C1928898c) C273418w.A0D(c175488Hc.A09), C1928898c.A08, 2);
        }
        C273418w.A0E(c175488Hc.A0M).execute(new AV0(this.A00, c175488Hc, this.A02, c21065A0w, this.A03));
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CD3(ListenableFuture listenableFuture, Object obj) {
    }

    @Override // p000X.C4G2
    public /* bridge */ /* synthetic */ void CHR(Object obj, Object obj2) {
    }
}
