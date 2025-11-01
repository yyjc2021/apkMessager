package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;

/* loaded from: classes9.dex */
public final class Nw7 implements InterfaceC50535OXi {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ FbFragmentActivity A01;
    public final /* synthetic */ KFM A02;
    public final /* synthetic */ C48698NLi A03;

    public Nw7(FbUserSession fbUserSession, FbFragmentActivity fbFragmentActivity, KFM kfm, C48698NLi c48698NLi) {
        this.A02 = kfm;
        this.A03 = c48698NLi;
        this.A00 = fbUserSession;
        this.A01 = fbFragmentActivity;
    }

    @Override // p000X.InterfaceC50535OXi
    public void Btl() {
    }

    @Override // p000X.InterfaceC50535OXi
    public void Btm(Intent intent) {
        this.A03.A03();
        KFM kfm = this.A02;
        if (!NLC.A01(this.A01) || intent == null) {
            return;
        }
        C6UO c6uo = kfm.A01;
        MZp mZpA04 = C45074LNr.A04("success");
        mZpA04.A01(MLA.A01);
        mZpA04.A00.A0E("credential_id", intent.getStringExtra("encoded_credential_id"));
        c6uo.A06(mZpA04);
    }

    @Override // p000X.InterfaceC50535OXi
    public void C6i(boolean z) {
    }
}
