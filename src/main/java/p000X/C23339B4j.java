package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityCreationState;
import com.facebook.messaging.communitymessaging.communitycreation.communitycreationmodel.CommunityTemplate;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.List;

/* renamed from: X.B4j, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23339B4j extends C62082rd implements InterfaceC83863v3, C4EI, C4AH {
    public static final C27388CuB A0E = new C27388CuB();
    public static final String __redex_internal_original_name = "CommunityCreationFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public DAT A03;
    public C4CP A04;
    public Long A05;
    public final CO8 A06 = CO8.A0B;
    public final C0K4 A0B = AnonymousClass016.A00(C0RG.A0C, C29673DwS.A00(this, 37));
    public final C4GZ A0C = new DSS(this, 0);
    public final C28146DNw A0D = new C28146DNw(this, 0);
    public final C273418w A08 = AbstractC22354AkF.A0V(this);
    public final C273418w A09 = C273518x.A00(65982);
    public final C273418w A07 = AbstractC22354AkF.A0S();
    public final C26791Cjc A0A = new C26791Cjc(this);

    public static final String A01(C23339B4j c23339B4j) {
        String string = c23339B4j.requireArguments().getString("community_creation_fragment_entry_point");
        if (string != null) {
            return string;
        }
        throw AnonymousClass001.A0O();
    }

    public static final void A02(C23339B4j c23339B4j, MediaResource mediaResource) {
        DAT dat = c23339B4j.A03;
        if (dat != null) {
            dat.A07(mediaResource.A0G.toString());
            DAT dat2 = c23339B4j.A03;
            if (dat2 != null) {
                CommunityCreationState communityCreationStateA01 = DAT.A01(dat2);
                if (communityCreationStateA01 != null) {
                    DAT.A02(CommunityCreationState.A00(null, communityCreationStateA01, null, mediaResource, null, null, null, null, null, null, null, null, null, null, null, null, null, 130047, false), dat2);
                    return;
                }
                return;
            }
        }
        C24750yX.A0O("communityCreationViewData");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        AbstractC272018e.A05(147697);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A03 = new DAT(fbUserSession, requireContext());
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "community_creation";
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        AbstractC22357AkI.A0S(this.A07).A03(new CommunityMessagingLoggerModel(this.A06, D0D.A01(A01(this)), null, null, null, null, "dismiss", "community_creation_sheet_guided", null, null, null, null));
        if (getChildFragmentManager().A0T() <= 0) {
            return false;
        }
        getChildFragmentManager().A0v();
        return true;
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A04 = c4cp;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof PickMediaDialogFragment) {
            ((PickMediaDialogFragment) fragment).A08 = this.A0D;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Integer num;
        String str;
        long j;
        Long lValueOf;
        int iA02 = C0DX.A02(1424017854);
        DAT dat = this.A03;
        if (dat == null) {
            str = "communityCreationViewData";
        } else {
            CommunityTemplate communityTemplate = (CommunityTemplate) this.A0B.getValue();
            if (communityTemplate == null || (num = communityTemplate.A02) == null) {
                num = C0RG.A0j;
            }
            String strA01 = AbstractC27818D5t.A01(num);
            String[] stringArray = requireArguments().getStringArray("community_topics");
            dat.A08(strA01, stringArray != null ? AbstractC061004r.A0D(stringArray) : C17700kr.A00);
            Long lA0j = requireArguments().getLong("community_creation_fragment_upgraded_from_group_thread_id") != 0 ? AbstractC22356AkH.A0j(requireArguments(), "community_creation_fragment_upgraded_from_group_thread_id") : null;
            this.A05 = lA0j;
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                if (lA0j != null && C24750yX.areEqual(A01(this), "group_chat_upgrades")) {
                    C28231Dh.A01(requireContext(), 65901);
                    LiveData liveDataAU7 = AbstractC22359AkK.A0Z().AU7(ThreadKey.A0A(lA0j.longValue()));
                    liveDataAU7.observe(getViewLifecycleOwner(), new C34563Gba(1, liveDataAU7, fbUserSession, lA0j, this));
                }
                if (requireArguments().getLong("deprecated_community_id") != 0 && (lValueOf = Long.valueOf((j = requireArguments().getLong("deprecated_community_id")))) != null) {
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        DGL.A00(getViewLifecycleOwner(), ((C30392ELa) C1C7.A05(fbUserSession2, 100309)).A00(j), new C29971E3m(40, lValueOf, this), 17);
                    }
                }
                LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
                this.A02 = lithoViewA0Q;
                C0DX.A08(2375560, iA02);
                return lithoViewA0Q;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1537723116);
        super.onDestroy();
        DAT dat = this.A03;
        if (dat == null) {
            C24750yX.A0O("communityCreationViewData");
            throw C0RU.createAndThrow();
        }
        dat.A04();
        C0DX.A08(1050986967, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-77525235);
        super.onResume();
        AbstractC22363AkO.A14(this);
        C0DX.A08(519389389, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        DAT dat = this.A03;
        if (dat == null) {
            C24750yX.A0O("communityCreationViewData");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("community_creation_state", (Parcelable) dat.A00.getValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0144  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        CommunityTemplate communityTemplate;
        DAT dat;
        DAT dat2;
        Integer num;
        Context context;
        String string;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        ((C40461pg) C273418w.A0D(this.A09)).A01(this, this.A0C);
        this.A01 = AbstractC44921yC.A00(view);
        CommunityCreationState communityCreationState = bundle != null ? (CommunityCreationState) bundle.getParcelable("community_creation_state") : null;
        if (communityCreationState != null) {
            DAT dat3 = this.A03;
            if (dat3 != null) {
                Long l = communityCreationState.A06;
                if (l != null) {
                    dat3.A03.A01(l.longValue());
                }
                DAT.A02(communityCreationState, dat3);
                dat3.A03.A03.observeForever(dat3.A01);
                if (!C24750yX.areEqual(A01(this), "community_deprecation_upsell") || (context = getContext()) == null || (string = context.getString(2132024951)) == null) {
                    dat2 = this.A03;
                    if (dat2 != null) {
                        CommunityTemplate communityTemplate2 = (CommunityTemplate) this.A0B.getValue();
                        if (communityTemplate2 == null || (num = communityTemplate2.A02) == null) {
                            num = C0RG.A0j;
                        }
                        String strA01 = AbstractC27818D5t.A01(num);
                        String[] stringArray = requireArguments().getStringArray("community_topics");
                        dat2.A08(strA01, stringArray != null ? AbstractC061004r.A0D(stringArray) : C17700kr.A00);
                        DAT dat4 = this.A03;
                        if (dat4 != null) {
                            DGL.A00(getViewLifecycleOwner(), dat4.A00, new C29971E3m(39, fbUserSessionA0L, this), 17);
                            AbstractC22357AkI.A0S(this.A07).A02(new CommunityMessagingLoggerModel(this.A06, D0D.A01(A01(this)), null, null, null, null, null, "community_creation_sheet_guided", "community_creation_sheet_guided_rendered", null, null, null));
                            return;
                        }
                    }
                } else {
                    DAT dat5 = this.A03;
                    if (dat5 != null) {
                        dat5.A05(string);
                        dat2 = this.A03;
                        if (dat2 != null) {
                        }
                    }
                }
            }
        } else {
            C0K4 c0k4 = this.A0B;
            CommunityTemplate communityTemplate3 = (CommunityTemplate) c0k4.getValue();
            if (communityTemplate3 == null) {
                communityTemplate = (CommunityTemplate) c0k4.getValue();
                if (communityTemplate == null) {
                    dat = this.A03;
                    if (dat != null) {
                        String[] stringArray2 = requireArguments().getStringArray("community_topics");
                        List listA0D = stringArray2 != null ? AbstractC061004r.A0D(stringArray2) : C17700kr.A00;
                        CommunityCreationState communityCreationStateA01 = DAT.A01(dat);
                        if (communityCreationStateA01 != null) {
                            DAT.A02(CommunityCreationState.A00(null, communityCreationStateA01, null, null, null, null, null, null, null, null, null, null, null, null, null, listA0D, null, 130815, false), dat);
                        }
                        if (C24750yX.areEqual(A01(this), "community_deprecation_upsell")) {
                            dat2 = this.A03;
                            if (dat2 != null) {
                            }
                        }
                    }
                } else {
                    DAT dat6 = this.A03;
                    if (dat6 != null) {
                        String str = communityTemplate.A04;
                        C24750yX.A0G(str, 0);
                        CommunityCreationState communityCreationStateA012 = DAT.A01(dat6);
                        if (communityCreationStateA012 != null) {
                            DAT.A02(CommunityCreationState.A00(null, communityCreationStateA012, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, 130559, false), dat6);
                        }
                        dat = this.A03;
                        if (dat != null) {
                        }
                    }
                }
            } else {
                DAT dat7 = this.A03;
                if (dat7 != null) {
                    Integer num2 = communityTemplate3.A02;
                    C24750yX.A0G(num2, 0);
                    CommunityCreationState communityCreationStateA013 = DAT.A01(dat7);
                    if (communityCreationStateA013 != null) {
                        DAT.A02(CommunityCreationState.A00(null, communityCreationStateA013, null, null, num2, null, null, null, null, null, null, null, null, null, null, null, null, 130943, false), dat7);
                    }
                    communityTemplate = (CommunityTemplate) c0k4.getValue();
                    if (communityTemplate == null) {
                    }
                }
            }
        }
        C24750yX.A0O("communityCreationViewData");
        throw C0RU.createAndThrow();
    }
}
