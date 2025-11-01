package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.payments.auth.pin.params.CreateFingerprintNonceParams;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NjG implements CallerContextable {
    public static final String __redex_internal_original_name = "PaymentPinProtocolUtil";
    public final C0M4 A00 = ECK.A0P();

    public static C1EZ A00(Bundle bundle, FbUserSession fbUserSession, NjG njG, String str) {
        return AbstractC44810L6p.A0E(C1EO.A01(bundle, fbUserSession, AbstractC93744aC.A0C(njG), (BlueServiceOperationFactory) njG.A00.get(), str, 0, 2045658929));
    }

    public C2AH A01(FbUserSession fbUserSession) {
        return C2AA.A01(new O44(1), A00(C18N.A0G(), fbUserSession, this, "fetch_payment_pin"));
    }

    public C2AH A02(FbUserSession fbUserSession, String str) {
        Bundle bundleA0G = C18N.A0G();
        CreateFingerprintNonceParams createFingerprintNonceParams = new CreateFingerprintNonceParams();
        AbstractC44812L6r.A1V(str);
        createFingerprintNonceParams.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("createFingerprintNonceParams", createFingerprintNonceParams);
        return C2AA.A01(new O44(0), A00(bundleA0G, fbUserSession, this, C18M.A00(391)));
    }
}
