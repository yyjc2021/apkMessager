package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.growth.model.Contactpoint;
import com.facebook.messaging.contactacquisition.GmailAcquisitionBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.payments.auth.AuthenticationParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.google.common.base.Preconditions;

/* renamed from: X.La5, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C45221La5 extends AbstractC45222La6 {

    /* renamed from: $t */
    public final int f2753$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C45221La5(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f2753$t = i;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A03 = str;
        this.A01 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        if (this.f2753$t == 0) {
            GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment = (GmailAcquisitionBottomSheetDialogFragment) this.A00;
            CHG chg = MigBottomSheetDialogFragment.A00;
            ECH.A1T(ECF.A10(gmailAcquisitionBottomSheetDialogFragment.A07), 2132024965);
            gmailAcquisitionBottomSheetDialogFragment.A04.get();
            AnonymousClass066.A00(gmailAcquisitionBottomSheetDialogFragment.A02);
            C34820Gfu c34820Gfu = gmailAcquisitionBottomSheetDialogFragment.A03;
            if (c34820Gfu != null) {
                c34820Gfu.DDQ();
            }
            gmailAcquisitionBottomSheetDialogFragment.A0z();
            return;
        }
        OperationResult operationResult = (OperationResult) obj;
        if (!operationResult.success) {
            A05(new ServiceException(operationResult));
            return;
        }
        MWA mwa = (MWA) this.A00;
        NNb nNb = mwa.A07;
        AuthenticationParams authenticationParams = mwa.A08;
        nNb.A06((PaymentsFlowStep) this.A02, authenticationParams.A03, authenticationParams.A04);
        Preconditions.checkNotNull(mwa.A09);
        mwa.A09.CHl(this.A03);
        MR5 mr5 = ((C48376N0u) mwa.A0B.A02.get()).A02;
        C48c c48cEdit = mr5.A00.edit();
        c48cEdit.Co4(C18N.A0S(mr5.A01, "nonce_key/"));
        c48cEdit.commit();
    }

    @Override // p000X.AbstractC30612EWe
    public void A05(ServiceException serviceException) {
        if (this.f2753$t == 0) {
            GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment = (GmailAcquisitionBottomSheetDialogFragment) this.A00;
            int i = gmailAcquisitionBottomSheetDialogFragment.A00 - 1;
            gmailAcquisitionBottomSheetDialogFragment.A00 = i;
            if (i >= 0) {
                GmailAcquisitionBottomSheetDialogFragment.A0B((Contactpoint) this.A01, gmailAcquisitionBottomSheetDialogFragment, (Integer) this.A02, this.A03);
                return;
            } else {
                GmailAcquisitionBottomSheetDialogFragment.A0C(gmailAcquisitionBottomSheetDialogFragment, serviceException.errorCode == EnumC37701k2.CONNECTION_FAILURE ? 2132024957 : 2132024964);
                return;
            }
        }
        MWA mwa = (MWA) this.A00;
        NNb nNb = mwa.A07;
        AuthenticationParams authenticationParams = mwa.A08;
        nNb.A08((PaymentsFlowStep) this.A02, authenticationParams.A03, authenticationParams.A04, serviceException);
        MR5 mr5 = ((C48376N0u) mwa.A0B.A02.get()).A02;
        C48c c48cEdit = mr5.A00.edit();
        c48cEdit.Co4(C18N.A0S(mr5.A01, "nonce_key/"));
        c48cEdit.commit();
        mwa.A0A.A00((FbUserSession) this.A01, false);
        Preconditions.checkNotNull(mwa.A09);
        mwa.A09.CHk();
    }
}
