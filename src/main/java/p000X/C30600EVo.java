package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.encryptedbackups.networkverification.viewdata.NetworkVerificationViewData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.EVo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30600EVo extends C62082rd {
    public static final String __redex_internal_original_name = "NetworkVerificationContactSelectionFragment";
    public FbUserSession A00;
    public LithoView A01;
    public NetworkVerificationViewData A02;
    public MigColorScheme A03;
    public InputMethodManager A04;
    public C2BJ A05;
    public final C52082Sn A08 = new C52082Sn();
    public final C273418w A06 = C273318u.A00(99211);
    public final InterfaceC82763se A0B = new C35292GpZ(this, 0);
    public final EAF A0A = new C35246Gof(this, 1);
    public final C35247Gog A0E = new C35247Gog(this, 2);
    public final EOw A07 = new EOw(2);
    public final GoU A0D = new GoU(this, 2);
    public final C35287GpU A0C = new C35287GpU(this, 1);
    public final InterfaceC30118E9e A09 = new C35244God(this, 1);

    /* JADX WARN: Removed duplicated region for block: B:24:0x00e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C32054EyE A01(C30600EVo c30600EVo, ImmutableList immutableList, boolean z) {
        String str;
        String string;
        LithoView lithoView = c30600EVo.A01;
        if (lithoView != null) {
            Ev0 ev0A05 = C32054EyE.A05(lithoView.A0A);
            FbUserSession fbUserSession = c30600EVo.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                ev0A05.A2Q(fbUserSession);
                ev0A05.A2Z(immutableList);
                ev0A05.A2a(ImmutableList.copyOf((Collection) ECG.A17(c30600EVo.A1X().A0B)));
                ev0A05.A2e(true);
                C32054EyE c32054EyE = ev0A05.A01;
                c32054EyE.A1A = z;
                c32054EyE.A1G = true;
                ev0A05.A02.set(21);
                ev0A05.A2V(c30600EVo.A0E);
                ev0A05.A2U(c30600EVo.A0A);
                ev0A05.A2X(C2B8.A0G);
                ev0A05.A2h(c30600EVo.A1X().A0C);
                ev0A05.A2i(false);
                MigColorScheme migColorScheme = c30600EVo.A03;
                if (migColorScheme != null) {
                    ev0A05.A2Y(migColorScheme);
                    ev0A05.A01.A0z = false;
                    ev0A05.A2W(c30600EVo.A0C);
                    ev0A05.A01.A0V = c30600EVo.getString(2132029031);
                    ev0A05.A02.set(3);
                    ev0A05.A2T(c30600EVo.A09);
                    ev0A05.A2b(c30600EVo.getString(2132029032));
                    ev0A05.A2c(null);
                    ev0A05.A01.A0g = c30600EVo.getString(2132029029);
                    ev0A05.A01.A0f = c30600EVo.getString(2132029028);
                    ev0A05.A2d(true);
                    ev0A05.A2f(!c30600EVo.A1X().A0B.isEmpty());
                    boolean z2 = false;
                    if (c30600EVo.A1X().A0C) {
                        if (c30600EVo.A1X().A0C) {
                            LithoView lithoView2 = c30600EVo.A01;
                            if (lithoView2 != null) {
                                View viewA00 = JD8.A00(lithoView2, "omnipicker_search_bar_tag");
                                if (viewA00 == null || (string = viewA00.toString()) == null || AbstractC18130li.A0Q(string)) {
                                }
                            }
                            str = "contentView";
                        } else {
                            z2 = true;
                        }
                    }
                    ev0A05.A2g(z2);
                    ev0A05.A2R(c30600EVo.A08);
                    ev0A05.A2S(c30600EVo.A0D);
                    ev0A05.A2P(c30600EVo.A07);
                    ev0A05.A01.A0J = c30600EVo.A0B;
                    C32054EyE c32054EyEA2N = ev0A05.A2N();
                    C24750yX.A0C(c32054EyEA2N);
                    return c32054EyEA2N;
                }
                str = "colorScheme";
            }
        } else {
            str = "contentView";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public static final void A02(C30600EVo c30600EVo) {
        if (c30600EVo.A1X().A0C) {
            LithoView lithoView = c30600EVo.A01;
            if (lithoView == null) {
                C24750yX.A0O("contentView");
                throw C0RU.createAndThrow();
            }
            View viewA00 = JD8.A00(lithoView, "omnipicker_search_bar_tag");
            C24750yX.A0K(viewA00, "null cannot be cast to non-null type android.widget.EditText");
            ((TextView) viewA00).setText("");
        }
    }

    public static final void A03(C30600EVo c30600EVo, User user) {
        Map map = c30600EVo.A1X().A0B;
        String str = user.A17;
        boolean zContainsKey = map.containsKey(str);
        Map map2 = c30600EVo.A1X().A0B;
        if (zContainsKey) {
            map2.remove(str);
        } else {
            map2.put(str, user);
        }
        A02(c30600EVo);
        A06(c30600EVo, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C30600EVo c30600EVo, String str) {
        C34418GQk c34418GQk;
        C34418GQk c34418GQk2;
        C2BJ c2bj = c30600EVo.A05;
        if (c2bj != null) {
            String str2 = c2bj.A00;
            if (str2 != null) {
                boolean z = AbstractC18130li.A0Q(str2);
                boolean z2 = str == null || AbstractC18130li.A0Q(str);
                NetworkVerificationViewData networkVerificationViewDataA1X = c30600EVo.A1X();
                boolean z3 = true;
                if (str != null && str.length() != 0 && !networkVerificationViewDataA1X.A0C) {
                    networkVerificationViewDataA1X.A0C = true;
                }
                if (str == null || str.length() == 0) {
                    c34418GQk = networkVerificationViewDataA1X.A09;
                    if (c34418GQk != null) {
                        z3 = false;
                        ((GRa) C273418w.A0D(c34418GQk.A05)).A0N = z3;
                        c34418GQk2 = networkVerificationViewDataA1X.A09;
                        if (c34418GQk2 != null) {
                            c34418GQk2.A03(C18N.A0c(), str);
                            if (z && z2) {
                                return;
                            }
                            C2BJ c2bj2 = c30600EVo.A05;
                            if (c2bj2 != null) {
                                c2bj2.A0F(str);
                                return;
                            }
                            C24750yX.A0O("sessionManager");
                        }
                    }
                    C24750yX.A0O("suggestionsLoader");
                } else {
                    c34418GQk = networkVerificationViewDataA1X.A09;
                    if (c34418GQk != null) {
                        ((GRa) C273418w.A0D(c34418GQk.A05)).A0N = z3;
                        c34418GQk2 = networkVerificationViewDataA1X.A09;
                        if (c34418GQk2 != null) {
                        }
                    }
                    C24750yX.A0O("suggestionsLoader");
                }
            }
        } else {
            C24750yX.A0O("sessionManager");
        }
        throw C0RU.createAndThrow();
    }

    public static final void A05(C30600EVo c30600EVo, boolean z) {
        String str;
        if (c30600EVo.A1X().A0C) {
            LithoView lithoView = c30600EVo.A01;
            if (lithoView == null) {
                str = "contentView";
            } else {
                View viewA00 = JD8.A00(lithoView, "omnipicker_search_bar_tag");
                if (!(viewA00 instanceof EditText) || viewA00 == null) {
                    return;
                }
                str = "inputMethodManager";
                InputMethodManager inputMethodManager = c30600EVo.A04;
                if (z) {
                    if (inputMethodManager != null) {
                        inputMethodManager.showSoftInput(viewA00, 0);
                        return;
                    }
                } else if (inputMethodManager != null) {
                    inputMethodManager.hideSoftInputFromWindow(viewA00.getWindowToken(), 0);
                    return;
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A06(C30600EVo c30600EVo, boolean z) {
        c30600EVo.A1X().A08 = new GoX(c30600EVo, z);
        NetworkVerificationViewData networkVerificationViewDataA1X = c30600EVo.A1X();
        Integer num = C0RG.A0N;
        C24750yX.A0C(ImmutableList.m410of());
        networkVerificationViewDataA1X.A0A = ECF.A14(ImmutableList.builder(), ECH.A0i(networkVerificationViewDataA1X.A05).A0n);
        C34418GQk c34418GQk = networkVerificationViewDataA1X.A09;
        if (c34418GQk != null) {
            HNN hnn = networkVerificationViewDataA1X.A08;
            if (hnn == null) {
                throw AnonymousClass001.A0O();
            }
            c34418GQk.A01(networkVerificationViewDataA1X.A01, hnn);
            C34418GQk c34418GQk2 = networkVerificationViewDataA1X.A09;
            if (c34418GQk2 != null) {
                c34418GQk2.A04(num);
                C34418GQk c34418GQk3 = networkVerificationViewDataA1X.A09;
                if (c34418GQk3 != null) {
                    c34418GQk3.A02(networkVerificationViewDataA1X.A0A);
                    C34418GQk c34418GQk4 = networkVerificationViewDataA1X.A09;
                    if (c34418GQk4 != null) {
                        c34418GQk4.A03(C18N.A0c(), null);
                        return;
                    }
                }
            }
        }
        C24750yX.A0O("suggestionsLoader");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0K();
        Context contextA02 = AbstractC22354AkF.A02(this, 147765);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            NetworkVerificationViewData networkVerificationViewData = new NetworkVerificationViewData();
            networkVerificationViewData.A00 = contextA02;
            networkVerificationViewData.A01 = fbUserSession;
            networkVerificationViewData.A07 = C273518x.A00(114698);
            networkVerificationViewData.A03 = AbstractC29061Hl.A00(contextA02, fbUserSession, 66213);
            networkVerificationViewData.A06 = AbstractC29061Hl.A00(contextA02, fbUserSession, 82345);
            networkVerificationViewData.A04 = AbstractC22354AkF.A0F();
            networkVerificationViewData.A05 = C273318u.A00(66265);
            networkVerificationViewData.A0A = C18N.A0c();
            networkVerificationViewData.A0B = C18N.A10();
            networkVerificationViewData.A02 = new C23J(EnumC25915CJn.A03);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = networkVerificationViewData;
            NetworkVerificationViewData networkVerificationViewDataA1X = A1X();
            Context contextRequireContext = requireContext();
            C273318u.A05(contextRequireContext, 99210);
            C2B8 c2b8 = C2B8.A0G;
            networkVerificationViewDataA1X.A09 = new C34418GQk(contextRequireContext, networkVerificationViewDataA1X.A01, c2b8, null);
            AbstractC272018e.A05(67335);
            FbUserSession fbUserSession2 = this.A00;
            if (fbUserSession2 != null) {
                C2BJ c2bjA00 = C2B3.A00(requireContext(), fbUserSession2, c2b8);
                this.A05 = c2bjA00;
                c2bjA00.A0D(EnumC32536FOm.A08);
                this.A04 = (InputMethodManager) AbstractC22356AkH.A0l(this, 131209);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    public final NetworkVerificationViewData A1X() {
        NetworkVerificationViewData networkVerificationViewData = this.A02;
        if (networkVerificationViewData != null) {
            return networkVerificationViewData;
        }
        C24750yX.A0O("networkVerificationViewData");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(2147008576);
        C24750yX.A0G(layoutInflater, 0);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        this.A03 = AbstractC22362AkN.A0k(this);
        LithoView lithoViewA0E = ECH.A0E(this);
        this.A01 = lithoViewA0E;
        MigColorScheme migColorScheme = this.A03;
        if (migColorScheme == null) {
            str = "colorScheme";
        } else {
            C18P.A11(lithoViewA0E, migColorScheme);
            F2r f2r = new F2r(null, AbstractC22354AkF.A0x(this, 2132029030));
            LithoView lithoView = this.A01;
            str = "contentView";
            if (lithoView != null) {
                lithoView.A11(A01(this, AbstractC93734aB.A0y(new C31751Eru(AbstractC93734aB.A0y(f2r), 1)), false));
                LithoView lithoView2 = this.A01;
                if (lithoView2 != null) {
                    C0DX.A08(-1734182385, iA02);
                    return lithoView2;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ECG.A1C(this, A1X().A02, new C29966E3h(this, 19), 15);
    }
}
