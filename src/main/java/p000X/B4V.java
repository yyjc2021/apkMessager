package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4V extends C62082rd {
    public static final String __redex_internal_original_name = "JewelListFragment";
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public C120855mo A02;
    public EAV A03;
    public C21D A04;
    public JewelDataProvider A05;
    public C27786D4d A06;
    public C27620Cyl A07;
    public C26911Cla A08;
    public C34821em A09;
    public SeE A0A;
    public CRJ A0B;
    public C33931d2 A0C;
    public MigColorScheme A0D;
    public C40461pg A0E;
    public LithoView A0F;
    public C26910ClZ A0G;
    public final C273418w A0H;
    public final C273418w A0I;
    public final InterfaceC78153k7 A0J;
    public final C0K4 A0K;

    public B4V() {
        C21742AZd c21742AZd = new C21742AZd(this, 0);
        C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, new C29102DnB(new C29102DnB(this, 47), 48));
        this.A0K = AbstractC22352AkD.A0C(new C29102DnB(c0k4A00, 49), c21742AZd, C29691Dwk.A01(c0k4A00, null, 5), AbstractC93734aB.A1G(C23148Ay0.class));
        this.A0J = new C1071651o(C0RG.A00);
        this.A0H = C273518x.A00(66943);
        this.A0I = C273518x.A00(82512);
    }

    public static final void A01(BTN btn, BTN btn2, B4V b4v) {
        LithoView lithoView = b4v.A0F;
        if (lithoView != null) {
            FbUserSession fbUserSession = b4v.A01;
            String str = "fbUserSession";
            if (fbUserSession != null) {
                MigColorScheme migColorScheme = b4v.A0D;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C27786D4d c27786D4d = b4v.A06;
                    if (c27786D4d == null) {
                        str = "jewelPushNotificationUpsellBannerController";
                    } else if (b4v.A09 == null) {
                        str = "jewelGating";
                    } else {
                        int iA08 = C18N.A08(C1CO.A0A(fbUserSession), 36605121502387675L);
                        C120855mo c120855mo = b4v.A02;
                        if (c120855mo == null) {
                            str = "jewelListController";
                        } else {
                            AbstractC89334Eq abstractC89334Eq = b4v.A00;
                            if (abstractC89334Eq == null) {
                                str = "jewelListScrollListener";
                            } else {
                                C26910ClZ c26910ClZ = b4v.A0G;
                                if (c26910ClZ == null) {
                                    str = "jewelListLoadMoreListener";
                                } else {
                                    C26911Cla c26911Cla = b4v.A08;
                                    if (c26911Cla == null) {
                                        str = "jewelListItemListener";
                                    } else {
                                        EAV eav = b4v.A03;
                                        if (eav == null) {
                                            str = "pymkActionListener";
                                        } else {
                                            C21D c21d = b4v.A04;
                                            if (c21d != null) {
                                                C0X0 c0x0A09 = AbstractC22352AkD.A09(b4v);
                                                AbstractC22360AkL.A1O(btn, btn2);
                                                C25129Bqw c25129Bqw = new C25129Bqw();
                                                c25129Bqw.A03 = fbUserSession;
                                                c25129Bqw.A0C = migColorScheme;
                                                c25129Bqw.A04 = btn;
                                                c25129Bqw.A05 = btn2;
                                                c25129Bqw.A09 = c27786D4d;
                                                c25129Bqw.A00 = iA08;
                                                c25129Bqw.A06 = c120855mo;
                                                c25129Bqw.A02 = abstractC89334Eq;
                                                c25129Bqw.A0A = c26910ClZ;
                                                c25129Bqw.A0B = c26911Cla;
                                                c25129Bqw.A07 = eav;
                                                c25129Bqw.A08 = c21d;
                                                c25129Bqw.A01 = c0x0A09;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                lithoView.A11(c25129Bqw);
                                                return;
                                            }
                                            str = "inboxPymkRepository";
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A02(B4V b4v) {
        C0K4 c0k4 = b4v.A0K;
        A01((BTN) ((C23148Ay0) c0k4.getValue()).A0A.getValue(), (BTN) ((C23148Ay0) c0k4.getValue()).A0B.getValue(), b4v);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A01 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A05 = (JewelDataProvider) C1C7.A05(fbUserSessionA0L, 82326);
            this.A09 = (C34821em) AbstractC272018e.A05(67974);
            this.A0D = AbstractC22361AkM.A0V(this);
            this.A0E = (C40461pg) C272118f.A01(65982);
            this.A02 = new C120855mo();
            FbUserSession fbUserSession = this.A01;
            if (fbUserSession != null) {
                this.A04 = (C21D) C1C7.A05(fbUserSession, 82500);
                Context contextA02 = AbstractC22354AkF.A02(this, 147828);
                FbUserSession fbUserSession2 = this.A01;
                if (fbUserSession2 != null) {
                    C29102DnB c29102DnB = new C29102DnB(this, 46);
                    C27786D4d c27786D4d = new C27786D4d();
                    c27786D4d.A00 = fbUserSession2;
                    c27786D4d.A06 = c29102DnB;
                    c27786D4d.A03 = C273318u.A00(67974);
                    c27786D4d.A02 = C18N.A0L();
                    c27786D4d.A04 = C273518x.A00(66066);
                    c27786D4d.A01 = AbstractC93734aB.A0d();
                    c27786D4d.A05 = C273318u.A01(contextA02, 67053);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A06 = c27786D4d;
                    this.A00 = new C22862Asu(this, 6);
                    this.A08 = new C26911Cla(this);
                    Context contextA022 = AbstractC22354AkF.A02(this, 82508);
                    C0X0 c0x0 = this.mFragmentManager;
                    C21D c21d = this.A04;
                    if (c21d != null) {
                        this.A03 = new DN6(D0X.A00(contextA022, c0x0, c21d), this, 1);
                        return;
                    }
                    str = "inboxPymkRepository";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -2006409071);
        LithoView lithoViewA00 = LithoView.A00(layoutInflater.getContext(), null, null, this.A0J);
        AbstractC22356AkH.A15(lithoViewA00, -1);
        C0DX.A08(-806478978, iA05);
        return lithoViewA00;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1967205395);
        super.onDestroyView();
        this.A0F = null;
        C0DX.A08(1951799297, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1604941719);
        super.onResume();
        C27786D4d c27786D4d = this.A06;
        if (c27786D4d == null) {
            C24750yX.A0O("jewelPushNotificationUpsellBannerController");
            throw C0RU.createAndThrow();
        }
        if (!(!((InterfaceC879447u) C273418w.A0D(c27786D4d.A04)).BZb())) {
            C48c c48cA0A = C273418w.A0A(c27786D4d.A02);
            C28081Cg c28081Cg = C28061Ce.A01;
            c48cA0A.CkB(AbstractC22356AkH.A0a(c28081Cg, C27786D4d.A07, c27786D4d.A00), 0L);
            c48cA0A.commit();
            C48c c48cA0A2 = C273418w.A0A(c27786D4d.A02);
            c48cA0A2.Ck8(AbstractC22356AkH.A0a(c28081Cg, C27786D4d.A08, c27786D4d.A00), 0);
            c48cA0A2.commit();
        }
        c27786D4d.A06.invoke();
        C0DX.A08(-117193926, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010b  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        boolean z;
        FbUserSession fbUserSession;
        Object value;
        ImmutableList immutableList;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A0F = (LithoView) view;
        C40461pg c40461pg = this.A0E;
        if (c40461pg == null) {
            str = "migColorSchemeFragmentSubscription";
        } else {
            c40461pg.A01(this, new DSS(this, 4));
            MigColorScheme migColorScheme = this.A0D;
            if (migColorScheme != null) {
                C18P.A11(view, migColorScheme);
                this.A0G = new C26910ClZ(this);
                C0K4 c0k4 = this.A0K;
                if (this.A09 != null) {
                    str = "fbUserSession";
                    if (this.A01 != null) {
                        if (jA02 > C18N.A0B(C1CO.A08(), 36605121501601241L)) {
                            z = false;
                            if (z) {
                                ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k4);
                                C22494AmY.A02(viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 26);
                                DN0.A00(this, 4);
                                AbstractC42681u7.A02(null, null, new C22494AmY(this, null, 23), AbstractC22355AkG.A0E(this), 3);
                                Context contextRequireContext = requireContext();
                                fbUserSession = this.A01;
                                if (fbUserSession != null) {
                                }
                            } else {
                                C23148Ay0 c23148Ay0 = (C23148Ay0) c0k4.getValue();
                                Context contextRequireContext2 = requireContext();
                                if (this.A09 == null) {
                                    str = "jewelGating";
                                } else if (this.A01 != null) {
                                    int iA08 = C18N.A08(C1CO.A08(), 36605121501666778L);
                                    if (!C23148Ay0.A00(c23148Ay0)) {
                                        C0WC c0wc = c23148Ay0.A08;
                                        do {
                                            value = c0wc.getValue();
                                            immutableList = (ImmutableList) BTN.A00(c0wc);
                                            C24750yX.A0G(immutableList, 0);
                                        } while (!c0wc.AH4(value, new BTN(immutableList, true)));
                                        c23148Ay0.A06.A03(contextRequireContext2, c23148Ay0.A05, null, "PYMK_MESSENGER_JEWEL", iA08, true, false, true);
                                    }
                                    ViewModel viewModelA0J2 = AbstractC22353AkE.A0J(c0k4);
                                    C22494AmY.A02(viewModelA0J2, ViewModelKt.getViewModelScope(viewModelA0J2), 26);
                                    DN0.A00(this, 4);
                                    AbstractC42681u7.A02(null, null, new C22494AmY(this, null, 23), AbstractC22355AkG.A0E(this), 3);
                                    Context contextRequireContext3 = requireContext();
                                    fbUserSession = this.A01;
                                    if (fbUserSession != null) {
                                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                                        C0X0 c0x0 = this.mFragmentManager;
                                        C27620Cyl c27620Cyl = this.A07;
                                        if (c27620Cyl == null) {
                                            str = "callback";
                                        } else {
                                            TA2 ta2 = (TA2) C1Y5.A00("com_facebook_messaging_inbox_jewel_plugins_interfaces_actionhandler_JewelActionHandlerInterfaceSpec", "All", new Object[]{contextRequireContext3, fbUserSession, interfaceC875145mA00, c0x0, view, c27620Cyl});
                                            SeE seE = new SeE();
                                            seE.A00 = ta2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A0A = seE;
                                            Context contextRequireContext4 = requireContext();
                                            FbUserSession fbUserSession2 = this.A01;
                                            if (fbUserSession2 != null) {
                                                C26724CiX c26724CiX = (C26724CiX) C1Y5.A00("com_facebook_messaging_inbox_jewel_plugins_interfaces_impressionhandler_JewelImpressionHandlerInterfaceSpec", "All", new Object[]{contextRequireContext4, fbUserSession2});
                                                CRJ crj = new CRJ();
                                                crj.A00 = c26724CiX;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A0B = crj;
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (this.A09 != null) {
                            if (this.A01 != null) {
                                z = true;
                                if (!C18N.A1X(C1CO.A08(), 36323646525034873L)) {
                                }
                                if (z) {
                                }
                            }
                        }
                        throw C0RU.createAndThrow();
                    }
                }
                C24750yX.A0O("jewelGating");
                throw C0RU.createAndThrow();
            }
            str = "colorScheme";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
