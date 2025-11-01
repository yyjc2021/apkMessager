package p000X;

import android.graphics.Color;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.widget.text.ClearableAutoCompleteTextView;
import com.facebook.widget.titlebar.TitleBarButtonSpec;
import com.google.common.base.Supplier;
import java.util.Collections;
import java.util.List;

/* renamed from: X.Hx3 */
/* loaded from: classes8.dex */
public final class C37763Hx3 extends C62082rd {
    public static final String __redex_internal_original_name = "NativeTemplateTypeaheadFragment";
    public C38020I4n A00;
    public C41681s6 A01;
    public LithoView A02;
    public C41965Jsa A03;
    public C118825ig A04;
    public C118825ig A05;
    public C118825ig A06;
    public View A07;
    public FbUserSession A08;
    public ClearableAutoCompleteTextView A09;
    public final C0M4 A0E = C271918d.A00(647);
    public final C0M4 A0D = new C27801Bb(this, 115250);
    public final C0M4 A0B = new C27801Bb(this, 114764);
    public final C0M4 A0A = AbstractC93744aC.A0G();
    public final C0M4 A0C = new C27801Bb(this, 100731);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A08 = ECJ.A09(this);
        C38020I4n c38020I4n = this.A00;
        if (c38020I4n != null) {
            A1X(c38020I4n);
        }
        this.A01 = AbstractC36437HSs.A0j(this);
    }

    public void A1X(C38020I4n c38020I4n) {
        String strA0t;
        View view = this.A07;
        if (view != null && (strA0t = c38020I4n.A0t(2036780306)) != null) {
            view.setBackgroundColor(Color.parseColor(AbstractC10760Rg.A0Z("#", strA0t)));
        }
        C124755u4 c124755u4A0r = AbstractC36435HSq.A0r(c38020I4n, -583365809);
        if (c124755u4A0r != null) {
            C0M4 c0m4 = this.A0C;
            if (c0m4.get() != null) {
                InterfaceC50571OZg interfaceC50571OZg = (InterfaceC50571OZg) ((Supplier) c0m4.get()).get();
                if (interfaceC50571OZg instanceof LegacyNavigationBar) {
                    C41681s6 c41681s6A0j = AbstractC36437HSs.A0j(this);
                    LithoView lithoViewA0h = AbstractC36438HSt.A0h(C38393IJq.A06(c41681s6A0j, c124755u4A0r), c41681s6A0j);
                    LegacyNavigationBar legacyNavigationBar = (LegacyNavigationBar) interfaceC50571OZg;
                    Parcelable.Creator creator = TitleBarButtonSpec.CREATOR;
                    JUQ juq = new JUQ();
                    juq.A04 = lithoViewA0h;
                    TitleBarButtonSpec titleBarButtonSpec = new TitleBarButtonSpec(juq);
                    JXM jxm = legacyNavigationBar.A03;
                    if (jxm != null) {
                        jxm.A00(titleBarButtonSpec, false);
                    }
                    legacyNavigationBar.A0E.requestLayout();
                }
            }
        }
        HT4 ht4A0J = C18N.A0J(c38020I4n, C58462jc.class, 1463800466, 1432255612);
        if (ht4A0J != null) {
            C0M4 c0m42 = this.A0B;
            C36705Hbs c36705Hbs = (C36705Hbs) c0m42.get();
            FbUserSession fbUserSession = this.A08;
            AnonymousClass066.A00(fbUserSession);
            this.A06 = c36705Hbs.A01(fbUserSession, __redex_internal_original_name).A00(c36705Hbs.A00);
            this.A03 = ((HTL) this.A0E.get()).A19(this.A06, ht4A0J.A0t(9191351), ht4A0J.A0t(107944136), Integer.toString(hashCode()), ht4A0J.A0Z(-1726085494), ht4A0J.A0Z(798918441), false);
            this.A00 = c38020I4n;
            ClearableAutoCompleteTextView clearableAutoCompleteTextView = this.A09;
            if (clearableAutoCompleteTextView != null) {
                clearableAutoCompleteTextView.setHint(c38020I4n.A0t(598246771));
            }
            C36705Hbs c36705Hbs2 = (C36705Hbs) c0m42.get();
            FbUserSession fbUserSession2 = this.A08;
            AnonymousClass066.A00(fbUserSession2);
            C118825ig c118825igA00 = c36705Hbs2.A01(fbUserSession2, __redex_internal_original_name).A00(c36705Hbs2.A00);
            this.A05 = c118825igA00;
            C124755u4 c124755u4A0r2 = AbstractC36435HSq.A0r(this.A00, -2019791911);
            if (c124755u4A0r2 != null) {
                AbstractC42003Jtb.A05(C41935Js1.A00(new C41623Jke(), c124755u4A0r2, c118825igA00), c118825igA00);
            }
            C36705Hbs c36705Hbs3 = (C36705Hbs) c0m42.get();
            FbUserSession fbUserSession3 = this.A08;
            AnonymousClass066.A00(fbUserSession3);
            C118825ig c118825igA002 = c36705Hbs3.A01(fbUserSession3, __redex_internal_original_name).A00(c36705Hbs3.A00);
            this.A04 = c118825igA002;
            C124755u4 c124755u4A0r3 = AbstractC36435HSq.A0r(this.A00, -2032841462);
            if (c124755u4A0r3 != null) {
                AbstractC42003Jtb.A05(C41935Js1.A00(new C41623Jke(), c124755u4A0r3, c118825igA002), c118825igA002);
            }
            C124755u4 c124755u4A0r4 = AbstractC36435HSq.A0r(this.A00, 817966030);
            C118825ig c118825ig = this.A06;
            AbstractC42003Jtb.A05(C41935Js1.A00(new C41623Jke(), c124755u4A0r4, c118825ig), c118825ig);
            List listEmptyList = this.A00.A0L(817966030, C124755u4.class, 369377121) == null ? Collections.emptyList() : C40992JaM.A00(this.A06);
            String string = Integer.toString(hashCode());
            C0M4 c0m43 = this.A0D;
            ((JO6) c0m43.get()).A00.put(string, new KEV(this, listEmptyList));
            JO6.A00((JO6) c0m43.get(), string, Collections.emptyList(), true, false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1855890244);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e023d);
        this.A07 = viewA0C;
        this.A02 = AbstractC22352AkD.A0R(viewA0C, R.id._name_removed__res_0x7f0b17c1);
        ClearableAutoCompleteTextView clearableAutoCompleteTextView = (ClearableAutoCompleteTextView) this.A07.findViewById(R.id._name_removed__res_0x7f0b17c0);
        this.A09 = clearableAutoCompleteTextView;
        C42131JyC.A00(clearableAutoCompleteTextView, this, 11);
        C38020I4n c38020I4n = this.A00;
        if (c38020I4n != null) {
            A1X(c38020I4n);
        }
        View view = this.A07;
        C0DX.A08(-368022327, iA02);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int i;
        InputMethodManager inputMethodManager;
        int iA02 = C0DX.A02(-1591952479);
        super.onPause();
        try {
            inputMethodManager = (InputMethodManager) requireActivity().getSystemService("input_method");
        } catch (Exception e) {
            C18N.A0I(this.A0A).softReport("NativeTemplates_typeahead", e);
        }
        if (inputMethodManager == null) {
            i = 89336569;
        } else {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                i = -248550479;
            } else {
                View currentFocus = activity.getCurrentFocus();
                if (currentFocus == null) {
                    i = -1301627138;
                } else {
                    currentFocus.clearFocus();
                    IBinder windowToken = currentFocus.getWindowToken();
                    if (windowToken != null) {
                        inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
                    }
                    i = 89336569;
                }
            }
        }
        C0DX.A08(i, iA02);
    }
}
