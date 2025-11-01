package p000X;

import android.animation.Animator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.facebook.bloks.messenger.hosting.screenqueries.MSGBloksScreenQueryBottomSheetHostFragment;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.LEu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44969LEu extends C62082rd implements InterfaceC83863v3, InterfaceC48512Bs, EBX, InterfaceC50499OVq {
    public static final String __redex_internal_original_name = "MSGBloksScreenQueryBottomSheetFragment";
    public LER A00;
    public C44971LEw A01;
    public MigColorScheme A02;
    public boolean A03;
    public final C1071251k A05 = C1071251k.A00();
    public final LDL A04 = new LDL();

    /* JADX INFO: Access modifiers changed from: private */
    @Override // p000X.EBX
    /* renamed from: A01, reason: merged with bridge method [inline-methods] */
    public void BxE(C44971LEw c44971LEw) {
        MSGBloksScreenQueryBottomSheetHostFragment mSGBloksScreenQueryBottomSheetHostFragment;
        EnumC34121dP enumC34121dP;
        C24750yX.A0G(c44971LEw, 0);
        Fragment fragment = this.mParentFragment;
        if (!(fragment instanceof MSGBloksScreenQueryBottomSheetHostFragment) || (mSGBloksScreenQueryBottomSheetHostFragment = (MSGBloksScreenQueryBottomSheetHostFragment) fragment) == null) {
            return;
        }
        LER ler = this.A00;
        if (ler != null) {
            C118825ig c118825igAbs = ler.Abs();
            C44970LEv c44970LEv = c44971LEw.A00;
            MigColorScheme migColorScheme = this.A02;
            if (migColorScheme == null) {
                C24750yX.A0O("colorScheme");
                throw C0RU.createAndThrow();
            }
            ViewGroup viewGroup = mSGBloksScreenQueryBottomSheetHostFragment.A00;
            if (viewGroup != null) {
                if (c44970LEv == null || c44970LEv.A03) {
                    viewGroup.removeAllViews();
                    mSGBloksScreenQueryBottomSheetHostFragment.A01 = null;
                } else {
                    LithoView lithoViewA0J = mSGBloksScreenQueryBottomSheetHostFragment.A01;
                    if (lithoViewA0J == null) {
                        lithoViewA0J = ECI.A0J(mSGBloksScreenQueryBottomSheetHostFragment);
                    }
                    C41681s6 c41681s6 = lithoViewA0J.A0A;
                    C24750yX.A0C(c41681s6);
                    C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
                    c93934aXA05.A2T(migColorScheme);
                    c93934aXA05.A2X(c44970LEv.A01);
                    c93934aXA05.A2b(c44970LEv.A02);
                    c93934aXA05.A2Z(false);
                    c93934aXA05.A2a(false);
                    BR1 br1 = c44970LEv.A00;
                    if (br1 == null) {
                        c93934aXA05.A2U(EnumC34121dP.A06);
                    } else {
                        String str = br1.A02;
                        if (C24750yX.areEqual(str, "close")) {
                            enumC34121dP = EnumC34121dP.A03;
                        } else {
                            if (!C24750yX.areEqual(str, "back")) {
                                throw AbstractC10760Rg.A04("Unsupported button type ", str);
                            }
                            enumC34121dP = EnumC34121dP.A02;
                        }
                        c93934aXA05.A2U(enumC34121dP);
                        c93934aXA05.A2V(new DSZ(c44970LEv, c118825igAbs, 0));
                    }
                    AbstractC22355AkG.A1M(lithoViewA0J, c93934aXA05);
                    if (mSGBloksScreenQueryBottomSheetHostFragment.A01 == null) {
                        mSGBloksScreenQueryBottomSheetHostFragment.A01 = lithoViewA0J;
                        viewGroup.addView(lithoViewA0J);
                    }
                }
            }
        }
        Boolean bool = c44971LEw.A02;
        if (bool != null) {
            boolean z = !bool.booleanValue();
            Dialog dialog = mSGBloksScreenQueryBottomSheetHostFragment.mDialog;
            C24750yX.A0K(dialog, AbstractC22351AkC.A00(17));
            ((DialogC36869Hee) dialog).A06().A0O = z;
        }
        Boolean bool2 = c44971LEw.A03;
        if (bool2 != null) {
            mSGBloksScreenQueryBottomSheetHostFragment.A1Z(bool2.booleanValue());
        }
        Boolean bool3 = c44971LEw.A01;
        if (bool3 != null) {
            boolean zBooleanValue = bool3.booleanValue();
            Dialog dialog2 = mSGBloksScreenQueryBottomSheetHostFragment.mDialog;
            C24750yX.A0K(dialog2, AbstractC22351AkC.A00(17));
            dialog2.setCanceledOnTouchOutside(!zBooleanValue);
        }
    }

    public static final boolean A02(C44969LEu c44969LEu, Function0 function0) {
        C40339JAi c40339JAiA01;
        LER ler = c44969LEu.A00;
        if (ler == null || (c40339JAiA01 = C36822Hdq.A01.A01(ler.A01.A07)) == null) {
            return false;
        }
        if (function0 != null) {
            c40339JAiA01.A02(function0);
        }
        c40339JAiA01.A01(ler.Abs());
        c40339JAiA01.A00();
        return true;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1B() {
        super.A1B();
        this.A03 = false;
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        C0X0 childFragmentManager;
        Context contextRequireContext = requireContext();
        Bundle bundleRequireArguments = bundle == null ? requireArguments() : bundle;
        C47653Mly c47653Mly = (C47653Mly) AbstractC272018e.A05(66311);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
        this.A02 = migColorSchemeA0Y;
        if (migColorSchemeA0Y == null) {
            C24750yX.A0O("colorScheme");
            throw C0RU.createAndThrow();
        }
        LD7 ld7A00 = LGQ.A00(this, c47653Mly, migColorSchemeA0Y, null, this.A05, 24);
        try {
            InterfaceC50500OVr interfaceC50500OVr = C48951Ndv.A0B.A01(bundleRequireArguments).A02;
            C24750yX.A0K(interfaceC50500OVr, C18M.A00(1920));
            this.A01 = (C44971LEw) interfaceC50500OVr;
            this.A00 = LER.A07.A01(contextRequireContext, bundleRequireArguments, this, ld7A00);
            new LDJ(bundle, this, this);
        } catch (MLO unused) {
            Fragment fragment = this.mParentFragment;
            if (fragment == null || (childFragmentManager = fragment.getChildFragmentManager()) == null) {
                return;
            }
            childFragmentManager.A0v();
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        Bundle bundle;
        String string;
        C48951Ndv c48951Ndv;
        String str;
        LER ler = this.A00;
        Bundle bundle2 = this.mArguments;
        return (ler == null || (c48951Ndv = ler.A01) == null || (str = c48951Ndv.A05) == null) ? (bundle2 == null || (bundle = bundle2.getBundle("key_screen_container_props_bundle")) == null || (string = bundle.getString("key_analytics_module")) == null) ? "bloks_unknown" : string : str;
    }

    @Override // p000X.InterfaceC48512Bs
    public String B0w() {
        LER ler = this.A00;
        String str = ler != null ? ler.A01.A06 : null;
        if (TextUtils.isEmpty(str)) {
            str = "bloks_unknown_class";
        }
        C24750yX.A0C(str);
        return str;
    }

    @Override // p000X.InterfaceC50499OVq
    public void C33() {
        LER ler = this.A00;
        if (ler != null) {
            ler.A00();
        }
    }

    @Override // p000X.InterfaceC50499OVq
    public void C3y(Integer num) {
        Integer num2;
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        LER ler = this.A00;
        if (iA0E != 1) {
            if (ler == null) {
                return;
            } else {
                num2 = C0RG.A0C;
            }
        } else if (ler == null) {
            return;
        } else {
            num2 = C0RG.A01;
        }
        ler.A02(num2);
    }

    @Override // p000X.EBX
    public void D1i(N04 n04) {
        LER ler = this.A00;
        if (ler != null) {
            ler.A01(n04);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Animator onCreateAnimator(int i, boolean z, int i2) {
        C37006Hgv c37006HgvA01 = C41871Jqr.A00.A01(this, this.A00, z, false);
        if (c37006HgvA01 == null) {
            return null;
        }
        return c37006HgvA01;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        View view;
        int iA02 = C0DX.A02(-1851452530);
        Context contextRequireContext = requireContext();
        LER ler = this.A00;
        if (ler != null) {
            Context context = ler.A00;
            C36768Hcy c36768Hcy = ler.A02;
            C24750yX.A0I(context, c36768Hcy);
            C36783HdD c36783HdD = new C36783HdD(context);
            AbstractC22359AkK.A19(c36783HdD);
            c36768Hcy.A04(c36783HdD);
            i = 1237888727;
            view = c36783HdD;
        } else {
            i = -1886991676;
            view = new View(contextRequireContext);
        }
        C0DX.A08(i, iA02);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(2033783822);
        super.onDestroyView();
        if (!this.A03 && !this.mRemoving) {
            C3y(C0RG.A0C);
        }
        LER ler = this.A00;
        if (ler != null) {
            C36768Hcy.A00(ler.A02);
        }
        C0DX.A08(-1810660915, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        this.A03 = true;
        super.onSaveInstanceState(bundle);
        LER ler = this.A00;
        if (ler != null) {
            ler.A01.A01(bundle, true);
            bundle.putInt("bloks_screen_navigation_state", MaE.A00(ler.A03));
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Lifecycle lifecycle = getLifecycle();
        LDL ldl = this.A04;
        lifecycle.addObserver(ldl);
        this.A05.A05(view.getRootView(), ldl);
        C44971LEw c44971LEw = this.A01;
        if (c44971LEw != null) {
            BxE(c44971LEw);
        }
    }
}
