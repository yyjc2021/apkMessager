package p000X;

import android.os.Bundle;
import android.os.CancellationSignal;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.auth.pin.params.VerifyFingerprintNonceParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.base.Preconditions;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LK5 extends AbstractC57294Skh {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ MWA A01;
    public final /* synthetic */ C48105Mto A02;

    public LK5(FbUserSession fbUserSession, MWA mwa, C48105Mto c48105Mto) {
        this.A01 = mwa;
        this.A00 = fbUserSession;
        this.A02 = c48105Mto;
    }

    @Override // p000X.AbstractC57294Skh
    public void A01(int i, CharSequence charSequence) {
        if (13 != i && 7 != i && 9 != i) {
            MWA mwa = this.A01;
            AuthenticationParams authenticationParams = mwa.A08;
            if (authenticationParams != null) {
                NNb nNb = mwa.A07;
                PaymentsLoggingSessionData paymentsLoggingSessionData = authenticationParams.A03;
                PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A2a;
                String strValueOf = String.valueOf(charSequence);
                if (paymentsLoggingSessionData != null) {
                    NMB nmb = nNb.A01;
                    nmb.A07(paymentsLoggingSessionData, Integer.valueOf(i), TraceFieldType.ErrorCode);
                    nmb.A07(paymentsLoggingSessionData, strValueOf, "error_message");
                    nmb.A04(paymentsFlowStep, paymentsLoggingSessionData, "payflows_fail");
                }
            }
            mwa.A09.onCancel();
            return;
        }
        MWA mwa2 = this.A01;
        AuthenticationParams authenticationParams2 = mwa2.A08;
        if (authenticationParams2 != null) {
            NNb nNb2 = mwa2.A07;
            PaymentsLoggingSessionData paymentsLoggingSessionData2 = authenticationParams2.A03;
            PaymentsFlowStep paymentsFlowStep2 = PaymentsFlowStep.A2a;
            if (paymentsLoggingSessionData2 != null) {
                NMB nmb2 = nNb2.A01;
                nmb2.A07(paymentsLoggingSessionData2, "use_pin", "button_name");
                nmb2.A04(paymentsFlowStep2, paymentsLoggingSessionData2, "payflows_click");
            }
            if (!mwa2.A0E) {
                mwa2.A09.onCancel();
            }
        }
        if (mwa2.A0E) {
            Preconditions.checkNotNull(mwa2.A09);
            mwa2.A09.CjU();
        }
    }

    @Override // p000X.AbstractC57294Skh
    public void A02(C57118Sel c57118Sel) {
        C48105Mto c48105Mto = this.A02;
        try {
            C58563TSr c58563TSr = c57118Sel.A01;
            C06D.A02(c58563TSr);
            Cipher cipher = c58563TSr.A01;
            String str = c48105Mto.A03;
            C06D.A02(cipher);
            C111865Md c111865MdA01 = C111865Md.A01(str);
            String str2 = c111865MdA01 == null ? null : new String(cipher.doFinal(c111865MdA01.A0F()));
            MWA mwa = c48105Mto.A01;
            CancellationSignal cancellationSignal = mwa.A01;
            if (cancellationSignal != null) {
                cancellationSignal.cancel();
                mwa.A01 = null;
            }
            FbUserSession fbUserSession = c48105Mto.A02.A01;
            if (mwa.A08 != null) {
                PaymentsFlowStep paymentsFlowStep = PaymentsFlowStep.A2a;
                NjG njGA0i = AbstractC44812L6r.A0i();
                Bundle bundleA0G = C18N.A0G();
                VerifyFingerprintNonceParams verifyFingerprintNonceParams = new VerifyFingerprintNonceParams();
                AbstractC44812L6r.A1V(str2);
                verifyFingerprintNonceParams.A00 = str2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bundleA0G.putParcelable("verifyFingerprintNonceParams", verifyFingerprintNonceParams);
                mwa.A0D = NjG.A00(bundleA0G, fbUserSession, njGA0i, C18M.A00(608));
                NNb nNb = mwa.A07;
                AuthenticationParams authenticationParams = mwa.A08;
                nNb.A05(paymentsFlowStep, authenticationParams.A03, authenticationParams.A04);
                C1E6.A0C(mwa.A05, new C45221La5(fbUserSession, mwa, paymentsFlowStep, str2, 1), mwa.A0D);
            }
        } catch (BadPaddingException | IllegalBlockSizeException unused) {
            int i = c48105Mto.A00;
            if (i <= 2) {
                C48376N0u c48376N0u = c48105Mto.A02;
                c48376N0u.A00.getString(2132022786);
                C48376N0u.A00(c48105Mto.A01, c48376N0u, c48105Mto.A03, i + 1);
                return;
            }
            MWA mwa2 = c48105Mto.A01;
            CancellationSignal cancellationSignal2 = mwa2.A01;
            if (cancellationSignal2 != null) {
                cancellationSignal2.cancel();
                mwa2.A01 = null;
            }
            Preconditions.checkNotNull(mwa2.A09);
            mwa2.A09.CjU();
        }
    }
}
