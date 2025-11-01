package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.inbox2.activenow.model.Entity;
import com.facebook.messaging.inbox2.activenow.model.GroupPresenceInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.presence.api.model.Note;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVe extends C62082rd {
    public static final String __redex_internal_original_name = "ActiveNowFragment";
    public View A00;
    public FbUserSession A01;
    public LithoView A02;
    public InterfaceC78153k7 A03;
    public GL5 A05;
    public C32635FSj A06;
    public C145666r4 A07;
    public AbstractC30342EIz A08;
    public C43961wV A0A;
    public boolean A0C;
    public boolean A0D;
    public Context A0E;
    public final C27449CvI A0K = new C27449CvI(this);
    public final Runnable A0Q = new RunnableC35978H9y(this);
    public final C273418w A0G = C273518x.A00(83305);
    public final C273418w A0I = C273518x.A00(83206);
    public final C273418w A0J = C273318u.A00(16396);
    public final C273418w A0H = ECG.A0I();
    public final C273418w A0F = C273518x.A00(83304);
    public ImmutableList A0B = C18N.A0c();
    public MigColorScheme A09 = LightColorScheme.A00();
    public final C4GZ A0P = new GwR(this, 2);
    public EDU A04 = new EDU(new EDV());
    public final SpB A0O = (SpB) AbstractC272018e.A05(164144);
    public final InterfaceC36283HMj A0N = new C35053Gjk(this);
    public final InterfaceC75733dX A0M = new EE8(this, 2);
    public final C33778FvZ A0L = new C33778FvZ(this);

    public static final void A01(EVe eVe, ThreadKey threadKey) {
        if (eVe.A0K == null || eVe.getContext() == null) {
            return;
        }
        ((C1289265n) AbstractC22356AkH.A0l(eVe, 68269)).A06(threadKey, "active_now");
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        String str;
        C33651FtF c33651FtF = (C33651FtF) C1Y5.A00(C18M.A00(1171), "All", C18N.A1Z());
        C32635FSj c32635FSj = new C32635FSj();
        c32635FSj.A00 = c33651FtF;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A06 = c32635FSj;
        requireArguments().getString("thread_nav_trigger", null);
        this.A0E = new ContextThemeWrapper(getContext(), C01942._name_removed__res_0x7f1f035a);
        this.A05 = new GL5(requireContext(), new C61632qs(this));
        ECI.A0a().A01(this, this.A0P);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A01 = fbUserSessionA0L;
        GL5 gl5 = this.A05;
        if (gl5 == null) {
            str = "contactsTabUnitLoader";
        } else {
            InterfaceC36283HMj interfaceC36283HMj = this.A0N;
            if (fbUserSessionA0L != null) {
                gl5.A02(fbUserSessionA0L, interfaceC36283HMj, "ActiveNow");
                this.A07 = (C145666r4) AbstractC165617oR.A0l(this, 82787);
                this.A03 = new C1071651o(C0RG.A00);
                AbstractC35081fI.A00(this, new C30444ENj(this, 1));
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1X() {
        ImmutableList immutableListM410of;
        FbUserSession fbUserSession;
        ImmutableMap immutableMapBuild;
        InterfaceC163557ke interfaceC163557keA00;
        C32014Exa c32014Exa;
        LithoView lithoView;
        C32014Exa c32014Exa2;
        C43961wV c43961wV = this.A0A;
        if (c43961wV != null) {
            View viewA01 = c43961wV.A01();
            C24750yX.A0C(viewA01);
            LithoView lithoView2 = (LithoView) viewA01;
            C41681s6 c41681s6 = lithoView2.A0A;
            C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
            c93934aXA0X.A2S(2132030045);
            c93934aXA0X.A2P();
            c93934aXA0X.A2T(this.A09);
            GwU.A01(c41681s6, lithoView2, c93934aXA0X, this, 14);
        }
        LithoView lithoView3 = this.A02;
        if (lithoView3 != null) {
            C41681s6 c41681s62 = lithoView3.A0A;
            EDS edsAiC = this.A04.AiC();
            ImmutableList immutableList = edsAiC != null ? edsAiC.A00 : null;
            if (immutableList != null) {
                boolean z = immutableList.isEmpty();
                boolean z2 = this.A04.AXO() == EnumC32435FKc.A04;
                C32635FSj c32635FSj = this.A06;
                if (c32635FSj != null) {
                    C34046G1r c34046G1r = c32635FSj.A00.A00;
                    C18N.A19();
                    C1YE c1ye = c34046G1r.A01;
                    c1ye.A05("messaging.highlightstab.activenow.lifecycle.ActiveNowLifeCycleInterfaceSpec", "onRenderStart");
                    c1ye.A00();
                }
                if (z2) {
                    long j = C24970BoN.A04;
                    FbUserSession fbUserSession2 = this.A01;
                    if (fbUserSession2 != null) {
                        MigColorScheme migColorScheme = this.A09;
                        C27449CvI c27449CvI = this.A0K;
                        long jA06 = AbstractC22355AkG.A06(fbUserSession2);
                        C24750yX.A0J(migColorScheme, c27449CvI);
                        C24970BoN c24970BoN = new C24970BoN();
                        c24970BoN.A01 = fbUserSession2;
                        c24970BoN.A03 = migColorScheme;
                        c24970BoN.A02 = c27449CvI;
                        c24970BoN.A00 = jA06;
                        c32014Exa2 = c24970BoN;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c32014Exa = c32014Exa2;
                        lithoView = this.A02;
                        if (lithoView != null) {
                            ComponentTree componentTree = lithoView.A00;
                            if (componentTree != null) {
                                componentTree.A0L(c32014Exa);
                                return;
                            }
                            ECI.A1N(c32014Exa, c41681s62, lithoView);
                            InterfaceC78153k7 interfaceC78153k7 = this.A03;
                            if (interfaceC78153k7 == null) {
                                return;
                            }
                            LithoView lithoView4 = this.A02;
                            if (lithoView4 != null) {
                                lithoView4.A15(interfaceC78153k7);
                                return;
                            }
                        }
                    }
                    C24750yX.A0O("fbUserSession");
                } else {
                    if (this.A0D) {
                        if (z) {
                            long j2 = C31957EwN.A03;
                            FbUserSession fbUserSession3 = this.A01;
                            if (fbUserSession3 != null) {
                                MigColorScheme migColorScheme2 = this.A09;
                                long jA062 = AbstractC22355AkG.A06(fbUserSession3);
                                C24750yX.A0G(migColorScheme2, 2);
                                C31957EwN c31957EwN = new C31957EwN();
                                c31957EwN.A01 = fbUserSession3;
                                c31957EwN.A02 = migColorScheme2;
                                c31957EwN.A00 = jA062;
                                c32014Exa2 = c31957EwN;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c32014Exa = c32014Exa2;
                                lithoView = this.A02;
                                if (lithoView != null) {
                                }
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    } else {
                        if (z) {
                            immutableListM410of = ImmutableList.m410of();
                            C24750yX.A0F(immutableListM410of);
                        }
                        this.A0B = immutableListM410of;
                        C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s62);
                        fbUserSession = this.A01;
                        if (fbUserSession != null) {
                            c31881EuyA05.A2R(fbUserSession);
                            c31881EuyA05.A2S(this.A0B);
                            c31881EuyA05.A0K();
                            if (this.A0B.size() > 0 && !this.A0C) {
                                AbstractC22355AkG.A1H(c31881EuyA05, new C22409Al9(5, this, z2));
                            }
                            C32014Exa c32014ExaA2N = c31881EuyA05.A2N();
                            C24750yX.A0F(c32014ExaA2N);
                            c32014Exa = c32014ExaA2N;
                            lithoView = this.A02;
                            if (lithoView != null) {
                            }
                        }
                        C24750yX.A0O("fbUserSession");
                    }
                    C34297GHb c34297GHb = (C34297GHb) C273418w.A0D(this.A0G);
                    FbUserSession fbUserSession4 = this.A01;
                    if (fbUserSession4 != null) {
                        EDU edu = this.A04;
                        EDS edsAiC2 = edu.AiC();
                        List<Note> listB2R = edu.B2R();
                        AnonymousClass644 anonymousClass644B13 = edu.B13();
                        C27449CvI c27449CvI2 = this.A0K;
                        MigColorScheme migColorScheme3 = this.A09;
                        C18O.A1O(c27449CvI2, 4, migColorScheme3);
                        if (edsAiC2 != null) {
                            ImmutableList immutableList2 = edsAiC2.A00;
                            if (immutableList2.isEmpty()) {
                                immutableListM410of = ImmutableList.m410of();
                            } else {
                                ImmutableList.Builder builder = ImmutableList.builder();
                                ImmutableMap immutableMap = edsAiC2.A01;
                                if (listB2R == null) {
                                    immutableMapBuild = RegularImmutableMap.A03;
                                } else {
                                    ImmutableMap.Builder builderA15 = ECF.A15();
                                    for (Note note : listB2R) {
                                        builderA15.put(String.valueOf(note.A06), note);
                                    }
                                    immutableMapBuild = builderA15.build();
                                }
                                C24750yX.A0C(immutableMapBuild);
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                int size = immutableList2.size();
                                for (int i = 0; i < size; i++) {
                                    Entity entity = (Entity) immutableList2.get(i);
                                    EnumC82923sw enumC82923sw = entity.A00;
                                    int iOrdinal = enumC82923sw == null ? -1 : enumC82923sw.ordinal();
                                    if (iOrdinal == 0) {
                                        User user = entity.A02;
                                        if (user == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        Object obj = immutableMap != null ? immutableMap.get(user.A17) : null;
                                        Note note2 = (Note) immutableMapBuild.get(user.A17);
                                        String strA0z = AbstractC22353AkE.A0z(user);
                                        if (strA0z != null && !AbstractC18130li.A0Q(strA0z) && user.A0X != C1CR.A0D) {
                                            String strA02 = (note2 == null || !note2.A03(C18P.A0P())) ? null : note2.A02(AbstractC93744aC.A06(c34297GHb.A00));
                                            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                                            c1083656wA0c.A00 = AbstractC165607oQ.A06(user.A0n);
                                            AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                                            C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession4, 16670);
                                            EnumC51172Oe enumC51172Oe = obj != null ? EnumC51172Oe.A0a : EnumC51172Oe.A01;
                                            MontageBucketPreview montageBucketPreviewA00 = C34297GHb.A00(anonymousClass644B13, user);
                                            anonymousClass572.A03(c36571hz.A0T(user, enumC51172Oe, ((C2P2) C1C7.A02(null, fbUserSession4, 68047)).A00(montageBucketPreviewA00) ? (montageBucketPreviewA00 == null || !montageBucketPreviewA00.A0B) ? C0RG.A0C : C0RG.A01 : C0RG.A00));
                                            anonymousClass572.A02(migColorScheme3);
                                            c1083656wA0c.A03 = new C5CZ(anonymousClass572.A00(), new DRT(c27449CvI2, c34297GHb, anonymousClass644B13, user));
                                            c1083656wA0c.A08(strA0z);
                                            c1083656wA0c.A07(strA02);
                                            c1083656wA0c.A0A = strA0z;
                                            c1083656wA0c.A05(migColorScheme3);
                                            DRR drr = new DRR(c27449CvI2, user, 18);
                                            Gv8 gv8 = new Gv8(c27449CvI2, user, 2);
                                            c1083656wA0c.A04 = drr;
                                            c1083656wA0c.A05 = gv8;
                                            interfaceC163557keA00 = c1083656wA0c.A00();
                                            if (interfaceC163557keA00 != null) {
                                                builder2.add((Object) interfaceC163557keA00);
                                            }
                                        }
                                    } else if (iOrdinal != 1) {
                                        continue;
                                    } else {
                                        GroupPresenceInfo groupPresenceInfo = entity.A01;
                                        if (groupPresenceInfo == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        C272118f.A01(99552);
                                        ThreadSummary threadSummary = groupPresenceInfo.A00;
                                        C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
                                        c1083656wA0c2.A00 = AbstractC165607oQ.A06(threadSummary.A0i);
                                        c1083656wA0c2.A08 = ((C36571hz) C1C7.A02(null, fbUserSession4, 16670)).A0P(threadSummary);
                                        c1083656wA0c2.A03(EJL.A00(fbUserSession4, threadSummary));
                                        ImmutableList immutableListM410of2 = groupPresenceInfo.A01;
                                        if (immutableListM410of2 == null) {
                                            immutableListM410of2 = ImmutableList.m410of();
                                        }
                                        c1083656wA0c2.A07(((C51222Ok) C1C7.A02(null, fbUserSession4, 16783)).A01(immutableListM410of2));
                                        C5TN c5tnA04 = ((C5TM) C1C7.A02(null, fbUserSession4, 65584)).A04(threadSummary);
                                        c1083656wA0c2.A0A = c5tnA04 != null ? c5tnA04.A03 : null;
                                        c1083656wA0c2.A05(migColorScheme3);
                                        c1083656wA0c2.A04 = new DRR(c27449CvI2, threadSummary, 17);
                                        interfaceC163557keA00 = AbstractC22353AkE.A0W(c1083656wA0c2);
                                        builder2.add((Object) interfaceC163557keA00);
                                    }
                                }
                                immutableListM410of = C1C4.A02(builder, builder2.build());
                            }
                            C24750yX.A0C(immutableListM410of);
                            this.A0B = immutableListM410of;
                            C31881Euy c31881EuyA052 = C32014Exa.A05(c41681s62);
                            fbUserSession = this.A01;
                            if (fbUserSession != null) {
                            }
                        }
                    }
                    C24750yX.A0O("fbUserSession");
                }
                C24750yX.A0O("activeNowListView");
            }
        } else {
            C24750yX.A0O("activeNowListView");
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(831602573);
        super.onActivityCreated(bundle);
        AbstractC93754aD.A0I(this.A0J).postDelayed(this.A0Q, 500L);
        C32635FSj c32635FSj = this.A06;
        if (c32635FSj != null) {
            C34046G1r c34046G1r = c32635FSj.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34046G1r.A01;
            c1ye.A05("messaging.highlightstab.activenow.lifecycle.ActiveNowLifeCycleInterfaceSpec", "onActiveNowLoadingStart");
            try {
                if (C34046G1r.A00(c34046G1r)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.highlightstab.activenow.lifecycle.observer.ActiveNowObserverImplementation", "onActiveNowLoadingStart");
                    C18P.A18(c1ye);
                }
            } finally {
                c1ye.A00();
            }
        }
        C0DX.A08(-1609154833, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View view;
        int iA02 = C0DX.A02(-298049979);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.cloneInContext(this.A0E).inflate(C01932._name_removed__res_0x7f1e0046, viewGroup, false);
        this.A00 = viewInflate;
        if (viewInflate != null) {
            this.A02 = (LithoView) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b0086);
            if (requireArguments().getBoolean("should_show_title_bar")) {
                View view2 = this.A00;
                if (view2 != null) {
                    this.A0A = AbstractC93754aD.A0e(view2, R.id._name_removed__res_0x7f0b0089);
                    view = this.A00;
                    if (view != null) {
                    }
                }
            } else {
                view = this.A00;
                if (view != null) {
                    C18P.A11(view, this.A09);
                    View view3 = this.A00;
                    if (view3 != null) {
                        C0DX.A08(17843508, iA02);
                        return view3;
                    }
                }
            }
        }
        C24750yX.A0O("rootView");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1555302815);
        super.onDestroy();
        C32635FSj c32635FSj = this.A06;
        if (c32635FSj != null) {
            C34046G1r c34046G1r = c32635FSj.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c34046G1r.A01;
            c1ye.A05("messaging.highlightstab.activenow.lifecycle.ActiveNowLifeCycleInterfaceSpec", "onDestroy");
            try {
                if (C34046G1r.A00(c34046G1r)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.highlightstab.activenow.lifecycle.observer.ActiveNowObserverImplementation", "onDestroy");
                    C18P.A18(c1ye);
                }
            } finally {
                c1ye.A00();
            }
        }
        AbstractC93754aD.A0I(this.A0J).removeCallbacks(this.A0Q);
        C0DX.A08(1625497424, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(365141957);
        super.onPause();
        C32635FSj c32635FSj = this.A06;
        if (c32635FSj != null) {
            C34046G1r c34046G1r = c32635FSj.A00.A00;
            C18N.A19();
            C1YE c1ye = c34046G1r.A01;
            c1ye.A05("messaging.highlightstab.activenow.lifecycle.ActiveNowLifeCycleInterfaceSpec", "onPause");
            c1ye.A00();
        }
        C0DX.A08(597948373, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1634938453);
        super.onResume();
        C32635FSj c32635FSj = this.A06;
        if (c32635FSj != null) {
            C34046G1r c34046G1r = c32635FSj.A00.A00;
            C18N.A19();
            C1YE c1ye = c34046G1r.A01;
            c1ye.A05("messaging.highlightstab.activenow.lifecycle.ActiveNowLifeCycleInterfaceSpec", "onResume");
            c1ye.A00();
        }
        LithoView lithoView = this.A02;
        if (lithoView == null) {
            C24750yX.A0O("activeNowListView");
            throw C0RU.createAndThrow();
        }
        lithoView.A03 = this.A0M;
        C0DX.A08(-716960125, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0D = false;
        C32635FSj c32635FSj = this.A06;
        if (c32635FSj != null) {
            C34046G1r c34046G1r = c32635FSj.A00.A00;
            C18N.A19();
            C1YE c1ye = c34046G1r.A01;
            c1ye.A05("messaging.highlightstab.activenow.lifecycle.ActiveNowLifeCycleInterfaceSpec", "onViewCreated");
            c1ye.A00();
        }
        A1X();
    }
}
