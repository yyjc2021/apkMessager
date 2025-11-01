package p000X;

import android.content.Context;
import android.os.Build;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class FDA extends AbstractC1519779e implements InterfaceC50468OUf {
    public final C273418w A00;
    public final Context A01;
    public final L77 A02;
    public final String A03;

    public FDA() {
        Context contextA00 = FbInjector.A00();
        this.A01 = contextA00;
        this.A03 = (String) AbstractC165607oQ.A13(contextA00, 66274);
        this.A00 = C18N.A0L();
        this.A02 = (L77) C272118f.A01(65777);
    }

    @Override // p000X.AbstractC1519779e
    public boolean A03(QuickPromotionDefinition.ContextualFilter contextualFilter, QuickPromotionDefinition quickPromotionDefinition) {
        String str = this.A03;
        if (str != null) {
            C0M4 c0m4 = this.A00.A00;
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
            C28051Cd c28051Cd = C1YC.A0l;
            int iAtr = fbSharedPreferencesA0R.Atr(C18O.A0K(c28051Cd.A06(str), "location_service"), 0);
            C1BN.A0A();
            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (!C18N.A1V(C1DO.A0A, interfaceC90164IoA08, 36322491177716637L) || C18N.A0R(c0m4).Atr(C18O.A0K(c28051Cd.A06(str), "pass_word_change"), 0) <= 0) {
                boolean z = iAtr <= C1Vd.A00(AbstractC33544FrO.A00, interfaceC90164IoA08, 0);
                boolean zA08 = this.A02.A08(AnonymousClass000.A00(13));
                C62112rg c62112rgA0K = AbstractC93734aB.A0K(C1OD.A03, (InterfaceC12540aG) C272118f.A01(16518), "fb4a_nxx_ls_filter_event");
                if (c62112rgA0K.isSampled()) {
                    double dNow = C18P.A0P().now();
                    C4JC c4jcA06 = c28051Cd.A06(str).A06("location_service");
                    C24750yX.A0C(c4jcA06);
                    c62112rgA0K.A7f(Property.SYMBOL_Z_ORDER_SOURCE, "nxx_ls_filter");
                    c62112rgA0K.A5g("client_event_time", Double.valueOf(dNow));
                    c62112rgA0K.A7f("action", "check");
                    c62112rgA0K.A7f("shared_pref_key", c4jcA06.toString());
                    Long lA0l = C18N.A0l(iAtr);
                    c62112rgA0K.A6X("value_before", lA0l);
                    c62112rgA0K.A6X("value_after", lA0l);
                    c62112rgA0K.Beo();
                }
                if (z && !zA08) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC50468OUf
    public void Cry() {
        if (Build.VERSION.SDK_INT >= 33) {
            this.A01.revokeSelfPermissionOnKill(AnonymousClass000.A00(13));
        }
        String str = this.A03;
        if (str != null) {
            C48c c48cA0A = C273418w.A0A(this.A00);
            c48cA0A.Ck8(C18O.A0K(C1YC.A0l.A06(str), "location_service"), 0);
            c48cA0A.commit();
        }
    }
}
