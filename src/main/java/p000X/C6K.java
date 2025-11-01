package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.passkey.devoptions.EbPasskeyDeveloperViewData;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C6K extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "EbPasskeyDeveloperFragment";
    public FbUserSession A00;
    public C26859Ckj A01;
    public EbPasskeyDeveloperViewData A02;
    public C19p A03;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        super.A1S(bundle);
        C19p c19pA0L = AbstractC165627oS.A0L();
        this.A03 = c19pA0L;
        if (c19pA0L == null) {
            str = "fbUserSessionManager";
        } else {
            this.A00 = c19pA0L.A05(this);
            AbstractC272018e.A05(147769);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData = new EbPasskeyDeveloperViewData();
                ebPasskeyDeveloperViewData.A00 = fbUserSession;
                ebPasskeyDeveloperViewData.A05 = AbstractC29061Hl.A02(fbUserSession, 82163);
                ebPasskeyDeveloperViewData.A01 = AbstractC22363AkO.A0G(fbUserSession);
                ebPasskeyDeveloperViewData.A02 = C273518x.A00(82324);
                ebPasskeyDeveloperViewData.A04 = C273318u.A00(132731);
                ebPasskeyDeveloperViewData.A03 = C273318u.A00(132730);
                ebPasskeyDeveloperViewData.A06 = AbstractC22354AkF.A0B();
                Integer num = C0RG.A00;
                C43121ut c43121utA00 = AbstractC43111us.A00(num, 0);
                ebPasskeyDeveloperViewData.A08 = c43121utA00;
                C43121ut c43121utA002 = AbstractC43111us.A00(num, 0);
                ebPasskeyDeveloperViewData.A07 = c43121utA002;
                ebPasskeyDeveloperViewData.A0A = AbstractC07450Ay.A03(c43121utA00);
                ebPasskeyDeveloperViewData.A09 = AbstractC07450Ay.A03(c43121utA002);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A02 = ebPasskeyDeveloperViewData;
                this.A01 = new C26859Ckj(this);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -941656130);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(1290605691, iA05);
        return lithoViewA08;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData = this.A02;
        if (ebPasskeyDeveloperViewData != null) {
            AbstractC22362AkN.A1C(this, new C22448Alo(this, null, 31), ebPasskeyDeveloperViewData.A0A);
            EbPasskeyDeveloperViewData ebPasskeyDeveloperViewData2 = this.A02;
            if (ebPasskeyDeveloperViewData2 != null) {
                AbstractC22362AkN.A1C(this, new C22458Aly(this, null, 29), ebPasskeyDeveloperViewData2.A09);
                return;
            }
        }
        C24750yX.A0O("viewData");
        throw C0RU.createAndThrow();
    }
}
