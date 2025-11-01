package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.navigation.home.drawer.model.FolderNameDrawerFolderKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B60 extends C62082rd implements C4EI, C4IY {
    public static final String __redex_internal_original_name = "FriendRequestsHomeFragment";
    public int A00;
    public FbUserSession A02;
    public CV3 A03;
    public C477828k A04;
    public C21D A05;
    public C4CP A07;
    public MigColorScheme A08;
    public boolean A09;
    public boolean A0A;
    public LithoView A0B;
    public C26405Ccw A0C;
    public InterfaceC30144EAe A0D;
    public EAV A0E;
    public InterfaceC30065E7c A0F;
    public String A0G;
    public final C273418w A0K = C273518x.A00(66943);
    public final C273418w A0I = C273518x.A00(66942);
    public final C273418w A0J = C273518x.A00(66945);
    public final C273418w A0H = AbstractC93734aB.A0W();
    public EnumC131656Hr A01 = EnumC131656Hr.A0F;
    public CKX A06 = CKX.A0I;
    public final C273418w A0L = C273518x.A00(82512);
    public final C26892ClG A0N = new C26892ClG(this);
    public final InterfaceC88664Bi A0M = new DNN(this, 0);
    public final DNL A0P = new DNL(this, 0);
    public final InterfaceC76173ec A0O = new DNG(this, 0);

    public static final void A01(EnumC81693qi enumC81693qi, B60 b60) {
        AbstractC22356AkH.A0R(b60.A0L).A05(enumC81693qi, b60.A01, C2KN.A08, C2KO.A0i);
    }

    public static final void A02(B60 b60) {
        ImmutableList immutableListA0c;
        C21D c21d = b60.A05;
        String str = "inboxPymkRepository";
        if (c21d != null) {
            if (c21d.A0A()) {
                C21D c21d2 = b60.A05;
                if (c21d2 != null) {
                    C37601jo c37601joA0W = AbstractC22357AkI.A0W(b60.A0K);
                    if (b60.A02 == null) {
                        str = "fbUserSession";
                    } else {
                        immutableListA0c = c21d2.A01(C18N.A08(C37601jo.A00(c37601joA0W), 36604460075982010L));
                    }
                }
            } else {
                immutableListA0c = C18N.A0c();
            }
            A03(b60, immutableListA0c);
            return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A03(B60 b60, ImmutableList immutableList) {
        C0M4 c0m4 = b60.A0H.A00;
        if (((C1CI) c0m4.get()).A0A()) {
            A04(b60, immutableList);
        } else {
            ((C1CI) c0m4.get()).A06(new RunnableC28727Dfo(b60, immutableList));
        }
    }

    public static final void A04(B60 b60, ImmutableList immutableList) {
        String str;
        C477828k c477828k = b60.A04;
        if (c477828k == null) {
            str = "friendRequestsRepository";
        } else {
            ImmutableList immutableListA03 = c477828k.A03(b60.A0G);
            LithoView lithoView = b60.A0B;
            if (lithoView == null) {
                return;
            }
            FbUserSession fbUserSession = b60.A02;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorScheme = b60.A08;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    C21D c21d = b60.A05;
                    if (c21d == null) {
                        str = "inboxPymkRepository";
                    } else {
                        EAV eav = b60.A0E;
                        if (eav == null) {
                            str = "pymkActionListener";
                        } else {
                            InterfaceC30144EAe interfaceC30144EAe = b60.A0D;
                            if (interfaceC30144EAe == null) {
                                str = "friendRequestActionListener";
                            } else {
                                C45421zA c45421zA = (C45421zA) C272118f.A01(82676);
                                Context contextRequireContext = b60.requireContext();
                                if (b60.A02 != null) {
                                    C42261tN c42261tNA00 = c45421zA.A00(contextRequireContext);
                                    int i = b60.A00;
                                    boolean z = b60.A0A;
                                    boolean z2 = b60.A09;
                                    C26892ClG c26892ClG = b60.A0N;
                                    EnumC131656Hr enumC131656Hr = b60.A01;
                                    CKX ckx = b60.A06;
                                    AbstractC165617oR.A1W(immutableList, 3, c26892ClG);
                                    AbstractC22360AkL.A1R(enumC131656Hr, ckx);
                                    C25136Br3 c25136Br3 = new C25136Br3();
                                    c25136Br3.A02 = fbUserSession;
                                    c25136Br3.A0A = immutableListA03;
                                    c25136Br3.A0B = immutableList;
                                    c25136Br3.A09 = migColorScheme;
                                    c25136Br3.A06 = c21d;
                                    c25136Br3.A04 = eav;
                                    c25136Br3.A03 = interfaceC30144EAe;
                                    c25136Br3.A08 = c42261tNA00;
                                    c25136Br3.A00 = i;
                                    c25136Br3.A0D = z;
                                    c25136Br3.A0C = z2;
                                    c25136Br3.A05 = c26892ClG;
                                    c25136Br3.A01 = enumC131656Hr;
                                    c25136Br3.A07 = ckx;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    lithoView.A10(c25136Br3);
                                    return;
                                }
                                str = "fbUserSession";
                            }
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A08 = AbstractC22361AkM.A0V(this);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A02 = fbUserSessionA0L;
        String str = "fbUserSession";
        if (fbUserSessionA0L != null) {
            this.A05 = (C21D) C1C7.A05(fbUserSessionA0L, 82500);
            FbUserSession fbUserSession = this.A02;
            if (fbUserSession != null) {
                this.A04 = (C477828k) C1C7.A05(fbUserSession, 82499);
                Context contextA02 = AbstractC22354AkF.A02(this, 82508);
                C0X0 c0x0 = this.mFragmentManager;
                C21D c21d = this.A05;
                if (c21d == null) {
                    str = "inboxPymkRepository";
                } else {
                    C27809D5j c27809D5jA00 = D0X.A00(contextA02, c0x0, c21d);
                    this.A0E = new DN6(c27809D5jA00, this, 0);
                    C26405Ccw c26405Ccw = (C26405Ccw) AbstractC272018e.A05(82510);
                    this.A0C = c26405Ccw;
                    if (c26405Ccw == null) {
                        str = "friendRequestActionHandlerProvider";
                    } else {
                        Context contextRequireContext = requireContext();
                        C0X0 c0x02 = this.mFragmentManager;
                        C477828k c477828k = this.A04;
                        if (c477828k != null) {
                            C24750yX.A0G(c0x02, 2);
                            CV3 cv3 = new CV3();
                            cv3.A00 = contextRequireContext;
                            cv3.A01 = c0x02;
                            cv3.A04 = c477828k;
                            cv3.A03 = C273518x.A00(66945);
                            cv3.A02 = C273318u.A01(contextRequireContext, 82507);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A03 = cv3;
                            this.A0D = new DN3(c27809D5jA00, this);
                            this.A0F = new DNE(this);
                            return;
                        }
                        str = "friendRequestsRepository";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return new FolderNameDrawerFolderKey(EnumC28011By.A0J);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        C24750yX.A0G(c4cp, 0);
        this.A07 = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1078152661);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0244, viewGroup, false);
        C0DX.A08(-2117410019, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(1300240436);
        super.onDestroyView();
        C21D c21d = this.A05;
        if (c21d == null) {
            str = "inboxPymkRepository";
        } else {
            c21d.A09(this.A0P);
            C477828k c477828k = this.A04;
            str = "friendRequestsRepository";
            if (c477828k != null) {
                InterfaceC30065E7c interfaceC30065E7c = this.A0F;
                if (interfaceC30065E7c == null) {
                    str = "friendRequestItemChangeListener";
                } else {
                    c477828k.A08.remove(interfaceC30065E7c);
                    C477828k c477828k2 = this.A04;
                    if (c477828k2 != null) {
                        C07260Aa.A00(c477828k2.A09).remove(this.A0O);
                        this.A0B = null;
                        C0DX.A08(-366378453, iA02);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("user_id_key")) == null) {
            string = null;
        }
        this.A0G = string;
        this.A01 = (string == null || string.length() == 0) ? EnumC131656Hr.A0F : EnumC131656Hr.A08;
        C477828k c477828k = this.A04;
        String str = "friendRequestsRepository";
        if (c477828k != null) {
            InterfaceC76173ec interfaceC76173ec = this.A0O;
            C24750yX.A0G(interfaceC76173ec, 0);
            c477828k.A09.add(interfaceC76173ec);
            this.A09 = true;
            C477828k c477828k2 = this.A04;
            if (c477828k2 != null) {
                if (!c477828k2.A01) {
                    c477828k2.A04(requireContext());
                }
                C477828k c477828k3 = this.A04;
                if (c477828k3 != null) {
                    requireContext();
                    AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    graphQlQueryParamSetA0U.A00.A03().A0I(anonymousClass067.A02(), "input");
                    C1E6.A0E(new C191138zB(c477828k3, 2), AbstractC93744aC.A0T(c477828k3.A05, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BCG.class, "MsgrFriendsRequestMarkAllSeenMutation", null, "input", "fbandroid", -900286864, 384, 2305536819L, 2305536819L, false, true))), c477828k3.A0A);
                    this.A0B = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0904);
                    ((C40461pg) C272118f.A01(65982)).A01(this, new DSS(this, 2));
                    A03(this, C18N.A0c());
                    C21D c21d = this.A05;
                    if (c21d == null) {
                        str = "inboxPymkRepository";
                    } else {
                        c21d.A08(this.A0P);
                        C477828k c477828k4 = this.A04;
                        if (c477828k4 != null) {
                            InterfaceC30065E7c interfaceC30065E7c = this.A0F;
                            if (interfaceC30065E7c != null) {
                                c477828k4.A08.add(interfaceC30065E7c);
                                return;
                            }
                            str = "friendRequestItemChangeListener";
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        String string;
        super.setArguments(bundle);
        if (bundle == null || (string = bundle.getString(AbstractC93724aA.A00(699))) == null) {
            string = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
        }
        this.A06 = CKX.valueOf(string);
    }
}
