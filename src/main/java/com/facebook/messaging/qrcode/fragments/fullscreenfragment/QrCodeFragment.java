package com.facebook.messaging.qrcode.fragments.fullscreenfragment;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p000X.AbstractC1072652a;
import p000X.AbstractC1519679d;
import p000X.AbstractC157367Zs;
import p000X.AbstractC16250gj;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22363AkO;
import p000X.AbstractC22364AkP;
import p000X.AbstractC23750vr;
import p000X.AbstractC44921yC;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BIZ;
import p000X.BSf;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0DX;
import p000X.C0Es;
import p000X.C0K4;
import p000X.C0NX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1BC;
import p000X.C1O9;
import p000X.C22490AmU;
import p000X.C22590Ao9;
import p000X.C22G;
import p000X.C23102Ax9;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27413Cuc;
import p000X.C28071DKq;
import p000X.C29004Dku;
import p000X.C29672DwR;
import p000X.C37035HhU;
import p000X.C4AH;
import p000X.C4CP;
import p000X.C4EI;
import p000X.C62082rd;
import p000X.C62112rg;
import p000X.C6HU;
import p000X.C6HV;
import p000X.C6HY;
import p000X.C6HZ;
import p000X.C84803wu;
import p000X.C93834aM;
import p000X.C99824lL;
import p000X.DGJ;
import p000X.EnumC131556Ha;
import p000X.GLO;
import p000X.GRh;
import p000X.HT4;
import p000X.InterfaceC09250Jq;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC875145m;

/* loaded from: classes6.dex */
public final class QrCodeFragment extends C62082rd implements C4EI, C4AH {
    public static final C27413Cuc A0D = new C27413Cuc();
    public static final Set A0E = AbstractC23750vr.A07("menu_tab_top_right", "menu_tab_drawer_folder");
    public FbUserSession A00;
    public LithoView A01;
    public C6HV A02;
    public C4CP A03;
    public String A04;
    public boolean A05;
    public C37035HhU A06;
    public String A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C0K4 A0C;

    public QrCodeFragment() {
        C29672DwR c29672DwRA00 = C29672DwR.A00(this, 3);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C29672DwR.A00(C29672DwR.A00(this, 0), 1));
        this.A0C = AbstractC22352AkD.A0C(C29672DwR.A00(c0k4A00, 2), c29672DwRA00, new C22490AmU(36, c0k4A00, (Object) null), AbstractC93734aB.A1G(C23102Ax9.class));
        this.A08 = C273518x.A00(16458);
        this.A0A = C273318u.A00(99091);
        this.A04 = "settings_top";
        this.A02 = C6HV.A0o;
        this.A0B = C273318u.A00(66216);
        this.A09 = C273518x.A00(101295);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x014d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(QrCodeFragment qrCodeFragment, InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        HT4 ht4;
        Context context;
        C93834aM c93834aMA0g;
        MigColorScheme migColorSchemeA0Y;
        View view;
        QrCodeFragment qrCodeFragment2 = qrCodeFragment;
        if (C29004Dku.A02(29, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(qrCodeFragment2, interfaceC09350Kg, 29);
            }
        }
        Object objA0g = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(objA0g);
            C23102Ax9 c23102Ax9 = (C23102Ax9) qrCodeFragment2.A0C.getValue();
            c29004DkuA00.A01 = qrCodeFragment2;
            c29004DkuA00.A00 = 1;
            MutableLiveData mutableLiveData = c23102Ax9.A02;
            BSf bSf = (BSf) mutableLiveData.getValue();
            if (bSf == null) {
                bSf = new BSf(null, null, null, null, null, null, null, null, null, true, true, true, false);
            }
            C22G c22gA0G = AbstractC22357AkI.A0G(c23102Ax9.A04);
            String str = bSf.A06;
            String str2 = bSf.A05;
            c22gA0G.A00(mutableLiveData, new BSf(bSf.A00, bSf.A01, bSf.A02, bSf.A03, str, str2, bSf.A07, bSf.A08, bSf.A04, true, bSf.A0A, bSf.A0C, bSf.A0B));
            try {
                FbUserSession fbUserSession = c23102Ax9.A03;
                c23102Ax9.A00.getApplicationContext();
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) C1O9.A02(fbUserSession).A06(C99824lL.A02(AbstractC93734aB.A0U(), new C84803wu(BIZ.class, "ResetQRLinkMutation", null, null, "fbandroid", -1843923860, 0, 692251311L, 692251311L, false, true))).get(LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, TimeUnit.MILLISECONDS);
                String strA0t = (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) ? null : ht4.A0t(1661295548);
                if (strA0t != null) {
                    AbstractC22363AkO.A1X(GLO.A00((GLO) C273418w.A0D(c23102Ax9.A05)), C18M.A00(2036), strA0t);
                }
                C23102Ax9.A01(c23102Ax9, strA0t);
                objA0g = true;
            } catch (InterruptedException e) {
                C18960nH.A0Q("QrCodeViewModel", e, "Error regenerating QR hash link");
                C23102Ax9.A01(c23102Ax9, null);
                objA0g = C18N.A0g();
                if (objA0g == c0ay) {
                }
                if (AnonymousClass001.A1U(objA0g)) {
                    c93834aMA0g = AbstractC22359AkK.A0g(context);
                    migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
                    view = qrCodeFragment2.mView;
                    if (view != null) {
                        try {
                            AbstractC22359AkK.A17(context, view, migColorSchemeA0Y, c93834aMA0g, 2132031260);
                        } catch (IllegalArgumentException e2) {
                            InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(qrCodeFragment2.A0B)).ACl("reset_qr_code_and_show_snackbar", 305213491);
                            interfaceC09250JqACl.CxF(e2);
                            interfaceC09250JqACl.A8c("product", "messenger");
                            interfaceC09250JqACl.A8c(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, "qr_code");
                            interfaceC09250JqACl.report();
                        }
                    }
                }
                return C0Es.A00;
            } catch (ExecutionException e3) {
                C18960nH.A0Q("QrCodeViewModel", e3, "Error regenerating QR hash link");
                C23102Ax9.A01(c23102Ax9, null);
                objA0g = C18N.A0g();
                if (objA0g == c0ay) {
                }
                if (AnonymousClass001.A1U(objA0g)) {
                }
                return C0Es.A00;
            } catch (TimeoutException e4) {
                C18960nH.A0Q("QrCodeViewModel", e4, "Error regenerating QR hash link");
                C23102Ax9.A01(c23102Ax9, null);
                objA0g = C18N.A0g();
                if (objA0g == c0ay) {
                }
                if (AnonymousClass001.A1U(objA0g)) {
                }
                return C0Es.A00;
            }
            if (objA0g == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            qrCodeFragment2 = (QrCodeFragment) c29004DkuA00.A01;
            C0AX.A01(objA0g);
        }
        if (AnonymousClass001.A1U(objA0g) && (context = qrCodeFragment2.getContext()) != null) {
            c93834aMA0g = AbstractC22359AkK.A0g(context);
            migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
            view = qrCodeFragment2.mView;
            if (view != null && view.getParent() != null) {
                AbstractC22359AkK.A17(context, view, migColorSchemeA0Y, c93834aMA0g, 2132031260);
            }
        }
        return C0Es.A00;
    }

    public static final void A02(QrCodeFragment qrCodeFragment) {
        C4CP c4cp;
        View view = qrCodeFragment.mView;
        if (view != null) {
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
            if (interfaceC875145mA00.Baj()) {
                interfaceC875145mA00.Coh("QrCodeFragment");
                if (C24750yX.areEqual(qrCodeFragment.A04, "left_nav_drawer_folder") && (c4cp = qrCodeFragment.A03) != null) {
                    c4cp.CfX(C0RG.A0C);
                }
                if (C24750yX.areEqual(qrCodeFragment.A04, "menu_tab_top_right") || C24750yX.areEqual(qrCodeFragment.A04, "menu_tab_drawer_folder")) {
                    GRh gRh = (GRh) C273418w.A0D(qrCodeFragment.A09);
                    FbUserSession fbUserSession = qrCodeFragment.A00;
                    if (fbUserSession == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    gRh.A03(fbUserSession, C0RG.A04);
                }
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    public final void A1X(String str) {
        ArrayList arrayListA1D = AbstractC16250gj.A1D(C6HZ.A02);
        ImmutableMap.Builder builder = new ImmutableMap.Builder();
        if (str == null) {
            str = "";
        }
        builder.put("qr_code_hash", str);
        MontageComposerFragmentParams.Builder builder2 = new MontageComposerFragmentParams.Builder();
        builder2.A0b = true;
        builder2.A0B = C6HU.A02;
        EnumC131556Ha enumC131556Ha = EnumC131556Ha.A05;
        builder2.A07 = enumC131556Ha;
        builder2.A03(C24750yX.A07(enumC131556Ha));
        builder2.A04(arrayListA1D);
        builder2.A0E = this.A02;
        builder2.A0D = C6HY.A08;
        builder2.A0S = new C22590Ao9(this, 49);
        builder2.A0I = AbstractC93744aC.A0R(builder);
        AbstractC157367Zs.A01(AbstractC22352AkD.A09(this), builder2.A00(), NavigationTrigger.A03("qr_code"), 0);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        if (C24750yX.areEqual(this.A04, "menu_tab_top_right") || C24750yX.areEqual(this.A04, "menu_tab_drawer_folder")) {
            GRh gRh = (GRh) C273418w.A0D(this.A09);
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            gRh.A05(fbUserSession, C0RG.A04, true);
        }
        A02(this);
        return true;
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        C24750yX.A0G(c4cp, 0);
        this.A03 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-693672321);
        LithoView lithoView = new LithoView(requireContext(), (AttributeSet) null);
        lithoView.setClickable(true);
        this.A01 = lithoView;
        if (AbstractC93744aC.A1S(this)) {
            this.A05 = false;
        }
        if (this.A05) {
            A1X(null);
            this.A05 = false;
        } else {
            GLO glo = (GLO) C273418w.A0D(this.A0A);
            if (this.A00 == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            String str = this.A04;
            C24750yX.A0G(str, 1);
            C62112rg c62112rgA0A = C18O.A0A(GLO.A00(glo), C18M.A00(2035));
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1M(c62112rgA0A, str);
                c62112rgA0A.A7f("qr_unique_id", "");
                c62112rgA0A.Beo();
            }
        }
        C0DX.A08(-555351866, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(26764362);
        super.onDestroyView();
        this.A01 = null;
        GLO glo = (GLO) C273418w.A0D(this.A0A);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        AbstractC22363AkO.A1X(GLO.A00(glo), C18M.A00(2033), "");
        C0DX.A08(564070249, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(842420215);
        super.onPause();
        C37035HhU c37035HhU = this.A06;
        if (c37035HhU != null) {
            try {
                AbstractC22364AkP.A0m(c37035HhU, this);
            } catch (Throwable th) {
                C18960nH.A0Q("QrCodeFragment", th, "Failed to unregister screenshot content observer");
            }
        }
        C0DX.A08(700383820, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1594929433);
        super.onResume();
        C37035HhU c37035HhU = this.A06;
        if (c37035HhU != null) {
            requireContext().getContentResolver().registerContentObserver(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, true, c37035HhU);
        }
        C0DX.A08(687677197, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(2029574492);
        super.onStart();
        String strA0e = C18O.A0e();
        this.A07 = strA0e;
        if (strA0e != null) {
            C62112rg c62112rgA0A = C18O.A0A(GLO.A00((GLO) C273418w.A0D(this.A0A)), C18M.A00(2038));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("qr_code_session_id", strA0e);
                c62112rgA0A.Beo();
            }
        }
        C0DX.A08(-734465353, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1070093338);
        super.onStop();
        String str = this.A07;
        if (str != null) {
            C62112rg c62112rgA0A = C18O.A0A(GLO.A00((GLO) C273418w.A0D(this.A0A)), C18M.A00(2037));
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A7f("qr_code_session_id", str);
                c62112rgA0A.Beo();
            }
        }
        this.A07 = null;
        C0DX.A08(1530906170, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View currentFocus;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            currentFocus.clearFocus();
            AbstractC1072652a.A01(currentFocus);
        }
        DGJ.A01(getViewLifecycleOwner(), ((C23102Ax9) this.A0C.getValue()).A01, this, 29);
        HandlerThread handlerThreadA01 = ((C1BC) C273418w.A0D(this.A08)).A01("content_observer");
        C24750yX.A0C(handlerThreadA01);
        this.A06 = new C37035HhU(requireContext(), AnonymousClass001.A0A(handlerThreadA01), new C28071DKq(this, 3));
    }
}
