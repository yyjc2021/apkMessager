package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.zero.common.ZeroToken;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity;
import java.io.IOException;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class KIH implements InterfaceC879347t {

    /* renamed from: $t */
    public final int f2430$t;
    public final Object A00;

    public KIH(Object obj, int i) {
        this.f2430$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC879347t
    public void C5X(FbUserSession fbUserSession, C1O2 c1o2, String str, Throwable th) {
        switch (this.f2430$t) {
            case 0:
                S35 s35 = (S35) this.A00;
                s35.A00.post(new KVT(s35, AbstractC10760Rg.A0k(c1o2.name(), " token fetch failed ", th.getMessage())));
                C41791sH c41791sH = s35.A04;
                InterfaceC879347t interfaceC879347t = s35.A03;
                synchronized (c41791sH) {
                    c41791sH.A08.remove(interfaceC879347t);
                }
                return;
            case 1:
                AbstractC36440HSv.A13(((C37778HxJ) this.A00).A07, this);
                C18960nH.A0F(C37778HxJ.__redex_internal_original_name, "Successfully opted in/out of free messenger campaign, but token fetch failed.");
                return;
            default:
                KIR kir = (KIR) this.A00;
                ZeroOptinInterstitialActivity zeroOptinInterstitialActivity = kir.A01;
                CallerContext callerContext = ZeroOptinInterstitialActivity.A0f;
                C0M4 c0m4 = zeroOptinInterstitialActivity.A0d;
                AbstractC36440HSv.A13(c0m4, this);
                ((C41771sF) c0m4.get()).C5X(fbUserSession, c1o2, str, th);
                ZeroOptinInterstitialActivity.A1A(kir.A00, zeroOptinInterstitialActivity, kir.A03);
                return;
        }
    }

    @Override // p000X.InterfaceC879347t
    public void C5Y(FbUserSession fbUserSession, ZeroToken zeroToken, C1O2 c1o2, String str, String str2) throws JSONException, IOException {
        switch (this.f2430$t) {
            case 0:
                S35 s35 = (S35) this.A00;
                s35.A00.post(new KVT(s35, AbstractC10760Rg.A0Z(c1o2.name(), " token fetched successfully")));
                C41791sH c41791sH = s35.A04;
                InterfaceC879347t interfaceC879347t = s35.A03;
                synchronized (c41791sH) {
                    c41791sH.A08.remove(interfaceC879347t);
                }
                return;
            case 1:
                C37778HxJ c37778HxJ = (C37778HxJ) this.A00;
                AbstractC36440HSv.A13(c37778HxJ.A07, this);
                ((C1CI) c37778HxJ.A06.get()).A06(new KTX(this));
                return;
            default:
                KIR kir = (KIR) this.A00;
                ZeroOptinInterstitialActivity zeroOptinInterstitialActivity = kir.A01;
                CallerContext callerContext = ZeroOptinInterstitialActivity.A0f;
                C0M4 c0m4 = zeroOptinInterstitialActivity.A0d;
                AbstractC36440HSv.A13(c0m4, this);
                ((C41771sF) c0m4.get()).C5Y(fbUserSession, zeroToken, c1o2, str, str2);
                ZeroOptinInterstitialActivity.A1A(kir.A00, zeroOptinInterstitialActivity, kir.A03);
                return;
        }
    }
}
