package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;

/* loaded from: classes8.dex */
public final class KFQ implements InterfaceC50538OXm {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbFragmentActivity A01;
    public final /* synthetic */ C58462jc A02;
    public final /* synthetic */ KFM A03;
    public final /* synthetic */ C48698NLi A04;

    public KFQ(FbUserSession fbUserSession, FbFragmentActivity fbFragmentActivity, C58462jc c58462jc, KFM kfm, C48698NLi c48698NLi) {
        this.A03 = kfm;
        this.A02 = c58462jc;
        this.A04 = c48698NLi;
        this.A00 = fbUserSession;
        this.A01 = fbFragmentActivity;
    }

    @Override // p000X.InterfaceC50538OXm
    public void C4R() {
        NLC nlc = this.A03.A02;
        MLA mlaA00 = NLC.A00(this.A02);
        if (mlaA00 != null) {
            C6UO c6uo = nlc.A00;
            MZp mZpA04 = C45074LNr.A04("fail");
            mZpA04.A01(mlaA00);
            c6uo.A06(mZpA04);
        }
        C48698NLi c48698NLi = this.A04;
        C58462jc c58462jcA02 = c48698NLi.A02();
        if (c58462jcA02 != null) {
            if (c58462jcA02.getBooleanValue(-1691448151)) {
                c48698NLi.A03();
                return;
            }
            C37893Hzj c37893Hzj = new C37893Hzj(this.A01);
            c37893Hzj.A0B(c58462jcA02.A0t(-817778335));
            c37893Hzj.A0A(c58462jcA02.A0t(-1938755376));
            c37893Hzj.A0C(false);
            c37893Hzj.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(this, 28), 2132021612);
            c37893Hzj.A00().show();
        }
    }

    @Override // p000X.InterfaceC50538OXm
    public void COE(String str) {
    }

    @Override // p000X.InterfaceC50538OXm
    public void onSuccess(String str) {
        this.A03.A02.A02(this.A02);
        this.A04.A03();
    }
}
