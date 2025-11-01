package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;

/* loaded from: classes6.dex */
public final class C6U extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "MetaAiLookupSettingsFragment";
    public FbUserSession A00;
    public LithoView A01;
    public C113205Sr A02;

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A02 = (C113205Sr) C1C7.A05(fbUserSessionA0L, 82407);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1360279984);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        lithoViewA0Q.setClickable(true);
        this.A01 = lithoViewA0Q;
        C0DX.A08(1559474318, iA02);
        return lithoViewA0Q;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1859561948);
        super.onDestroyView();
        this.A01 = null;
        C113205Sr c113205Sr = this.A02;
        if (c113205Sr == null) {
            C24750yX.A0O("metaAiLookupSettingsRepository");
            throw C0RU.createAndThrow();
        }
        C6FA c6fa = c113205Sr.A00;
        if (c6fa != null) {
            c6fa.DGk();
        }
        c113205Sr.A00 = null;
        C0DX.A08(757371540, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C113205Sr c113205Sr = this.A02;
        if (c113205Sr == null) {
            str = "metaAiLookupSettingsRepository";
        } else {
            if (this.A00 != null) {
                C0WF c0wfA00 = c113205Sr.A00();
                AbstractC42681u7.A02(null, null, new C22390Akq(c0wfA00, this, null, 11), AbstractC22355AkG.A0E(this), 3);
                A1d();
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
