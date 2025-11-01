package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.meta.foa.widgets.AnimatableView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Hwu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37754Hwu extends C62082rd {
    public static final String __redex_internal_original_name = "FxCdsFragment";
    public AnimatableView A00;
    public InterfaceC44502Kxk A01;
    public String A02;
    public HashMap A03;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);
    public final C273418w A05 = C273518x.A00(115151);

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d5 A[PHI: r1
      0x00d5: PHI (r1v7 java.lang.String) = (r1v6 java.lang.String), (r1v8 java.lang.String) binds: [B:35:0x00b6, B:37:0x00be] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) throws JSONException {
        String string;
        Map mapA0E;
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null || (string = bundle2.getString("app_id")) == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = string;
        Bundle bundle3 = this.mArguments;
        this.A03 = (HashMap) (bundle3 != null ? bundle3.getSerializable("params") : null);
        Bundle bundle4 = this.mArguments;
        if (bundle4 != null) {
            bundle4.getBoolean(ECE.A00(690), true);
        }
        if (bundle == null) {
            HashMap map = this.A03;
            if (map != null) {
                mapA0E = C18N.A10();
                Iterator itA10 = AnonymousClass001.A10(map);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (entryA13.getKey() != null && entryA13.getValue() != null) {
                        AbstractC93754aD.A1Q(entryA13, mapA0E);
                    }
                }
            } else {
                mapA0E = C05A.A0E();
            }
            C24750yX.A0K(mapA0E, AbstractC44809L6o.A00(26));
            String strA0c = AnonymousClass001.A0c("params", mapA0E);
            String string2 = strA0c != null ? C18N.A18(strA0c).getString(ECE.A00(85)) : null;
            C24750yX.A0K(string2, "null cannot be cast to non-null type kotlin.String");
            JSONObject jSONObjectA18 = C18N.A18(string2);
            C03G c03gA0x = AbstractC22352AkD.A0x();
            if (jSONObjectA18.has("flow")) {
                String string3 = jSONObjectA18.getString("flow");
                c03gA0x.element = string3;
                if (string3 == null) {
                    C24750yX.A0O("flow");
                    throw C0RU.createAndThrow();
                }
                QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
                quickPerformanceLoggerA0m.markerStart(444800256);
                quickPerformanceLoggerA0m.markerAnnotate(444800256, "entrypoint", string3);
            } else {
                String strA00 = ECE.A00(632);
                if (!jSONObjectA18.has(strA00)) {
                    strA00 = "entrypoint";
                    String string4 = !jSONObjectA18.has("entrypoint") ? "default" : jSONObjectA18.getString(strA00);
                    c03gA0x.element = string4;
                }
            }
            ((AbstractC50395OQf) C273418w.A0D(this.A05)).A09(new C43267Kbw(this, mapA0E, c03gA0x));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1147461572);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0255, false);
        C0M4 c0m4 = this.A04.A00;
        AbstractC165617oR.A11(viewA0F, AbstractC22354AkF.A0i(c0m4).CsG(new C2O6(requireContext().getColor(C01872._name_removed__res_0x7f1800c9), requireContext().getColor(C01872._name_removed__res_0x7f1800a9))));
        View viewFindViewById = viewA0F.findViewById(R.id._name_removed__res_0x7f0b0920);
        C24750yX.A0K(viewFindViewById, "null cannot be cast to non-null type com.meta.foa.widgets.AnimatableView");
        this.A00 = (AnimatableView) viewFindViewById;
        Interpolator interpolator = C36974HgO.A09;
        C36974HgO c36974HgO = new C36974HgO(requireContext(), AbstractC22354AkF.A0i(c0m4).CsG(new C2O6(requireContext().getColor(C01872._name_removed__res_0x7f1800a2), requireContext().getColor(C01872._name_removed__res_0x7f180003))), (int) AbstractC36836He5.A00(requireContext(), 38.0f));
        AnimatableView animatableView = this.A00;
        if (animatableView == null) {
            C24750yX.A0O("progressSpinner");
            throw C0RU.createAndThrow();
        }
        animatableView.A01(c36974HgO);
        ((AbstractC46991MZm) C273418w.A0D(this.A05)).A04();
        C0DX.A08(1228905337, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1817506821);
        super.onDestroyView();
        ((AbstractC46991MZm) C273418w.A0D(this.A05)).A02();
        C0DX.A08(1756460680, iA02);
    }
}
