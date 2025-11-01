package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.payments.p2p.form.PaymentSectionsParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nvo */
/* loaded from: classes9.dex */
public final class C49730Nvo implements OUM {
    public final C0M4 A00 = C271918d.A00(132112);
    public final C0M4 A01 = AbstractC93744aC.A0G();

    @Override // p000X.OUM
    public C62082rd Apl(FbUserSession fbUserSession, FbFragmentActivity fbFragmentActivity, C58462jc c58462jc) {
        String strA1M = c58462jc.A1M();
        if (strA1M == null) {
            C18N.A0I(this.A01).DBI("PhaseStepFragmentFactory", "Step type is missing for payment phase");
            return null;
        }
        if (!strA1M.equals("FORM")) {
            return ((C49731Nvp) this.A00.get()).Apl(fbUserSession, fbFragmentActivity, c58462jc);
        }
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0T = AbstractC36440HSv.A0T(c58462jc, C58462jc.class, 947936814, -1321551970);
        while (c4ggA0T.hasNext()) {
            builderA0x.add((Object) C58462jc.A06(ECF.A0S(c4ggA0T)));
        }
        ImmutableList.m410of();
        ImmutableList immutableListBuild = builderA0x.build();
        C2N6.A07(immutableListBuild, "sections");
        PaymentSectionsParams paymentSectionsParams = new PaymentSectionsParams();
        C2N6.A07(immutableListBuild, "sections");
        paymentSectionsParams.A00 = immutableListBuild;
        Bundle bundleA07 = ECG.A07();
        bundleA07.putParcelable("payment_sections_params_key", paymentSectionsParams);
        C37759Hwz c37759Hwz = new C37759Hwz();
        c37759Hwz.setArguments(bundleA07);
        return c37759Hwz;
    }
}
