package p000X;

import android.view.View;
import com.facebook.messaging.encryptedbackups.networkverification.qrcode.displayqrcode.p044ui.NetworkVerificationDisplayQrCodeFragment;

/* renamed from: X.DKp */
/* loaded from: classes6.dex */
public final class C28070DKp implements InterfaceC44268Ktp {
    public final /* synthetic */ View A00;
    public final /* synthetic */ NetworkVerificationDisplayQrCodeFragment A01;

    public C28070DKp(View view, NetworkVerificationDisplayQrCodeFragment networkVerificationDisplayQrCodeFragment) {
        this.A01 = networkVerificationDisplayQrCodeFragment;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC44268Ktp
    public void CRn() {
        NetworkVerificationDisplayQrCodeFragment networkVerificationDisplayQrCodeFragment = this.A01;
        C93834aM c93834aM = networkVerificationDisplayQrCodeFragment.A00;
        if (c93834aM == null) {
            C24750yX.A0O("snackbar");
            throw C0RU.createAndThrow();
        }
        AbstractC22359AkK.A17(networkVerificationDisplayQrCodeFragment.requireContext(), this.A00, networkVerificationDisplayQrCodeFragment.A1f(), c93834aM, 2132029035);
    }
}
