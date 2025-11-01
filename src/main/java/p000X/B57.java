package p000X;

import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B57 extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "PromptReplyComposerFragment";
    public FbUserSession A00;
    public C118315hS A01;
    public BQR A02;
    public CYZ A03;
    public CT4 A04;
    public final C273418w A06 = AbstractC22354AkF.A0V(this);
    public String A05 = "";

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String string;
        Bundle bundle2;
        String string2;
        Bundle bundle3;
        String string3;
        Bundle bundle4;
        String string4;
        int iA02 = C0DX.A02(-650131362);
        Bundle bundle5 = this.mArguments;
        if (bundle5 == null || (string = bundle5.getString("prompt_response_id")) == null || (bundle2 = this.mArguments) == null || (string2 = bundle2.getString("prompt_response_text")) == null || (bundle3 = this.mArguments) == null || (string3 = bundle3.getString("prompt_author_name")) == null || (bundle4 = this.mArguments) == null || (string4 = bundle4.getString("prompt_author_profile_pic_url")) == null) {
            C0DX.A08(-946270390, iA02);
            return null;
        }
        C22775ArS c22775ArS = new C22775ArS();
        BSk bSk = new BSk(6, false, false, false);
        BQR bqr = new BQR();
        bqr.A04 = string;
        bqr.A03 = string2;
        bqr.A06 = string3;
        bqr.A05 = string4;
        bqr.A00 = 0L;
        bqr.A07 = false;
        bqr.A02 = c22775ArS;
        bqr.A01 = bSk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = bqr;
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A04 = (CT4) C1C7.A02(null, fbUserSessionA0L, 82389);
            this.A03 = (CYZ) AbstractC22356AkH.A0l(this, 82388);
            this.A01 = AbstractC22359AkK.A0e();
            LithoView lithoView = new LithoView(requireContext(), (AttributeSet) null);
            C41681s6 c41681s6 = lithoView.A0A;
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A06);
                BQR bqr2 = this.A02;
                if (bqr2 != null) {
                    C24750yX.A0G(migColorSchemeA0o, 2);
                    C24403BfE c24403BfE = new C24403BfE();
                    c24403BfE.A00 = fbUserSession;
                    c24403BfE.A02 = migColorSchemeA0o;
                    c24403BfE.A03 = bqr2;
                    c24403BfE.A01 = this;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22364AkP.A11(ComponentTree.A01(c24403BfE, c41681s6), lithoView, AnonymousClass051.A00(AnonymousClass050.defaultInstance));
                    C0DX.A08(1586252995, iA02);
                    return lithoView;
                }
                str = "responseEntry";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
