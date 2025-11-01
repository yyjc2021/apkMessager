package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.SettableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.ListIterator;

/* loaded from: classes7.dex */
public final class F4I extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "M4MontagePreferenceFragment";
    public int A00;
    public EnumC32498FMq A01;
    public FbUserSession A02;
    public C31726ErR A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public C32924Fex A0F;
    public C27357CtL A0G;
    public final C44827L7j A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C273418w A0U;
    public final C273418w A0V;
    public final G2N A0W;
    public final C34595Gc6 A0X;
    public final C34677GdV A0Z;
    public final ECr A0a;
    public final ECr A0b;
    public final C273418w A0Y = C273318u.A02(this, 100176);
    public final C273418w A0Q = C273518x.A00(100185);
    public final C273418w A0N = C273518x.A00(82272);
    public final C273418w A0R = C273518x.A00(68015);
    public final C273418w A0K = C273518x.A00(100184);

    public F4I() {
        C273318u.A02(this, 98715);
        this.A0L = C273318u.A02(this, 100180);
        this.A0V = AbstractC165607oQ.A0K();
        this.A0M = C273318u.A00(626);
        this.A0Z = (C34677GdV) C272118f.A01(100179);
        this.A0O = C273318u.A02(this, 49530);
        this.A0P = C273318u.A00(100820);
        this.A0U = C273318u.A00(100178);
        this.A0S = C273318u.A00(115652);
        this.A0I = C273318u.A00(82275);
        this.A0H = AbstractC76803hP.A06();
        this.A0J = C273318u.A00(99790);
        this.A0T = C273318u.A00(100196);
        this.A0X = new C34595Gc6(this, 0);
        this.A0W = new G2N(this);
        this.A0a = ECr.A00(this, 51);
        this.A0b = ECr.A00(this, 52);
    }

    public static final C32996Fgv A01(F4I f4i) {
        return (C32996Fgv) C273418w.A0D(f4i.A0Y);
    }

    @Override // p000X.AbstractC25831CFz, p000X.LT4, p000X.C62082rd
    public void A1S(Bundle bundle) {
        super.A1S(bundle);
        this.A02 = C18P.A0L(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x009f  */
    @Override // p000X.AbstractC25831CFz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        boolean z;
        LithoView lithoView = ((AbstractC25831CFz) this).A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1c();
        Context context = getContext();
        if (context == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C27357CtL c27357CtL = this.A0G;
        if (c27357CtL == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        String str = this.A04;
        if (str != null && str.equals("FRIENDS_AND_CONNECTIONS")) {
            this.A04 = "FRIENDS";
        }
        Bundle bundle = this.mArguments;
        MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
        boolean z2 = this.A0B;
        String str2 = this.A04;
        if (str2 == null) {
            str2 = "UNSET";
        }
        boolean z3 = this.A09;
        boolean z4 = this.A0E;
        boolean z5 = this.A08;
        String str3 = this.A06;
        String str4 = this.A05;
        boolean z6 = this.A0A;
        G2N g2n = this.A0W;
        int i = this.A00;
        C31726ErR c31726ErR = this.A03;
        boolean z7 = this.A0D;
        if (bundle != null) {
            z = bundle.getBoolean("is_from_privacy_controls");
        }
        C24750yX.A0G(g2n, 3);
        C31950EwG c31950EwG = new C31950EwG();
        c31950EwG.A01 = fbUserSession;
        c31950EwG.A04 = migColorSchemeA0k;
        c31950EwG.A02 = g2n;
        c31950EwG.A0C = z2;
        c31950EwG.A05 = str2;
        c31950EwG.A09 = z3;
        c31950EwG.A00 = i;
        c31950EwG.A03 = c31726ErR;
        c31950EwG.A0D = z7;
        c31950EwG.A0A = z;
        c31950EwG.A0E = z4;
        c31950EwG.A08 = z5;
        c31950EwG.A07 = str3;
        c31950EwG.A0B = z6;
        c31950EwG.A06 = str4;
        AbstractC25831CFz.A0B(c31950EwG, c41681s6A0L, lithoView, this, c27357CtL);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1e() {
        List listA0t;
        String[] strArrA1b;
        User userA0Y;
        List listA0t2;
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C0M4 c0m4 = this.A0K.A00;
        C34322GId c34322GId = (C34322GId) c0m4.get();
        C24750yX.A0G(fbUserSessionA0L, 0);
        C0M4 c0m42 = ((C122605ps) C273418w.A0D(c34322GId.A01)).A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m42);
        String str = ((FbUserSessionImpl) fbUserSessionA0L).A02;
        C28081Cg c28081Cg = C28061Ce.A01;
        C28061Ce c28061Ce = AbstractC28041Cc.A0A;
        boolean zAc7 = fbSharedPreferencesA0R.Ac7(AbstractC93744aC.A0N(c28081Cg, c28061Ce, "is_nido_user", str), false);
        boolean zAc72 = C18N.A0R(c0m42).Ac7(AbstractC93744aC.A0N(c28081Cg, c28061Ce, "supervision_", str), false);
        if (!zAc7 && !zAc72) {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c34322GId.A02);
            C28051Cd c28051Cd = C34322GId.A03;
            String strBGH = fbSharedPreferencesA0B.BGH(c28051Cd);
            if (strBGH != null) {
                List listA0x = AbstractC93744aC.A0x(strBGH, ":", 0);
                if (listA0x.isEmpty()) {
                    listA0t = C17700kr.A00;
                    strArrA1b = C18N.A1b(listA0t, 0);
                    if (strArrA1b.length == 3) {
                        if (C273418w.A00(c34322GId.A00) - Long.parseLong(strArrA1b[1]) < 86400000) {
                        }
                    }
                } else {
                    ListIterator listIteratorA0z = AbstractC93744aC.A0z(listA0x);
                    while (listIteratorA0z.hasPrevious()) {
                        if (C18P.A09(listIteratorA0z) != 0) {
                            listA0t = C18P.A0t(listA0x, listIteratorA0z);
                            break;
                        }
                    }
                    listA0t = C17700kr.A00;
                    strArrA1b = C18N.A1b(listA0t, 0);
                    if (strArrA1b.length == 3 && (userA0Y = C18P.A0Y()) != null && C24750yX.areEqual(userA0Y.A17, strArrA1b[0])) {
                        if (C273418w.A00(c34322GId.A00) - Long.parseLong(strArrA1b[1]) < 86400000) {
                            String strBGH2 = C273418w.A0B(((C34322GId) c0m4.get()).A02).BGH(c28051Cd);
                            boolean z = false;
                            if (strBGH2 != null) {
                                List listA0x2 = AbstractC93744aC.A0x(strBGH2, ":", 0);
                                if (listA0x2.isEmpty()) {
                                    listA0t2 = C17700kr.A00;
                                    if (Boolean.parseBoolean(C18N.A1b(listA0t2, 0)[2])) {
                                    }
                                } else {
                                    ListIterator listIteratorA0z2 = AbstractC93744aC.A0z(listA0x2);
                                    while (listIteratorA0z2.hasPrevious()) {
                                        if (C18P.A09(listIteratorA0z2) != 0) {
                                            listA0t2 = C18P.A0t(listA0x2, listIteratorA0z2);
                                            break;
                                        }
                                    }
                                    listA0t2 = C17700kr.A00;
                                    if (Boolean.parseBoolean(C18N.A1b(listA0t2, 0)[2])) {
                                        z = true;
                                    }
                                }
                            }
                            this.A0B = z;
                            return;
                        }
                    }
                }
            }
        }
        C32996Fgv c32996FgvA01 = A01(this);
        if (c32996FgvA01 == null) {
            throw AnonymousClass001.A0O();
        }
        EDM edmA00 = EDM.A00(this, 43);
        C84793wt c84793wtA0F = C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31109EhD.class, null, "FetchUnifiedStoriesAudienceModeListQuery", null, "fbandroid", null, 1118957804, 0, 3943698587L, 3943698587L, false, true));
        C1OB c1obA02 = C1O9.A02(fbUserSessionA0L);
        AbstractC93734aB.A1N(c84793wtA0F, 1567251216773138L);
        C273418w.A0J(c32996FgvA01.A0A, edmA00, c1obA02.A03(c84793wtA0F));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1f() {
        boolean z;
        int i;
        Integer numA00;
        C32996Fgv c32996FgvA01 = A01(this);
        if (c32996FgvA01 == null) {
            z = false;
        } else {
            String str = this.A04;
            if (str == null) {
                numA00 = C0RG.A00;
            } else {
                try {
                    numA00 = AbstractC28071Cf.A00(str);
                } catch (IllegalArgumentException unused) {
                    numA00 = C0RG.A00;
                }
            }
            z = true;
            if (!c32996FgvA01.A01(numA00) || this.A0C) {
            }
        }
        String str2 = this.A04;
        if (str2 != null && str2.equals("CUSTOM") && !this.A0Z.A02()) {
            z = false;
        }
        Bundle bundle = this.mArguments;
        boolean z2 = bundle != null ? bundle.getBoolean("is_from_privacy_controls") : false;
        AbstractC165627oS.A0L().A05(this);
        if (this.A0D) {
            i = 2132030896;
        } else if (!z2) {
            i = 2132030897;
            if (!ECJ.A1I()) {
                i = 2132027607;
            }
        }
        this.A0G = new C27357CtL(null, new DS2(5, this, z2), new C28260DSg(this, 3), null, i, 2132027312, false, z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    @Override // p000X.AbstractC25831CFz, p000X.InterfaceC876245z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean Bqr() {
        Integer numA00;
        boolean z;
        boolean z2;
        if (getContext() == null) {
            return false;
        }
        if (this.A04 == null) {
            C0M4 c0m4 = this.A0L.A00;
            if (((C34640Gcq) c0m4.get()).A00() != null) {
                Integer numA002 = ((C34640Gcq) c0m4.get()).A00();
                this.A04 = numA002 != null ? AbstractC28071Cf.A01(numA002) : StrictModeDI.empty;
            }
        }
        Bundle bundle = this.mArguments;
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C32996Fgv c32996FgvA01 = A01(this);
        if (c32996FgvA01 == null) {
            throw AnonymousClass001.A0O();
        }
        String str = this.A04;
        if (str == null) {
            numA00 = C0RG.A00;
        } else {
            try {
                numA00 = AbstractC28071Cf.A00(str);
            } catch (IllegalArgumentException unused) {
                numA00 = C0RG.A00;
            }
        }
        Context context = getContext();
        FragmentActivity activity = getActivity();
        if (bundle != null) {
            z = bundle.getBoolean("is_from_privacy_controls");
        }
        C24750yX.A0G(fbUserSessionA0L, 0);
        if (context == null || activity == null || !c32996FgvA01.A01(numA00)) {
            C34677GdV c34677GdV = (C34677GdV) C273418w.A0D(c32996FgvA01.A05);
            c34677GdV.A08.clear();
            c34677GdV.A09.clear();
            C34677GdV c34677GdV2 = (C34677GdV) C273418w.A0D(c32996FgvA01.A05);
            c34677GdV2.A06.clear();
            c34677GdV2.A07.clear();
            return false;
        }
        if (!z) {
            z2 = ECJ.A1I();
        }
        C23061AwO c23061AwOA0Q = ECJ.A0Q(context, c32996FgvA01.A02);
        c23061AwOA0Q.A0M(2132027319);
        c23061AwOA0Q.A05(z2 ? 2132027316 : 2132027315);
        c23061AwOA0Q.A0K(false);
        c23061AwOA0Q.A0D(new GUR(activity, c32996FgvA01, 16), z2 ? 2132027318 : 2132027317);
        c23061AwOA0Q.A0B(null, 2132027314);
        c23061AwOA0Q.A03();
        return true;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSessionA0L, 16585);
        A1f();
        AbstractC165617oR.A19(this.A0R, fbUserSessionA0L, 0);
        if (C18N.A1X(C1CO.A03(), 72341693240385017L)) {
            return;
        }
        C23K c23k = (C23K) AbstractC29061Hl.A06(fbUserSessionA0L, 66145);
        L7B l7b = C2TU.A00;
        this.A0F = ((HTL) C273418w.A0D(this.A0M)).A0l(fbUserSessionA0L, this.A0a, new C2TU(AbstractC22356AkH.A0Z(c273418wA02)), c23k);
        C0M4 c0m4 = this.A0O.A00;
        C131226Fj c131226Fj = (C131226Fj) c0m4.get();
        if (c131226Fj.A02 == null) {
            c131226Fj.A02 = c23k;
        }
        C131226Fj c131226Fj2 = (C131226Fj) c0m4.get();
        ECr eCr = this.A0b;
        if (c131226Fj2.A01 == null) {
            c131226Fj2.A01 = eCr;
        }
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 1957301305);
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(-1118173215, iA05);
        return lithoViewA1Y;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-384438323);
        C32996Fgv c32996FgvA01 = A01(this);
        if (c32996FgvA01 == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-1993839328, iA02);
            throw illegalStateExceptionA0O;
        }
        ((C40371pX) C273418w.A0D(c32996FgvA01.A03)).A00("Leave current preference ", C0RG.A0j);
        super.onDestroy();
        C0DX.A08(-1413301457, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onStart() {
        int iA02 = C0DX.A02(-143436079);
        super.onStart();
        A1e();
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A0Q);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession != null) {
            if (C18N.A1X(C1CO.A05(fbUserSession), 72341783434043075L)) {
                G9a g9a = (G9a) c0m4A0I.get();
                Context contextRequireContext = requireContext();
                FbUserSession fbUserSession2 = this.A02;
                if (fbUserSession2 != null) {
                    SettableFuture settableFutureA00 = g9a.A00(contextRequireContext, fbUserSession2, null);
                    C273418w.A0J(this.A0V, EDM.A00(this, 42), settableFutureA00);
                    C273418w.A0G(this.A0R);
                    if (this.A02 != null) {
                        if (C18N.A1X(C1CO.A03(), 72341693240385017L)) {
                            C273418w.A0G(this.A0N);
                            FbUserSession fbUserSession3 = this.A02;
                            if (fbUserSession3 != null) {
                                requireContext();
                                String str = C124065sl.A00;
                                SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession3, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C31120EhO.class, null, "FetchMontageGeneralSettingQuery", null, "fbandroid", null, 685783182, 0, 323671378L, 323671378L, false, true)));
                                C24750yX.A0F(settableFutureA0T);
                                C273418w.A0J(this.A0V, EDM.A00(this, 44), settableFutureA0T);
                            }
                        }
                        C32924Fex c32924Fex = this.A0F;
                        if (c32924Fex != null) {
                            c32924Fex.A00();
                            C32924Fex c32924Fex2 = this.A0F;
                            if (c32924Fex2 == null) {
                                IllegalStateException illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                C0DX.A08(-2037439545, iA02);
                                throw illegalStateExceptionA0P;
                            }
                            c32924Fex2.A04.A00(c32924Fex2.A01);
                        }
                        C0M4 c0m4 = this.A0O.A00;
                        C131226Fj c131226Fj = (C131226Fj) c0m4.get();
                        C23K c23k = c131226Fj.A02;
                        if (c23k != null) {
                            c23k.A00(c131226Fj.A06);
                        }
                        ((C131226Fj) c0m4.get()).A00();
                        ((C40974Ja4) C273418w.A0D(this.A0S)).A03(C2KN.A0T, C2KO.A17, C2KS.A0U, null);
                        C0DX.A08(-685449535, iA02);
                        return;
                    }
                }
            } else {
                C273418w.A0G(this.A0R);
                if (this.A02 != null) {
                }
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-644162209);
        super.onStop();
        C32924Fex c32924Fex = this.A0F;
        if (c32924Fex != null) {
            c32924Fex.A04.A01(c32924Fex.A01);
        }
        C131226Fj c131226Fj = (C131226Fj) C273418w.A0D(this.A0O);
        C23K c23k = c131226Fj.A02;
        if (c23k != null) {
            c23k.A01(c131226Fj.A06);
        }
        C0DX.A08(1706827361, iA02);
    }
}
