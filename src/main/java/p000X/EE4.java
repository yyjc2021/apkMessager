package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EE4 extends EWK {
    public static final String __redex_internal_original_name = "FriendsSubTabFragment";
    public int A00;
    public FbUserSession A01;
    public EEC A02;
    public C30209EDd A03;
    public InterfaceC36282HMi A04;
    public boolean A08;
    public boolean A07 = true;
    public boolean A06 = false;
    public ImmutableList A05 = ImmutableList.m410of();
    public final C0M4 A09 = C271818c.A00(66918);
    public final C22486AmQ A0C = new C22486AmQ(this);
    public final InterfaceC75733dX A0B = new EE8(this, 0);
    public final AbstractC89334Eq A0A = new C30471EOy(this, 2);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = ECJ.A09(this);
    }

    @Override // p000X.InterfaceC89534Fq
    public boolean Baz() {
        return this.A07;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-489769052);
        EEC eec = new EEC(requireContext(), this);
        this.A02 = eec;
        C0DX.A08(-200064492, iA02);
        return eec;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1165227298);
        super.onDestroyView();
        EEC eec = this.A02;
        if (eec != null) {
            eec.A0y();
            this.A02 = null;
        }
        C0DX.A08(-479291327, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C30209EDd c30209EDd;
        super.onViewCreated(view, bundle);
        EEC eec = this.A02;
        AnonymousClass066.A00(eec);
        eec.A04 = this.A0C;
        EEC eec2 = this.A02;
        eec2.A02 = this.A0A;
        eec2.A05 = this.A05;
        eec2.A00 = this.A00;
        ((LithoView) eec2).A03 = this.A0B;
        if (!this.A08 || (c30209EDd = this.A03) == null) {
            return;
        }
        this.A08 = false;
        FriendsTabFragment friendsTabFragment = c30209EDd.A00;
        if (friendsTabFragment.mDetached) {
            return;
        }
        FriendsTabFragment.A06(friendsTabFragment);
    }
}
