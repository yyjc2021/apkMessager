package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* loaded from: classes5.dex */
public final class ABA implements L0J {
    public static final String __redex_internal_original_name = "ExternalLinkZeroRatingCtaHandler$onClick$1";
    public final /* synthetic */ C21459ANn A00;
    public final /* synthetic */ C130906Du A01;
    public final /* synthetic */ C113955Wf A02;
    public final /* synthetic */ C34421GQn A03;

    public ABA(C21459ANn c21459ANn, C130906Du c130906Du, C113955Wf c113955Wf, C34421GQn c34421GQn) {
        this.A02 = c113955Wf;
        this.A03 = c34421GQn;
        this.A00 = c21459ANn;
        this.A01 = c130906Du;
    }

    @Override // p000X.L0J
    public void Bt5() {
        this.A03.A03(C0RG.A09, ((AbstractC187088rA) this.A02).A08, null, true);
    }

    @Override // p000X.L0J
    public void BxF(Object obj) {
        C113955Wf c113955Wf = this.A02;
        String str = ((AbstractC187088rA) c113955Wf).A08;
        C34421GQn c34421GQn = this.A03;
        C21459ANn c21459ANn = this.A00;
        FbUserSession fbUserSession = c21459ANn.A01;
        String strA01 = C34421GQn.A01();
        int iA01 = AbstractC187088rA.A01(c113955Wf, c34421GQn, str, strA01);
        boolean zA1S = AnonymousClass001.A1S(c113955Wf.B09(AnonymousClass690.A00));
        C130906Du c130906Du = this.A01;
        String str2 = c130906Du.A06;
        ThreadKey threadKey = c21459ANn.A02;
        c34421GQn.A02(threadKey, str, str2, iA01, zA1S, true);
        AbstractC202719jT.A00(c21459ANn.A00, c130906Du.A00, fbUserSession, threadKey, c113955Wf, strA01, "ExternalLinkZeroRatingCtaHandlerCtaHandler");
    }
}
