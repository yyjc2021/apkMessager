package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.B3s, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23323B3s extends C62082rd {
    public static final String __redex_internal_original_name = "PhoneContactsSearchFragment";
    public BTC A00;
    public LithoView A01;
    public CJ5 A02;
    public CJZ A03;
    public MigColorScheme A04;
    public String A05;
    public final FbUserSession A06 = AbstractC22361AkM.A0C(this, AbstractC22354AkF.A0C());
    public final C0K4 A07;

    public C23323B3s() {
        C0K4 c0k4A00 = C22605AoO.A00(C0RG.A0C, C22605AoO.A01(this, 7), 8);
        C08O c08oA1G = AbstractC93734aB.A1G(C23145Axw.class);
        this.A07 = AbstractC22352AkD.A0C(C22605AoO.A01(c0k4A00, 9), new C90W(48, c0k4A00, this), new C90W(47, null, c0k4A00), c08oA1G);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-65634452);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        lithoViewA0Q.setClickable(true);
        this.A01 = lithoViewA0Q;
        C0DX.A08(481137566, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(644706646);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(-816999525, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A04 = AbstractC22361AkM.A0V(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            bundle2.getString("search_text");
        }
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null) {
            bundle3.getString("session_id");
        }
        Bundle bundle4 = this.mArguments;
        CJ5 cj5 = (CJ5) (bundle4 != null ? bundle4.get("entry_point") : null);
        if (cj5 == null) {
            cj5 = CJ5.A03;
        }
        this.A02 = cj5;
        Bundle bundle5 = this.mArguments;
        String str = (String) (bundle5 != null ? bundle5.get("invite_link") : null);
        if (str == null) {
            str = "https://play.google.com/store/apps/details?id=com.facebook.orca&listing=msgr_contact_share_invite";
        }
        this.A05 = str;
        Bundle bundle6 = this.mArguments;
        CJZ cjz = (CJZ) (bundle6 != null ? bundle6.get("invite_link_entry_point") : null);
        if (cjz == null) {
            cjz = CJZ.A04;
        }
        this.A03 = cjz;
        User userA0Y = C18P.A0Y();
        C2BR c2br = (C2BR) AbstractC165617oR.A0l(this, 66826);
        UserKey userKey = userA0Y.A0n;
        C24750yX.A0C(userKey);
        FbUserSession fbUserSession = this.A06;
        c2br.A00(requireContext(), fbUserSession, userKey);
        C0K4 c0k4 = this.A07;
        this.A00 = (BTC) ((C23145Axw) c0k4.getValue()).A04.getValue();
        c0k4.getValue();
        ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k4);
        AbstractC42681u7.A02(null, null, new C22471AmB(fbUserSession, requireContext(), viewModelA0J, null, 9), AbstractC22353AkE.A15(viewModelA0J, fbUserSession, 0), 3);
        C22411AlB.A0G(this, null, AbstractC22355AkG.A0D(this), 31);
    }
}
