package com.facebook.quicksilver.webviewservice;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.RelativeLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.chatheads.service.ChatHeadService;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia;
import com.facebook.quicksilver.common.sharing.InstantGameShareMedia;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import java.lang.ref.WeakReference;
import p000X.AbstractC08940Hq;
import p000X.AbstractC22352AkD;
import p000X.AbstractC36438HSt;
import p000X.AbstractC40275J7u;
import p000X.AbstractC41110JcJ;
import p000X.AbstractC47356Mgl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass067;
import p000X.C06T;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1OB;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27779D3v;
import p000X.C27831D8n;
import p000X.C28231Dh;
import p000X.C37342HoG;
import p000X.C37343HoH;
import p000X.C40340JAj;
import p000X.C40965JZu;
import p000X.C41681s6;
import p000X.C41721JmR;
import p000X.C45884Llo;
import p000X.C48215Mw4;
import p000X.C48410N3t;
import p000X.C48412N3v;
import p000X.C49345NmV;
import p000X.C49346NmW;
import p000X.C49359Nmj;
import p000X.C49794Nyx;
import p000X.C4A5;
import p000X.C84803wu;
import p000X.C99824lL;
import p000X.E78;
import p000X.ECI;
import p000X.InterfaceC50615ObV;
import p000X.InterfaceC83863v3;
import p000X.M0F;
import p000X.M0G;
import p000X.M0H;
import p000X.M0I;
import p000X.MJD;
import p000X.MVQ;
import p000X.MZ2;
import p000X.N29;
import p000X.N36;
import p000X.NH0;
import p000X.NMD;
import p000X.Nz0;
import p000X.OE2;
import p000X.ViewOnClickListenerC48815NbS;
import p000X.ViewOnClickListenerC48816NbT;

/* loaded from: classes9.dex */
public abstract class QuicksilverOverlayBaseActivity extends FbFragmentActivity implements InterfaceC83863v3 {
    public ViewGroup A00;
    public final C273418w A01 = C273518x.A00(132789);

    public static final C48412N3v A1A(QuicksilverOverlayBaseActivity quicksilverOverlayBaseActivity) {
        return (C48412N3v) C273418w.A0D(quicksilverOverlayBaseActivity.A01);
    }

    public static QuicksilverWebviewService A1B(QuicksilverOverlayBaseActivity quicksilverOverlayBaseActivity) {
        return A1A(quicksilverOverlayBaseActivity).A00();
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A2n() {
        super.A2n();
        ViewGroup viewGroup = this.A00;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x024b  */
    @Override // com.facebook.base.activity.FbFragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A31(Bundle bundle) {
        QuicksilverWebviewService quicksilverWebviewService;
        C40965JZu c40965JZu;
        MZ2 mz2;
        C48410N3t c48410N3t;
        M0H m0h;
        NH0 nh0;
        C48215Mw4 c48215Mw4;
        N36 n36;
        MZ2 mz22;
        QuicksilverWebviewService quicksilverWebviewService2;
        View viewA05;
        QuicksilverWebviewService quicksilverWebviewServiceA1B;
        QuicksilverWebviewService quicksilverWebviewServiceA1B2;
        String str;
        C48215Mw4 c48215Mw42;
        String str2;
        String str3;
        C48215Mw4 c48215Mw43;
        String str4;
        super.A31(bundle);
        boolean z = this instanceof QuicksilverTournamentDialogOverlayActivity;
        if (z) {
            A1A(this).A0B = AbstractC93734aB.A1C(this);
        } else if (this instanceof QuicksilverToSOverlayActivity) {
            A1A(this).A0A = AbstractC93734aB.A1C(this);
            QuicksilverWebviewService quicksilverWebviewServiceA1B3 = A1B(this);
            if (quicksilverWebviewServiceA1B3 != null && (mz22 = (MZ2) C28231Dh.A01(quicksilverWebviewServiceA1B3, 132800)) != null && mz22.A06 != null) {
                NH0 nh02 = mz22.A02;
                N36 n362 = nh02.A0B;
                C0M4 c0m4 = mz22.A01;
                if (!((N29) c0m4.get()).A02() || n362 == null) {
                    ((N29) c0m4.get()).A01();
                    mz22.A00("ToS not shown for unknown reason");
                } else {
                    C27779D3v.A00.A00(this, n362.A00(), new C49359Nmj(mz22), new E78() { // from class: X.Nml
                        @Override // p000X.E78
                        public final void DIb(int i) {
                            C56319S0n c56319S0n;
                            Object obj = this;
                            if (obj instanceof InterfaceC50475OUm) {
                                ((InterfaceC50475OUm) obj).AEY(11, i);
                            } else {
                                if (!(obj instanceof InterfaceC50403ORb) || (c56319S0n = ((ChatHeadService) ((InterfaceC50403ORb) obj)).A06) == null) {
                                    return;
                                }
                                c56319S0n.A1O(11);
                            }
                        }
                    }, nh02.A09, R.id._name_removed__res_0x7f0b1770);
                }
            }
        } else if (this instanceof QuicksilverStartScreenOverlayActivity) {
            A1A(this).A0E = AbstractC93734aB.A1C(this);
            QuicksilverWebviewService quicksilverWebviewServiceA1B4 = A1B(this);
            if (quicksilverWebviewServiceA1B4 != null && (c48410N3t = quicksilverWebviewServiceA1B4.A0B) != null) {
                A2g();
                NMD nmd = c48410N3t.A01;
                if (nmd != null) {
                    if (nmd instanceof M0I) {
                        M0I.A00(this, (M0I) nmd);
                    } else if (nmd instanceof M0G) {
                        final M0G m0g = (M0G) nmd;
                        C48215Mw4 c48215Mw44 = m0g.A0G.A09;
                        InterfaceC50615ObV interfaceC50615ObV = c48215Mw44 == null ? null : c48215Mw44.A0D;
                        AbstractC41110JcJ.A00(this, AbstractC93754aD.A0N(this), new C49345NmV(m0g, 2), new C49346NmW(m0g, 3), interfaceC50615ObV, new Runnable() { // from class: X.O8p
                            public static final String __redex_internal_original_name = "QuicksilverSandboxNewGameStartScreenControllerHandler$$ExternalSyntheticLambda5";

                            @Override // java.lang.Runnable
                            public final void run() {
                                QuicksilverWebviewService quicksilverWebviewService3 = m0g.A00;
                                if (quicksilverWebviewService3 != null) {
                                    quicksilverWebviewService3.A0B(null, MJD.A09);
                                }
                            }
                        });
                        QuicksilverWebviewService quicksilverWebviewService3 = m0g.A00;
                        if (quicksilverWebviewService3 != null) {
                            Bundle bundleA0G = C18N.A0G();
                            if (interfaceC50615ObV != null) {
                                bundleA0G.putString("app_id", c48215Mw44 != null ? c48215Mw44.A0f : null);
                                bundleA0G.putString("sandboxPrivacyAudienceString", interfaceC50615ObV.B7a());
                                bundleA0G.putString("sandboxCtaButtonString", interfaceC50615ObV.AhP());
                                bundleA0G.putString("sandboxCtaRedirectUrl", interfaceC50615ObV.AhQ());
                            }
                            quicksilverWebviewService3.A0B(bundleA0G, MJD.A0Q);
                        }
                    } else if (!(nmd instanceof M0F) && (c48215Mw4 = (nh0 = (m0h = (M0H) nmd).A0G).A09) != null && (n36 = nh0.A0B) != null) {
                        C0M4 c0m42 = m0h.A0F;
                        if (((N29) c0m42.get()).A02()) {
                            C27779D3v.A00.A00(this, n36.A00(), m0h.A00, m0h.A01, c48215Mw4, R.id._name_removed__res_0x7f0b0935);
                        } else {
                            ((N29) c0m42.get()).A01();
                        }
                    }
                }
            }
            QuicksilverWebviewService quicksilverWebviewServiceA1B5 = A1B(this);
            if (quicksilverWebviewServiceA1B5 != null && (mz2 = (MZ2) C28231Dh.A01(quicksilverWebviewServiceA1B5, 132800)) != null && 11 == quicksilverWebviewServiceA1B5.A00 && mz2.A01()) {
                setRequestedOrientation(1);
            }
        } else if (this instanceof QuicksilverShareNTOverlayActivity) {
            C48412N3v c48412N3vA1A = A1A(this);
            c48412N3vA1A.A08 = AbstractC93734aB.A1C(this);
            WeakReference weakReference = c48412N3vA1A.A0D;
            if (weakReference != null && (quicksilverWebviewService = (QuicksilverWebviewService) weakReference.get()) != null && (c40965JZu = quicksilverWebviewService.A0G) != null) {
                c40965JZu.A00 = this;
            }
        } else if (this instanceof QuicksilverNTDialogOverlayActivity) {
            A1A(this).A06 = AbstractC93734aB.A1C(this);
        } else if (this instanceof QuicksilverMatchOverlayActivity) {
            A1A(this).A05 = AbstractC93734aB.A1C(this);
        } else if (this instanceof QuicksilverHSShortcutActivity) {
            A1A(this).A04 = AbstractC93734aB.A1C(this);
        } else {
            A1A(this).A03 = AbstractC93734aB.A1C(this);
        }
        Window window = getWindow();
        if (window == null) {
            throw AnonymousClass001.A0O();
        }
        View decorView = window.getDecorView();
        C24750yX.A0C(decorView);
        decorView.setSystemUiVisibility(5894);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.addFlags(128);
        }
        boolean z2 = this instanceof QuicksilverMatchOverlayActivity;
        setContentView(z2 ? C01932._name_removed__res_0x7f1e069f : C01932._name_removed__res_0x7f1e06a3);
        this.A00 = (ViewGroup) findViewById(R.id._name_removed__res_0x7f0b127f);
        if (z) {
            QuicksilverWebviewService quicksilverWebviewServiceA1B6 = A1B(this);
            if (quicksilverWebviewServiceA1B6 != null) {
                C37343HoH c37343HoH = new C37343HoH(this);
                C37343HoH.A00(c37343HoH);
                C0M4 c0m43 = quicksilverWebviewServiceA1B6.A0t.A00;
                ((C40340JAj) c0m43.get()).A07 = c37343HoH;
                C40340JAj c40340JAj = (C40340JAj) c0m43.get();
                c40340JAj.A00();
                c40340JAj.A01(C18P.A0K());
                viewA05 = c40340JAj.A07;
            } else {
                viewA05 = null;
            }
        } else if (this instanceof QuicksilverToSOverlayActivity) {
            QuicksilverWebviewService quicksilverWebviewServiceA1B7 = A1B(this);
            if (quicksilverWebviewServiceA1B7 != null) {
                viewA05 = quicksilverWebviewServiceA1B7.A06;
            }
        } else if (this instanceof QuicksilverStartScreenOverlayActivity) {
            QuicksilverWebviewService quicksilverWebviewServiceA1B8 = A1B(this);
            if (quicksilverWebviewServiceA1B8 != null) {
                viewA05 = quicksilverWebviewServiceA1B8.A05;
            }
        } else if (this instanceof QuicksilverShareNTOverlayActivity) {
            QuicksilverShareNTOverlayActivity quicksilverShareNTOverlayActivity = (QuicksilverShareNTOverlayActivity) this;
            viewA05 = null;
            viewA05 = null;
            viewA05 = null;
            if (A1B(quicksilverShareNTOverlayActivity) != null && (quicksilverWebviewServiceA1B2 = A1B(quicksilverShareNTOverlayActivity)) != null) {
                FbUserSession fbUserSession = quicksilverShareNTOverlayActivity.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0O();
                }
                String str5 = null;
                if (quicksilverWebviewServiceA1B2.A0S != null) {
                    C4A5 c4a5A03 = C1CO.A03();
                    MVQ mvq = quicksilverWebviewServiceA1B2.A0S;
                    if (mvq == null || !mvq.A06) {
                        C18N.A1X(c4a5A03, 72339786274376597L);
                        MVQ mvq2 = quicksilverWebviewServiceA1B2.A0S;
                        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                        if (mvq2 == null || (str = mvq2.A01) == null) {
                            str = "{}";
                        }
                        C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str, "payload");
                        MVQ mvq3 = quicksilverWebviewServiceA1B2.A0S;
                        if (mvq3 != null && (str3 = mvq3.A05) != null) {
                            C06T.A00(c06tA0Q, str3, "preview_description");
                        }
                        NH0 nh03 = quicksilverWebviewServiceA1B2.A0E;
                        if (nh03 == null || (c48215Mw42 = nh03.A09) == null || (str2 = c48215Mw42.A0f) == null) {
                            QuicksilverWebviewService.A04(quicksilverWebviewServiceA1B2, QuicksilverWebviewService.A01(quicksilverWebviewServiceA1B2));
                        } else {
                            C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, str2, "app_id");
                            c06tA0Q2.A0I(c06tA0Q, "link_params");
                            C41721JmR c41721JmR = (C41721JmR) C273418w.A0D(quicksilverWebviewServiceA1B2.A11);
                            Nz0 nz0 = new Nz0(quicksilverShareNTOverlayActivity, fbUserSession, quicksilverWebviewServiceA1B2);
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U, "input");
                            C1OB c1obA0f = AbstractC36438HSt.A0f(fbUserSession);
                            C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45884Llo.class, "FBGamingCreatePlayLinkMutation", null, "input", "fbandroid", -1890021152, 384, 3641187944L, 3641187944L, false, true));
                            AbstractC36438HSt.A1N(c99824lLA02);
                            c41721JmR.A01.A04(new OE2(nz0, c41721JmR, c1obA0f.A06(c99824lLA02)));
                        }
                        viewA05 = new C37342HoG(quicksilverShareNTOverlayActivity);
                    } else {
                        C37342HoG c37342HoG = new C37342HoG(quicksilverShareNTOverlayActivity);
                        C273418w.A0G(quicksilverWebviewServiceA1B2.A0m);
                        C40965JZu c40965JZu2 = new C40965JZu(fbUserSession, c37342HoG);
                        quicksilverWebviewServiceA1B2.A0G = c40965JZu2;
                        NH0 nh04 = quicksilverWebviewServiceA1B2.A0E;
                        if (nh04 != null && (str4 = nh04.A0G) != null) {
                            c40965JZu2.A01 = str4;
                        }
                        c37342HoG.A02 = new C49794Nyx(quicksilverWebviewServiceA1B2);
                        MVQ mvq4 = quicksilverWebviewServiceA1B2.A0S;
                        viewA05 = c37342HoG;
                        if (nh04 != null) {
                            viewA05 = c37342HoG;
                            viewA05 = c37342HoG;
                            if (nh04.A09 != null && mvq4 != null) {
                                AbstractC40275J7u abstractC40275J7u = (AbstractC40275J7u) C273418w.A0D(quicksilverWebviewServiceA1B2.A0l);
                                String str6 = mvq4.A03;
                                NH0 nh05 = quicksilverWebviewServiceA1B2.A0E;
                                if (nh05 != null && (c48215Mw43 = nh05.A09) != null) {
                                    str5 = c48215Mw43.A0f;
                                }
                                InstantGameShareMedia instantGameShareMedia = mvq4.A00;
                                C24750yX.A0K(instantGameShareMedia, "null cannot be cast to non-null type com.facebook.quicksilver.common.sharing.InstantGameImageShareMedia");
                                c40965JZu2.A02(fbUserSession, abstractC40275J7u, str6, str5, ((InstantGameImageShareMedia) instantGameShareMedia).A00, mvq4.A05, mvq4.A01, mvq4.A02, mvq4.A04, mvq4.A06);
                                viewA05 = c37342HoG;
                            }
                        }
                    }
                }
            }
        } else if (this instanceof QuicksilverNTDialogOverlayActivity) {
            viewA05 = null;
            viewA05 = null;
            if (A1B(this) != null && (quicksilverWebviewServiceA1B = A1B(this)) != null) {
                viewA05 = quicksilverWebviewServiceA1B.A05(this);
            }
        } else if (z2) {
            QuicksilverWebviewService quicksilverWebviewServiceA1B9 = A1B(this);
            if (quicksilverWebviewServiceA1B9 != null) {
                viewA05 = quicksilverWebviewServiceA1B9.A0Q;
            }
        } else if (this instanceof QuicksilverHSShortcutActivity) {
            WeakReference weakReference2 = A1A(this).A0D;
            if (weakReference2 != null && (quicksilverWebviewService2 = (QuicksilverWebviewService) weakReference2.get()) != null) {
                viewA05 = quicksilverWebviewService2.A0O;
            }
        } else {
            QuicksilverWebviewService quicksilverWebviewServiceA1B10 = A1B(this);
            if (quicksilverWebviewServiceA1B10 != null && quicksilverWebviewServiceA1B10.A0J != null) {
                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
                LithoView lithoView = new LithoView(c41681s6A0L);
                ViewOnClickListenerC48816NbT viewOnClickListenerC48816NbT = new ViewOnClickListenerC48816NbT(this, quicksilverWebviewServiceA1B10, 44);
                ViewOnClickListenerC48815NbS viewOnClickListenerC48815NbSA00 = ViewOnClickListenerC48815NbS.A00(quicksilverWebviewServiceA1B10, 58);
                C273418w.A0G(quicksilverWebviewServiceA1B10.A0y);
                ECI.A1N(C27831D8n.A01(viewOnClickListenerC48815NbSA00, viewOnClickListenerC48816NbT, c41681s6A0L, AbstractC93754aD.A0Y(quicksilverWebviewServiceA1B10), quicksilverWebviewServiceA1B10.A0J), c41681s6A0L, lithoView);
                viewA05 = lithoView;
            }
        }
        if (this.A00 == null || viewA05 == null) {
            finish();
            return;
        }
        if (viewA05.getParent() != null) {
            ViewParent parent = viewA05.getParent();
            C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(viewA05);
        }
        ViewGroup viewGroup = this.A00;
        if (viewGroup != null) {
            viewGroup.addView(viewA05, new RelativeLayout.LayoutParams(-1, -1));
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return AbstractC47356Mgl.A00(C0RG.A00);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity
    public void finish() {
        AbstractC08940Hq.A01(this);
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            Window window = getWindow();
            if (window == null) {
                throw AnonymousClass001.A0O();
            }
            View decorView = window.getDecorView();
            C24750yX.A0C(decorView);
            decorView.setSystemUiVisibility(5894);
        }
    }
}
