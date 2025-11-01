package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.messaging.games.extension.discovery.GamesDiscoveryExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbLinearLayout;
import com.google.common.util.concurrent.SettableFuture;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5h, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23361B5h extends C62082rd implements InterfaceC44573Kyt, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "GamesDiscoveryExtensionFragment";
    public FbUserSession A00;
    public InterfaceC44599KzJ A01;
    public ThreadKey A02;
    public Boolean A03;
    public View A04;
    public LithoView A05;
    public final C273418w A07 = C273318u.A00(132786);
    public final C273418w A06 = C273318u.A00(49372);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(Bundle bundle, View view, C23361B5h c23361B5h) {
        C1GB c24888Bn3;
        LithoView lithoView;
        CER cer;
        C24235BcW c24235BcW;
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams;
        ThreadKey threadKey;
        C271918d c271918dA0J = AbstractC22352AkD.A0J(AbstractC93734aB.A0B(view), 81951);
        LithoView lithoView2 = c23361B5h.A05;
        if (lithoView2 != null) {
            C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView2);
            if (bundle != null && (gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) bundle.getParcelable("extension_params")) != null && (threadKey = gamesDiscoveryExtensionParams.A00) != null) {
                c23361B5h.A02 = threadKey;
            }
            ThreadKey threadKey2 = c23361B5h.A02;
            if (threadKey2 != null) {
                String strA0g = C18O.A0g(threadKey2);
                if (threadKey2.A12()) {
                    G6F g6f = (G6F) c271918dA0J.get();
                    FbUserSession fbUserSession = c23361B5h.A00;
                    if (fbUserSession != null) {
                        ThreadKey threadKey3 = c23361B5h.A02;
                        if (threadKey3 != null) {
                            Long lA00 = g6f.A00(fbUserSession, threadKey3.A01);
                            if (lA00 == null || (strA0g = lA00.toString()) == null) {
                                strA0g = "-1";
                            }
                            if (!c23361B5h.A04(bundle)) {
                                C273418w.A0G(c23361B5h.A07);
                                if (c23361B5h.A00 != null) {
                                    if (C18N.A1X(C1CO.A08(), 36317474656039490L)) {
                                        return;
                                    }
                                    if (c23361B5h.A00 != null) {
                                        boolean zA1X = C18N.A1X(C1CO.A08(), 36321868407654811L);
                                        if (zA1X && A05(bundle, c23361B5h)) {
                                            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(c23361B5h);
                                            Integer num = C0RG.A00;
                                            CEC cec = new CEC(bundle, view, c23361B5h);
                                            C18P.A1I(num, migColorSchemeA0V);
                                            C24235BcW c24235BcW2 = new C24235BcW();
                                            c24235BcW2.A02 = num;
                                            c24235BcW2.A00 = migColorSchemeA0V;
                                            c24235BcW2.A01 = cec;
                                            c24235BcW = c24235BcW2;
                                        } else if (c23361B5h.A00 != null) {
                                            if (C18N.A1X(C1CO.A08(), 36313544766397765L)) {
                                                if (c23361B5h.A00 != null) {
                                                    if (C1CO.A0C(36313544766397765L) && c23361B5h.A03(bundle)) {
                                                        FbUserSession fbUserSession2 = c23361B5h.A00;
                                                        if (fbUserSession2 != null) {
                                                            c24888Bn3 = new C24888Bn3(fbUserSession2, C22496Ama.A00(view, c23361B5h, bundle, 30));
                                                            lithoView = c23361B5h.A05;
                                                            if (lithoView != null) {
                                                            }
                                                            C24750yX.A0O("gameListView");
                                                        }
                                                    }
                                                }
                                            } else if (c23361B5h.A00 != null) {
                                                if (C18N.A1X(C1CO.A08(), 36321868408048032L)) {
                                                    MigColorScheme migColorSchemeA0V2 = AbstractC22361AkM.A0V(c23361B5h);
                                                    FbUserSession fbUserSession3 = c23361B5h.A00;
                                                    if (fbUserSession3 != null) {
                                                        boolean zA02 = c23361B5h.A02();
                                                        if (c23361B5h.A00 != null) {
                                                            boolean zA1X2 = C18N.A1X(C1CO.A03(), 72341723305877049L);
                                                            C24750yX.A0J(migColorSchemeA0V2, strA0g);
                                                            C38463IMi c38463IMi = new C38463IMi();
                                                            c38463IMi.A00 = fbUserSession3;
                                                            c38463IMi.A01 = migColorSchemeA0V2;
                                                            c38463IMi.A02 = strA0g;
                                                            c38463IMi.A03 = zA02;
                                                            c38463IMi.A04 = zA1X2;
                                                            c24235BcW = c38463IMi;
                                                        }
                                                    }
                                                } else {
                                                    C25350BvC c25350BvC = new C25350BvC();
                                                    BXQ bxq = new BXQ(c25350BvC, c41681s6A0O, 0, 0);
                                                    String[] strArr = {"fbUserSession", "isGroupThread", "threadId"};
                                                    bxq.A03 = strArr;
                                                    BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                                                    bxq.A02 = bitSetA1D;
                                                    bxq.A01 = c25350BvC;
                                                    bxq.A00 = c41681s6A0O;
                                                    bitSetA1D.clear();
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    FbUserSession fbUserSession4 = c23361B5h.A00;
                                                    if (fbUserSession4 != null) {
                                                        c25350BvC.A00 = fbUserSession4;
                                                        bitSetA1D.set(0);
                                                        c25350BvC.A01 = strA0g;
                                                        bitSetA1D.set(2);
                                                        c25350BvC.A02 = new C22431AlV(11, bundle, c23361B5h, zA1X);
                                                        ThreadKey threadKey4 = c23361B5h.A02;
                                                        if (threadKey4 != null) {
                                                            if (!threadKey4.A1L()) {
                                                                boolean z = threadKey4.A11();
                                                                c25350BvC.A03 = z;
                                                                AbstractC93744aC.A1G(bxq, bitSetA1D, strArr, 1, 3);
                                                                C1GB c1gb = bxq.A01;
                                                                C24750yX.A0F(c1gb);
                                                                c24888Bn3 = c1gb;
                                                                lithoView = c23361B5h.A05;
                                                                if (lithoView != null) {
                                                                    lithoView.A10(c24888Bn3);
                                                                    if (c23361B5h.A02()) {
                                                                        View view2 = c23361B5h.A04;
                                                                        if (!(view2 instanceof CER) || (cer = (CER) view2) == null) {
                                                                            return;
                                                                        }
                                                                        C24750yX.A0G(c24888Bn3, 0);
                                                                        cer.A04.A10(c24888Bn3);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                C24750yX.A0O("gameListView");
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c24888Bn3 = c24235BcW;
                                        lithoView = c23361B5h.A05;
                                        if (lithoView != null) {
                                        }
                                        C24750yX.A0O("gameListView");
                                    }
                                }
                            } else if (c23361B5h.A00 != null) {
                                if (!C18N.A1X(C1CO.A08(), 36313544766397765L)) {
                                    return;
                                }
                                C273418w.A0G(c23361B5h.A07);
                                if (c23361B5h.A00 != null) {
                                }
                            }
                        }
                        C24750yX.A0O("threadKey");
                    }
                    C24750yX.A0O("fbUserSession");
                } else if (threadKey2.A11()) {
                    c271918dA0J.get();
                    FbUserSession fbUserSession5 = c23361B5h.A00;
                    if (fbUserSession5 != null) {
                        ThreadKey threadKey5 = c23361B5h.A02;
                        if (threadKey5 != null) {
                            long j = threadKey5.A01;
                            C112715Pz c112715PzA0r = AbstractC22359AkK.A0r(fbUserSession5);
                            C24750yX.A0G(c112715PzA0r, 0);
                            SettableFuture settableFutureA0f = C18N.A0f();
                            c112715PzA0r.A01(new ECr(settableFutureA0f, 3), j);
                            Object obj = settableFutureA0f.get();
                            if (obj == null || (strA0g = obj.toString()) == null) {
                            }
                            if (!c23361B5h.A04(bundle)) {
                            }
                        }
                        C24750yX.A0O("threadKey");
                    }
                    C24750yX.A0O("fbUserSession");
                } else if (!c23361B5h.A04(bundle)) {
                }
            } else {
                C24750yX.A0O("threadKey");
            }
        } else {
            C24750yX.A0O("gameListView");
        }
        throw C0RU.createAndThrow();
    }

    private final boolean A02() {
        C4A5 c4a5A03;
        long j;
        if (this.A00 == null) {
            C24750yX.A0O("fbUserSession");
        } else {
            if (C18N.A1X(C1CO.A03(), 72341723305680438L)) {
                return true;
            }
            ThreadKey threadKey = this.A02;
            if (threadKey == null) {
                C24750yX.A0O("threadKey");
            } else if (threadKey.A1L()) {
                if (this.A00 != null) {
                    c4a5A03 = C1CO.A03();
                    j = 72341723307187786L;
                    return C18N.A1X(c4a5A03, j);
                }
                C24750yX.A0O("fbUserSession");
            } else if (threadKey.A1A()) {
                if (this.A00 != null) {
                    c4a5A03 = C1CO.A03();
                    j = 72341723307253323L;
                    return C18N.A1X(c4a5A03, j);
                }
                C24750yX.A0O("fbUserSession");
            } else {
                boolean zA1T = threadKey.A1T();
                FbUserSession fbUserSession = this.A00;
                if (zA1T) {
                    if (fbUserSession != null) {
                        c4a5A03 = C1CO.A03();
                        j = 72341723307318860L;
                        return C18N.A1X(c4a5A03, j);
                    }
                    C24750yX.A0O("fbUserSession");
                } else {
                    if (fbUserSession != null) {
                        c4a5A03 = C1CO.A03();
                        j = 72341723307384397L;
                        return C18N.A1X(c4a5A03, j);
                    }
                    C24750yX.A0O("fbUserSession");
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (java.lang.Boolean.valueOf(r1) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A03(Bundle bundle) {
        boolean z;
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams;
        if (C18O.A1Y(this.A03, true)) {
            return false;
        }
        if (bundle == null || (gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) bundle.getParcelable("extension_params")) == null) {
            GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams2 = (GamesDiscoveryExtensionParams) requireArguments().getParcelable("extension_params");
            if (gamesDiscoveryExtensionParams2 != null) {
                z = gamesDiscoveryExtensionParams2.A02;
            }
            throw AnonymousClass001.A0O();
        }
        z = gamesDiscoveryExtensionParams.A02;
        return z;
    }

    private final boolean A04(Bundle bundle) {
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams;
        if (bundle != null && (gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) bundle.getParcelable("extension_params")) != null) {
            return gamesDiscoveryExtensionParams.A03;
        }
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams2 = (GamesDiscoveryExtensionParams) requireArguments().getParcelable("extension_params");
        if (gamesDiscoveryExtensionParams2 != null) {
            boolean z = gamesDiscoveryExtensionParams2.A03;
            if (Boolean.valueOf(z) != null) {
                return z;
            }
        }
        throw AnonymousClass001.A0O();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
    
        if (java.lang.Boolean.valueOf(r1) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A05(Bundle bundle, C23361B5h c23361B5h) {
        boolean z;
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams;
        if (C18O.A1Y(c23361B5h.A03, true)) {
            return false;
        }
        if (bundle == null || (gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) bundle.getParcelable("extension_params")) == null) {
            GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams2 = (GamesDiscoveryExtensionParams) c23361B5h.requireArguments().getParcelable("extension_params");
            if (gamesDiscoveryExtensionParams2 != null) {
                z = gamesDiscoveryExtensionParams2.A01;
            }
            throw AnonymousClass001.A0O();
        }
        z = gamesDiscoveryExtensionParams.A01;
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0195  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        ThreadKey threadKey;
        this.A00 = C18P.A0L(this);
        GamesDiscoveryExtensionParams gamesDiscoveryExtensionParams = (GamesDiscoveryExtensionParams) requireArguments().getParcelable("extension_params");
        if (gamesDiscoveryExtensionParams == null || (threadKey = gamesDiscoveryExtensionParams.A00) == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = threadKey;
        C03G c03gA0x = AbstractC22352AkD.A0x();
        Context contextRequireContext = requireContext();
        ThreadKey threadKey2 = this.A02;
        if (threadKey2 != null) {
            AbstractC22360AkL.A0a((C5Rw) AbstractC272018e.A07(contextRequireContext, 99300), threadKey2).A03(new DLw(this, c03gA0x, 3));
            ThreadKey threadKey3 = this.A02;
            if (threadKey3 != null) {
                String strA0g = C18O.A0g(threadKey3);
                C273418w c273418wA01 = C273318u.A01(requireContext(), 81951);
                ThreadKey threadKey4 = this.A02;
                if (threadKey4 == null) {
                    C24750yX.A0O("threadKey");
                } else if (threadKey4.A12()) {
                    G6F g6f = (G6F) C273418w.A0D(c273418wA01);
                    FbUserSession fbUserSession = this.A00;
                    if (fbUserSession != null) {
                        ThreadKey threadKey5 = this.A02;
                        if (threadKey5 != null) {
                            Long lA00 = g6f.A00(fbUserSession, threadKey5.A01);
                            if (lA00 == null || (strA0g = lA00.toString()) == null) {
                                strA0g = "-1";
                            }
                            if (A02()) {
                                if (this.A00 != null) {
                                    if (!C18N.A1X(C1CO.A08(), 36321868408048032L)) {
                                        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
                                        Context contextRequireContext2 = requireContext();
                                        FbUserSession fbUserSession2 = this.A00;
                                        if (fbUserSession2 != null) {
                                            C18O.A1M(migColorSchemeA0V, 3, strA0g);
                                            CER cer = new CER(contextRequireContext2);
                                            cer.A02 = fbUserSession2;
                                            cer.A07 = migColorSchemeA0V;
                                            cer.A09 = strA0g;
                                            cer.A03 = AbstractC29061Hl.A02(fbUserSession2, 82853);
                                            cer.A01 = new DGJ(cer, 18);
                                            View.inflate(contextRequireContext2, C01932._name_removed__res_0x7f1e025f, cer);
                                            cer.A04 = AbstractC22352AkD.A0R(cer, R.id._name_removed__res_0x7f0b092d);
                                            cer.A05 = AbstractC22352AkD.A0R(cer, R.id._name_removed__res_0x7f0b09f4);
                                            cer.A06 = AbstractC22352AkD.A0R(cer, R.id._name_removed__res_0x7f0b092e);
                                            FbLinearLayout fbLinearLayout = (FbLinearLayout) cer.findViewById(R.id._name_removed__res_0x7f0b092f);
                                            cer.A08 = fbLinearLayout;
                                            if (fbLinearLayout != null) {
                                                fbLinearLayout.setVisibility(0);
                                            }
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A04 = cer;
                                            getLifecycle().addObserver(cer);
                                            cer.A00 = this;
                                            if (this.A00 != null) {
                                            }
                                        }
                                    }
                                }
                            } else if (this.A00 != null) {
                                if (!C18N.A1X(C1CO.A08(), 36321868407851422L)) {
                                    return;
                                }
                                if (this.A00 != null) {
                                    boolean zA1X = C18N.A1X(C1CO.A08(), 36321868407916959L);
                                    Context context = getContext();
                                    FEb fEb = new FEb();
                                    ((C4N1) fEb).A00 = context.getApplicationContext();
                                    BitSet bitSetA1D = AbstractC93734aB.A1D(1);
                                    bitSetA1D.clear();
                                    fEb.A00 = strA0g;
                                    fEb.A01 = zA1X;
                                    bitSetA1D.set(0);
                                    AbstractC120205lZ.A00(bitSetA1D, new String[]{"isInternalListEnabled"}, 1);
                                    ((C145216qE) C273418w.A0D(this.A06)).A05(this, LoggingConfiguration.A00(__redex_internal_original_name).A00(), fEb);
                                    return;
                                }
                            }
                        }
                        C24750yX.A0O("threadKey");
                    }
                    C24750yX.A0O("fbUserSession");
                } else if (threadKey4.A11()) {
                    C273418w.A0G(c273418wA01);
                    FbUserSession fbUserSession3 = this.A00;
                    if (fbUserSession3 != null) {
                        ThreadKey threadKey6 = this.A02;
                        if (threadKey6 != null) {
                            long j = threadKey6.A01;
                            C112715Pz c112715PzA0r = AbstractC22359AkK.A0r(fbUserSession3);
                            C24750yX.A0G(c112715PzA0r, 0);
                            SettableFuture settableFutureA0f = C18N.A0f();
                            c112715PzA0r.A01(new ECr(settableFutureA0f, 3), j);
                            Object obj = settableFutureA0f.get();
                            if (obj == null || (strA0g = obj.toString()) == null) {
                            }
                            if (A02()) {
                            }
                        }
                        C24750yX.A0O("threadKey");
                    }
                    C24750yX.A0O("fbUserSession");
                } else if (A02()) {
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Boa() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Bob() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC44573Kyt
    public void BrT() {
    }

    @Override // p000X.InterfaceC44573Kyt
    public void CcE() {
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A01 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate;
        LithoView lithoViewA0R;
        int i;
        int iA02 = C0DX.A02(-1547032427);
        C24750yX.A0G(layoutInflater, 0);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (C18N.A1X(C1CO.A08(), 36321868407851422L)) {
            viewInflate = ((C145216qE) C273418w.A0D(this.A06)).A00(new DW1(this, migColorSchemeA0V, A04(bundle), A05(bundle, this), A03(bundle)));
            i = 917156571;
        } else {
            if (!A02() || (viewInflate = this.A04) == null) {
                viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e025f, viewGroup, false);
                lithoViewA0R = AbstractC22352AkD.A0R(viewInflate, R.id._name_removed__res_0x7f0b092d);
            } else {
                lithoViewA0R = ((CER) viewInflate).A04;
            }
            this.A05 = lithoViewA0R;
            i = -1544125753;
        }
        C0DX.A08(i, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-853634745);
        super.onDestroyView();
        this.A04 = null;
        C0DX.A08(-1159387850, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        if (C18N.A1X(C1CO.A08(), 36321868407851422L)) {
            return;
        }
        A01(bundle, view, this);
    }
}
