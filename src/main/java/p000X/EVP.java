package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.CancelReason;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public abstract class EVP extends C62082rd {
    public static final String __redex_internal_original_name = "AbstractOmnipickerGroupCentricFragment";
    public HR1 A00;

    public static EVP A01(M4OmnipickerParam m4OmnipickerParam, ImmutableList immutableList, String str) {
        EVP f2j = m4OmnipickerParam.A0O ? new F2j() : m4OmnipickerParam.A0S ? new F2l() : m4OmnipickerParam.A0W ? new F2k() : new F2m();
        C02M.A05("AbstractOmnipickerGroupCentricFragment.createNewInstance()", 854577004);
        try {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelableArrayList("prepicked_users", AnonymousClass001.A0v(immutableList));
            bundleA0G.putParcelable("omnipicker_param", m4OmnipickerParam);
            bundleA0G.putString("query_text", str);
            f2j.setArguments(bundleA0G);
            C02M.A00(456787324);
            return f2j;
        } catch (Throwable th) {
            C02M.A00(936713605);
            throw th;
        }
    }

    public boolean Bqr() {
        boolean z;
        if (this instanceof F2m) {
            F2m f2m = (F2m) this;
            z = true;
            if (f2m.getChildFragmentManager().A0T() > 0) {
                f2m.getChildFragmentManager().A0v();
            } else {
                if (f2m.A0e) {
                    F2m.A0H(f2m);
                    return true;
                }
                if (f2m.A1A.size() >= 2) {
                    AbstractC272018e.A05(68401);
                    Context context = f2m.A05;
                    MigColorScheme migColorSchemeA0v = ECF.A0v(f2m.A0q);
                    C24750yX.A0I(context, migColorSchemeA0v);
                    C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0v);
                    c23061AwO.A0M(2132030541);
                    c23061AwO.A05(2132030539);
                    c23061AwO.A0K(true);
                    c23061AwO.A0B(GUS.A00(f2m, 72), 2132030540);
                    GUS.A02(c23061AwO, f2m, 71, 2132030538);
                    AbstractC22355AkG.A17(c23061AwO);
                    return true;
                }
                ECG.A1H((D8Q) f2m.A0r.get(), 41);
                HR1 hr1 = ((EVP) f2m).A00;
                if (hr1 != null) {
                    hr1.CGm();
                    return true;
                }
            }
        } else {
            F2j f2j = (F2j) this;
            z = true;
            if (f2j.A06.A0g) {
                F2j.A06(f2j);
                return true;
            }
            HR1 hr12 = ((EVP) f2j).A00;
            if (hr12 != null) {
                hr12.CGm();
            }
            if (f2j.A06.A0O.A11()) {
                C32144Ezk c32144Ezk = (C32144Ezk) f2j.A0H.get();
                c32144Ezk.A03(AbstractC93744aC.A0O(c32144Ezk.A00), CancelReason.USER_CANCELLED);
                return true;
            }
        }
        return z;
    }
}
