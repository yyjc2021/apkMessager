package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.p2p.paypal.P2pPaypalFundingOptionsParams;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes9.dex */
public final class N0W {
    public C47812Mof A00;
    public P2pPaypalFundingOptionsParams A01;
    public String A02;
    public final C48051Msl A04 = (C48051Msl) C272118f.A01(132126);
    public final C0M4 A03 = AbstractC44814L6t.A0G();

    public void A00(FbUserSession fbUserSession) {
        ListenableFuture listenableFutureA00;
        AnonymousClass066.A00(this.A00);
        AnonymousClass066.A00(this.A01);
        C48051Msl c48051Msl = this.A04;
        String string = this.A01.A00.A01.toString();
        P2pPaypalFundingOptionsParams p2pPaypalFundingOptionsParams = this.A01;
        String str = p2pPaypalFundingOptionsParams.A00.A00;
        String str2 = p2pPaypalFundingOptionsParams.A02;
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(82);
        c58472jeA0H.A0A("amount", string);
        c58472jeA0H.A0A("currency", str);
        AbstractC44813L6s.A11(c58472jeA0H, "MOR_P2P_TRANSFER");
        c58472jeA0H.A0A("paypal_ba_id", str2);
        if (AbstractC85763z2.A02(c48051Msl.A01) && c48051Msl.A00 != null && c58472jeA0H.A04().equals(c48051Msl.A00.A04())) {
            listenableFutureA00 = c48051Msl.A01;
        } else {
            if (AbstractC85763z2.A02(c48051Msl.A01)) {
                c48051Msl.A01.cancel(true);
            }
            C64352vo c64352voA00 = C64352vo.A00(96);
            c64352voA00.A02(c58472jeA0H, "query_params");
            C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
            c48051Msl.A00 = c58472jeA0H;
            listenableFutureA00 = L7T.A00(ECG.A0A(fbUserSession, c84793wtA00), c48051Msl, 30);
            c48051Msl.A01 = listenableFutureA00;
        }
        this.A00.A00.A06.A01();
        AbstractC36439HSu.A0b(this.A03).A04(LWn.A00(this, 15), listenableFutureA00, "fetch_paypal_funding_options_key");
    }
}
