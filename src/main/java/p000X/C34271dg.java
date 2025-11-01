package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.params.MessageDeepLinkInfo;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.compat.fbrelativelayout.FbRelativeLayout;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.widget.CustomLinearLayout;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.composer.send.metadata.GenAIPromptContextMetadata;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.1dg */
/* loaded from: classes2.dex */
public final class C34271dg extends C62082rd implements HRL {
    public static final String __redex_internal_original_name = "M4SearchHostFragment";
    public Context A01;
    public FbUserSession A02;
    public LithoView A03;
    public C5TV A04;
    public FiN A05;
    public C30229EEa A06;
    public C34104G5l A07;
    public C30599EVn A08;
    public C64492w3 A09;
    public C69603Gm A0A;
    public C43961wV A0B;
    public boolean A0E;
    public boolean A0F;
    public final C0M4 A0J = C271818c.A00(65687);
    public final C0M4 A0H = C271818c.A00(99240);
    public final C0M4 A0K = C271818c.A00(66943);
    public long A00 = 0;
    public final C3JA A0Q = new C3JA(this);
    public final HQ7 A0L = new Go4(this);
    public final G8T A0M = new G8T(this);
    public final C4GZ A0R = new C3SM(this, 1);
    public final C69563Gi A0N = new C69563Gi(this);
    public C69573Gj A0D = new C69573Gj(this);
    public final C0M4 A0I = C271818c.A00(66086);
    public final C0M4 A0O = C271818c.A00(67762);
    public final C0M4 A0G = new C271918d(this, 83248);
    public final C0M4 A0P = C271818c.A00(16436);
    public String A0C = C3E7.A00(C0RG.A0C);

    public static C5TV A01(C34271dg c34271dg) {
        C5TV c5tv = c34271dg.A04;
        if (c5tv != null) {
            return c5tv;
        }
        FbUserSession fbUserSession = c34271dg.A02;
        Preconditions.checkNotNull(fbUserSession);
        C5TV c5tv2 = (C5TV) C1C7.A04(fbUserSession, 49281);
        c34271dg.A04 = c5tv2;
        return c5tv2;
    }

    private void A02() {
        C30229EEa c30229EEa = this.A06;
        if (c30229EEa == null || this.A0B == null) {
            return;
        }
        c30229EEa.A1B.A00 = this.A0L;
        c30229EEa.A0H = this.A0M;
        c30229EEa.A0G = new G8S(this);
        AbstractC272018e.A05(98597);
        C43961wV c43961wV = this.A0B;
        C69573Gj c69573Gj = this.A0D;
        FbUserSession fbUserSession = this.A02;
        Preconditions.checkNotNull(fbUserSession);
        Context contextRequireContext = requireContext();
        C18P.A1J(c43961wV, fbUserSession);
        final C64492w3 c64492w3 = new C64492w3();
        InterfaceC44610KzU interfaceC44610KzU = new InterfaceC44610KzU() { // from class: X.2wK
            public final C34631eO A00 = new C34631eO(2000);

            @Override // p000X.InterfaceC44610KzU
            public void Bqn() {
                C30229EEa c30229EEa2;
                C64492w3 c64492w32 = c64492w3;
                C69573Gj c69573Gj2 = (C69573Gj) c64492w32.A0I.get();
                if (c69573Gj2 != null && (c30229EEa2 = c69573Gj2.A00.A06) != null) {
                    c30229EEa2.A0K = null;
                }
                C64492w3.A06(c64492w32, true);
            }

            @Override // p000X.InterfaceC44610KzU
            public void C6T(View view, boolean z) {
                C24750yX.A0G(view, 0);
                C64492w3 c64492w32 = c64492w3;
                if (c64492w32.A0G.A06()) {
                    if (c64492w32.A0I.get() != null && z) {
                        c64492w32.A02.showSoftInput(view, 0);
                        return;
                    }
                    C64492w3.A02(c64492w32);
                    if (!C18N.A1X(C41321rL.A01(c64492w32.A0F), 36324149036406023L) || view.hasFocus()) {
                        return;
                    }
                    C64492w3.A06(c64492w32, true);
                }
            }

            @Override // p000X.InterfaceC44610KzU
            public boolean C7U(EnumC28021Bz enumC28021Bz, String str, long j) {
                C30229EEa c30229EEa2;
                C30229EEa c30229EEa3;
                Fragment fragment;
                C30229EEa c30229EEa4;
                if (this.A00.A00()) {
                    return false;
                }
                C64492w3 c64492w32 = c64492w3;
                ((C2JA) C272118f.A01(68515)).A00();
                FbUserSession fbUserSession2 = c64492w32.A03;
                Context context = c64492w32.A01;
                C5TV c5tv = (C5TV) AbstractC29061Hl.A04(context, fbUserSession2, 49281);
                int iOrdinal = enumC28021Bz.ordinal();
                c5tv.A0J(iOrdinal != 103 ? iOrdinal != 104 ? (iOrdinal == 93 || iOrdinal == 97 || iOrdinal == 99) ? FLC.A08 : null : FLC.A02 : FLC.A03, Long.valueOf(j));
                WeakReference weakReference = c64492w32.A0I;
                C69573Gj c69573Gj2 = (C69573Gj) weakReference.get();
                if (c69573Gj2 != null && (c30229EEa4 = c69573Gj2.A00.A06) != null) {
                    C30229EEa.A0P(c30229EEa4, c30229EEa4.A0f, false);
                }
                ((C9Xo) C272118f.A01(69236)).A09();
                C64492w3.A02(c64492w32);
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G == null) {
                    return false;
                }
                C69573Gj c69573Gj3 = (C69573Gj) weakReference.get();
                OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = null;
                if (c69573Gj3 == null || (c30229EEa2 = c69573Gj3.A00.A06) == null || c30229EEa2.mParentFragment == null) {
                    return false;
                }
                if (str == null || !c64492w32.A0F.A0B(fbUserSession2)) {
                    onThreadOpenSendMessageParamsMetadata = new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, null, str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                } else {
                    C3E8.A00(context, fbUserSession2, enumC28021Bz, null, str);
                }
                C69573Gj c69573Gj4 = (C69573Gj) weakReference.get();
                if (c69573Gj4 == null || (c30229EEa3 = c69573Gj4.A00.A06) == null || (fragment = c30229EEa3.mParentFragment) == null) {
                    return true;
                }
                c22367AkTA0G.A0E(context, fragment.getParentFragmentManager(), onThreadOpenSendMessageParamsMetadata, enumC28021Bz.toString(), AnonymousClass001.A1S(str));
                return true;
            }

            @Override // p000X.InterfaceC44610KzU
            public void C7V() {
                C64492w3 c64492w32 = c64492w3;
                ((C5TV) AbstractC29061Hl.A04(c64492w32.A01, c64492w32.A03, 49281)).A0I(FLC.A09);
            }

            @Override // p000X.InterfaceC44610KzU
            public void C7W(long j) {
                C69573Gj c69573Gj2;
                C0X0 childFragmentManager;
                if (this.A00.A00()) {
                    return;
                }
                C64492w3 c64492w32 = c64492w3;
                FbUserSession fbUserSession2 = c64492w32.A03;
                Context context = c64492w32.A01;
                ((C5TV) AbstractC29061Hl.A04(context, fbUserSession2, 49281)).A0J(FLC.A09, Long.valueOf(j));
                C22367AkT c22367AkTA0G = C18O.A0G();
                if (c22367AkTA0G == null || (c69573Gj2 = (C69573Gj) c64492w32.A0I.get()) == null || (childFragmentManager = c69573Gj2.A00.getChildFragmentManager()) == null) {
                    return;
                }
                c22367AkTA0G.A0D(context, childFragmentManager, null, EnumC25905CJd.A03, null, EnumC28021Bz.A28.toString(), null, false);
            }

            @Override // p000X.InterfaceC44610KzU
            public void CFO(FLC flc) {
                C24750yX.A0G(flc, 0);
                C64492w3 c64492w32 = c64492w3;
                ((C5TV) AbstractC29061Hl.A04(c64492w32.A01, c64492w32.A03, 49281)).A0I(flc);
            }

            @Override // p000X.InterfaceC44610KzU
            public boolean CNc() {
                C64492w3.A02(c64492w3);
                return false;
            }

            @Override // p000X.InterfaceC44610KzU
            public void CSC(String str) {
                C24750yX.A0G(str, 0);
                int length = str.length();
                if (length > 0) {
                    C64492w3 c64492w32 = c64492w3;
                    ((C5TV) AbstractC29061Hl.A04(c64492w32.A01, c64492w32.A03, 49281)).A0J(FLC.A0A, C18N.A0l(length));
                }
            }

            @Override // p000X.InterfaceC44610KzU
            public void CSQ(String str) throws Resources.NotFoundException {
                C24750yX.A0G(str, 0);
                C64492w3.A05(c64492w3, str, true);
            }

            @Override // p000X.InterfaceC44610KzU
            public void CZJ(String str) throws Resources.NotFoundException {
                C64492w3 c64492w32 = c64492w3;
                c64492w32.A0D.A09 = str;
                c64492w32.A0M = str.length() > 1;
                Context context = c64492w32.A01;
                C24750yX.A0G(context, 1);
                C35333GqF c35333GqF = (C35333GqF) C28231Dh.A01(context, 98584);
                c35333GqF.A01 = c64492w32.A03;
                c35333GqF.A02 = false;
                C64492w3.A05(c64492w32, str, false);
            }
        };
        c64492w3.A0C = interfaceC44610KzU;
        c64492w3.A02 = (InputMethodManager) C28231Dh.A01(contextRequireContext, 131209);
        c64492w3.A09 = C273318u.A01(contextRequireContext, 67794);
        c64492w3.A04 = (C40371pX) C272118f.A01(131187);
        c64492w3.A05 = C18P.A0P();
        c64492w3.A0G = c43961wV;
        c64492w3.A0I = new WeakReference(c69573Gj);
        c64492w3.A0F = (C41321rL) C272118f.A01(66086);
        TriState triState = TriState.UNSET;
        c64492w3.A07 = triState;
        c64492w3.A06 = triState;
        c64492w3.A0E = FN5.A04;
        View viewA02 = c43961wV.A02();
        if (viewA02 instanceof ViewStub) {
            ViewStub viewStub = (ViewStub) viewA02;
            viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e05b4);
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(viewStub.getContext(), C01942._name_removed__res_0x7f1f0367);
            LayoutInflater layoutInflater = viewStub.getLayoutInflater();
            if (layoutInflater == null) {
                throw AnonymousClass001.A0O();
            }
            viewStub.setLayoutInflater(layoutInflater.cloneInContext(contextThemeWrapper));
        }
        HTL htl = (HTL) AbstractC272018e.A08(contextRequireContext, null, 718);
        c64492w3.A08 = htl;
        c64492w3.A0D = htl.A0v(contextRequireContext, fbUserSession, interfaceC44610KzU, C2B8.A0S, c43961wV);
        c64492w3.A03 = fbUserSession;
        c64492w3.A01 = contextRequireContext;
        c64492w3.A0A = (C3IL) AbstractC272018e.A08(contextRequireContext, null, 98601);
        C84473wG c84473wG = (C84473wG) C272118f.A01(67790);
        c64492w3.A0B = c84473wG;
        c84473wG.A00 = new C69583Gk(c64492w3);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c64492w3;
        c30229EEa.A0L = c64492w3;
        c30229EEa.A0F = new C35237Gnw(this, 0);
        ((C40461pg) C272118f.A01(65982)).A01(this, this.A0R);
    }

    public static void A03(ViewGroup viewGroup, View view, int i) {
        view.setId(i);
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewGroup.addView(view);
    }

    public static void A04(C34271dg c34271dg) {
        C43961wV c43961wV = c34271dg.A0B;
        if (c43961wV == null || !c43961wV.A05()) {
            return;
        }
        c43961wV.A01().setImportantForAccessibility(1);
        c34271dg.A0B.A01().performAccessibilityAction(64, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C34271dg c34271dg, ThreadViewParams threadViewParams) {
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata;
        ThreadKey threadKey = threadViewParams.A08;
        Context context = c34271dg.getContext();
        if (threadKey == null || c34271dg.A0A == null || context == null) {
            return false;
        }
        C0M4 c0m4 = c34271dg.A0I;
        if (((C41321rL) c0m4.get()).A09() && Objects.equal(Long.valueOf(threadKey.A0w()), ((C41321rL) c0m4.get()).A02(c34271dg.A02))) {
            String str = threadViewParams.A0P;
            EnumC28021Bz enumC28021Bz = threadViewParams.A0E;
            MessageDeepLinkInfo messageDeepLinkInfo = threadViewParams.A0A;
            String str2 = threadViewParams.A0I;
            String str3 = threadViewParams.A0J;
            String str4 = threadViewParams.A0K;
            String str5 = threadViewParams.A0M;
            String str6 = threadViewParams.A0L;
            String str7 = threadViewParams.A0N;
            String str8 = threadViewParams.A0O;
            List list = threadViewParams.A0U;
            List list2 = threadViewParams.A0T;
            C22367AkT c22367AkTA0G = C18O.A0G();
            if (c22367AkTA0G != null) {
                if (messageDeepLinkInfo != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C4GG it = messageDeepLinkInfo.A00().iterator();
                    while (it.hasNext()) {
                        C18Q.A0Z(arrayListA0t, it);
                    }
                    C0X0 c0x0 = c34271dg.mFragmentManager;
                    String string = enumC28021Bz.toString();
                    String str9 = messageDeepLinkInfo.A04;
                    C24750yX.A0H(c0x0, 1, string);
                    C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                    AbstractC27674Czj.A00(null, null, null, EnumC25905CJd.A02, null, null, string, str9, null, arrayListA0t, true).A0x(c0x0, AbstractC22351AkC.A00(250));
                } else if (str != null) {
                    C41321rL c41321rL = (C41321rL) c0m4.get();
                    FbUserSession fbUserSession = c34271dg.A02;
                    AnonymousClass066.A00(fbUserSession);
                    if (c41321rL.A0B(fbUserSession)) {
                        FbUserSession fbUserSession2 = c34271dg.A02;
                        AnonymousClass066.A00(fbUserSession2);
                        C3E8.A00(context, fbUserSession2, enumC28021Bz, new GenAIPromptContextMetadata(null, null, null, str3, str2, str4, str5, str6, str7, str8, list, list2), str);
                        onThreadOpenSendMessageParamsMetadata = null;
                    } else {
                        onThreadOpenSendMessageParamsMetadata = new OnThreadOpenSendMessageParamsMetadata(null, null, null, null, null, str, null, null, null, null, null, str2, str3, str4, str5, str6, str7, str8, null, null, list, list2);
                    }
                    c22367AkTA0G.A0E(context, c34271dg.mFragmentManager, onThreadOpenSendMessageParamsMetadata, enumC28021Bz.toString(), !AbstractC29281Ij.A0A(str));
                }
                A01(c34271dg).A06();
                return true;
            }
        }
        c34271dg.A0A.A00.Cg8(threadViewParams);
        return true;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A17() {
        super.A17();
        C30229EEa c30229EEa = this.A06;
        if (c30229EEa != null) {
            c30229EEa.A0F = null;
            c30229EEa.A0H = null;
            c30229EEa.A0G = null;
            c30229EEa.A1B.A00 = null;
            c30229EEa.A0I = null;
        }
        C30599EVn c30599EVn = this.A08;
        if (c30599EVn != null) {
            c30599EVn.A06 = null;
            c30599EVn.A07 = null;
        }
        this.A0D = null;
        this.A09 = null;
        if (this.A03 != null) {
            this.A0G.get();
            LithoView lithoView = this.A03;
            C24750yX.A0G(lithoView, 0);
            lithoView.A11(null);
            this.A03 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0034  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        boolean z;
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A0C = bundle2.getString("entry_point", C3E7.A00(C0RG.A0C));
        }
        this.A02 = C18O.A0C().A05(this);
        this.A05 = (FiN) AbstractC272018e.A05(99277);
        boolean z2 = false;
        if (bundle != null) {
            z = bundle.getBoolean("has_opened_search");
        }
        this.A0E = z;
        if (bundle != null && bundle.getBoolean("is_reopen")) {
            z2 = true;
        }
        this.A0F = z2;
        this.A01 = requireContext();
        AbstractC35081fI.A00(this, new C62212rr(this, 2));
        setRetainInstance(true);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C30229EEa c30229EEa;
        super.onAttachFragment(fragment);
        if (fragment instanceof C30229EEa) {
            this.A06 = (C30229EEa) fragment;
            A02();
            return;
        }
        if (fragment instanceof C30599EVn) {
            C30599EVn c30599EVn = (C30599EVn) fragment;
            this.A08 = c30599EVn;
            Preconditions.checkNotNull(c30599EVn);
            C30599EVn c30599EVn2 = this.A08;
            c30599EVn2.A0K.A00 = this.A0L;
            c30599EVn2.A07 = this.A0M;
            c30599EVn2.A08 = this.A0N;
            c30599EVn2.A06 = new C35237Gnw(this, 1);
            return;
        }
        if (fragment instanceof EVm) {
            ((EVm) fragment).A00 = this.A0Q;
        } else {
            if (!(fragment instanceof EVj) || (c30229EEa = this.A06) == null) {
                return;
            }
            EVj eVj = (EVj) fragment;
            eVj.A0A = c30229EEa.A0I;
            eVj.A0E = new C63972v5(this, 2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        int iA02 = C0DX.A02(982167066);
        Context context = layoutInflater.getContext();
        ViewStub viewStub = new ViewStub(context, (AttributeSet) null);
        viewStub.setLayoutInflater(layoutInflater);
        C43961wV c43961wV = new C43961wV();
        c43961wV.A01 = viewStub;
        this.A0B = c43961wV;
        this.A0O.get();
        FbUserSession fbUserSession = this.A02;
        AnonymousClass066.A00(fbUserSession);
        C24750yX.A0G(fbUserSession, 0);
        if (C24750yX.areEqual(C34781ei.A04(fbUserSession), C5On.A00)) {
            z = C18N.A1X(C1CO.A08(), 36321052371600498L);
        }
        if (z) {
            this.A03 = new LithoView(context, (AttributeSet) null);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
            layoutParams.addRule(12);
            LithoView lithoView = this.A03;
            Preconditions.checkNotNull(lithoView);
            lithoView.setLayoutParams(layoutParams);
            CTZ ctz = (CTZ) this.A0G.get();
            FbUserSession fbUserSession2 = this.A02;
            AnonymousClass066.A00(fbUserSession2);
            Object objA08 = AbstractC272018e.A08(requireContext(), null, 66203);
            final LithoView lithoView2 = this.A03;
            Preconditions.checkNotNull(lithoView2);
            C24750yX.A0G(fbUserSession2, 0);
            C18P.A1I(context, objA08);
            C24750yX.A0G(lithoView2, 3);
            Runnable runnable = new Runnable() { // from class: X.3Wm
                public static final String __redex_internal_original_name = "AiSearchNuxUtil$maybeShowAiSearchNux$hideRunnable$1";

                @Override // java.lang.Runnable
                public final void run() {
                    lithoView2.A11(null);
                }
            };
            C143036mS c143036mS = (C143036mS) C273418w.A0D(ctz.A02);
            CKV ckv = CKV.A09;
            AbstractC42681u7.A02(null, null, new C22715AqH(new C22419AlJ(31, ctz, context, objA08, fbUserSession2, lithoView2), fbUserSession2, context, c143036mS, ckv, (InterfaceC09350Kg) null, 7, 42), (C4D0) c143036mS.A07.getValue(), 3);
            lithoView2.postDelayed(runnable, 7000L);
        }
        FbFrameLayout fbFrameLayout = new FbFrameLayout(context);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(context);
        customLinearLayout.setOrientation(1);
        customLinearLayout.addView(this.A0B.A02());
        A03(customLinearLayout, new FbFrameLayout(context), R.id._name_removed__res_0x7f0b13d4);
        fbFrameLayout.addView(customLinearLayout);
        A03(fbFrameLayout, new FbFrameLayout(context), R.id._name_removed__res_0x7f0b0968);
        A03(fbFrameLayout, new FbFrameLayout(context), R.id._name_removed__res_0x7f0b0742);
        A03(fbFrameLayout, new FbFrameLayout(context), R.id._name_removed__res_0x7f0b03e4);
        FbFrameLayout fbFrameLayout2 = new FbFrameLayout(context);
        FbRelativeLayout fbRelativeLayout = new FbRelativeLayout(context);
        fbRelativeLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        LithoView lithoView3 = this.A03;
        if (lithoView3 != null) {
            fbRelativeLayout.addView(lithoView3);
        }
        fbFrameLayout2.addView(fbRelativeLayout);
        fbFrameLayout.addView(fbFrameLayout2);
        C0DX.A08(-193160368, iA02);
        return fbFrameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1943697532);
        super.onDestroyView();
        C0DX.A08(-1943761592, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        C30229EEa c30229EEa;
        int iA02 = C0DX.A02(-948783415);
        super.onPause();
        C64492w3 c64492w3 = this.A09;
        if (c64492w3 != null) {
            c64492w3.A0L = false;
            C64492w3.A03(c64492w3);
            C69573Gj c69573Gj = (C69573Gj) c64492w3.A0I.get();
            if (c69573Gj != null && !c64492w3.A0K && (c30229EEa = c69573Gj.A00.A06) != null) {
                C5TV c5tv = c30229EEa.A0A;
                if (c5tv == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (c5tv.A0Q()) {
                    c5tv.A06();
                }
            }
        }
        C43961wV c43961wV = this.A0B;
        if (c43961wV != null && c43961wV.A05()) {
            c43961wV.A01().setImportantForAccessibility(4);
        }
        C0DX.A08(57489687, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws Throwable {
        int iA02 = C0DX.A02(1706354522);
        super.onResume();
        A04(this);
        C64492w3 c64492w3 = this.A09;
        if (c64492w3 != null) {
            c64492w3.A0L = true;
            C64492w3.A04(c64492w3);
        }
        C0DX.A08(-1866007604, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        C64492w3 c64492w3 = this.A09;
        if (c64492w3 != null) {
            C24750yX.A0G(bundle, 0);
            bundle.putLong("search_pt", c64492w3.A00);
            bundle.putCharSequence("search_request", c64492w3.A0H);
            bundle.putSerializable("search_last_open", TriState.valueOf(AnonymousClass001.A1S(c64492w3.A0I.get())));
            bundle.putSerializable("is_search_fragment_open", c64492w3.A06);
        }
        bundle.putBoolean("has_opened_search", this.A0E);
        bundle.putBoolean("is_reopen", this.A0F);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() throws Throwable {
        int iA02 = C0DX.A02(687137628);
        super.onStart();
        if (!this.A0E) {
            C64492w3 c64492w3 = this.A09;
            if (c64492w3 != null) {
                c64492w3.A08(this.A0F, false);
            }
            C0M4 c0m4 = this.A0J;
            this.A00 = ((UserFlowLogger) c0m4.get()).generateNewFlowId(60502402);
            C18O.A1I((UserFlowLogger) c0m4.get(), "m4_search_host_fragment", this.A00, true);
            this.A0E = true;
            this.A0F = true;
            C18N.A14(this.A0P).execute(new RunnableC35991HAl(this));
        }
        C0DX.A08(86115323, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(689399214);
        super.onStop();
        ((UserFlowLogger) this.A0J.get()).flowEndCancel(this.A00, CancelReason.USER_CANCELLED);
        C0DX.A08(2005567152, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (getChildFragmentManager().A0X(R.id._name_removed__res_0x7f0b13d4) == null) {
            C0A7 c0a7 = new C0A7(getChildFragmentManager());
            String str = this.A0C;
            C24750yX.A0G(str, 0);
            C30229EEa c30229EEa = new C30229EEa();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("entry_point", str);
            c30229EEa.setArguments(bundleA0G);
            c0a7.A0S(c30229EEa, "tabbed_search_fragment_tag", R.id._name_removed__res_0x7f0b13d4);
            c0a7.A06();
        }
        View view2 = this.mView;
        if (view2 != null) {
            C18P.A11(view2, C18P.A0T(requireContext()));
        }
        A02();
        C64492w3 c64492w3 = this.A09;
        if (c64492w3 == null || bundle == null) {
            return;
        }
        c64492w3.A00 = bundle.getLong("search_pt");
        c64492w3.A0H = bundle.getCharSequence("search_request");
        TriState triState = (TriState) bundle.getSerializable("search_last_open");
        if (triState == null) {
            triState = TriState.UNSET;
        }
        c64492w3.A07 = triState;
        TriState triState2 = (TriState) bundle.getSerializable("is_search_fragment_open");
        if (triState2 == null) {
            triState2 = TriState.UNSET;
        }
        c64492w3.A06 = triState2;
    }
}
