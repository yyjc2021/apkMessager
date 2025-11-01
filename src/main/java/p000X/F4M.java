package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.preference.Preference;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F4M extends AbstractC25831CFz {
    public static final String __redex_internal_original_name = "M4NotificationPreferenceFragment";
    public FbUserSession A00;
    public C40311pR A01;
    public C32904FeR A02;
    public C32888Fe2 A03;
    public FXE A04;
    public ListenableFuture A05;
    public G85 A06;
    public final C273418w A0A = C273318u.A02(this, 99590);
    public final C273418w A09 = C273318u.A02(this, 99589);
    public final C273418w A0B = C273318u.A00(101368);
    public final C273418w A07 = C273318u.A00(101360);
    public final C273418w A08 = AbstractC165607oQ.A0K();
    public final Map A0g = AnonymousClass001.A0w();
    public final UBW A0P = Gv5.A03(this, 42);
    public final UBW A0M = Gv0.A00;
    public final UBW A0X = Gv5.A03(this, 51);
    public final UBW A0S = Gv5.A03(this, 45);
    public final UBW A0H = Gv5.A03(this, 35);
    public final UBW A0G = Gv5.A03(this, 34);
    public final UBW A0J = Gv5.A03(this, 37);
    public final UBW A0U = Gv5.A03(this, 47);
    public final UBW A0c = Gv5.A03(this, 57);
    public final UBW A0F = Gv5.A03(this, 33);
    public final UBW A0T = Gv5.A03(this, 46);
    public final UBW A0W = Gv5.A03(this, 50);
    public final UBW A0V = Gv5.A03(this, 49);
    public final UBW A0I = Gv5.A03(this, 36);
    public final UBW A0e = Gv5.A03(this, 59);
    public final UBW A0R = Gv5.A03(this, 44);
    public final UBW A0O = Gv5.A03(this, 41);
    public final UBW A0d = Gv5.A03(this, 58);
    public final UBW A0Y = Gv5.A03(this, 52);
    public final UBW A0a = Gv5.A03(this, 54);
    public final UBW A0Z = Gv5.A03(this, 53);
    public final UBW A0h = Gv5.A03(this, 48);
    public final UBW A0b = new DRS(this, 121);
    public final UBW A0k = Gv5.A03(this, 60);
    public final UBW A0f = Gv5.A03(this, 61);
    public final UBW A0L = Gv5.A03(this, 39);
    public final UBW A0N = Gv5.A03(this, 40);
    public final UBW A0K = Gv5.A03(this, 38);
    public final UBW A0D = Gv5.A03(this, 31);
    public final UBW A0i = Gv5.A03(this, 55);
    public final UBW A0j = Gv5.A03(this, 56);
    public final UBW A0C = Gv5.A03(this, 30);
    public final UBW A0E = Gv5.A03(this, 32);
    public final UBW A0Q = Gv5.A03(this, 43);

    public static final C32742Faf A01(Preference preference, UBW ubw) {
        boolean zA0Q = C24750yX.A0Q(0, preference, ubw);
        C32742Faf c32742Faf = new C32742Faf();
        c32742Faf.A01 = preference;
        c32742Faf.A00 = zA0Q ? 1 : 0;
        c32742Faf.A04 = false;
        c32742Faf.A02 = ubw;
        c32742Faf.A03 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32742Faf;
    }

    public static C2AH A02(F4M f4m) {
        C40311pR c40311pR = f4m.A01;
        C24750yX.A0F(c40311pR);
        return C40311pR.A01(c40311pR).A00(c40311pR.A09);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A03() {
        int i;
        Object[] objArr;
        try {
            C40321pS c40321pS = ECF.A0i(this).A0j;
            Context context = c40321pS.A01;
            String strA0q = AbstractC22360AkL.A0q(context);
            if (((C40331pT) c40321pS.A05.get()).A03()) {
                InterfaceC76673fl interfaceC76673fl = c40321pS.A00;
                User user = (User) AbstractC272018e.A09(interfaceC76673fl, 66265);
                String str = user != null ? user.A0a.displayName : null;
                NotificationSetting notificationSettingA00 = c40321pS.A00();
                int iIntValue = notificationSettingA00.A01().intValue();
                if (iIntValue == 1) {
                    if (AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 98344))) {
                        i = 2132030859;
                        if (str != null) {
                            i = 2132030860;
                            objArr = new Object[]{strA0q, str};
                        }
                    } else {
                        i = 2132030858;
                    }
                    objArr = new Object[]{strA0q};
                } else {
                    if (iIntValue != 2) {
                        throw AnonymousClass001.A0p();
                    }
                    String strA03 = c40321pS.A03(notificationSettingA00.A00);
                    if (AnonymousClass001.A1U(AbstractC272018e.A09(interfaceC76673fl, 98344))) {
                        i = 2132030862;
                        if (str != null) {
                            i = 2132030863;
                            objArr = new Object[]{strA03, strA0q, str};
                        }
                    } else {
                        i = 2132030861;
                    }
                    objArr = new Object[]{strA03, strA0q};
                }
            }
            String string = context.getString(i, objArr);
            C24750yX.A0C(string);
            return string;
        } catch (UnsupportedOperationException unused) {
            return "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ArrayList A04() {
        boolean zA0z;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C40311pR c40311pR = this.A01;
        if (c40311pR != null && c40311pR.A10()) {
            A05(c40311pR.A0s(), this.A0L, arrayListA0t, C40311pR.A0K(c40311pR));
        }
        if (ECF.A0i(this).A1A()) {
            if (ECF.A0i(this).A18()) {
                A05(ECF.A0i(this).A0j(), this.A0i, arrayListA0t, ECF.A0i(this).A12());
            }
            A05(ECF.A0i(this).A0k(), this.A0j, arrayListA0t, ECF.A0i(this).A0z());
        }
        C40311pR c40311pRA0i = ECF.A0i(this);
        if (!c40311pRA0i.A1A()) {
            if (c40311pRA0i.A0g.A02() == 1) {
                zA0z = c40311pRA0i.A0z();
            }
            if (ECF.A0i(this).A1A()) {
            }
            return arrayListA0t;
        }
        if (c40311pRA0i.A0z()) {
            zA0z = c40311pRA0i.A12();
        }
        A05(ECF.A0i(this).A0d(), this.A0h, arrayListA0t, ECG.A1Y(ECF.A0i(this), C1DM.A3A, true));
        if (ECF.A0i(this).A1A()) {
            arrayListA0t.add(A01(ECF.A0i(this).A0N(), this.A0C));
        }
        return arrayListA0t;
        if (!zA0z) {
            A05(ECF.A0i(this).A0d(), this.A0h, arrayListA0t, ECG.A1Y(ECF.A0i(this), C1DM.A3A, true));
        }
        if (ECF.A0i(this).A1A()) {
        }
        return arrayListA0t;
    }

    public static void A05(Preference preference, UBW ubw, AbstractCollection abstractCollection, boolean z) {
        abstractCollection.add(AbstractC33149Fkm.A00(preference, ubw, z));
    }

    public static void A06(F4M f4m, AbstractCollection abstractCollection) {
        C40311pR c40311pR = f4m.A01;
        C24750yX.A0F(c40311pR);
        if (c40311pR.A19()) {
            C40311pR c40311pR2 = f4m.A01;
            C24750yX.A0F(c40311pR2);
            LIP lipA0t = c40311pR2.A0t();
            UBW ubw = f4m.A0M;
            C40311pR c40311pR3 = f4m.A01;
            C24750yX.A0F(c40311pR3);
            int iA01 = ((GBG) AbstractC29061Hl.A06(c40311pR3.A09, 101365)).A01();
            C24750yX.A0G(ubw, 1);
            String strValueOf = String.valueOf(iA01);
            C32742Faf c32742Faf = new C32742Faf();
            c32742Faf.A01 = lipA0t;
            c32742Faf.A00 = 3;
            c32742Faf.A04 = false;
            c32742Faf.A02 = ubw;
            c32742Faf.A03 = strValueOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractCollection.add(c32742Faf);
        }
    }

    public static void A0C(AbstractCollection abstractCollection, AbstractCollection abstractCollection2) {
        if (abstractCollection.isEmpty()) {
            return;
        }
        abstractCollection2.add(abstractCollection);
    }

    private final void A0D(List list) {
        list.add(A01(ECF.A0i(this).A0r(), this.A0k));
        C32161F0w c32161F0wA0r = ECF.A0i(this).A0r();
        c32161F0wA0r.setOnPreferenceChangeListener(new C48763NaY(c32161F0wA0r.getOnPreferenceChangeListener(), this, 7));
    }

    private final void A0E(List list) {
        if (ECF.A0i(this).A1A()) {
            if (ECF.A0i(this).A18()) {
                list.add(AbstractC33149Fkm.A00(ECF.A0i(this).A0j(), this.A0i, ECF.A0i(this).A12()));
            }
            list.add(AbstractC33149Fkm.A00(ECF.A0i(this).A0k(), this.A0j, ECF.A0i(this).A0z()));
            C40311pR c40311pRA0i = ECF.A0i(this);
            if (c40311pRA0i.A0z() && c40311pRA0i.A12()) {
                return;
            }
            list.add(AbstractC33149Fkm.A00(ECF.A0i(this).A0d(), this.A0h, ECG.A1Y(ECF.A0i(this), C1DM.A3A, true)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0083 A[Catch: UnsupportedOperationException -> 0x00a2, TryCatch #1 {UnsupportedOperationException -> 0x00a2, blocks: (B:295:0x0038, B:297:0x0046, B:308:0x0083, B:310:0x009e, B:299:0x0054, B:301:0x0065, B:309:0x008d, B:307:0x007e), top: B:567:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0126  */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r28v0, types: [X.CFz, X.F4M, androidx.fragment.app.Fragment, java.lang.Object] */
    @Override // p000X.AbstractC25831CFz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d() {
        ArrayList arrayListA04;
        Preference preferenceA0W;
        boolean zA1Y;
        UBW ubw;
        C31971Ewb c31971Ewb;
        ?? A0t;
        ImmutableList immutableListA0y;
        C32742Faf c32742FafA00;
        String string;
        C40311pR c40311pRA0i;
        C40321pS c40321pS;
        FbUserSession fbUserSession;
        int i;
        LithoView lithoView = this.A01;
        if (lithoView == null || getContext() == null) {
            return;
        }
        A1c();
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(ECF.A09(this));
        boolean zA1A = ECF.A0i(this).A1A();
        CUE cue = null;
        InterfaceC36401HRb interfaceC36401HRb = InterfaceC36401HRb.A01;
        S2B s2b = S2B.A01;
        if (!zA1A) {
            boolean zA0z = ECF.A0i(this).A0z();
            UBW ubw2 = this.A0P;
            C24750yX.A0G(ubw2, 0);
            try {
                c40311pRA0i = ECF.A0i(this);
                c40321pS = c40311pRA0i.A0j;
                fbUserSession = c40311pRA0i.A09;
            } catch (UnsupportedOperationException unused) {
                string = "";
            }
            if (c40311pRA0i.A10() || ((C40331pT) c40321pS.A05.get()).A03()) {
                C126505xV c126505xV = (C126505xV) C272118f.A01(101358);
                Context context = c40321pS.A01;
                if (c126505xV.A01(context, fbUserSession, null)) {
                    string = c40321pS.A01.getString(2132030803);
                } else {
                    NotificationSetting notificationSettingA00 = c40321pS.A00();
                    int iIntValue = notificationSettingA00.A01().intValue();
                    if (iIntValue == 0) {
                        i = 2132030805;
                    } else if (iIntValue != 1) {
                        string = context.getString(2132030821, c40321pS.A03(notificationSettingA00.A00));
                    } else {
                        i = 2132030803;
                    }
                    string = context.getString(i);
                }
                C24750yX.A0C(string);
                C40311pR c40311pRA0i2 = ECF.A0i(this);
                C273418w.A0G(c40311pRA0i2.A0D);
                String string2 = null;
                if (c40311pRA0i2.A0g.A02() == 1) {
                    C40321pS c40321pS2 = c40311pRA0i2.A0j;
                    String str = ((User) AbstractC272018e.A09(c40321pS2.A00, 66265)).A0a.displayName;
                    Context context2 = c40321pS2.A01;
                    string2 = str == null ? context2.getString(2132030856) : C18O.A0f(context2, str, 2132030857);
                }
                cue = new CUE();
                cue.A02 = string;
                cue.A01 = string2;
                cue.A03 = zA0z;
                cue.A00 = ubw2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        C27357CtL c27357CtL = new C27357CtL(cue, s2b, interfaceC36401HRb, null, 2132030735, 0, true, true, false);
        boolean zA1Q = ECJ.A1Q(ECF.A0i(this).A0U);
        FbUserSession fbUserSession2 = this.A00;
        if (zA1Q) {
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MigColorScheme migColorSchemeA0k = AbstractC22354AkF.A0k(this);
            if (!ECF.A0i(this).A1A()) {
                boolean z = ECF.A0i(this).A0z();
                String strA03 = A03();
                if (ECF.A0i(this).A0z()) {
                    A0t = AnonymousClass001.A0t();
                    ?? A0t2 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t4 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t5 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t6 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t7 = AnonymousClass001.A0t();
                    ArrayList arrayListA0t8 = AnonymousClass001.A0t();
                    C40311pR c40311pRA0i3 = ECF.A0i(this);
                    if (c40311pRA0i3.A0g.A03(c40311pRA0i3.A09, 32)) {
                        A0D(arrayListA0t);
                        arrayListA0t.add(A01(ECF.A0i(this).A0P(), this.A0E));
                        A06(this, arrayListA0t2);
                        c32742FafA00 = AbstractC33149Fkm.A00(ECF.A0i(this).A0h(), this.A0X, ECF.A0i(this).A11());
                        arrayListA0t3.add(c32742FafA00);
                        C40311pR c40311pRA0i4 = ECF.A0i(this);
                        if (((G8G) C273418w.A0D(c40311pRA0i4.A0N)).A00(c40311pRA0i4.A09)) {
                            A05(ECF.A0i(this).A0Z(), this.A0Y, arrayListA0t3, ECG.A1Y(ECF.A0i(this), C1DM.A3H, true));
                        }
                        C24750yX.A0F(this.A01);
                        if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72342290240119354L)) {
                            A05(ECF.A0i(this).A0n(), this.A0a, arrayListA0t3, ECG.A1Y(ECF.A0i(this), C1DM.A3c, true));
                        }
                        if (ECF.A0i(this).A16()) {
                            A05(ECF.A0i(this).A0g(), this.A0T, arrayListA0t3, C273418w.A0B(((C33811Fw7) C273418w.A0D(ECF.A0i(this).A0R)).A00).Ac7(C1DM.A3L, true));
                        }
                        if (ECF.A0i(this).A15()) {
                            A05(ECF.A0i(this).A0f(), this.A0W, arrayListA0t3, ECG.A1Y(ECF.A0i(this), C1DM.A3K, true));
                        }
                        C32888Fe2 c32888Fe2 = this.A03;
                        if (c32888Fe2 != null) {
                            C273418w.A0G(c32888Fe2.A02);
                            A05(ECF.A0i(this).A0c(), this.A0U, arrayListA0t3, C273418w.A0B(((C32888Fe2) AbstractC29061Hl.A06(ECF.A0i(this).A09, 99076)).A00).Ac7(C1DM.A3M, true));
                        }
                        FXE fxe = this.A04;
                        if (fxe != null) {
                            C273418w.A0G(fxe.A02);
                            if (C18N.A1X(AbstractC93734aB.A0o(fxe.A00, 0), 72342990320575887L)) {
                                A05(ECF.A0i(this).A0l(), this.A0c, arrayListA0t3, C273418w.A0B(((FXE) AbstractC29061Hl.A06(ECF.A0i(this).A09, 101367)).A01).Ac7(C1DM.A3V, true));
                            }
                        }
                        C32904FeR c32904FeR = this.A02;
                        if (c32904FeR != null && c32904FeR.A00()) {
                            Preference preferenceA0Q = ECF.A0i(this).A0Q();
                            C32904FeR c32904FeR2 = (C32904FeR) AbstractC29061Hl.A06(ECF.A0i(this).A09, 101359);
                            A05(preferenceA0Q, this.A0F, arrayListA0t6, C273418w.A0B(c32904FeR2.A01).Ac7(c32904FeR2.A03, true));
                        }
                        C0M4 c0m4 = this.A07.A00;
                        C34372GKi c34372GKi = (C34372GKi) c0m4.get();
                        FbUserSession fbUserSession3 = this.A00;
                        if (fbUserSession3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (c34372GKi.A02(fbUserSession3)) {
                            c0m4.get();
                            if (this.A00 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (ECJ.A1L()) {
                                A05(ECF.A0i(this).A0U(), this.A0J, arrayListA0t5, C34372GKi.A00(this).Ac7(C1DM.A38, true));
                            }
                            A05(ECF.A0i(this).A0b(), this.A0S, arrayListA0t5, C34372GKi.A00(this).Ac7(C1DM.A3J, true));
                            A05(ECF.A0i(this).A0S(), this.A0H, arrayListA0t5, C34372GKi.A00(this).Ac7(C1DM.A35, true));
                        }
                        c0m4.get();
                        if (this.A00 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (ECJ.A1L()) {
                            A05(ECF.A0i(this).A0R(), this.A0G, arrayListA0t8, C273418w.A0B(((C34372GKi) C273418w.A0D(ECF.A0i(this).A0E)).A01).Ac7(C1DM.A30, true));
                        }
                        Context context3 = ECF.A0i(this).A07;
                        boolean zA1U = AnonymousClass001.A1U(C273318u.A05(context3, 66210));
                        C271918d c271918dA0J = AbstractC22352AkD.A0J(context3, 67037);
                        boolean zA1W = ECI.A1W();
                        C273318u.A05(context3, 98777);
                        if (zA1W && zA1U && !((C48202Ak) c271918dA0J.get()).A01() && C18N.A1X(C1CO.A03(), 72343677514885254L)) {
                            A05(ECF.A0i(this).A0T(), this.A0I, arrayListA0t4, ECG.A1Y(ECF.A0i(this), C24N.A09, false));
                        }
                        if (C18N.A1X(C273418w.A09(ECF.A0i(this).A0L), 36322525537913896L)) {
                            arrayListA0t4.add(A01(ECF.A0i(this).A0e(), this.A0V));
                        }
                        if (!C40311pR.A0L(ECF.A0i(this))) {
                            Preference preferenceA0o = ECF.A0i(this).A0o();
                            C40311pR c40311pRA0i5 = ECF.A0i(this);
                            A05(preferenceA0o, this.A0e, arrayListA0t4, ECG.A1Y(c40311pRA0i5, C40311pR.A04(c40311pRA0i5), true));
                        }
                        C40311pR c40311pRA0i6 = ECF.A0i(this);
                        if (!C40311pR.A0L(c40311pRA0i6) && ((C34581eE) C273418w.A0D(c40311pRA0i6.A0P)).A00()) {
                            A05(ECF.A0i(this).A0a(), this.A0R, arrayListA0t4, C40361pW.A00(ECF.A0i(this).A09));
                        }
                        if (!C40311pR.A0L(ECF.A0i(this))) {
                            Preference preferenceA0m = ECF.A0i(this).A0m();
                            C40311pR c40311pRA0i7 = ECF.A0i(this);
                            A05(preferenceA0m, this.A0d, arrayListA0t4, ECG.A1Y(c40311pRA0i7, C40311pR.A03(c40311pRA0i7), true));
                        }
                        A05(ECF.A0i(this).A0p(), this.A0f, arrayListA0t4, ECG.A1Y(ECF.A0i(this), AbstractC103204s7.A0G, true));
                        A05(ECF.A0i(this).A0W(), this.A0N, arrayListA0t4, ECG.A1Y(ECF.A0i(this), C1DM.A3D, true));
                        C40311pR c40311pRA0i8 = ECF.A0i(this);
                        C28051Cd c28051Cd = C1DM.A39;
                        if (ECG.A1Y(c40311pRA0i8, c28051Cd, false)) {
                            A05(ECF.A0i(this).A0V(), this.A0K, arrayListA0t4, ECG.A1Y(ECF.A0i(this), c28051Cd, false));
                        }
                        if (ECF.A0i(this).A13()) {
                            A05(ECF.A0i(this).A0O(), this.A0D, arrayListA0t4, ECG.A1Y(ECF.A0i(this), C1DM.A2z, false));
                        }
                    } else {
                        c32742FafA00 = null;
                    }
                    A0E(arrayListA0t3);
                    if (ECF.A0i(this).A17()) {
                        if (this.A00 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (C18N.A1X(C1CO.A08(), 36326464022404210L)) {
                            ListenableFuture listenableFuture = this.A05;
                            if (listenableFuture != null) {
                                listenableFuture.cancel(true);
                            }
                            C2AH c2ahA02 = A02(this);
                            this.A05 = c2ahA02;
                            C273418w.A0J(this.A08, ED8.A00(this, arrayListA0t4, 30), c2ahA02);
                        } else {
                            try {
                                Boolean bool = (Boolean) A02(this).get();
                                Preference preferenceA0i = ECF.A0i(this).A0i();
                                C24750yX.A0F(bool);
                                A05(preferenceA0i, this.A0b, arrayListA0t4, bool.booleanValue());
                            } catch (Exception unused2) {
                                A05(ECF.A0i(this).A0i(), this.A0b, arrayListA0t4, true);
                            }
                        }
                    }
                    if (ECF.A0i(this).A14()) {
                        A05(ECF.A0i(this).A0Y(), this.A0Q, arrayListA0t7, ECG.A1Y(ECF.A0i(this), C1DM.A3F, true));
                    }
                    C0M4 c0m42 = this.A07.A00;
                    C34372GKi c34372GKi2 = (C34372GKi) c0m42.get();
                    FbUserSession fbUserSession4 = this.A00;
                    if (fbUserSession4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (c34372GKi2.A02(fbUserSession4)) {
                        if (!arrayListA0t5.isEmpty()) {
                            A0t2.add(arrayListA0t5);
                            c0m42.get();
                            if (this.A00 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            this.A0g.put(arrayListA0t5, AbstractC22354AkF.A0x(this, ECJ.A1L() ? 2132030810 : 2132030809));
                        }
                        if (!arrayListA0t8.isEmpty()) {
                            A0t2.add(arrayListA0t8);
                            this.A0g.put(arrayListA0t8, getString(2132030808));
                        }
                        if (!arrayListA0t3.isEmpty()) {
                            arrayListA0t3.remove(c32742FafA00);
                            A0t2.add(arrayListA0t3);
                            this.A0g.put(arrayListA0t3, getString(2132030811));
                        }
                        ArrayList arrayListA0t9 = AnonymousClass001.A0t();
                        if (!arrayListA0t.isEmpty()) {
                            arrayListA0t9.addAll(arrayListA0t);
                        }
                        if (!arrayListA0t2.isEmpty()) {
                            arrayListA0t9.addAll(arrayListA0t2);
                        }
                        if (!arrayListA0t4.isEmpty()) {
                            arrayListA0t9.addAll(arrayListA0t4);
                        }
                        if (c32742FafA00 != null) {
                            int size = arrayListA0t9.size();
                            arrayListA0t9.add(size > 0 ? size - 1 : 0, c32742FafA00);
                        }
                        if (!arrayListA0t9.isEmpty()) {
                            A0t2.add(arrayListA0t9);
                            this.A0g.put(arrayListA0t9, getString(2132030812));
                        }
                        immutableListA0y = A0t2;
                        if (!arrayListA0t6.isEmpty()) {
                            A0t2.add(arrayListA0t6);
                            this.A0g.put(arrayListA0t6, getString(2132030813));
                            immutableListA0y = A0t2;
                        }
                        Map map = this.A0g;
                        C17700kr c17700kr = C17700kr.A00;
                        C18O.A1O(c17700kr, 4, map);
                        c31971Ewb = new C31971Ewb();
                        c31971Ewb.A00 = fbUserSession2;
                        c31971Ewb.A01 = migColorSchemeA0k;
                        c31971Ewb.A06 = z;
                        c31971Ewb.A04 = c17700kr;
                        c31971Ewb.A03 = immutableListA0y;
                        c31971Ewb.A05 = map;
                        c31971Ewb.A02 = strA03;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        A0C(arrayListA0t, A0t);
                        A0C(arrayListA0t2, A0t);
                        A0C(arrayListA0t3, A0t);
                        A0C(arrayListA0t4, A0t);
                        A0C(arrayListA0t5, A0t);
                        A0C(arrayListA0t6, A0t);
                        A0C(arrayListA0t7, A0t);
                        A0C(arrayListA0t8, A0t);
                        immutableListA0y = A0t;
                        Map map2 = this.A0g;
                        C17700kr c17700kr2 = C17700kr.A00;
                        C18O.A1O(c17700kr2, 4, map2);
                        c31971Ewb = new C31971Ewb();
                        c31971Ewb.A00 = fbUserSession2;
                        c31971Ewb.A01 = migColorSchemeA0k;
                        c31971Ewb.A06 = z;
                        c31971Ewb.A04 = c17700kr2;
                        c31971Ewb.A03 = immutableListA0y;
                        c31971Ewb.A05 = map2;
                        c31971Ewb.A02 = strA03;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                } else {
                    C40311pR c40311pR = this.A01;
                    if (c40311pR != null && c40311pR.A0j.A00().A02() && c40311pR.A10()) {
                        A0t = AnonymousClass001.A0t();
                        ArrayList arrayListA0t10 = AnonymousClass001.A0t();
                        ArrayList arrayListA0t11 = AnonymousClass001.A0t();
                        C40311pR c40311pR2 = this.A01;
                        if (c40311pR2 != null) {
                            A05(c40311pR2.A0s(), this.A0L, arrayListA0t10, C40311pR.A0K(c40311pR2));
                            A0t.add(arrayListA0t10);
                            if (c40311pR2.A0g.A03(c40311pR2.A09, 32)) {
                                A05(c40311pR2.A0h(), this.A0X, arrayListA0t11, c40311pR2.A11());
                                A05(c40311pR2.A0W(), this.A0N, arrayListA0t11, ECG.A1Y(c40311pR2, C1DM.A3D, true));
                            }
                            if (!arrayListA0t11.isEmpty()) {
                                A0t.add(arrayListA0t11);
                                this.A0g.put(arrayListA0t11, getString(2132030812));
                            }
                        }
                        immutableListA0y = A0t;
                        Map map22 = this.A0g;
                        C17700kr c17700kr22 = C17700kr.A00;
                        C18O.A1O(c17700kr22, 4, map22);
                        c31971Ewb = new C31971Ewb();
                        c31971Ewb.A00 = fbUserSession2;
                        c31971Ewb.A01 = migColorSchemeA0k;
                        c31971Ewb.A06 = z;
                        c31971Ewb.A04 = c17700kr22;
                        c31971Ewb.A03 = immutableListA0y;
                        c31971Ewb.A05 = map22;
                        c31971Ewb.A02 = strA03;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        immutableListA0y = AbstractC93734aB.A0y(A04());
                        Map map222 = this.A0g;
                        C17700kr c17700kr222 = C17700kr.A00;
                        C18O.A1O(c17700kr222, 4, map222);
                        c31971Ewb = new C31971Ewb();
                        c31971Ewb.A00 = fbUserSession2;
                        c31971Ewb.A01 = migColorSchemeA0k;
                        c31971Ewb.A06 = z;
                        c31971Ewb.A04 = c17700kr222;
                        c31971Ewb.A03 = immutableListA0y;
                        c31971Ewb.A05 = map222;
                        c31971Ewb.A02 = strA03;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                }
            }
        } else {
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            MigColorScheme migColorSchemeA0k2 = AbstractC22354AkF.A0k(this);
            boolean z2 = ECF.A0i(this).A1A() || ECF.A0i(this).A0z();
            String strA032 = A03();
            if (ECF.A0i(this).A0z()) {
                arrayListA04 = AnonymousClass001.A0t();
                C40311pR c40311pRA0i9 = ECF.A0i(this);
                if (c40311pRA0i9.A0g.A03(c40311pRA0i9.A09, 32)) {
                    A05(ECF.A0i(this).A0h(), this.A0X, arrayListA04, ECF.A0i(this).A11());
                    A06(this, arrayListA04);
                    C40311pR c40311pRA0i10 = ECF.A0i(this);
                    if (((G8G) C273418w.A0D(c40311pRA0i10.A0N)).A00(c40311pRA0i10.A09)) {
                        A05(ECF.A0i(this).A0Z(), this.A0Y, arrayListA04, ECG.A1Y(ECF.A0i(this), C1DM.A3H, true));
                    }
                    C24750yX.A0F(this.A01);
                    if (C18N.A1V(C1DO.A0A, C1CO.A03(), 72342290240119354L)) {
                        A05(ECF.A0i(this).A0n(), this.A0a, arrayListA04, ECG.A1Y(ECF.A0i(this), C1DM.A3c, true));
                    }
                    if (!C40311pR.A0L(ECF.A0i(this))) {
                        Preference preferenceA0o2 = ECF.A0i(this).A0o();
                        C40311pR c40311pRA0i11 = ECF.A0i(this);
                        A05(preferenceA0o2, this.A0e, arrayListA04, ECG.A1Y(c40311pRA0i11, C40311pR.A04(c40311pRA0i11), true));
                    }
                    C40311pR c40311pRA0i12 = ECF.A0i(this);
                    if (!C40311pR.A0L(c40311pRA0i12) && ((C34581eE) C273418w.A0D(c40311pRA0i12.A0P)).A00()) {
                        A05(ECF.A0i(this).A0a(), this.A0R, arrayListA04, C40361pW.A00(ECF.A0i(this).A09));
                    }
                    A05(ECF.A0i(this).A0X(), this.A0O, arrayListA04, ECG.A1Y(ECF.A0i(this), C1DM.A3E, true));
                    if (!C40311pR.A0L(ECF.A0i(this))) {
                        Preference preferenceA0m2 = ECF.A0i(this).A0m();
                        C40311pR c40311pRA0i13 = ECF.A0i(this);
                        A05(preferenceA0m2, this.A0d, arrayListA04, ECG.A1Y(c40311pRA0i13, C40311pR.A03(c40311pRA0i13), true));
                    }
                    arrayListA04.add(A01(ECF.A0i(this).A0q(), this.A0Z));
                    AnonymousClass345 anonymousClass345A0q = ECF.A0i(this).A0q();
                    anonymousClass345A0q.setOnPreferenceChangeListener(new C48763NaY(anonymousClass345A0q.getOnPreferenceChangeListener(), this, 7));
                    A0D(arrayListA04);
                    A05(ECF.A0i(this).A0p(), this.A0f, arrayListA04, ECG.A1Y(ECF.A0i(this), AbstractC103204s7.A0G, true));
                    A05(ECF.A0i(this).A0W(), this.A0N, arrayListA04, ECG.A1Y(ECF.A0i(this), C1DM.A3D, true));
                    C40311pR c40311pRA0i14 = ECF.A0i(this);
                    C28051Cd c28051Cd2 = C1DM.A39;
                    if (ECG.A1Y(c40311pRA0i14, c28051Cd2, false)) {
                        A05(ECF.A0i(this).A0V(), this.A0K, arrayListA04, ECG.A1Y(ECF.A0i(this), c28051Cd2, false));
                    }
                    if (ECF.A0i(this).A13()) {
                        A05(ECF.A0i(this).A0O(), this.A0D, arrayListA04, ECG.A1Y(ECF.A0i(this), C1DM.A2z, false));
                    }
                    if (ECF.A0i(this).A16()) {
                        A05(ECF.A0i(this).A0g(), this.A0M, arrayListA04, C273418w.A0B(((C33811Fw7) C273418w.A0D(ECF.A0i(this).A0R)).A00).Ac7(C1DM.A3L, true));
                    }
                    if (ECF.A0i(this).A15()) {
                        A05(ECF.A0i(this).A0f(), this.A0W, arrayListA04, ECG.A1Y(ECF.A0i(this), C1DM.A3K, true));
                    }
                }
                A0E(arrayListA04);
                if (ECF.A0i(this).A17()) {
                    if (this.A00 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    if (C18N.A1X(C1CO.A08(), 36326464022404210L)) {
                        ListenableFuture listenableFuture2 = this.A05;
                        if (listenableFuture2 != null) {
                            listenableFuture2.cancel(true);
                        }
                        C2AH c2ahA022 = A02(this);
                        this.A05 = c2ahA022;
                        C273418w.A0J(this.A08, ED8.A00(this, arrayListA04, 31), c2ahA022);
                    } else {
                        try {
                            Boolean bool2 = (Boolean) A02(this).get();
                            Preference preferenceA0i2 = ECF.A0i(this).A0i();
                            C24750yX.A0F(bool2);
                            A05(preferenceA0i2, this.A0b, arrayListA04, bool2.booleanValue());
                        } catch (Exception unused3) {
                            A05(ECF.A0i(this).A0i(), this.A0b, arrayListA04, true);
                        }
                    }
                }
                C40311pR c40311pRA0i15 = ECF.A0i(this);
                if (c40311pRA0i15.A1A() || C40311pR.A0L(c40311pRA0i15)) {
                    arrayListA04.add(A01(ECF.A0i(this).A0N(), this.A0C));
                }
                if (ECF.A0i(this).A14()) {
                    preferenceA0W = ECF.A0i(this).A0Y();
                    zA1Y = ECG.A1Y(ECF.A0i(this), C1DM.A3F, true);
                    ubw = this.A0Q;
                    A05(preferenceA0W, ubw, arrayListA04, zA1Y);
                }
                C17700kr c17700kr3 = C17700kr.A00;
                HashMap mapA0w = AnonymousClass001.A0w();
                C18O.A1N(arrayListA04, 4, c17700kr3);
                c31971Ewb = new C31971Ewb();
                c31971Ewb.A00 = fbUserSession2;
                c31971Ewb.A01 = migColorSchemeA0k2;
                c31971Ewb.A06 = z2;
                c31971Ewb.A04 = arrayListA04;
                c31971Ewb.A03 = c17700kr3;
                c31971Ewb.A05 = mapA0w;
                c31971Ewb.A02 = strA032;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            } else {
                C40311pR c40311pR3 = this.A01;
                if (c40311pR3 != null && c40311pR3.A0j.A00().A02() && c40311pR3.A10()) {
                    arrayListA04 = AnonymousClass001.A0t();
                    C40311pR c40311pR4 = this.A01;
                    if (c40311pR4 != null) {
                        A05(c40311pR4.A0s(), this.A0L, arrayListA04, C40311pR.A0K(c40311pR4));
                        if (c40311pR4.A0g.A03(c40311pR4.A09, 32)) {
                            A05(c40311pR4.A0h(), this.A0X, arrayListA04, c40311pR4.A11());
                            preferenceA0W = c40311pR4.A0W();
                            zA1Y = ECG.A1Y(c40311pR4, C1DM.A3D, true);
                            ubw = this.A0N;
                            A05(preferenceA0W, ubw, arrayListA04, zA1Y);
                        }
                    }
                } else {
                    arrayListA04 = A04();
                }
                C17700kr c17700kr32 = C17700kr.A00;
                HashMap mapA0w2 = AnonymousClass001.A0w();
                C18O.A1N(arrayListA04, 4, c17700kr32);
                c31971Ewb = new C31971Ewb();
                c31971Ewb.A00 = fbUserSession2;
                c31971Ewb.A01 = migColorSchemeA0k2;
                c31971Ewb.A06 = z2;
                c31971Ewb.A04 = arrayListA04;
                c31971Ewb.A03 = c17700kr32;
                c31971Ewb.A05 = mapA0w2;
                c31971Ewb.A02 = strA032;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        lithoView.A10(A1Z(c31971Ewb, c41681s6A0L, c27357CtL));
    }

    @Override // p000X.LT4, p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        G85 g85 = this.A06;
        C24750yX.A0F(g85);
        if (g85.A00(intent, i, i2) || intent == null) {
            return;
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A00 = C18P.A0L(this);
        C61612qq c61612qq = (C61612qq) AbstractC272018e.A05(16934);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C40311pR c40311pRA02 = c61612qq.A02(context, fbUserSession, null);
        this.A01 = c40311pRA02;
        C24750yX.A0F(c40311pRA02);
        c40311pRA02.A02 = new C33807Fw3(this);
        G85 g85 = new G85();
        this.A06 = g85;
        FbUserSession fbUserSession2 = this.A00;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C40381pY c40381pY = ECF.A0i(this).A0h;
        C24750yX.A0G(c40381pY, 1);
        c40381pY.A00 = new G2H(this, fbUserSession2, g85);
        FbUserSession fbUserSession3 = this.A00;
        if (fbUserSession3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A03 = (C32888Fe2) C1C7.A02(null, fbUserSession3, 99076);
        FbUserSession fbUserSession4 = this.A00;
        if (fbUserSession4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A04 = (FXE) C1C7.A02(null, fbUserSession4, 101367);
        FbUserSession fbUserSession5 = this.A00;
        if (fbUserSession5 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        this.A02 = (C32904FeR) C1C7.A02(null, fbUserSession5, 101359);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -372714234);
        GQR gqr = (GQR) C273418w.A0D(this.A0B);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(440549733, iA05);
            throw illegalStateExceptionA0O;
        }
        if (GQR.A01(fbUserSession, gqr)) {
            C62112rg c62112rgA00 = GQR.A00(gqr);
            if (c62112rgA00.isSampled()) {
                AbstractC22352AkD.A1D(c62112rgA00, "page_load");
                c62112rgA00.Beo();
            }
        }
        LithoView lithoViewA1Y = A1Y(layoutInflater, viewGroup);
        C0DX.A08(922914990, iA05);
        return lithoViewA1Y;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1891229006);
        super.onPause();
        C40311pR c40311pRA0i = ECF.A0i(this);
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog = c40311pRA0i.A00;
        if (dialogInterfaceC37358Hog != null && dialogInterfaceC37358Hog.isShowing()) {
            DialogInterfaceC37358Hog dialogInterfaceC37358Hog2 = c40311pRA0i.A00;
            C24750yX.A0F(dialogInterfaceC37358Hog2);
            dialogInterfaceC37358Hog2.dismiss();
        }
        C4EB c4eb = c40311pRA0i.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
        C28051Cd c28051Cd = C1DM.A3K;
        C4GU c4gu = c40311pRA0i.A04;
        C24750yX.A0F(c4gu);
        C40311pR.A02(c40311pRA0i).DH1(c4gu, c28051Cd);
        C28051Cd c28051Cd2 = C1DM.A3H;
        C4GU c4gu2 = c40311pRA0i.A03;
        C24750yX.A0F(c4gu2);
        C40311pR.A02(c40311pRA0i).DH1(c4gu2, c28051Cd2);
        C40311pR.A0E(c40311pRA0i);
        G41 g41 = (G41) C273418w.A0D(c40311pRA0i.A0a);
        FbUserSession fbUserSession = c40311pRA0i.A09;
        if (g41.A01) {
            AbstractC45281yp.A01(g41.A04, (C4GJ) C1C7.A02(null, fbUserSession, 16585));
            g41.A01 = false;
            g41.A00 = null;
        }
        C27642CzD c27642CzDA01 = C40311pR.A01(c40311pRA0i);
        if (c27642CzDA01.A00 != null) {
            C23K c23k = (C23K) C1C7.A02(null, fbUserSession, 66145);
            InterfaceC76223ei interfaceC76223ei = c27642CzDA01.A00;
            if (interfaceC76223ei == null) {
                throw AnonymousClass001.A0O();
            }
            c23k.A01(interfaceC76223ei);
            c27642CzDA01.A00 = null;
        }
        AbstractC22356AkH.A1W(this.A05);
        this.A05 = null;
        C0DX.A08(-663729329, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1312414279);
        super.onResume();
        A1d();
        C40311pR c40311pRA0i = ECF.A0i(this);
        C1Dq c1Dq = new C1Dq((C4DX) c40311pRA0i.A0A);
        c1Dq.A05(c40311pRA0i.A0l, AbstractC93724aA.A00(63));
        if (c40311pRA0i.A1A()) {
            c1Dq.A05(c40311pRA0i.A0k, "com.facebook.orca.ACTION_page_global_change_mute");
        }
        C28301Dr c28301DrA02 = c1Dq.A02();
        c40311pRA0i.A01 = c28301DrA02;
        c28301DrA02.Cm1();
        C4GU c35693Gyr = c40311pRA0i.A04;
        if (c35693Gyr == null) {
            c35693Gyr = new C35693Gyr(c40311pRA0i.A0f(), c40311pRA0i);
            c40311pRA0i.A04 = c35693Gyr;
        }
        C28051Cd c28051Cd = C1DM.A3K;
        C24750yX.A0F(c35693Gyr);
        C40311pR.A02(c40311pRA0i).CmX(c35693Gyr, c28051Cd);
        C4GU c35693Gyr2 = c40311pRA0i.A03;
        if (c35693Gyr2 == null) {
            c35693Gyr2 = new C35693Gyr(c40311pRA0i.A0Z(), c40311pRA0i);
            c40311pRA0i.A03 = c35693Gyr2;
        }
        C28051Cd c28051Cd2 = C1DM.A3H;
        C24750yX.A0F(c35693Gyr2);
        C40311pR.A02(c40311pRA0i).CmX(c35693Gyr2, c28051Cd2);
        C40311pR.A0E(c40311pRA0i);
        if (c40311pRA0i.A1A()) {
            G41 g41 = (G41) C273418w.A0D(c40311pRA0i.A0a);
            FbUserSession fbUserSession = c40311pRA0i.A09;
            if (!g41.A01) {
                g41.A01 = true;
                g41.A00 = fbUserSession;
                AbstractC45281yp.A00(g41.A04, AbstractC22359AkK.A0l(fbUserSession));
            }
        }
        if (c40311pRA0i.A1A()) {
            ((C32876Fdp) C273418w.A0D(c40311pRA0i.A0b)).A00(c40311pRA0i.A09, new C35008Gj0(c40311pRA0i), ECF.A1H(ECH.A0i(c40311pRA0i.A0K)));
        }
        C40311pR.A0D(c40311pRA0i);
        C27642CzD c27642CzDA01 = C40311pR.A01(c40311pRA0i);
        FbUserSession fbUserSession2 = c40311pRA0i.A09;
        C26928Clr c26928Clr = new C26928Clr(c40311pRA0i);
        if (c27642CzDA01.A00 == null) {
            c27642CzDA01.A00 = new C28268DSo(fbUserSession2, c27642CzDA01, c26928Clr);
            C23K c23k = (C23K) C1C7.A05(fbUserSession2, 66145);
            InterfaceC76223ei interfaceC76223ei = c27642CzDA01.A00;
            if (interfaceC76223ei == null) {
                throw AnonymousClass001.A0O();
            }
            c23k.A00(interfaceC76223ei);
        }
        C0DX.A08(228279396, iA02);
    }
}
