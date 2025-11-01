package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.MontageAdsVideo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.messaging.montage.viewer.controlsoverlay.MontageViewerControlsContainer;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.traffic.rsys.C0263MC;
import com.facebook.widget.text.BetterTextView;
import com.google.common.base.Absent;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EWA extends C62082rd implements InterfaceC36391HQq, C4Ib {
    public static final String __redex_internal_original_name = "MontageAdViewerPageFragment";
    public int A00;
    public FrameLayout A01;
    public ProgressBar A02;
    public FbUserSession A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C35022GjF A08;
    public C35021GjE A09;
    public C35026GjJ A0A;
    public C35025GjI A0B;
    public C35027GjK A0C;
    public C35030GjN A0D;
    public C35029GjM A0E;
    public C35024GjH A0F;
    public GDI A0G;
    public C34107G5o A0H;
    public C32804FcJ A0I;
    public SingleMontageAd A0J;
    public MontageViewerFragment A0K;
    public FhG A0L;
    public Set A0M;
    public boolean A0N;
    public ViewStub A0O;
    public C0M4 A0P;
    public final Runnable A0a = new H9c(this);
    public final Runnable A0b = new H9d(this);
    public final C273418w A0U = C273318u.A00(609);
    public final C273418w A0Z = C273318u.A00(605);
    public final C273418w A0V = C273318u.A00(610);
    public final C273418w A0R = C273318u.A00(606);
    public final C273418w A0Q = C273318u.A00(607);
    public final C273418w A0W = C273318u.A00(147709);
    public final C273418w A0S = C273318u.A00(608);
    public final C273418w A0X = C273318u.A00(147710);
    public final C273418w A0Y = C273518x.A00(101182);
    public final C273418w A0T = C273318u.A00(16396);

    private final void A01() {
        SingleMontageAd singleMontageAd = this.A0J;
        if (singleMontageAd == null || !A04()) {
            return;
        }
        C0M4 c0m4 = this.A06;
        if (c0m4 == null) {
            C24750yX.A0O("montageAdsImpressionManager");
            throw C0RU.createAndThrow();
        }
        ((GD4) c0m4.get()).A01(singleMontageAd);
    }

    private final void A02() {
        SingleMontageAd singleMontageAd = this.A0J;
        if (singleMontageAd != null) {
            C0M4 c0m4 = this.A06;
            if (c0m4 == null) {
                C24750yX.A0O("montageAdsImpressionManager");
                throw C0RU.createAndThrow();
            }
            ((GD4) c0m4.get()).A02(singleMontageAd);
        }
        Set set = this.A0M;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((HQX) it.next()).BrI();
            }
        }
    }

    public static final void A03(EWA ewa) {
        Set<HQX> set = ewa.A0M;
        if (set != null) {
            for (HQX hqx : set) {
                C34107G5o c34107G5o = ewa.A0H;
                C24750yX.A0F(c34107G5o);
                boolean z = true;
                if (!c34107G5o.A06 && (!c34107G5o.A08 || !c34107G5o.A03 || !c34107G5o.A07 || c34107G5o.A02 || c34107G5o.A0A || c34107G5o.A01 || c34107G5o.A04 || c34107G5o.A05 || c34107G5o.A0B || c34107G5o.A09)) {
                    z = false;
                }
                hqx.CKL(z);
            }
        }
    }

    private final boolean A04() {
        return isResumed() && isVisible() && this.mUserVisibleHint;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        super.A1P(z, z2);
        C34107G5o c34107G5o = this.A0H;
        if (c34107G5o != null) {
            c34107G5o.A08 = A04();
            C34107G5o.A00(c34107G5o);
        }
        if (!z) {
            Set set = this.A0M;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((HQX) it.next()).CG1();
                }
            }
            A02();
            return;
        }
        A01();
        C35026GjJ c35026GjJ = this.A0A;
        if (c35026GjJ != null) {
            FbUserSession fbUserSession = this.A03;
            C24750yX.A0F(fbUserSession);
            c35026GjJ.A00(fbUserSession);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A03 = fbUserSessionA0L;
        C24750yX.A0F(fbUserSessionA0L);
        this.A06 = AbstractC29061Hl.A02(fbUserSessionA0L, 101110);
        FbUserSession fbUserSession = this.A03;
        C24750yX.A0F(fbUserSession);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 101260);
        FbUserSession fbUserSession2 = this.A03;
        C24750yX.A0F(fbUserSession2);
        this.A0P = AbstractC29061Hl.A02(fbUserSession2, 100818);
        this.A04 = C273318u.A00(603);
        this.A05 = C273318u.A00(604);
    }

    public final void A1X() {
        SingleMontageAd singleMontageAd = this.A0J;
        if (singleMontageAd != null) {
            MontageAdsMediaInfo montageAdsMediaInfo = (MontageAdsMediaInfo) AbstractC93744aC.A0g(singleMontageAd.A04, this.A00);
            FrameLayout frameLayout = this.A01;
            if (frameLayout == null) {
                C24750yX.A0O("rootView");
                throw C0RU.createAndThrow();
            }
            frameLayout.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{montageAdsMediaInfo.A02, montageAdsMediaInfo.A00}));
            C0M4 c0m4 = this.A0T.A00;
            ((Handler) c0m4.get()).removeCallbacks(this.A0a);
            ((Handler) c0m4.get()).postDelayed(this.A0b, 500L);
            Set set = this.A0M;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    ((HQX) it.next()).Brn(this, singleMontageAd, this.A00);
                }
            }
            A03(this);
        }
    }

    @Override // p000X.C4Ib
    public boolean ADi(MotionEvent motionEvent) {
        C34107G5o c34107G5o = this.A0H;
        C24750yX.A0F(c34107G5o);
        if (c34107G5o.A01) {
            return false;
        }
        C24750yX.A0F(this.A0H);
        return true;
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxx(Throwable th) {
        String str;
        C24750yX.A0G(th, 0);
        SingleMontageAd singleMontageAd = this.A0J;
        if (singleMontageAd != null) {
            C34107G5o c34107G5o = this.A0H;
            if (c34107G5o != null) {
                c34107G5o.A06 = true;
                C34107G5o.A00(c34107G5o);
            }
            C0M4 c0m4 = this.A0T.A00;
            ((Handler) c0m4.get()).removeCallbacks(this.A0b);
            ((Handler) c0m4.get()).post(this.A0a);
            FrameLayout frameLayout = this.A01;
            if (frameLayout != null) {
                AbstractC165617oR.A11(frameLayout, -16777216);
                ViewStub viewStub = this.A0O;
                if (viewStub != null) {
                    if (viewStub.getParent() != null) {
                        ViewStub viewStub2 = this.A0O;
                        if (viewStub2 != null) {
                            viewStub2.inflate();
                        }
                    }
                    FhG fhG = this.A0L;
                    if (fhG != null) {
                        fhG.A01();
                    }
                    GQH gqh = (GQH) C273418w.A0D(this.A0Y);
                    if (this.A03 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String str2 = singleMontageAd.A08;
                    String message = th.getMessage();
                    C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), C18M.A00(C0263MC.rp_ctm_network_throttling.__CONFIG__));
                    if (c62112rgA0A.isSampled()) {
                        ECF.A1N(c62112rgA0A, str2);
                        c62112rgA0A.A7f("error_message", message);
                        c62112rgA0A.Beo();
                    }
                    C0M4 c0m42 = this.A0P;
                    if (c0m42 != null) {
                        ((C30280EGi) c0m42.get()).A08(singleMontageAd.A0A, th.getMessage());
                        return;
                    }
                    str = "montageViewerLoadTTRCTracker";
                }
                C24750yX.A0O("errorMessageViewStub");
                throw C0RU.createAndThrow();
            }
            str = "rootView";
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC36391HQq
    public void Bxy() {
    }

    @Override // p000X.InterfaceC36391HQq
    public void By1() {
        FhG fhG = this.A0L;
        if (fhG != null) {
            fhG.A06(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0073 A[Catch: all -> 0x009b, TRY_LEAVE, TryCatch #0 {, blocks: (B:50:0x0018, B:52:0x0020, B:54:0x0041, B:55:0x004d, B:56:0x0062, B:58:0x0066, B:59:0x0073, B:61:0x0085, B:64:0x0090), top: B:80:0x0018 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00a3  */
    @Override // p000X.InterfaceC36391HQq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void By2() {
        C0M4 c0m4;
        if (this.A0J == null) {
            c0m4 = this.A0P;
            if (c0m4 != null) {
                C30280EGi c30280EGi = (C30280EGi) c0m4.get();
                SingleMontageAd singleMontageAd = this.A0J;
                c30280EGi.A07(singleMontageAd != null ? singleMontageAd.A0A : null, C0RG.A01);
                FhG fhG = this.A0L;
                if (fhG != null) {
                    fhG.A02();
                    return;
                }
                return;
            }
        } else {
            C0M4 c0m42 = this.A0P;
            if (c0m42 != null) {
                C30280EGi c30280EGi2 = (C30280EGi) c0m42.get();
                SingleMontageAd singleMontageAd2 = this.A0J;
                synchronized (c30280EGi2) {
                    if (singleMontageAd2 != null) {
                        String str = singleMontageAd2.A0A;
                        if (C30280EGi.A02(c30280EGi2, str)) {
                            StringBuilder sbA0k = AnonymousClass001.A0k();
                            sbA0k.append("markerAnnotateMontageAd is called with invalid data ");
                            AbstractC30340EIw.A00(c30280EGi2, sbA0k, AnonymousClass001.A1T(c30280EGi2.A00));
                            sbA0k.append(" Montage Ad Bucket is null ");
                            sbA0k.append(singleMontageAd2 == null);
                            C18960nH.A0F("MontageViewerLoadTTRCTracker", sbA0k.toString());
                        } else {
                            InterfaceC140006gt interfaceC140006gt = c30280EGi2.A00;
                            C24750yX.A0F(interfaceC140006gt);
                            interfaceC140006gt.Bia("ad_id", str);
                            MontageAdsMediaInfo montageAdsMediaInfoA0H = ECH.A0H(singleMontageAd2, 0);
                            C24750yX.A0C(montageAdsMediaInfoA0H);
                            InterfaceC140006gt interfaceC140006gt2 = c30280EGi2.A00;
                            C24750yX.A0F(interfaceC140006gt2);
                            interfaceC140006gt2.Bia("media_id", montageAdsMediaInfoA0H.A06);
                            if (montageAdsMediaInfoA0H.A05 != null) {
                                InterfaceC140006gt interfaceC140006gt3 = c30280EGi2.A00;
                                C24750yX.A0F(interfaceC140006gt3);
                                interfaceC140006gt3.Bia("media_type", "VIDEO");
                            } else if (montageAdsMediaInfoA0H.A04 != null) {
                                InterfaceC140006gt interfaceC140006gt4 = c30280EGi2.A00;
                                C24750yX.A0F(interfaceC140006gt4);
                                interfaceC140006gt4.Bia("media_type", "PHOTO");
                            }
                            InterfaceC140006gt interfaceC140006gt5 = c30280EGi2.A00;
                            C24750yX.A0F(interfaceC140006gt5);
                            interfaceC140006gt5.BiY("card_count", 1);
                            InterfaceC140006gt interfaceC140006gt6 = c30280EGi2.A00;
                            C24750yX.A0F(interfaceC140006gt6);
                            interfaceC140006gt6.BiY("card_index", 0);
                        }
                    }
                }
                c0m4 = this.A0P;
                if (c0m4 != null) {
                }
            }
        }
        C24750yX.A0O("montageViewerLoadTTRCTracker");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC36391HQq
    public void By3() {
        C34107G5o c34107G5o = this.A0H;
        if (c34107G5o != null) {
            c34107G5o.A07 = true;
            C34107G5o.A00(c34107G5o);
        }
        C0M4 c0m4 = this.A0T.A00;
        ((Handler) c0m4.get()).removeCallbacks(this.A0b);
        ((Handler) c0m4.get()).post(this.A0a);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1404420621);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater.cloneInContext(getContext()), viewGroup, C01932._name_removed__res_0x7f1e04c0, false);
        C0DX.A08(-237737194, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C30281EGj c30281EGj;
        EGk eGk;
        int iA02 = C0DX.A02(-1847149481);
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1882);
        MontageViewerFragment montageViewerFragment = this.A0K;
        if (montageViewerFragment != null && (c30281EGj = (C30281EGj) montageViewerFragment.A1O.get()) != null && (eGk = (EGk) c30281EGj.A01(EGk.class)) != null) {
            AbstractC93754aD.A1J(viewA07);
            eGk.A01.remove(viewA07);
        }
        super.onDestroyView();
        C35030GjN c35030GjN = this.A0D;
        if (c35030GjN != null) {
            C35030GjN.A01(c35030GjN);
        }
        C0DX.A08(319290500, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1052842173);
        super.onPause();
        C34107G5o c34107G5o = this.A0H;
        if (c34107G5o != null) {
            c34107G5o.A08 = A04();
            C34107G5o.A00(c34107G5o);
        }
        A02();
        C0DX.A08(-1913219744, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1650434109);
        super.onResume();
        C34107G5o c34107G5o = this.A0H;
        if (c34107G5o != null) {
            c34107G5o.A08 = A04();
            C34107G5o.A00(c34107G5o);
        }
        A01();
        C0DX.A08(547679890, iA02);
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:269:0x04c6  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x04f7  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        FbUserSession fbUserSession;
        C35021GjE c35021GjE;
        Set set;
        C30281EGj c30281EGj;
        EGk eGk;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = (FrameLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0e9c);
        this.A02 = (ProgressBar) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ccc);
        this.A0O = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0cb2);
        View viewA07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b1882);
        MontageViewerFragment montageViewerFragment = this.A0K;
        if (montageViewerFragment != null && (c30281EGj = (C30281EGj) montageViewerFragment.A1O.get()) != null && (eGk = (EGk) c30281EGj.A01(EGk.class)) != null) {
            C24750yX.A0F(viewA07);
            C24750yX.A0G(viewA07, 0);
            eGk.A01.add(viewA07);
        }
        Bundle bundle2 = this.mArguments;
        SingleMontageAd singleMontageAd = bundle2 != null ? (SingleMontageAd) bundle2.getParcelable("single_montage_ad") : null;
        this.A0J = singleMontageAd;
        C33714FuO c33714FuO = new C33714FuO(this);
        C34107G5o c34107G5o = new C34107G5o();
        c34107G5o.A00 = c33714FuO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = c34107G5o;
        if (singleMontageAd != null) {
            this.A0G = new GDI(this, singleMontageAd);
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        this.A0M = hashSetA0x;
        C4MP c4mp = (C4MP) C273418w.A0D(this.A0U);
        Context contextRequireContext = requireContext();
        C0X0 parentFragmentManager = getParentFragmentManager();
        FrameLayout frameLayout = this.A01;
        if (frameLayout != null) {
            C34107G5o c34107G5o2 = this.A0H;
            GDI gdi = this.A0G;
            FhG fhG = this.A0L;
            FbUserSession fbUserSession2 = this.A03;
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            AbstractC272018e.A0F(c4mp);
            try {
                C35028GjL c35028GjL = new C35028GjL();
                c35028GjL.A08 = C271818c.A00(101182);
                c35028GjL.A07 = C271818c.A00(100027);
                c35028GjL.A00 = contextRequireContext;
                c35028GjL.A09 = ECF.A0U(contextRequireContext, 65901);
                c35028GjL.A06 = AbstractC22352AkD.A0J(contextRequireContext, 65696);
                c35028GjL.A05 = AbstractC22352AkD.A0J(contextRequireContext, 101254);
                c35028GjL.A01 = contextRequireContext;
                c35028GjL.A03 = parentFragmentManager;
                c35028GjL.A02 = frameLayout;
                c35028GjL.A0B = c34107G5o2;
                c35028GjL.A0A = gdi;
                c35028GjL.A0D = fhG;
                c35028GjL.A04 = fbUserSession2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                hashSetA0x.add(c35028GjL);
                C0M4 c0m4 = this.A05;
                if (c0m4 == null) {
                    C24750yX.A0O("controlsContainerControllerProvider");
                    throw C0RU.createAndThrow();
                }
                C4MP c4mp2 = (C4MP) c0m4.get();
                Context contextRequireContext2 = requireContext();
                MontageViewerControlsContainer montageViewerControlsContainer = (MontageViewerControlsContainer) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b05b0);
                C34107G5o c34107G5o3 = this.A0H;
                GDI gdi2 = this.A0G;
                FbUserSession fbUserSession3 = this.A03;
                if (fbUserSession3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                AbstractC272018e.A0F(c4mp2);
                AbstractC93764aE.A0k(2, montageViewerControlsContainer, c34107G5o3, gdi2);
                C35022GjF c35022GjF = new C35022GjF();
                c35022GjF.A05 = montageViewerControlsContainer;
                c35022GjF.A02 = c34107G5o3;
                c35022GjF.A01 = gdi2;
                c35022GjF.A00 = fbUserSession3;
                c35022GjF.A04 = (FiJ) AbstractC272018e.A05(101261);
                c35022GjF.A03 = new C40891JWu(fbUserSession3, contextRequireContext2);
                MontageViewerControlsContainer montageViewerControlsContainer2 = c35022GjF.A05;
                montageViewerControlsContainer2.A04 = false;
                montageViewerControlsContainer2.A00(new C30360EJs(c35022GjF, 1));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A08 = c35022GjF;
                Set set2 = this.A0M;
                if (set2 != null) {
                    set2.add(c35022GjF);
                }
                SingleMontageAd singleMontageAd2 = this.A0J;
                if (singleMontageAd2 != null) {
                    if (singleMontageAd2.A04.size() > 1 && (set = this.A0M) != null) {
                        C0M4 c0m42 = this.A04;
                        if (c0m42 == null) {
                            C24750yX.A0O("carouselOptInControllerProvider");
                            throw C0RU.createAndThrow();
                        }
                        C4MP c4mp3 = (C4MP) c0m42.get();
                        Context contextRequireContext3 = requireContext();
                        ViewStub viewStub = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ff2);
                        C34107G5o c34107G5o4 = this.A0H;
                        GDI gdi3 = this.A0G;
                        FbUserSession fbUserSession4 = this.A03;
                        if (fbUserSession4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        AbstractC272018e.A0F(c4mp3);
                        C35023GjG c35023GjG = new C35023GjG();
                        c35023GjG.A04 = C271918d.A00(16396);
                        c35023GjG.A06 = C271818c.A00(101182);
                        c35023GjG.A03 = C271818c.A00(65750);
                        c35023GjG.A05 = AbstractC22352AkD.A0J(contextRequireContext3, 101325);
                        c35023GjG.A00 = contextRequireContext3;
                        viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e04c4);
                        ViewGroup viewGroup = (ViewGroup) viewStub.inflate();
                        c35023GjG.A01 = viewGroup;
                        c35023GjG.A08 = c34107G5o4;
                        c35023GjG.A07 = gdi3;
                        c35023GjG.A02 = fbUserSession4;
                        viewGroup.setOnClickListener(new ViewOnClickListenerC34476Ga6(c35023GjG));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        set.add(c35023GjG);
                    }
                    if (ECH.A0H(singleMontageAd2, 0).A03 != null) {
                        C273418w.A0G(this.A0X);
                        FbUserSession fbUserSession5 = this.A03;
                        if (fbUserSession5 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Context contextRequireContext4 = requireContext();
                        C0X0 parentFragmentManager2 = getParentFragmentManager();
                        FhG fhG2 = this.A0L;
                        C32804FcJ c32804FcJ = new C32804FcJ();
                        c32804FcJ.A02 = fbUserSession5;
                        c32804FcJ.A00 = contextRequireContext4;
                        c32804FcJ.A07 = EGU.A00(c32804FcJ, 5);
                        c32804FcJ.A05 = C273518x.A00(101182);
                        c32804FcJ.A04 = C27791Ba.A00(contextRequireContext4, 65901);
                        c32804FcJ.A03 = C27791Ba.A00(contextRequireContext4, 99535);
                        c32804FcJ.A01 = parentFragmentManager2;
                        c32804FcJ.A06 = fhG2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0I = c32804FcJ;
                        C4MP c4mp4 = (C4MP) C273418w.A0D(this.A0R);
                        FbUserSession fbUserSession6 = this.A03;
                        if (fbUserSession6 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Context contextRequireContext5 = requireContext();
                        ViewStub viewStub2 = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b060e);
                        GDI gdi4 = this.A0G;
                        AbstractC272018e.A0F(c4mp4);
                        C35026GjJ c35026GjJ = new C35026GjJ();
                        c35026GjJ.A02 = (C41644Jl0) C272118f.A01(101259);
                        c35026GjJ.A08 = true;
                        c35026GjJ.A03 = fbUserSession6;
                        c35026GjJ.A01 = contextRequireContext5;
                        c35026GjJ.A05 = (LithoView) viewStub2.inflate();
                        c35026GjJ.A04 = AbstractC22352AkD.A0L(c35026GjJ.A01);
                        c35026GjJ.A06 = gdi4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        this.A0A = c35026GjJ;
                        Set set3 = this.A0M;
                        if (set3 != null) {
                            set3.add(c35026GjJ);
                        }
                    }
                    String str = singleMontageAd2.A09;
                    if (str != null && str.length() != 0) {
                        C4MP c4mp5 = (C4MP) C273418w.A0D(this.A0Q);
                        FbUserSession fbUserSession7 = this.A03;
                        if (fbUserSession7 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Context contextRequireContext6 = requireContext();
                        ViewStub viewStub3 = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03ec);
                        ViewStub viewStub4 = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b01b9);
                        FrameLayout frameLayout2 = this.A01;
                        if (frameLayout2 != null) {
                            C34107G5o c34107G5o5 = this.A0H;
                            GDI gdi5 = this.A0G;
                            AbstractC272018e.A0F(c4mp5);
                            C35025GjI c35025GjI = new C35025GjI();
                            c35025GjI.A0A = (InterfaceC77103i2) C272118f.A01(66287);
                            c35025GjI.A04 = fbUserSession7;
                            c35025GjI.A02 = contextRequireContext6;
                            c35025GjI.A0C = (BetterTextView) viewStub3.inflate();
                            c35025GjI.A0B = (BetterTextView) viewStub4.inflate();
                            c35025GjI.A03 = frameLayout2;
                            c35025GjI.A06 = c34107G5o5;
                            c35025GjI.A05 = gdi5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            this.A0B = c35025GjI;
                            Set set4 = this.A0M;
                            if (set4 != null) {
                                set4.add(c35025GjI);
                            }
                        }
                    }
                    if (ECH.A0H(singleMontageAd2, 0).A05 != null) {
                        MontageViewerFragment montageViewerFragment2 = this.A0K;
                        C24750yX.A0F(montageViewerFragment2);
                        EGk eGk2 = (EGk) ((C30281EGj) montageViewerFragment2.A1O.get()).A01(EGk.class);
                        SingleMontageAd singleMontageAd3 = this.A0J;
                        Context context = getContext();
                        ViewStub viewStub5 = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b097e);
                        C24750yX.A0F(viewStub5);
                        MontageProgressIndicatorView montageProgressIndicatorView = (MontageProgressIndicatorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b122e);
                        C24750yX.A0F(montageProgressIndicatorView);
                        FbUserSession fbUserSession8 = this.A03;
                        C24750yX.A0F(fbUserSession8);
                        C35030GjN c35030GjN = new C35030GjN();
                        c35030GjN.A0C = Absent.INSTANCE;
                        c35030GjN.A0B = new EIX(c35030GjN, 0);
                        c35030GjN.A02 = context;
                        c35030GjN.A09 = this;
                        c35030GjN.A05 = (LithoView) viewStub5.inflate();
                        c35030GjN.A0A = montageProgressIndicatorView;
                        c35030GjN.A08 = eGk2;
                        c35030GjN.A03 = (Handler) AbstractC272018e.A05(16396);
                        c35030GjN.A04 = fbUserSession8;
                        c35030GjN.A0D = new H9a(c35030GjN);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0D = c35030GjN;
                        Set set5 = this.A0M;
                        if (set5 != null) {
                            set5.add(c35030GjN);
                        }
                        if (singleMontageAd3 != null) {
                            MontageAdsVideo montageAdsVideo = ECH.A0H(singleMontageAd3, 0).A05;
                            C24750yX.A0F(montageAdsVideo);
                            if (montageAdsVideo.A00 >= 16000) {
                                C0M4 c0m43 = this.A07;
                                if (c0m43 == null) {
                                    C24750yX.A0O("montageAdsLongVideoOptInStore");
                                    throw C0RU.createAndThrow();
                                }
                                if (!((C33717FuR) c0m43.get()).A00.contains(singleMontageAd3.A0A)) {
                                    C273418w.A0G(this.A0W);
                                    Context contextRequireContext7 = requireContext();
                                    FbUserSession fbUserSession9 = this.A03;
                                    if (fbUserSession9 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    View viewA072 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0ff2);
                                    C24750yX.A0K(viewA072, C18M.A00(4));
                                    ViewStub viewStub6 = (ViewStub) viewA072;
                                    C34107G5o c34107G5o6 = this.A0H;
                                    C24750yX.A0F(c34107G5o6);
                                    C35030GjN c35030GjN2 = this.A0D;
                                    C24750yX.A0F(c35030GjN2);
                                    C35024GjH c35024GjH = new C35024GjH();
                                    c35024GjH.A05 = C271818c.A00(101182);
                                    c35024GjH.A00 = contextRequireContext7;
                                    c35024GjH.A02 = fbUserSession9;
                                    viewStub6.setLayoutResource(C01932._name_removed__res_0x7f1e04c8);
                                    c35024GjH.A01 = (ViewGroup) viewStub6.inflate();
                                    c35024GjH.A07 = c34107G5o6;
                                    c35024GjH.A06 = c35030GjN2;
                                    c35024GjH.A04 = AbstractC22352AkD.A0J(contextRequireContext7, 101325);
                                    c35024GjH.A03 = AbstractC22352AkD.A0J(contextRequireContext7, 16396);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    this.A0F = c35024GjH;
                                    c35021GjE = c35024GjH;
                                }
                            }
                        }
                        if ((str == null && str.length() != 0) || ECH.A0H(singleMontageAd2, 0).A03 != null) {
                            C4MP c4mp6 = (C4MP) C273418w.A0D(this.A0S);
                            fbUserSession = this.A03;
                            if (fbUserSession == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Context contextRequireContext8 = requireContext();
                            ViewStub viewStub7 = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b08d9);
                            C34107G5o c34107G5o7 = this.A0H;
                            AbstractC272018e.A0F(c4mp6);
                            C35027GjK c35027GjK = new C35027GjK();
                            c35027GjK.A03 = fbUserSession;
                            c35027GjK.A01 = contextRequireContext8;
                            c35027GjK.A02 = viewStub7.inflate();
                            c35027GjK.A04 = c34107G5o7;
                            c35027GjK.A00 = contextRequireContext8.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            this.A0C = c35027GjK;
                            Set set6 = this.A0M;
                            if (set6 != null) {
                                set6.add(c35027GjK);
                            }
                        }
                        C34107G5o c34107G5o8 = this.A0H;
                        if (c34107G5o8 != null) {
                            c34107G5o8.A03 = true;
                            C34107G5o.A00(c34107G5o8);
                        }
                    } else {
                        C4MP c4mp7 = (C4MP) C273418w.A0D(this.A0V);
                        FbUserSession fbUserSession10 = this.A03;
                        if (fbUserSession10 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Context contextRequireContext9 = requireContext();
                        ViewStub viewStub8 = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0a28);
                        AbstractC272018e.A0F(c4mp7);
                        C35029GjM c35029GjM = new C35029GjM();
                        c35029GjM.A02 = fbUserSession10;
                        c35029GjM.A01 = contextRequireContext9;
                        c35029GjM.A05 = this;
                        c35029GjM.A03 = (ImageViewWithAspectRatio) viewStub8.inflate();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        this.A0E = c35029GjM;
                        Set set7 = this.A0M;
                        if (set7 != null) {
                            set7.add(c35029GjM);
                        }
                        C4MP c4mp8 = (C4MP) C273418w.A0D(this.A0Z);
                        MontageProgressIndicatorView montageProgressIndicatorView2 = (MontageProgressIndicatorView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b122e);
                        GDI gdi6 = this.A0G;
                        FbUserSession fbUserSession11 = this.A03;
                        if (fbUserSession11 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        AbstractC272018e.A0F(c4mp8);
                        C35021GjE c35021GjE2 = new C35021GjE();
                        c35021GjE2.A00 = 1;
                        c35021GjE2.A03 = montageProgressIndicatorView2;
                        c35021GjE2.A01 = gdi6;
                        C1C7.A04(fbUserSession11, 163997);
                        MontageProgressIndicatorView montageProgressIndicatorView3 = c35021GjE2.A03;
                        montageProgressIndicatorView3.A06(C1Vd.A00(AbstractC33568Frm.A00, C1CO.A08(), 6000));
                        montageProgressIndicatorView3.A04 = new C28151DOb(c35021GjE2, 1);
                        AbstractC272018e.A0D();
                        this.A09 = c35021GjE2;
                        c35021GjE = c35021GjE2;
                    }
                    Set set8 = this.A0M;
                    if (set8 != null) {
                        set8.add(c35021GjE);
                    }
                    if (str == null) {
                        C4MP c4mp62 = (C4MP) C273418w.A0D(this.A0S);
                        fbUserSession = this.A03;
                        if (fbUserSession == null) {
                        }
                    } else {
                        C4MP c4mp622 = (C4MP) C273418w.A0D(this.A0S);
                        fbUserSession = this.A03;
                        if (fbUserSession == null) {
                        }
                    }
                }
                A1X();
                return;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        C24750yX.A0O("rootView");
        throw C0RU.createAndThrow();
    }
}
