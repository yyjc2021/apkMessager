package com.facebook.messaging.quicksnap.creation.composer;

import android.app.Dialog;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quicksnap.consumption.p060ui.util.MsgrQuicksnapSwipeDetectorOverlay;
import com.facebook.messaging.quicksnap.creation.nux.QuicksnapCreationOnboardingNuxBottomSheetFragment;
import com.facebook.messaging.quicksnap.creation.p062ui.ClippedQuicksnapFrameLayout;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.text.BetterTextView;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC21079A2c;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.C03G;
import p000X.C08O;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22411AlB;
import p000X.C22471AmB;
import p000X.C22595AoE;
import p000X.C22603AoM;
import p000X.C23087Awt;
import p000X.C23093Awz;
import p000X.C23177AyT;
import p000X.C23180AyY;
import p000X.C24633Biw;
import p000X.C24750yX;
import p000X.C26985Cmn;
import p000X.C271918d;
import p000X.C27241CrF;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27542Cx3;
import p000X.C28051Cd;
import p000X.C28190DPo;
import p000X.C28191DPp;
import p000X.C28260DSg;
import p000X.C29071Hm;
import p000X.C45761zk;
import p000X.C51641Owo;
import p000X.C51q;
import p000X.C90W;
import p000X.C93774aF;
import p000X.C93814aK;
import p000X.CHG;
import p000X.CNa;
import p000X.D8H;
import p000X.DDJ;
import p000X.DFH;
import p000X.DG6;
import p000X.EnumC26015CNp;
import p000X.EnumC26021CNv;
import p000X.EnumC34131dQ;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC44526Ky8;
import p000X.RunnableC28629DeE;
import p000X.RunnableC28756DgH;
import p000X.ViewOnClickListenerC54169QxZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class MsgrQuicksnapComposerFragment extends SlidingSheetFullScreenDialogFragment implements InterfaceC44526Ky8 {
    public static final String[] A0Q = {"android.permission.CAMERA"};
    public int A00;
    public int A01;
    public RecyclerView A02;
    public C27542Cx3 A03;
    public C23180AyY A04;
    public C51641Owo A05;
    public MsgrQuicksnapAudienceList A06;
    public FbFrameLayout A07;
    public C51q A08;
    public BetterTextView A09;
    public BetterTextView A0A;
    public final FbUserSession A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J = C273518x.A00(131280);
    public final C273418w A0K;
    public final C273418w A0L;
    public final C0K4 A0M;
    public final C0K4 A0N;
    public final C0K4 A0O;
    public final C0K4 A0P;

    public MsgrQuicksnapComposerFragment() {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A0B = fbUserSessionA0L;
        this.A0C = C273318u.A00(66327);
        Integer num = C0RG.A0C;
        this.A0N = C22603AoM.A00(num, this, 8);
        this.A0G = C273318u.A00(49152);
        this.A0D = C18N.A0L();
        this.A0K = AbstractC29061Hl.A02(fbUserSessionA0L, 131496);
        this.A0F = AbstractC165607oQ.A0M();
        C22603AoM c22603AoM = new C22603AoM(this, 9);
        C0K4 c0k4A00 = C22603AoM.A00(num, new C22603AoM(this, 13), 14);
        this.A0O = AbstractC22352AkD.A0C(new C22603AoM(c0k4A00, 15), c22603AoM, new C90W(7, null, c0k4A00), AbstractC93734aB.A1G(C23087Awt.class));
        C08O c08oA1G = AbstractC93734aB.A1G(C23093Awz.class);
        this.A0P = AbstractC22352AkD.A0C(new C22603AoM(this, 11), new C22603AoM(this, 12), new C90W(6, null, this), c08oA1G);
        this.A0E = C273318u.A00(82756);
        this.A0I = C273318u.A00(135);
        this.A0M = C22603AoM.A00(num, this, 7);
        this.A0L = C273318u.A00(65538);
        this.A01 = -1;
        this.A0H = C273318u.A00(82757);
        this.A00 = -1;
    }

    public static final void A06(View view, MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment) {
        C51641Owo c51641Owo = msgrQuicksnapComposerFragment.A05;
        if (c51641Owo == null || c51641Owo.isAdded()) {
            return;
        }
        View viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0ef5);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(msgrQuicksnapComposerFragment);
        c0a7A0L.A0P(c51641Owo, viewFindViewById.getId());
        c0a7A0L.A08();
    }

    public static final void A08(View view, MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment) {
        LithoView lithoViewA0R = AbstractC22352AkD.A0R(view, R.id._name_removed__res_0x7f0b0051);
        FbUserSession fbUserSession = msgrQuicksnapComposerFragment.A0B;
        C28260DSg c28260DSgA00 = C28260DSg.A00(msgrQuicksnapComposerFragment, 29);
        boolean z = !((C23087Awt) msgrQuicksnapComposerFragment.A0O.getValue()).A07;
        C0X0 parentFragmentManager = msgrQuicksnapComposerFragment.getParentFragmentManager();
        C45761zk c45761zkA0D = AbstractC165617oR.A0D(msgrQuicksnapComposerFragment.A0F);
        MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(msgrQuicksnapComposerFragment.A0M);
        AbstractC93754aD.A1M(c45761zkA0D, migColorSchemeA0d);
        C24633Biw c24633Biw = new C24633Biw();
        c24633Biw.A01 = fbUserSession;
        c24633Biw.A04 = c28260DSgA00;
        c24633Biw.A05 = z;
        c24633Biw.A00 = parentFragmentManager;
        c24633Biw.A02 = c45761zkA0D;
        c24633Biw.A03 = migColorSchemeA0d;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0R.A10(c24633Biw);
    }

    public static final void A09(ViewGroup viewGroup, MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment, FbFrameLayout fbFrameLayout) {
        fbFrameLayout.animate().setDuration(500L).alpha(0.0f).withStartAction(new RunnableC28756DgH(viewGroup, msgrQuicksnapComposerFragment)).withEndAction(new RunnableC28629DeE(fbFrameLayout));
    }

    @Override // p000X.InterfaceC44526Ky8
    public void CYw() {
        A0z();
    }

    @Override // p000X.InterfaceC44526Ky8
    public void CYy() {
        C23093Awz c23093AwzA0X = AbstractC22356AkH.A0X(this);
        c23093AwzA0X.A00.D60(C28190DPo.A00);
    }

    @Override // p000X.InterfaceC44526Ky8
    public /* synthetic */ void CZC() {
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-1675700471);
        super.onCreate(bundle);
        FbUserSession fbUserSession = this.A0B;
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A0D);
        C273418w.A0G(this.A0C);
        AbstractC21079A2c.A01(requireContext(), fbUserSession, fbSharedPreferencesA0B);
        if (this.A05 == null) {
            C51641Owo c51641Owo = new C51641Owo();
            this.A05 = c51641Owo;
            c51641Owo.A02 = new C26985Cmn(this);
        }
        C0DX.A08(-719592997, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(1041545603);
        C24750yX.A0G(layoutInflater, 0);
        C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0L)).A00(requireContext());
        this.A01 = c93814aKA00.A01();
        c93814aKA00.A05(1);
        c93814aKA00.A02();
        MsgrQuicksnapSwipeDetectorOverlay msgrQuicksnapSwipeDetectorOverlay = (MsgrQuicksnapSwipeDetectorOverlay) AbstractC22353AkE.A0G(layoutInflater.inflate(C01932._name_removed__res_0x7f1e04f0, viewGroup, false), R.id._name_removed__res_0x7f0b15f6);
        msgrQuicksnapSwipeDetectorOverlay.A00 = this;
        C0K4 c0k4 = this.A0M;
        msgrQuicksnapSwipeDetectorOverlay.setBackgroundColor(AbstractC22352AkD.A0d(c0k4).BHB());
        Dialog dialog = this.mDialog;
        if (dialog != null && (window = dialog.getWindow()) != null) {
            ((C93774aF) C273418w.A0D(this.A0G)).A02(window, AbstractC22352AkD.A0d(c0k4));
        }
        Dialog dialog2 = this.mDialog;
        if (dialog2 != null) {
            dialog2.setOnKeyListener(new DDJ(this, 1));
        }
        C0K4 c0k42 = this.A0O;
        C23087Awt c23087Awt = (C23087Awt) c0k42.getValue();
        if (C273418w.A0B(c23087Awt.A01).Atr(((C29071Hm) C273418w.A0D(c23087Awt.A04)).A00("quicksnap_creation_bottomsheet_nux"), 0) < 1) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            C0X0 c0x0A0C = AbstractC22355AkG.A0C(this);
            MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(c0k4);
            C24750yX.A0G(migColorSchemeA0d, 2);
            C271918d c271918dA00 = C271918d.A00(82757);
            QuicksnapCreationOnboardingNuxBottomSheetFragment quicksnapCreationOnboardingNuxBottomSheetFragment = new QuicksnapCreationOnboardingNuxBottomSheetFragment();
            quicksnapCreationOnboardingNuxBottomSheetFragment.overrideColorScheme = migColorSchemeA0d;
            if (c0x0A0C.A0a("QuicksnapCreationOnboardingNuxBottomSheetFragment") == null) {
                quicksnapCreationOnboardingNuxBottomSheetFragment.A0x(c0x0A0C, "QuicksnapCreationOnboardingNuxBottomSheetFragment");
                D8H.A01(CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.QUICKSNAP_NUX, EnumC26015CNp.QUICKSNAP_NUX, (D8H) c271918dA00.get());
            }
            ((C23087Awt) c0k42.getValue()).A07 = true;
            C23087Awt c23087Awt2 = (C23087Awt) c0k42.getValue();
            C28051Cd c28051CdA00 = ((C29071Hm) C273418w.A0D(c23087Awt2.A04)).A00("quicksnap_creation_bottomsheet_nux");
            C18O.A1H(C273418w.A0A(c23087Awt2.A01), c28051CdA00, C273418w.A0B(c23087Awt2.A01).Atr(c28051CdA00, 0));
        } else {
            C23087Awt c23087Awt3 = (C23087Awt) c0k42.getValue();
            c23087Awt3.A07 = false;
            c23087Awt3.A00();
        }
        A08(msgrQuicksnapSwipeDetectorOverlay, this);
        ((ClippedQuicksnapFrameLayout) msgrQuicksnapSwipeDetectorOverlay.findViewById(R.id._name_removed__res_0x7f0b0ef5)).A01 = Integer.valueOf(AbstractC22352AkD.A0d(c0k4).B7V());
        BetterTextView betterTextView = (BetterTextView) msgrQuicksnapSwipeDetectorOverlay.findViewById(R.id._name_removed__res_0x7f0b0ef1);
        this.A09 = betterTextView;
        if (betterTextView != null) {
            DFH.A02(betterTextView, this, 112);
        }
        this.A07 = (FbFrameLayout) msgrQuicksnapSwipeDetectorOverlay.findViewById(R.id._name_removed__res_0x7f0b0ef2);
        BetterTextView betterTextView2 = (BetterTextView) msgrQuicksnapSwipeDetectorOverlay.findViewById(R.id._name_removed__res_0x7f0b0ef4);
        this.A0A = betterTextView2;
        if (betterTextView2 != null) {
            betterTextView2.setTextColor(-3355444);
        }
        ImageView imageView = (ImageView) msgrQuicksnapSwipeDetectorOverlay.findViewById(R.id._name_removed__res_0x7f0b0eef);
        ImageView imageView2 = (ImageView) msgrQuicksnapSwipeDetectorOverlay.findViewById(R.id._name_removed__res_0x7f0b0ef6);
        C24750yX.A0F(imageView);
        C0M4 c0m4 = this.A0F.A00;
        imageView.setImageResource(((C45761zk) c0m4.get()).A04(EnumC34131dQ.A69));
        DFH.A02(imageView, this, 111);
        C24750yX.A0F(imageView2);
        imageView2.setImageResource(((C45761zk) c0m4.get()).A04(EnumC34131dQ.A6G));
        imageView2.setOnClickListener(new ViewOnClickListenerC54169QxZ(this, 9));
        AbstractC22356AkH.A0X(this).A00.D60(C28191DPp.A00);
        C22411AlB.A0G(this, null, AbstractC22355AkG.A0D(this), 8);
        C0DX.A08(-448325109, iA02);
        return msgrQuicksnapSwipeDetectorOverlay;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1443063664);
        super.onDestroy();
        C27542Cx3 c27542Cx3 = this.A03;
        if (c27542Cx3 != null) {
            c27542Cx3.A00 = false;
        }
        this.A03 = null;
        AbstractC21079A2c.A00();
        C0DX.A08(-2111612636, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-994858260);
        super.onDestroyView();
        C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A0L)).A00(requireContext());
        c93814aKA00.A05(this.A01);
        c93814aKA00.A05(-1);
        RecyclerView recyclerView = this.A02;
        if (recyclerView != null) {
            recyclerView.A19(null);
        }
        this.A09 = null;
        this.A07 = null;
        this.A0A = null;
        this.A02 = null;
        C0DX.A08(1392259357, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1846281326);
        super.onPause();
        C51641Owo c51641Owo = this.A05;
        if (c51641Owo != null) {
            c51641Owo.A1Y();
        }
        C0DX.A08(509536060, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1558749177);
        super.onResume();
        C51641Owo c51641Owo = this.A05;
        if (c51641Owo != null) {
            c51641Owo.A1Z();
        }
        C0DX.A08(353010945, iA02);
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FbUserSession fbUserSession = this.A0B;
        C22595AoE c22595AoEA00 = C22595AoE.A00(this, 25);
        C22595AoE c22595AoEA002 = C22595AoE.A00(this, 26);
        C24750yX.A0G(fbUserSession, 1);
        C23180AyY c23180AyY = new C23180AyY(new C23177AyT());
        c23180AyY.A02 = fbUserSession;
        c23180AyY.A05 = c22595AoEA00;
        c23180AyY.A04 = c22595AoEA002;
        c23180AyY.A00 = -1;
        c23180AyY.A03 = AbstractC165607oQ.A0M();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c23180AyY;
        this.A02 = (RecyclerView) view.findViewById(R.id._name_removed__res_0x7f0b0ef7);
        MsgrQuicksnapCenterLayoutManager msgrQuicksnapCenterLayoutManager = new MsgrQuicksnapCenterLayoutManager(requireContext(), 0, false);
        RecyclerView recyclerView = this.A02;
        if (recyclerView != null) {
            recyclerView.A1G(msgrQuicksnapCenterLayoutManager);
        }
        RecyclerView recyclerView2 = this.A02;
        if (recyclerView2 != null) {
            C23180AyY c23180AyY2 = this.A04;
            if (c23180AyY2 == null) {
                C24750yX.A0O("audienceAdapter");
                throw C0RU.createAndThrow();
            }
            recyclerView2.A19(c23180AyY2);
        }
        C03G c03gA0x = AbstractC22352AkD.A0x();
        AbstractC42681u7.A02(null, null, new C22471AmB(c03gA0x, (InterfaceC09350Kg) null, this, 2), AbstractC22355AkG.A0D(this), 3);
        C51q c51qA0C = this.A08;
        if (c51qA0C == null) {
            c51qA0C = ((C186188pa) C273418w.A0D(this.A0I)).A0C(getActivity());
            this.A08 = c51qA0C;
        }
        if (c51qA0C.BRi(A0Q)) {
            A06(view, this);
        } else {
            ClippedQuicksnapFrameLayout clippedQuicksnapFrameLayout = (ClippedQuicksnapFrameLayout) view.findViewById(R.id._name_removed__res_0x7f0b0ef5);
            LithoView lithoView = new LithoView(getContext(), (AttributeSet) null);
            lithoView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
            clippedQuicksnapFrameLayout.addView(lithoView);
            clippedQuicksnapFrameLayout.A00 = new C27241CrF(view, lithoView, this);
        }
        getParentFragmentManager().A1M(new DG6(this, 14), getViewLifecycleOwner(), "audience_changed_request_key");
        D8H.A01(CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.NA, EnumC26015CNp.QUICKSNAP_CREATION_HOMEBASE, (D8H) C273418w.A0D(this.A0H));
    }
}
