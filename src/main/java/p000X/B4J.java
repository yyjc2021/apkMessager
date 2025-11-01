package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class B4J extends C62082rd {
    public static final String __redex_internal_original_name = "UgcAiBotPickerBloksFragment";
    public Boolean A00;
    public Integer A01;
    public final C273418w A02 = AbstractC22354AkF.A0G();
    public final C273418w A03 = C273318u.A00(82349);
    public final C0K4 A04 = C22424AlO.A00(C0RG.A0C, this, 36);

    private final boolean A01() {
        Bundle bundle;
        Bundle bundle2;
        Bundle bundle3;
        return !AbstractC31971Xk.A00(requireContext()) && (bundle = this.mArguments) != null && bundle.getBoolean("AiBotPickerBloksFragment.force_dark_mode") && ((bundle2 = this.mArguments) == null || !bundle2.getBoolean("AiBotPickerBloksFragment.is_launched_from_immersive_picker")) && ((bundle3 = this.mArguments) == null || !bundle3.getBoolean("AiBotPickerBloksFragment.is_tab_experience"));
    }

    @NeverInline
    public final C2ON A1X() {
        String string;
        Bundle bundle = this.mArguments;
        if (bundle == null || (string = bundle.getString("arg_entry_point")) == null) {
            return null;
        }
        return C2ON.valueOf(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0095  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int statusBarColor;
        int iA02 = C0DX.A02(-734625321);
        C24750yX.A0G(layoutInflater, 0);
        if (A01()) {
            C33151bO c33151bO = (C33151bO) AbstractC22353AkE.A0u(this.A04.getValue(), 68393);
            Window window = requireActivity().getWindow();
            C24750yX.A0F(window);
            C4A5 c4a5A0o = AbstractC93734aB.A0o(window, 0);
            Context context = window.getContext();
            C24750yX.A0C(context);
            if (AbstractC41561rs.A01(context) && C18N.A1X(c4a5A0o, 2378182232852922706L)) {
                View viewFindViewById = window.findViewById(R.id._name_removed__res_0x7f0b1542);
                Drawable background = viewFindViewById != null ? viewFindViewById.getBackground() : null;
                if (background instanceof ColorDrawable) {
                    statusBarColor = ((ColorDrawable) background).getColor();
                }
                this.A01 = Integer.valueOf(statusBarColor);
                this.A00 = Boolean.valueOf(c33151bO.A00());
                Window window2 = requireActivity().getWindow();
                C24750yX.A0F(window2);
                AbstractC43401vU.A03(window2, -16777216);
                C43411vV.A03(window2, true);
                C43411vV.A02(window2, -16777216);
            } else {
                statusBarColor = window.getStatusBarColor();
                this.A01 = Integer.valueOf(statusBarColor);
                this.A00 = Boolean.valueOf(c33151bO.A00());
                Window window22 = requireActivity().getWindow();
                C24750yX.A0F(window22);
                AbstractC43401vU.A03(window22, -16777216);
                C43411vV.A03(window22, true);
                C43411vV.A02(window22, -16777216);
            }
        }
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e07d6, viewGroup, false);
        C0DX.A08(501330779, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-359592331);
        if (A01()) {
            Window window = requireActivity().getWindow();
            MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
            C24750yX.A0F(window);
            AbstractC43401vU.A03(window, migColorSchemeA0V.BHB());
            Boolean bool = this.A00;
            if (bool != null) {
                C43411vV.A03(window, bool.booleanValue());
            }
            Integer num = this.A01;
            if (num != null) {
                C43411vV.A02(window, num.intValue());
            }
        }
        Bundle bundle = this.mArguments;
        if (bundle != null && bundle.getBoolean("AiBotPickerBloksFragment.finish_activity_on_close")) {
            AbstractC22359AkK.A1C(this);
        }
        super.onDestroy();
        C0DX.A08(597484865, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(933250220);
        if (A01()) {
            Window window = requireActivity().getWindow();
            C24750yX.A0F(window);
            AbstractC43401vU.A03(window, -16777216);
            C43411vV.A03(window, true);
            C43411vV.A02(window, -16777216);
        }
        super.onResume();
        C0DX.A08(-1558439501, iA02);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0032  */
    /* JADX WARN: Type inference failed for: r13v0, types: [X.BT6, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.Integer, java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v0, types: [java.util.List, java.util.Map] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        Long lValueOf;
        Integer num;
        EAQ eaqA00;
        Long lValueOf2;
        C24750yX.A0G(view, 0);
        Context contextRequireContext = requireContext();
        HXU.A00(contextRequireContext);
        C0M4 c0m4 = this.A02.A00;
        C34781ei c34781eiA0R = AbstractC22355AkG.A0R(c0m4);
        C0K4 c0k4 = this.A04;
        if (!c34781eiA0R.A13(AbstractC165607oQ.A0C(c0k4))) {
            z = AbstractC22359AkK.A1V(AbstractC165607oQ.A0C(c0k4), AbstractC22355AkG.A0R(c0m4));
        }
        C2ON c2onA1X = A1X();
        if (z) {
            if (c2onA1X == null || (lValueOf2 = Long.valueOf(c2onA1X.mValue)) == null) {
                lValueOf2 = Long.valueOf(C2ON.A0x.mValue);
            }
            Bundle bundle2 = this.mArguments;
            boolean z2 = false;
            if (bundle2 != null && bundle2.getBoolean("AiBotPickerBloksFragment.is_tab_experience")) {
                z2 = true;
            }
            num = null;
            Map mapA0D = C05A.A0D(C18N.A17("ig_ai_home_entry_point", null), C18N.A17("ig_show_nux_callback", null), C18N.A17("is_prefetch", null), C18N.A17("is_tab_experience", Boolean.valueOf(z2)), C18N.A17("msg_ai_agent_entry_point", lValueOf2), C18N.A17("msg_left_nav_callback", new C36871Heg(new C28925Dj0(new C22424AlO(AbstractC93734aB.A1C(this), 35), 2))), C18N.A17("on_appear_callback", null));
            LinkedHashMap linkedHashMapA10 = C18N.A10();
            linkedHashMapA10.putAll(mapA0D);
            BitSet bitSetA1D = AbstractC93734aB.A1D(0);
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
            C2ON c2onA1X2 = A1X();
            if (c2onA1X2 == null) {
                c2onA1X2 = C2ON.A0x;
            }
            long jA00 = AbstractC26247CaI.A00(c2onA1X2, fbUserSessionA0C);
            if (bitSetA1D.nextClearBit(0) < 0) {
                throw AbstractC165607oQ.A0z();
            }
            LinkedHashMap linkedHashMapA102 = C18N.A10();
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, DHL.A03);
            }
            eaqA00 = new DHL(true, C05A.A0A(linkedHashMapA10), linkedHashMapA102, jA00);
        } else {
            if (c2onA1X == null || (lValueOf = Long.valueOf(c2onA1X.mValue)) == null) {
                lValueOf = Long.valueOf(C2ON.A0x.mValue);
            }
            num = null;
            C23224AzI c23224AzIA00 = CZY.A00(true, true, lValueOf, new C22424AlO(AbstractC93734aB.A1C(this), 35));
            FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c0k4);
            C2ON c2onA1X3 = A1X();
            if (c2onA1X3 == null) {
                c2onA1X3 = C2ON.A0x;
            }
            ((AbstractC27207Cqc) c23224AzIA00).A00 = AbstractC26247CaI.A00(c2onA1X3, fbUserSessionA0C2);
            eaqA00 = c23224AzIA00.A00();
        }
        MigColorScheme migColorSchemeA0h = AbstractC22354AkF.A0h(contextRequireContext, 66204);
        ?? r13 = num;
        ?? r14 = num;
        ?? r16 = num;
        BTE bte = new BTE((BT6) r13, (String) r14, (String) num, (List) r16, false);
        Bundle bundle3 = this.mArguments;
        if (bundle3 == null || !bundle3.getBoolean("AiBotPickerBloksFragment.force_dark_mode")) {
            migColorSchemeA0h = null;
        }
        C48951Ndv c48951Ndv = new C48951Ndv(new LFO(bte, migColorSchemeA0h, num, r13, r14, false), AbstractC48479N6w.A00(contextRequireContext, num), r13, r14, C05A.A05(C05A.A05(eaqA00.Aer(), eaqA00.AVi()), C18O.A0x(AbstractC44809L6o.A00(38), 16700)), r16);
        Bundle bundleA0G = C18N.A0G();
        c48951Ndv.A01(bundleA0G, false);
        LFR lfr = new LFR();
        lfr.setArguments(bundleA0G);
        D9J d9j = (D9J) C273418w.A0D(this.A03);
        c0k4.getValue();
        d9j.A0A(A1X(), true);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0P(lfr, R.id._name_removed__res_0x7f0b026c);
        c0a7A0L.A08();
    }
}
