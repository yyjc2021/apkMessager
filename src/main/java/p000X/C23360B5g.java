package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.location.model.NearbyPlace;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Calendar;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5g, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23360B5g extends C62082rd implements E7Q, E7S {
    public static final String __redex_internal_original_name = "EventCreationEmbeddedFragment";
    public LithoView A00;
    public E9J A01;
    public D9H A02;
    public D9H A03;
    public FbUserSession A04;
    public C34921ew A05;
    public String A06;
    public boolean A07;
    public final C57162hE A0C = AbstractC22352AkD.A0Q();
    public final C57162hE A0B = AbstractC22352AkD.A0Q();
    public final C273418w A08 = AbstractC22354AkF.A0V(this);
    public final C273418w A09 = C273518x.A00(82490);
    public final C26802Cjn A0D = new C26802Cjn(this);
    public final AbstractC12040Wu A0A = new C23073Awe(this, 3);

    public static final void A01(C23360B5g c23360B5g) {
        String str;
        LithoView lithoView = c23360B5g.A00;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
        } else {
            FbUserSession fbUserSession = c23360B5g.A04;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c23360B5g.A08);
                boolean z = c23360B5g.A07;
                D9H d9h = c23360B5g.A03;
                str = "eventCreationUiModel";
                if (d9h != null) {
                    String str2 = d9h.A02().A03;
                    D9H d9h2 = c23360B5g.A03;
                    if (d9h2 != null) {
                        String str3 = d9h2.A02().A03;
                        C24750yX.A0G(str3, 0);
                        String string = str3.length() > 100 ? c23360B5g.getString(2132028989) : null;
                        D9H d9h3 = c23360B5g.A03;
                        if (d9h3 != null) {
                            Calendar calendar = d9h3.A02().A08;
                            D9H d9h4 = c23360B5g.A03;
                            if (d9h4 != null) {
                                Calendar calendar2 = d9h4.A02().A07;
                                C0M4 c0m4 = c23360B5g.A09.A00;
                                Calendar calendarA00 = D5P.A00((D5P) c0m4.get());
                                calendarA00.add(1, 2);
                                D5P d5p = (D5P) c0m4.get();
                                D9H d9h5 = c23360B5g.A03;
                                if (d9h5 != null) {
                                    String strA02 = d5p.A02(c23360B5g.requireContext(), d9h5.A02().A08);
                                    C57162hE c57162hE = c23360B5g.A0C;
                                    D9H d9h6 = c23360B5g.A03;
                                    if (d9h6 != null) {
                                        Integer num = d9h6.A02().A01;
                                        D9H d9h7 = c23360B5g.A03;
                                        if (d9h7 != null) {
                                            Calendar calendar3 = d9h7.A02().A06;
                                            D9H d9h8 = c23360B5g.A03;
                                            if (d9h8 != null) {
                                                Calendar calendar4 = d9h8.A02().A05;
                                                D5P d5p2 = (D5P) c0m4.get();
                                                D9H d9h9 = c23360B5g.A03;
                                                if (d9h9 != null) {
                                                    Calendar calendar5 = d9h9.A02().A08;
                                                    D9H d9h10 = c23360B5g.A03;
                                                    if (d9h10 != null) {
                                                        String strA03 = d5p2.A03(c23360B5g.requireContext(), calendar5, d9h10.A02().A06);
                                                        C57162hE c57162hE2 = c23360B5g.A0B;
                                                        D9H d9h11 = c23360B5g.A03;
                                                        if (d9h11 != null) {
                                                            String str4 = d9h11.A02().A02;
                                                            D9H d9h12 = c23360B5g.A03;
                                                            if (d9h12 != null) {
                                                                boolean zA00 = AbstractC26318CbR.A00(c23360B5g.requireContext(), d9h12.A02());
                                                                D9H d9h13 = c23360B5g.A03;
                                                                if (d9h13 != null) {
                                                                    boolean z2 = d9h13.A02().A0B;
                                                                    D9H d9h14 = c23360B5g.A03;
                                                                    if (d9h14 != null) {
                                                                        boolean z3 = d9h14.A02().A09;
                                                                        D9H d9h15 = c23360B5g.A03;
                                                                        if (d9h15 != null) {
                                                                            boolean z4 = d9h15.A02().A0A;
                                                                            C26802Cjn c26802Cjn = c23360B5g.A0D;
                                                                            D9H d9h16 = c23360B5g.A02;
                                                                            str = "eventCreationLocationViewData";
                                                                            String str5 = null;
                                                                            if (d9h16 != null) {
                                                                                String str6 = d9h16.A02().A04;
                                                                                D9H d9h17 = c23360B5g.A02;
                                                                                if (d9h17 != null) {
                                                                                    NearbyPlace nearbyPlace = d9h17.A02().A00;
                                                                                    if (str6 != null) {
                                                                                        str5 = str6;
                                                                                    } else if (nearbyPlace != null) {
                                                                                        str5 = nearbyPlace.A07;
                                                                                    }
                                                                                    C0X0 c0x0A09 = AbstractC22352AkD.A09(c23360B5g);
                                                                                    LithoView lithoView2 = c23360B5g.A00;
                                                                                    if (lithoView2 != null) {
                                                                                        C18O.A1O(migColorSchemeA0o, 2, calendar);
                                                                                        AbstractC165617oR.A1V(c57162hE, 10, num);
                                                                                        AbstractC22357AkI.A1R(c57162hE2, 15, str4);
                                                                                        C24750yX.A0G(c26802Cjn, 21);
                                                                                        C25207BsK c25207BsK = new C25207BsK();
                                                                                        c25207BsK.A01 = fbUserSession;
                                                                                        c25207BsK.A07 = migColorSchemeA0o;
                                                                                        c25207BsK.A0O = z;
                                                                                        c25207BsK.A0C = str2;
                                                                                        c25207BsK.A0D = string;
                                                                                        c25207BsK.A0J = calendar;
                                                                                        c25207BsK.A0I = calendar2;
                                                                                        c25207BsK.A0F = calendarA00;
                                                                                        c25207BsK.A0E = strA02;
                                                                                        c25207BsK.A04 = c57162hE;
                                                                                        c25207BsK.A08 = num;
                                                                                        c25207BsK.A0H = calendar3;
                                                                                        c25207BsK.A0G = calendar4;
                                                                                        c25207BsK.A09 = strA03;
                                                                                        c25207BsK.A03 = c57162hE2;
                                                                                        c25207BsK.A0A = str4;
                                                                                        c25207BsK.A0K = zA00;
                                                                                        c25207BsK.A0N = z2;
                                                                                        c25207BsK.A0L = z3;
                                                                                        c25207BsK.A0M = z4;
                                                                                        c25207BsK.A06 = c26802Cjn;
                                                                                        c25207BsK.A0B = str5;
                                                                                        c25207BsK.A00 = c0x0A09;
                                                                                        c25207BsK.A05 = lithoView2;
                                                                                        c25207BsK.A02 = C273518x.A00(82490);
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        lithoView.A11(c25207BsK);
                                                                                        return;
                                                                                    }
                                                                                    C24750yX.A0O("lithoView");
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A04 = C18P.A0L(this);
        Bundle bundleRequireArguments = requireArguments();
        this.mFragmentManager.A1I(this.A0A, false);
        this.A06 = bundleRequireArguments.getString("arg_thread_id");
        String string = bundleRequireArguments.getString("arg_event_thread_type");
        if (string == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (AbstractC26402Cct.A00(string) == C0RG.A00 && this.A06 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A07 = bundleRequireArguments.getBoolean("arg_is_standalone_community_event_creation", false);
        C34921ew c34921ew = this.A05;
        if (c34921ew != null) {
            requireContext();
            this.A03 = (D9H) c34921ew.A00(82489);
            C34921ew c34921ew2 = this.A05;
            if (c34921ew2 != null) {
                this.A02 = (D9H) c34921ew2.A00(82491);
                return;
            }
        }
        C24750yX.A0O("fragmentSurface");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.E7Q
    public void Cwq(E9J e9j) {
        C24750yX.A0G(e9j, 0);
        this.A01 = e9j;
    }

    @Override // p000X.E7S
    public void CzL(C34921ew c34921ew) {
        C24750yX.A0G(c34921ew, 0);
        this.A05 = c34921ew;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(551315422);
        LithoView lithoViewA0Q = AbstractC22360AkL.A0Q(this);
        this.A00 = lithoViewA0Q;
        C0DX.A08(513688927, iA02);
        return lithoViewA0Q;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1025969557);
        super.onDestroy();
        this.mFragmentManager.A1H(this.A0A);
        C0DX.A08(-969060514, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(1026395920);
        super.onResume();
        A01(this);
        C0DX.A08(-370909454, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        E9J e9j = this.A01;
        if (e9j == null) {
            str = "eventCreationContentCallback";
        } else {
            e9j.D5a(getString(2132021186));
            D9H d9h = this.A03;
            if (d9h != null) {
                DGL.A00(getViewLifecycleOwner(), d9h.A00, C29968E3j.A00(C22592AoB.A00(this, 13), 24), 23);
                return;
            }
            str = "eventCreationUiModel";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
