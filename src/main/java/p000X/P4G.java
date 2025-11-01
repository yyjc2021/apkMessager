package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.coplay.gen.CoplayApi;
import com.facebook.rsys.coplay.gen.CoplayOutputState;
import com.facebook.rsys.coplay.gen.CoplayProxy;

/* loaded from: classes10.dex */
public final class P4G extends CoplayProxy {
    public FbUserSession A00;
    public C273418w A01;
    public C188518uc A02;
    public CoplayOutputState A03;
    public CoplayApi A04;

    @Override // com.facebook.rsys.coplay.gen.CoplayProxy
    public void setApi(CoplayApi coplayApi) {
        C24750yX.A0G(coplayApi, 0);
        this.A04 = coplayApi;
    }
}
