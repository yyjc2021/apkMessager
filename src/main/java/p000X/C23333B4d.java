package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.B4d, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23333B4d extends C62082rd {
    public static final /* synthetic */ C0K8[] A0I = {new C072509z(C23333B4d.class, "colorScheme", "getColorScheme()Lcom/facebook/mig/scheme/interfaces/MigColorScheme;"), new C072509z(C23333B4d.class, "peopleYouMayKnowGatingUtil", "getPeopleYouMayKnowGatingUtil()Lcom/facebook/messaging/friending/abtest/PeopleYouMayKnowGatingUtils;"), new C0R7(C23333B4d.class, "suggestionLimit", "getSuggestionLimit()I", 0), new C072509z(C23333B4d.class, "pymkLogger", "getPymkLogger()Lcom/facebook/messaging/analytics/graph/peopleyoumayknow/PeopleYouMayKnowLogger;"), new C072509z(C23333B4d.class, "neueNuxFunnelLogger", "getNeueNuxFunnelLogger()Lcom/facebook/messaging/neue/nux/analytics/NeueNuxFunnelLogger;")};
    public static final String __redex_internal_original_name = "PymkPostContactImportFragment";
    public FbUserSession A00;
    public C27809D5j A01;
    public C477828k A02;
    public C21D A03;
    public boolean A05;
    public boolean A06;
    public LithoView A07;
    public EAV A08;
    public C26896ClL A09;
    public C4KS A0A;
    public InterfaceC88664Bi A0B;
    public final C273418w A0C = AbstractC22354AkF.A0V(this);
    public final C273418w A0E = C273518x.A00(66943);
    public final InterfaceC23460v8 A0H = new C23370uy();
    public final C27495Cw7 A0G = new C27495Cw7();
    public Integer A04 = C0RG.A00;
    public final C273418w A0F = C273518x.A00(82512);
    public final C273418w A0D = C273518x.A00(132367);

    public static final void A01(EnumC81693qi enumC81693qi, C23333B4d c23333B4d) {
        ((NMC) C273418w.A0D(c23333B4d.A0D)).A05("post_contact_import_pymk", AbstractC10760Rg.A0k("post_contact_import_pymk_", enumC81693qi.mValue, "_clicked"), null);
        C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23333B4d.A0F);
        C2KL c2kl = C2KL.SINGLE_CLICK;
        C2KN c2kn = C2KN.A02;
        C2KS c2ks = C2KS.A06;
        C21D c21d = c23333B4d.A03;
        if (c21d == null) {
            C24750yX.A0O("inboxPymkRepository");
            throw C0RU.createAndThrow();
        }
        c22833AsRA0R.A06(enumC81693qi, null, c2kn, C2KO.A0y, c2ks, c2kl, null, null, null, "pymk_messenger_onboarding_app_launch", AbstractC22355AkG.A0s(c21d));
    }

    public static final void A02(C23333B4d c23333B4d) {
        String str;
        c23333B4d.A06 = true;
        A04(c23333B4d, C18N.A0c());
        C21D c21d = c23333B4d.A03;
        if (c21d == null) {
            str = "inboxPymkRepository";
        } else {
            Context contextRequireContext = c23333B4d.requireContext();
            InterfaceC23460v8 interfaceC23460v8 = c23333B4d.A0H;
            C0K8[] c0k8Arr = A0I;
            int iA01 = AnonymousClass001.A01(interfaceC23460v8.BMe(c0k8Arr[2]));
            InterfaceC88664Bi interfaceC88664Bi = c23333B4d.A0B;
            if (interfaceC88664Bi != null) {
                c21d.A03(contextRequireContext, interfaceC88664Bi, Integer.valueOf(AnonymousClass001.A01(c23333B4d.A0H.BMe(c0k8Arr[2]))), "PYMK_MESSENGER_ONBOARDING_SIGN_IN", iA01, true, false, false);
                return;
            }
            str = "networkResultListener";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A03(C23333B4d c23333B4d) {
        ImmutableList immutableListA0c;
        C21D c21d = c23333B4d.A03;
        if (c21d != null) {
            if (c21d.A0A()) {
                C21D c21d2 = c23333B4d.A03;
                if (c21d2 != null) {
                    immutableListA0c = c21d2.A01(AnonymousClass001.A01(c23333B4d.A0H.BMe(A0I[2])));
                    if (immutableListA0c == null) {
                        throw AnonymousClass001.A0O();
                    }
                }
            } else {
                immutableListA0c = C18N.A0c();
            }
            A04(c23333B4d, immutableListA0c);
            return;
        }
        C24750yX.A0O("inboxPymkRepository");
        throw C0RU.createAndThrow();
    }

    public static final void A04(C23333B4d c23333B4d, ImmutableList immutableList) {
        String str;
        LithoView lithoView = c23333B4d.A07;
        if (lithoView != null) {
            FbUserSession fbUserSession = c23333B4d.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23333B4d.A0C);
                C21D c21d = c23333B4d.A03;
                if (c21d == null) {
                    str = "inboxPymkRepository";
                } else {
                    EAV eav = c23333B4d.A08;
                    if (eav == null) {
                        str = "actionListener";
                    } else {
                        C26896ClL c26896ClL = c23333B4d.A09;
                        if (c26896ClL != null) {
                            boolean z = c23333B4d.A06;
                            Integer num = c23333B4d.A04;
                            C0X0 c0x0 = c23333B4d.mFragmentManager;
                            boolean z2 = c23333B4d.A05;
                            C22833AsR c22833AsRA0R = AbstractC22356AkH.A0R(c23333B4d.A0F);
                            C24750yX.A0J(migColorSchemeA0o, immutableList);
                            AbstractC165617oR.A1V(num, 8, c22833AsRA0R);
                            C24813Blq c24813Blq = new C24813Blq();
                            c24813Blq.A01 = fbUserSession;
                            c24813Blq.A06 = migColorSchemeA0o;
                            c24813Blq.A07 = immutableList;
                            c24813Blq.A05 = c21d;
                            c24813Blq.A03 = eav;
                            c24813Blq.A04 = c26896ClL;
                            c24813Blq.A0A = z;
                            c24813Blq.A08 = num;
                            c24813Blq.A00 = c0x0;
                            c24813Blq.A09 = z2;
                            c24813Blq.A02 = c22833AsRA0R;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24813Blq);
                            return;
                        }
                        str = "postContactImportListener";
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c2  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        C21D c21d;
        this.A00 = C18P.A0L(this);
        C0M4 c0m4 = this.A0E.A00;
        int iA08 = C18N.A08(C37601jo.A00((C37601jo) c0m4.get()), 36605061371207114L);
        this.A0H.D61(Integer.valueOf(iA08), A0I[2]);
        ((NMC) C273418w.A0D(this.A0D)).A05(C18M.A00(1182), "post_contact_import_pymk", null);
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            this.A03 = (C21D) C1C7.A02(null, fbUserSession, 82500);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                this.A02 = (C477828k) C1C7.A02(null, fbUserSession2, 82499);
                C37601jo c37601jo = (C37601jo) c0m4.get();
                if (this.A00 != null) {
                    int iA082 = C18N.A08(C37601jo.A00(c37601jo), 36605061371272651L);
                    if (iA082 == 1 || iA082 == 2) {
                        this.A04 = C0RG.A01;
                        C26895ClK c26895ClK = new C26895ClK(this);
                        C27495Cw7 c27495Cw7 = this.A0G;
                        Context contextRequireContext = requireContext();
                        FbUserSession fbUserSession3 = this.A00;
                        if (fbUserSession3 != null) {
                            C273418w.A0E(c27495Cw7.A01).execute(new RunnableC28852Dhp(contextRequireContext, fbUserSession3, c27495Cw7, c26895ClK));
                            this.A0B = new DNN(this, 2);
                            this.A0A = new DNL(this, 2);
                            Context contextA02 = AbstractC22354AkF.A02(this, 82508);
                            C0X0 c0x0 = this.mFragmentManager;
                            c21d = this.A03;
                            if (c21d == null) {
                                this.A01 = D0X.A00(contextA02, c0x0, c21d);
                                this.A08 = new DN4(this);
                                this.A09 = new C26896ClL(this);
                                return;
                            }
                            str = "inboxPymkRepository";
                        }
                    } else {
                        this.A0B = new DNN(this, 2);
                        this.A0A = new DNL(this, 2);
                        Context contextA022 = AbstractC22354AkF.A02(this, 82508);
                        C0X0 c0x02 = this.mFragmentManager;
                        c21d = this.A03;
                        if (c21d == null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1907849166);
        LithoView lithoViewA0G = AbstractC22361AkM.A0G(this);
        AbstractC22359AkK.A19(lithoViewA0G);
        this.A07 = lithoViewA0G;
        C0DX.A08(1213567714, iA02);
        return lithoViewA0G;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(-1974859943);
        super.onDestroyView();
        C21D c21d = this.A03;
        if (c21d == null) {
            str = "inboxPymkRepository";
        } else {
            C4KS c4ks = this.A0A;
            if (c4ks == null) {
                str = "itemChangeListener";
            } else {
                c21d.A09(c4ks);
                this.A07 = null;
                C37601jo c37601joA0W = AbstractC22357AkI.A0W(this.A0E);
                if (this.A00 != null) {
                    int iA08 = C18N.A08(C37601jo.A00(c37601joA0W), 36605061371272651L);
                    if (iA08 == 1 || iA08 == 2) {
                        this.A0G.A00();
                    }
                    C0DX.A08(-754148514, iA02);
                    return;
                }
                str = "fbUserSession";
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
        C21D c21d = this.A03;
        if (c21d == null) {
            str = "inboxPymkRepository";
        } else {
            C4KS c4ks = this.A0A;
            if (c4ks != null) {
                c21d.A08(c4ks);
                A02(this);
                return;
            }
            str = "itemChangeListener";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
