package p000X;

import android.accounts.Account;
import com.facebook.growth.model.Contactpoint;
import com.facebook.growth.model.ContactpointType;
import com.facebook.messaging.contactacquisition.GmailAcquisitionBottomSheetDialogFragment;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EZ7 extends AbstractC30612EWe {
    public final /* synthetic */ Account A00;
    public final /* synthetic */ GmailAcquisitionBottomSheetDialogFragment A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ String A03;

    public EZ7(Account account, GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment, Integer num, String str) {
        this.A01 = gmailAcquisitionBottomSheetDialogFragment;
        this.A03 = str;
        this.A00 = account;
        this.A02 = num;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        String str = (String) obj;
        if (AbstractC29281Ij.A0A(str)) {
            GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment = this.A01;
            int i = gmailAcquisitionBottomSheetDialogFragment.A01 - 1;
            gmailAcquisitionBottomSheetDialogFragment.A01 = i;
            if (i < 0) {
                GmailAcquisitionBottomSheetDialogFragment.A0C(gmailAcquisitionBottomSheetDialogFragment, 2132024964);
                return;
            } else {
                GmailAcquisitionBottomSheetDialogFragment.A06(this.A00, gmailAcquisitionBottomSheetDialogFragment, this.A03);
                return;
            }
        }
        GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment2 = this.A01;
        String str2 = this.A03;
        ContactpointType contactpointType = ContactpointType.EMAIL;
        Contactpoint contactpoint = new Contactpoint();
        contactpoint.normalized = str2;
        contactpoint.type = contactpointType;
        contactpoint.isoCountryCode = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GmailAcquisitionBottomSheetDialogFragment.A0B(contactpoint, gmailAcquisitionBottomSheetDialogFragment2, this.A02, str);
    }
}
