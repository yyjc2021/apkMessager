package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3l extends C62082rd {
    public static final String __redex_internal_original_name = "PhoneContactsInviteFriendFragment";
    public FbUserSession A00;
    public CJZ A01;
    public String A02;
    public LithoView A03;
    public MigColorScheme A04;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1935114557);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        lithoViewA0Q.setClickable(true);
        this.A03 = lithoViewA0Q;
        C0DX.A08(-196284097, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(673502295);
        super.onDestroyView();
        this.A03 = null;
        C0DX.A08(-840531561, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A04 = AbstractC22361AkM.A0V(this);
        this.A00 = AbstractC22361AkM.A0C(this, AbstractC22354AkF.A0C());
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("invite_link")) == null) {
            string = "https://play.google.com/store/apps/details?id=com.facebook.orca&listing=msgr_contact_share_invite";
        }
        this.A02 = string;
        Bundle bundle3 = this.mArguments;
        CJZ cjz = (CJZ) (bundle3 != null ? bundle3.get("invite_link_entry_point") : null);
        if (cjz == null) {
            cjz = CJZ.A04;
        }
        this.A01 = cjz;
        LithoView lithoView = this.A03;
        if (lithoView != null) {
            MigColorScheme migColorScheme = this.A04;
            if (migColorScheme == null) {
                str = "migColorScheme";
            } else {
                C22605AoO c22605AoOA01 = C22605AoO.A01(this, 4);
                C22605AoO c22605AoOA012 = C22605AoO.A01(this, 5);
                C22605AoO c22605AoOA013 = C22605AoO.A01(this, 6);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    C24546BhX c24546BhX = new C24546BhX();
                    c24546BhX.A01 = migColorScheme;
                    c24546BhX.A02 = c22605AoOA01;
                    c24546BhX.A03 = c22605AoOA012;
                    c24546BhX.A04 = c22605AoOA013;
                    c24546BhX.A00 = fbUserSession;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c24546BhX);
                    return;
                }
                str = "fbUserSession";
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }
}
