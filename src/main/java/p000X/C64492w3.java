package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.widget.CustomViewPager;
import com.google.common.collect.ImmutableMap;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* renamed from: X.2w3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C64492w3 {
    public long A00;
    public Context A01;
    public InputMethodManager A02;
    public FbUserSession A03;
    public C40371pX A04;
    public InterfaceC17960lN A05;
    public TriState A06;
    public TriState A07;
    public HTL A08;
    public C273418w A09;
    public C3IL A0A;
    public C84473wG A0B;
    public InterfaceC44610KzU A0C;
    public C41703Jm6 A0D;
    public FN5 A0E;
    public C41321rL A0F;
    public C43961wV A0G;
    public CharSequence A0H;
    public WeakReference A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;

    private final void A00() {
        C30229EEa c30229EEa;
        this.A0G.A03();
        this.A0B.A00 = null;
        C69573Gj c69573Gj = (C69573Gj) this.A0I.get();
        if (c69573Gj != null) {
            C34271dg c34271dg = c69573Gj.A00;
            C30229EEa c30229EEa2 = c34271dg.A06;
            if (c30229EEa2 != null) {
                C30229EEa.A0P(c30229EEa2, c30229EEa2.A0f, false);
            }
            C69603Gm c69603Gm = c34271dg.A0A;
            if (c69603Gm != null) {
                c69603Gm.A00.AGb();
            }
            C69573Gj c69573Gj2 = (C69573Gj) this.A0I.get();
            if (c69573Gj2 != null) {
                C35211fZ c35211fZ = (C35211fZ) C273418w.A0D(this.A09);
                c35211fZ.A02.A06("picker_tab", "thread_list");
                c35211fZ.A01.A0F("search", ImmutableMap.m424of((Object) "picker_tab", (Object) "thread_list"));
                C30229EEa c30229EEa3 = c69573Gj2.A00.A06;
                if (c30229EEa3 != null) {
                    c30229EEa3.A1c();
                }
            }
            C69573Gj c69573Gj3 = (C69573Gj) this.A0I.get();
            if (c69573Gj3 == null || (c30229EEa = c69573Gj3.A00.A06) == null) {
                return;
            }
            c30229EEa.A0K = null;
        }
    }

    public static final void A01() {
        for (EnumC32536FOm enumC32536FOm : EnumC32536FOm.A00) {
            if (C24750yX.areEqual(enumC32536FOm.oldLoggingName, "thread_list")) {
                return;
            }
        }
        C18960nH.A0N("SearchEntrySurface", "Unknown tab analytics name: %s", "thread_list");
    }

    public static final void A02(C64492w3 c64492w3) {
        c64492w3.A02.hideSoftInputFromWindow(c64492w3.A0G.A01().getWindowToken(), 0);
    }

    public static final void A03(C64492w3 c64492w3) {
        c64492w3.A00 = c64492w3.A05.now();
        c64492w3.A07 = TriState.valueOf(AnonymousClass001.A1S(c64492w3.A0I.get()));
        if (c64492w3.A06 == TriState.UNSET) {
            c64492w3.A06 = TriState.YES;
        }
        c64492w3.A0H = c64492w3.A0G.A06() ? c64492w3.A0D.A09 : null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(C64492w3 c64492w3) throws Throwable {
        CharSequence charSequence;
        if (!c64492w3.A0L || c64492w3.A0K) {
            return;
        }
        TriState triState = c64492w3.A07;
        if (triState.isSet()) {
            TriState triState2 = TriState.YES;
            if (triState == triState2 && c64492w3.A06 == triState2 && !c64492w3.A0J) {
                TriState triStateValueOf = TriState.valueOf(((C5TV) AbstractC29061Hl.A04(c64492w3.A01, c64492w3.A03, 49281)).A0Q());
                if (!triStateValueOf.isSet() ? !(c64492w3.A05.now() - c64492w3.A00 > 10000 || (charSequence = c64492w3.A0H) == null || AbstractC18130li.A0Q(charSequence)) : triStateValueOf.asBoolean()) {
                    c64492w3.A08(true, false);
                }
            } else if (c64492w3.A06 == TriState.NO) {
                c64492w3.A0G.A03();
            } else {
                c64492w3.A00();
            }
            c64492w3.A0H = null;
            c64492w3.A07 = TriState.UNSET;
        }
    }

    public static final void A05(C64492w3 c64492w3, String str, boolean z) throws Resources.NotFoundException {
        C30229EEa c30229EEa;
        C69573Gj c69573Gj = (C69573Gj) c64492w3.A0I.get();
        if (c69573Gj == null || (c30229EEa = c69573Gj.A00.A06) == null || !c30229EEa.isAdded()) {
            return;
        }
        if (c64492w3.A0G.A06()) {
            EnumC32536FOm[] enumC32536FOmArr = EnumC32536FOm.A00;
            A01();
            c30229EEa.A1d(str, false, z);
            return;
        }
        c30229EEa.A1c();
        CustomViewPager customViewPager = c30229EEa.A0b;
        if (customViewPager != null) {
            customViewPager.A0S(0, false);
            InterfaceC36377HQc interfaceC36377HQc = c30229EEa.A0F;
            if (interfaceC36377HQc != null) {
                interfaceC36377HQc.DES(FN5.A0Q);
            }
            C30229EEa.A0Q(c30229EEa, "", true, false, false);
        }
    }

    public static final void A06(C64492w3 c64492w3, boolean z) {
        if (c64492w3.A0I.get() != null) {
            if (z) {
                FbUserSession fbUserSession = c64492w3.A03;
                Context context = c64492w3.A01;
                C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 49281);
                if (c64492w3.A0M && !c64492w3.A07()) {
                    C0M4 c0m4 = c273418wA00.A00;
                    if (!((C5TV) c0m4.get()).A07 && !c64492w3.A0F.A0E(fbUserSession)) {
                        ((C3JG) C273318u.A05(context, 98603)).A00(c64492w3.A0G.A02().getContext(), null, String.valueOf(((C5TV) c0m4.get()).A0G.A02), ((FbUserSessionImpl) fbUserSession).A00);
                    }
                }
            }
            c64492w3.A00();
            A02(c64492w3);
        }
    }

    private final boolean A07() {
        C3IL c3il = this.A0A;
        if (C24750yX.areEqual(c3il.A00, "")) {
            String strValueOf = String.valueOf(((C5TV) AbstractC29061Hl.A04(this.A01, this.A03, 49281)).A0G.A02);
            C24750yX.A0G(strValueOf, 0);
            c3il.A00 = strValueOf;
        }
        FbUserSession fbUserSession = this.A03;
        Context context = this.A0G.A02().getContext();
        C24750yX.A0G(fbUserSession, 0);
        if (context == null || c3il.A02 || !c3il.A01) {
            return false;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("session_id", c3il.A00);
        mapA0w.put("user_id", ((FbUserSessionImpl) fbUserSession).A00);
        C21L c21l = (C21L) C273418w.A0D(c3il.A03);
        HUN hun = (HUN) C273418w.A0D(c3il.A04);
        C32650FTk c32650FTk = new C32650FTk();
        c32650FTk.A00 = mapA0w;
        c21l.A01(context, c32650FTk, hun, "TODO");
        c3il.A02 = true;
        c3il.A00 = "";
        return true;
    }

    public final void A08(boolean z, boolean z2) throws Throwable {
        int i;
        C41703Jm6 c41703Jm6;
        FbUserSession fbUserSession;
        if (z && this.A0M) {
            A07();
        }
        C69573Gj c69573Gj = (C69573Gj) this.A0I.get();
        if (c69573Gj != null) {
            C34271dg c34271dg = c69573Gj.A00;
            if (C0A8.A01(c34271dg.getChildFragmentManager())) {
                CharSequence charSequence = this.A0H;
                String strValueOf = charSequence != null ? String.valueOf(charSequence) : "";
                if (strValueOf.length() == 0) {
                    ((C34216GCy) C272118f.A01(98589)).A00("null_search");
                }
                C02M.A05("Show SearchView", -1179600035);
                try {
                    this.A0G.A04();
                    c41703Jm6 = this.A0D;
                    fbUserSession = this.A03;
                    c41703Jm6.A01(fbUserSession, strValueOf);
                    C02M.A00(1392365250);
                    if (!z2) {
                        C35211fZ c35211fZ = (C35211fZ) C273418w.A0D(this.A09);
                        c35211fZ.A04(fbUserSession, "tap_search_button");
                        c35211fZ.A02.A06("picker_tab", "thread_list");
                        c35211fZ.A01.A0G("search", ImmutableMap.m424of((Object) "picker_tab", (Object) "thread_list"), false);
                        this.A04.A00("Click on Search Button", C0RG.A0H);
                    }
                    C02M.A05("Show Search Fragment", -316370009);
                } catch (Throwable th) {
                    th = th;
                    i = -324928349;
                }
                try {
                    C30229EEa c30229EEa = c34271dg.A06;
                    if (c30229EEa != null) {
                        if (z) {
                            C5TV c5tv = c30229EEa.A0A;
                            if (c5tv == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            C113275Td c113275Td = c5tv.A0G;
                            if (c113275Td.A03) {
                                if (c113275Td.A02 != null) {
                                    c113275Td.A03 = false;
                                    c113275Td.A04 = false;
                                }
                                FbUserSession fbUserSession2 = c30229EEa.A05;
                                if (fbUserSession2 == null || !C30229EEa.A02(c30229EEa).A0C(fbUserSession2)) {
                                    C6VF c6vf = c30229EEa.A09;
                                    if (c6vf != null) {
                                        c6vf.A08(C0RG.A00);
                                    }
                                } else {
                                    C6VF c6vf2 = c30229EEa.A09;
                                    if (c6vf2 != null) {
                                        c6vf2.A02();
                                    }
                                }
                                C5TV c5tv2 = c30229EEa.A0A;
                                if (c5tv2 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                c5tv2.A06 = false;
                                ((EFF) c5tv2.A0F.get()).A01();
                            } else if (c5tv.A0Q() && (c113275Td.A02 != null || !z2)) {
                                c5tv.A06 = false;
                                ((EFF) c5tv.A0F.get()).A01();
                                c5tv.A02();
                            }
                        } else {
                            c30229EEa.A0j = false;
                        }
                        EnumC32536FOm[] enumC32536FOmArr = EnumC32536FOm.A00;
                        A01();
                        c30229EEa.A1d(strValueOf, z, false);
                        c30229EEa.A0K = new C69593Gl(this);
                        C24750yX.A0G(fbUserSession, 0);
                        if (C41321rL.A00((C41321rL) C273418w.A0D(c41703Jm6.A05)).A0n()) {
                            c41703Jm6.A06.CFO(FLC.A08);
                        }
                        if (c41703Jm6.A0B) {
                            c41703Jm6.A06.CFO(FLC.A03);
                        }
                        if (c41703Jm6.A07 == C2B8.A0S && ((C40501pk) C273418w.A0D(c41703Jm6.A02)).A08()) {
                            c41703Jm6.A06.C7V();
                        }
                    }
                    C02M.A00(-981524225);
                } catch (Throwable th2) {
                    th = th2;
                    i = -1034032938;
                    C02M.A00(i);
                    throw th;
                }
            }
        }
    }
}
