package com.facebook.messaging.encryptedbackups.gdrive.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.gdrive.flow.GoogleAuthController;
import com.facebook.messaging.encryptedbackups.gdrive.viewdata.GoogleDriveViewData;
import com.facebook.messaging.encryptedbackups.nux.fragment.EbGDriveLeakageHardNuxSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.EncryptedBackupsGDriveSetupFragment;
import com.facebook.messaging.encryptedbackups.nux.fragment.GDriveHardNuxSetupFragment;
import com.facebook.messaging.encryptedbackups.restoreflow.fragment.EncryptedBackupsGDriveRestoreFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22361AkM;
import p000X.AbstractC22362AkN;
import p000X.AbstractC23750vr;
import p000X.AbstractC26031CPa;
import p000X.AbstractC26382CcY;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62132rj;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C02M;
import p000X.C06I;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C17700kr;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C22438Alc;
import p000X.C23084Awp;
import p000X.C24354BeR;
import p000X.C24355BeS;
import p000X.C24597BiM;
import p000X.C24750yX;
import p000X.C25045Bpa;
import p000X.C25681C3o;
import p000X.C26830CkF;
import p000X.C26831CkG;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27442CvB;
import p000X.C27640CzA;
import p000X.C27791Ba;
import p000X.C27850D9t;
import p000X.C29046Dm8;
import p000X.C29677DwW;
import p000X.C29687Dwg;
import p000X.C29836DzH;
import p000X.C29966E3h;
import p000X.C3p;
import p000X.C4D0;
import p000X.CJP;
import p000X.CKL;
import p000X.CVO;
import p000X.CX2;
import p000X.D92;
import p000X.DGL;
import p000X.DMR;
import p000X.DMU;
import p000X.EAB;
import p000X.ECE;
import p000X.EnumC25941CKn;
import p000X.EnumC25963CLj;
import p000X.EnumC25999CMt;
import p000X.EnumC26000CMu;
import p000X.GTB;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public class GDriveSetupRestoreFragment extends AbstractNavigableFragment {
    public FbUserSession A00;
    public C0M4 A01;
    public LithoView A02;
    public GTB A03;
    public EnumC25941CKn A04;
    public C27640CzA A05;
    public GoogleAuthController A06;
    public GoogleDriveViewData A07;
    public C23084Awp A08;
    public CX2 A09;
    public DMR A0A;
    public CVO A0B;
    public C27850D9t A0C;
    public MigColorScheme A0D;
    public C06I A0E;
    public C4D0 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;
    public final C0K4 A0I;
    public final Set A0J = AbstractC23750vr.A07(CKL.A09, CKL.A03);
    public final C0K4 A0K;

    public GDriveSetupRestoreFragment() {
        Integer num = C0RG.A0C;
        this.A0K = C29687Dwg.A00(num, this, 36);
        this.A0G = C29687Dwg.A00(num, this, 33);
        this.A0I = C29687Dwg.A00(num, this, 35);
        this.A0H = C29687Dwg.A00(num, this, 34);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(GDriveSetupRestoreFragment gDriveSetupRestoreFragment) {
        String str;
        C24597BiM c24597BiM;
        boolean z;
        MigColorScheme migColorScheme;
        AbstractC26382CcY.A00(gDriveSetupRestoreFragment, gDriveSetupRestoreFragment.A1b().A0L());
        EnumC25941CKn enumC25941CKn = gDriveSetupRestoreFragment.A04;
        EnumC25941CKn enumC25941CKn2 = EnumC25941CKn.A03;
        LithoView lithoView = gDriveSetupRestoreFragment.A02;
        if (lithoView == null) {
            str = "_container";
        } else {
            if (enumC25941CKn == enumC25941CKn2) {
                if ((gDriveSetupRestoreFragment instanceof GDriveHardNuxSetupFragment) || (gDriveSetupRestoreFragment instanceof EbGDriveLeakageHardNuxSetupFragment)) {
                    boolean z2 = gDriveSetupRestoreFragment instanceof EbGDriveLeakageHardNuxSetupFragment;
                    str = "colorScheme";
                    FbUserSession fbUserSessionA1a = gDriveSetupRestoreFragment.A1a();
                    MigColorScheme migColorScheme2 = gDriveSetupRestoreFragment.A0D;
                    if (z2) {
                        if (migColorScheme2 != null) {
                            C26830CkF c26830CkF = (C26830CkF) gDriveSetupRestoreFragment.A0I.getValue();
                            boolean zA0L = gDriveSetupRestoreFragment.A1b().A0L();
                            C24750yX.A0G(c26830CkF, 3);
                            C24355BeS c24355BeS = new C24355BeS();
                            c24355BeS.A00 = fbUserSessionA1a;
                            c24355BeS.A02 = migColorScheme2;
                            c24355BeS.A01 = c26830CkF;
                            c24355BeS.A03 = zA0L;
                            c24597BiM = c24355BeS;
                        }
                    } else if (migColorScheme2 != null) {
                        C26830CkF c26830CkF2 = (C26830CkF) gDriveSetupRestoreFragment.A0I.getValue();
                        boolean zA0L2 = gDriveSetupRestoreFragment.A1b().A0L();
                        C24750yX.A0G(c26830CkF2, 3);
                        C24354BeR c24354BeR = new C24354BeR();
                        c24354BeR.A00 = fbUserSessionA1a;
                        c24354BeR.A02 = migColorScheme2;
                        c24354BeR.A01 = c26830CkF2;
                        c24354BeR.A03 = zA0L2;
                        c24597BiM = c24354BeR;
                    }
                } else {
                    Bundle bundle = gDriveSetupRestoreFragment.mArguments;
                    if (bundle == null || bundle.getBoolean("from_setting_toggle")) {
                        z = true;
                        FbUserSession fbUserSessionA1a2 = gDriveSetupRestoreFragment.A1a();
                        migColorScheme = gDriveSetupRestoreFragment.A0D;
                        if (migColorScheme != null) {
                            C26830CkF c26830CkF3 = (C26830CkF) gDriveSetupRestoreFragment.A0I.getValue();
                            boolean zA0L3 = gDriveSetupRestoreFragment.A1b().A0L();
                            boolean zA02 = gDriveSetupRestoreFragment.A02();
                            boolean zA1V = C18N.A1V(AbstractC62132rj.A03(), AbstractC22361AkM.A0b(gDriveSetupRestoreFragment.A1b().A0D), 36315726626302082L);
                            C24750yX.A0G(c26830CkF3, 3);
                            C25045Bpa c25045Bpa = new C25045Bpa();
                            c25045Bpa.A00 = fbUserSessionA1a2;
                            c25045Bpa.A02 = migColorScheme;
                            c25045Bpa.A01 = c26830CkF3;
                            c25045Bpa.A06 = zA0L3;
                            c25045Bpa.A04 = z;
                            c25045Bpa.A05 = zA02;
                            c25045Bpa.A03 = zA1V;
                            c24597BiM = c25045Bpa;
                        }
                        str = "colorScheme";
                    } else {
                        z = false;
                        if (gDriveSetupRestoreFragment.mFragmentManager.A0T() > 0) {
                        }
                        FbUserSession fbUserSessionA1a22 = gDriveSetupRestoreFragment.A1a();
                        migColorScheme = gDriveSetupRestoreFragment.A0D;
                        if (migColorScheme != null) {
                        }
                        str = "colorScheme";
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c24597BiM);
                return;
            }
            FbUserSession fbUserSessionA1a3 = gDriveSetupRestoreFragment.A1a();
            MigColorScheme migColorScheme3 = gDriveSetupRestoreFragment.A0D;
            if (migColorScheme3 != null) {
                EAB eab = (EAB) gDriveSetupRestoreFragment.A0H.getValue();
                boolean zA0L4 = gDriveSetupRestoreFragment.A1b().A0L();
                AbstractC26031CPa abstractC26031CPa = (AbstractC26031CPa) gDriveSetupRestoreFragment.A0G.getValue();
                boolean zA1T = gDriveSetupRestoreFragment instanceof EncryptedBackupsGDriveRestoreFragment ? C18O.A1T(gDriveSetupRestoreFragment.mFragmentManager.A0T()) : true;
                C18O.A1N(eab, 3, abstractC26031CPa);
                C24597BiM c24597BiM2 = new C24597BiM();
                c24597BiM2.A00 = fbUserSessionA1a3;
                c24597BiM2.A03 = migColorScheme3;
                c24597BiM2.A01 = eab;
                c24597BiM2.A05 = zA0L4;
                c24597BiM2.A02 = abstractC26031CPa;
                c24597BiM2.A04 = zA1T;
                c24597BiM = c24597BiM2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoView.A11(c24597BiM);
                return;
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    private final boolean A02() {
        Bundle bundle;
        GoogleDriveViewData googleDriveViewDataA1b = A1b();
        return (!((C27442CvB) C273418w.A0D(googleDriveViewDataA1b.A0B)).A00(googleDriveViewDataA1b.A05) || (bundle = this.mArguments) == null || bundle.getBoolean("from_setting_toggle")) ? false : true;
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1L(Bundle bundle) {
        EnumC25941CKn enumC25941CKn;
        C02M.A00(1148587928);
        Bundle bundle2 = this.mArguments;
        String string = bundle2 != null ? bundle2.getString("flow_type") : null;
        EnumC25941CKn[] enumC25941CKnArrValues = EnumC25941CKn.values();
        int length = enumC25941CKnArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC25941CKn = null;
                break;
            }
            enumC25941CKn = enumC25941CKnArrValues[i];
            if (C24750yX.areEqual(enumC25941CKn.value, string)) {
                break;
            } else {
                i++;
            }
        }
        this.A04 = enumC25941CKn;
        if (enumC25941CKn == null) {
            throw AnonymousClass001.A0L("invalid/null flow type");
        }
        Bundle bundle3 = this.mArguments;
        CJP cjp = (bundle3 == null || bundle3.getBoolean("from_setting_toggle")) ? CJP.A04 : A1j() ? CJP.A02 : CJP.A03;
        for (EnumC25963CLj enumC25963CLj : EnumC25963CLj.values()) {
            if (enumC25963CLj.flowType == this.A04 && enumC25963CLj.entryPoint == cjp) {
                C29677DwW c29677DwWA00 = C29677DwW.A00(this, enumC25963CLj, 21);
                C0K4 c0k4A00 = C29687Dwg.A00(C0RG.A0C, C29687Dwg.A01(this, 26), 27);
                C23084Awp c23084Awp = (C23084Awp) AbstractC22358AkJ.A0w(C29687Dwg.A01(c0k4A00, 28), c29677DwWA00, C29677DwW.A00(c0k4A00, null, 20), AbstractC93734aB.A1G(C23084Awp.class));
                this.A08 = c23084Awp;
                if (c23084Awp != null) {
                    GoogleDriveViewData googleDriveViewData = c23084Awp.A01;
                    C24750yX.A0G(googleDriveViewData, 0);
                    this.A07 = googleDriveViewData;
                    C23084Awp c23084Awp2 = this.A08;
                    if (c23084Awp2 != null) {
                        this.A06 = c23084Awp2.A00;
                        GoogleDriveViewData googleDriveViewDataA1b = A1b();
                        EnumC25963CLj enumC25963CLj2 = googleDriveViewDataA1b.A0M;
                        int iOrdinal = enumC25963CLj2.ordinal();
                        if (iOrdinal == 4) {
                            D92 d92 = (D92) C273418w.A0D(googleDriveViewDataA1b.A0C);
                            if (bundle != null) {
                                D92.A01(d92, C29836DzH.A00);
                                return;
                            } else {
                                d92.A02();
                                ((D92) C273418w.A0D(googleDriveViewDataA1b.A0C)).A03(EnumC25999CMt.A0Y, enumC25963CLj2.isFromSettingToggle);
                                return;
                            }
                        }
                        if (iOrdinal == 0 || iOrdinal == 2) {
                            if (bundle != null) {
                                return;
                            }
                        } else if (iOrdinal != 1 && iOrdinal != 3) {
                            throw C18N.A16();
                        }
                        ((D92) C273418w.A0D(googleDriveViewDataA1b.A0C)).A02();
                        return;
                    }
                }
                C24750yX.A0O("viewModel");
                throw C0RU.createAndThrow();
            }
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Flow not allowed: flowType=");
        sbA0k.append(this.A04);
        throw AnonymousClass002.A05(cjp, ECE.A00(36), sbA0k);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 0);
        this.A00 = fbUserSessionA0L;
        this.A0D = AbstractC93754aD.A0Y(contextRequireContext);
        this.A01 = C27791Ba.A00(contextRequireContext, 49494);
        GTB gtbA0W = AbstractC22359AkK.A0W();
        C24750yX.A0G(gtbA0W, 0);
        this.A03 = gtbA0W;
        CX2 cx2 = (CX2) AbstractC29061Hl.A06(A1a(), 82195);
        C24750yX.A0G(cx2, 0);
        this.A09 = cx2;
        Bundle bundle2 = this.mArguments;
        cx2.A03 = AbstractC22353AkE.A0q(bundle2 != null ? bundle2.getBoolean("from_setting_toggle") : true);
        DMR dmrA0a = AbstractC22359AkK.A0a();
        C24750yX.A0G(dmrA0a, 0);
        this.A0A = dmrA0a;
        this.A0E = AbstractC22359AkK.A0q();
        Context contextA02 = AbstractC22354AkF.A02(this, 147778);
        FbUserSession fbUserSessionA1a = A1a();
        CVO cvo = new CVO();
        cvo.A00 = fbUserSessionA1a;
        cvo.A05 = C24750yX.A07(CKL.A09);
        cvo.A04 = AbstractC29061Hl.A00(contextA02, fbUserSessionA1a, 82162);
        cvo.A02 = AbstractC22354AkF.A0E();
        cvo.A01 = C273518x.A00(67221);
        cvo.A03 = C273518x.A00(82167);
        cvo.A06 = C17700kr.A00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = cvo;
        Set set = this.A0J;
        C24750yX.A0G(set, 0);
        cvo.A06 = AbstractC12100Xa.A0e(set, cvo.A06);
    }

    public final FbUserSession A1a() {
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            return fbUserSession;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }

    public final GoogleDriveViewData A1b() {
        GoogleDriveViewData googleDriveViewData = this.A07;
        if (googleDriveViewData != null) {
            return googleDriveViewData;
        }
        AbstractC22352AkD.A11();
        throw C0RU.createAndThrow();
    }

    public void A1c() {
        String str;
        if (!(this instanceof EncryptedBackupsGDriveSetupFragment)) {
            C18960nH.A0E("GDriveSetupRestoreFragment", "More option click is called from non-NUX flow");
            return;
        }
        EncryptedBackupsGDriveSetupFragment encryptedBackupsGDriveSetupFragment = (EncryptedBackupsGDriveSetupFragment) this;
        String str2 = EnumC26000CMu.A0Z.key;
        DMU dmu = encryptedBackupsGDriveSetupFragment.A00;
        if (dmu == null) {
            str = "setupFlowLogger";
        } else {
            dmu.A09("SETUP_WITH_GDRIVE_MORE_OPTIONS_BUTTON_TAP");
            if (encryptedBackupsGDriveSetupFragment.A01 != null) {
                AbstractC22358AkJ.A13(Bundle.EMPTY, encryptedBackupsGDriveSetupFragment.A1a(), encryptedBackupsGDriveSetupFragment, str2);
                return;
            }
            str = "intentBuilder";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A1d() {
        if (this instanceof EncryptedBackupsGDriveSetupFragment) {
            EncryptedBackupsGDriveSetupFragment.A02((EncryptedBackupsGDriveSetupFragment) this);
        } else {
            A1b().A0G();
            AbstractC22353AkE.A1A(this);
        }
    }

    public void A1e() {
        String string;
        int i;
        String string2;
        A01(this);
        C27640CzA c27640CzA = this.A05;
        if (c27640CzA == null) {
            C24750yX.A0O("errorDialogHandler");
            throw C0RU.createAndThrow();
        }
        A1a();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        C0K4 c0k4 = this.A0G;
        if (c0k4.getValue() instanceof C25681C3o) {
            string = AbstractC22354AkF.A0x(this, 2132023071);
        } else {
            string = getString(2132023073);
            C24750yX.A0F(string);
        }
        Object value = c0k4.getValue();
        if (value instanceof C3p) {
            string2 = AbstractC22354AkF.A0x(this, 2132023069);
        } else {
            if (value instanceof C25681C3o) {
                i = 2132023076;
                if (A1j()) {
                    i = 2132023067;
                }
            } else {
                i = 2132023101;
            }
            string2 = getString(i);
            C24750yX.A0F(string2);
        }
        c27640CzA.A02(fragmentActivityRequireActivity, string, string2, C29687Dwg.A01(this, 32));
    }

    public final void A1f() {
        Context contextRequireContext;
        int i;
        boolean zA02 = A02();
        Bundle bundle = this.mArguments;
        boolean z = bundle != null ? bundle.getBoolean("from_setting_toggle") : true;
        if (zA02) {
            contextRequireContext = requireContext();
            i = 2132022106;
        } else {
            if (!z) {
                return;
            }
            contextRequireContext = requireContext();
            i = 2132022107;
        }
        AbstractC165607oQ.A1D(contextRequireContext, i, 0);
    }

    public final void A1g() {
        A01(this);
        C27640CzA c27640CzA = this.A05;
        if (c27640CzA == null) {
            C24750yX.A0O("errorDialogHandler");
            throw C0RU.createAndThrow();
        }
        A1a();
        c27640CzA.A04(requireActivity(), C29687Dwg.A01(this, 38));
    }

    public void A1h(String str) {
        C24750yX.A0G(str, 0);
        A01(this);
        C27640CzA c27640CzA = this.A05;
        if (c27640CzA == null) {
            C24750yX.A0O("errorDialogHandler");
            throw C0RU.createAndThrow();
        }
        A1a();
        c27640CzA.A03(requireActivity(), str, C29687Dwg.A01(this, 31));
    }

    public void A1i(boolean z) {
        C4D0 c4d0 = this.A0F;
        if (c4d0 == null) {
            C24750yX.A0O("viewBoundBackgroundScope");
            throw C0RU.createAndThrow();
        }
        C22438Alc.A00(this, null, c4d0, 10, z);
    }

    public final boolean A1j() {
        Bundle bundle;
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (bundle = bundle2.getBundle("com.facebook.fragment.BUNDLE_EXTRAS")) == null) {
            bundle = Bundle.EMPTY;
            C24750yX.A0D(bundle);
        }
        return bundle.getBoolean("is_nux_flow");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1450785504);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e01cf, viewGroup, false);
        C24750yX.A0K(viewInflate, "null cannot be cast to non-null type com.facebook.litho.LithoView");
        LithoView lithoView = (LithoView) viewInflate;
        this.A02 = lithoView;
        String str = "_container";
        if (lithoView != null) {
            MigColorScheme migColorScheme = this.A0D;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                C18P.A11(lithoView, migColorScheme);
                LithoView lithoView2 = this.A02;
                if (lithoView2 != null) {
                    C0DX.A08(-1305707218, iA02);
                    return lithoView2;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C23084Awp c23084Awp = this.A08;
        if (c23084Awp == null) {
            str = "viewModel";
        } else {
            this.A0F = AbstractC22361AkM.A0w(c23084Awp);
            A1b().A0H();
            GoogleAuthController googleAuthController = this.A06;
            if (googleAuthController == null) {
                str = "googleAuthController";
            } else {
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Lifecycle lifecycle = getViewLifecycleOwner().getLifecycle();
                C26831CkG c26831CkG = (C26831CkG) A1b().A0O.getValue();
                C4D0 c4d0 = this.A0F;
                if (c4d0 != null) {
                    googleAuthController.A07(fragmentActivityRequireActivity, lifecycle, c26831CkG, "GDriveSetupRestoreFragment", c4d0);
                    this.A05 = (C27640CzA) AbstractC165617oR.A0l(this, 82282);
                    AbstractC22362AkN.A1C(this, new C29046Dm8(this, null, 46), A1b().A0Q);
                    DGL.A00(this, A1b().A06, C29966E3h.A00(this, 2), 54);
                    A01(this);
                    return;
                }
                str = "viewBoundBackgroundScope";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
