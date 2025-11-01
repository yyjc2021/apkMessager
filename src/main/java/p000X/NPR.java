package p000X;

import android.os.Build;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class NPR {
    public final C273418w A00 = C273518x.A00(131141);

    public static final ArrayList A00() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            C1BN.A0G(AbstractC272018e.A05(65552));
            JSONArray jSONArray = new JSONArray(C18O.A0k(C1CO.A08(), 36874038037709083L));
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                C18N.A1L(jSONArray.get(i), arrayListA0t);
            }
            return arrayListA0t;
        } catch (JSONException e) {
            AbstractC19000nL.A04("QuicksilverMobileConfig", "Failed to parse allowlist domains for sandbox MUA", e);
            return arrayListA0t;
        }
    }

    public static final boolean A01() {
        C1BN.A09();
        return C18N.A1X(C1CO.A08(), 36311088087501494L);
    }

    public static final boolean A02() {
        if (Build.VERSION.SDK_INT < 30) {
            return false;
        }
        C1BN.A09();
        return C18N.A1X(C1CO.A08(), 36320429596819822L);
    }

    public static final boolean A03() {
        C1BN.A09();
        return C18N.A1X(C1CO.A08(), 36312574103655721L) || C18N.A1X(C1CO.A08(), 36312002867630476L);
    }

    public static final boolean A04() {
        C1BN.A09();
        return C18N.A1X(C1CO.A08(), 36311088078588588L);
    }

    public static final boolean A05() {
        C1BN.A09();
        return C18N.A1X(C1CO.A08(), 36310705789732104L);
    }

    public static final boolean A06() {
        C1BN.A09();
        return C18N.A1X(C1CO.A08(), 36317874087802049L);
    }

    public final boolean A07() {
        C1BN.A09();
        return C18N.A1X(C1CO.A08(), C273418w.A0D(this.A00) == C02P.A0Q ? 36320429597344116L : 36320429597278579L);
    }
}
