package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.contactacquisition.GmailAcquisitionBottomSheetDialogFragment;
import com.google.common.base.Throwables;
import java.io.IOException;

@Deprecated
/* renamed from: X.EWe, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC30612EWe extends C45I {
    @Override // p000X.C45I
    public final void A03(Throwable th) {
        ServiceException serviceExceptionA00;
        if (th instanceof ServiceException) {
            serviceExceptionA00 = (ServiceException) th;
        } else {
            Throwable rootCause = Throwables.getRootCause(th);
            if (!(th instanceof IOException) && !(rootCause instanceof IOException)) {
                A06(th);
                return;
            }
            serviceExceptionA00 = ServiceException.A00(th);
        }
        A05(serviceExceptionA00);
    }

    public void A05(ServiceException serviceException) {
        EZ7 ez7 = (EZ7) this;
        GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment = ez7.A01;
        int i = gmailAcquisitionBottomSheetDialogFragment.A01 - 1;
        gmailAcquisitionBottomSheetDialogFragment.A01 = i;
        if (i < 0) {
            GmailAcquisitionBottomSheetDialogFragment.A0C(gmailAcquisitionBottomSheetDialogFragment, 2132024964);
        } else {
            GmailAcquisitionBottomSheetDialogFragment.A06(ez7.A00, gmailAcquisitionBottomSheetDialogFragment, ez7.A03);
        }
    }

    public void A06(Throwable th) {
        throw new RuntimeException(AbstractC93744aC.A0u("Non-service, Non-cancellation failure exception Passed to ", getClass()), th);
    }
}
