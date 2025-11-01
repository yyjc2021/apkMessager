package com.facebook.messaging.communitymessaging.communityprofile;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.profile.bottomsheet.model.ProfileSheet;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC22362AkN;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44921yC;
import p000X.AnonymousClass001;
import p000X.BRF;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C177708Wo;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C24806Blj;
import p000X.C27113Cp4;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27580Cxy;
import p000X.C27797D4s;
import p000X.C28261DSh;
import p000X.C29971E3m;
import p000X.C93784aG;
import p000X.D3p;
import p000X.D4P;
import p000X.DGL;
import p000X.DRS;
import p000X.DS3;
import p000X.InterfaceC875145m;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class CommunityEditingProfileFragment extends SlidingSheetFullScreenDialogFragment {
    public LithoView A00;
    public C27580Cxy A01;
    public D4P A02;
    public Community A03;
    public Member A04;
    public ProfileSheet A05;
    public C93784aG A06;
    public MigColorScheme A07;
    public InterfaceC875145m A08;
    public C177708Wo A09;
    public final C273418w A0A = AbstractC22354AkF.A0N();
    public final C273418w A0C = C273318u.A00(82534);
    public final C273418w A0B = C273318u.A02(this, 67082);

    public static final C24806Blj A06(FbUserSession fbUserSession, CommunityEditingProfileFragment communityEditingProfileFragment) {
        String str;
        communityEditingProfileFragment.A07 = AbstractC22362AkN.A0k(communityEditingProfileFragment);
        C27797D4s c27797D4s = new C27797D4s();
        Community community = communityEditingProfileFragment.A03;
        if (community == null) {
            str = "community";
        } else {
            ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(community, c27797D4s);
            C0X0 parentFragmentManager = communityEditingProfileFragment.getParentFragmentManager();
            User user = (User) C273418w.A0D(communityEditingProfileFragment.A0A);
            MigColorScheme migColorScheme = communityEditingProfileFragment.A07;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                C28261DSh c28261DShA00 = C28261DSh.A00(communityEditingProfileFragment, 62);
                DS3 ds3 = new DS3(fbUserSession, communityEditingProfileFragment, 15);
                C27580Cxy c27580Cxy = communityEditingProfileFragment.A01;
                if (c27580Cxy != null) {
                    BRF brf = c27580Cxy.A01;
                    DRS drsA00 = DRS.A00(communityEditingProfileFragment, 39);
                    ProfileSheet profileSheet = communityEditingProfileFragment.A05;
                    Member member = communityEditingProfileFragment.A04;
                    C18P.A1I(fbUserSession, user);
                    C24750yX.A0G(brf, 8);
                    C24806Blj c24806Blj = new C24806Blj();
                    c24806Blj.A01 = fbUserSession;
                    c24806Blj.A09 = user;
                    c24806Blj.A07 = migColorScheme;
                    c24806Blj.A0A = parcelableSecondaryDataA00;
                    c24806Blj.A00 = parentFragmentManager;
                    c24806Blj.A08 = c28261DShA00;
                    c24806Blj.A06 = ds3;
                    c24806Blj.A02 = brf;
                    c24806Blj.A05 = drsA00;
                    c24806Blj.A04 = profileSheet;
                    c24806Blj.A03 = member;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c24806Blj;
                }
                str = "profileCache";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A08(CommunityEditingProfileFragment communityEditingProfileFragment) {
        InterfaceC875145m interfaceC875145m = communityEditingProfileFragment.A08;
        if (interfaceC875145m == null) {
            communityEditingProfileFragment.A0z();
        } else if (interfaceC875145m.Baj()) {
            InterfaceC875145m interfaceC875145m2 = communityEditingProfileFragment.A08;
            if (interfaceC875145m2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC875145m2.Coh("CommunityEditingProfileFragment");
        }
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1217913070);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A00 = lithoViewA0Q;
        C0DX.A08(-949164895, iA05);
        return lithoViewA0Q;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(109983113);
        super.onDestroy();
        C27580Cxy c27580Cxy = this.A01;
        if (c27580Cxy == null) {
            C24750yX.A0O("profileCache");
            throw C0RU.createAndThrow();
        }
        c27580Cxy.A00 = null;
        C0DX.A08(-521651663, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("profile_sheet", this.A05);
        bundle.putParcelable("member", this.A04);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A01 = (C27580Cxy) AbstractC29061Hl.A06(fbUserSessionA0L, 82547);
        this.A06 = AbstractC22358AkJ.A0l();
        this.A02 = (D4P) AbstractC29061Hl.A06(fbUserSessionA0L, 82695);
        this.A09 = (C177708Wo) AbstractC29061Hl.A06(fbUserSessionA0L, 67866);
        Parcelable parcelable = requireArguments().getParcelable("community");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        this.A03 = (Community) parcelable;
        try {
            this.A08 = AbstractC44921yC.A00(view);
        } catch (IllegalStateException unused) {
        }
        String str = "profileCache";
        if (bundle == null) {
            C27580Cxy c27580Cxy = this.A01;
            if (c27580Cxy != null) {
                BRF brf = new BRF();
                brf.A05 = null;
                brf.A03 = null;
                brf.A00 = null;
                brf.A04 = null;
                brf.A01 = null;
                brf.A06 = null;
                brf.A02 = null;
                c27580Cxy.A01 = brf;
                Community community = this.A03;
                if (community != null) {
                    long jA09 = AbstractC22358AkJ.A09(community);
                    D3p d3p = (D3p) C273418w.A0D(this.A0C);
                    Context contextRequireContext = requireContext();
                    Long lValueOf = Long.valueOf(jA09);
                    DGL.A00(getViewLifecycleOwner(), d3p.A01(contextRequireContext, fbUserSessionA0L, lValueOf, 0L, AbstractC22358AkJ.A0B((User) C273418w.A0D(this.A0A))), new C29971E3m(48, fbUserSessionA0L, this), 20);
                    C177708Wo c177708Wo = this.A09;
                    if (c177708Wo != null) {
                        MutableLiveData mutableLiveDataA0A = AbstractC22352AkD.A0A();
                        c177708Wo.A01 = mutableLiveDataA0A;
                        C177708Wo c177708Wo2 = this.A09;
                        if (c177708Wo2 != null) {
                            Community community2 = this.A03;
                            if (community2 != null) {
                                String str2 = community2.A0U;
                                C24750yX.A0C(str2);
                                c177708Wo2.A05(requireContext(), lValueOf, C18O.A0c(str2), AbstractC22358AkJ.A0B((User) C273418w.A0D(this.A0A)), 0L);
                                DGL.A00(getViewLifecycleOwner(), mutableLiveDataA0A, new C29971E3m(49, fbUserSessionA0L, this), 20);
                            }
                            C24750yX.A0O("community");
                        }
                    }
                    C24750yX.A0O("adminActionsMsysApi");
                } else {
                    C24750yX.A0O("community");
                }
            } else {
                C24750yX.A0O(str);
            }
            throw C0RU.createAndThrow();
        }
        this.A05 = (ProfileSheet) bundle.getParcelable("profile_sheet");
        this.A04 = (Member) bundle.getParcelable("member");
        C27580Cxy c27580Cxy2 = this.A01;
        if (c27580Cxy2 != null) {
            c27580Cxy2.A00 = new C27113Cp4(fbUserSessionA0L, this);
            LithoView lithoView = this.A00;
            if (lithoView != null) {
                lithoView.A11(A06(fbUserSessionA0L, this));
                return;
            }
            str = "lithoView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
