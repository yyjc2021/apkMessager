package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class O1E implements U8a {
    public ND7 A00;

    @Override // p000X.U8a
    public /* bridge */ /* synthetic */ void BnR(U8U u8u, Object obj) {
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj;
        if (abstractC57240SjS instanceof SOR) {
            SOR sor = (SOR) abstractC57240SjS;
            String strA12 = AbstractC10760Rg.A12(sor.A01.A02, "&ping_id=", sor.A03, "&ping_group_id=", sor.A02);
            ND7 nd7 = this.A00;
            C48356Mzu c48356Mzu = new C48356Mzu(u8u, sor, this);
            C57412hj c57412hj = (C57412hj) nd7.A01.get();
            ListenableFuture listenableFutureSubmit = ECH.A0p(c57412hj.A01).submit(new OH4(c57412hj, strA12));
            C24750yX.A0C(listenableFutureSubmit);
            C1E6.A0C(nd7.A00, new C49915O4a(c48356Mzu, nd7), listenableFutureSubmit);
        }
    }
}
