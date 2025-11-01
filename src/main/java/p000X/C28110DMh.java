package p000X;

import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.fragment.EbOneTimeCodeWaitFragment;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;

/* renamed from: X.DMh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28110DMh implements EAA {
    public final /* synthetic */ EbOneTimeCodeWaitFragment A00;
    public final /* synthetic */ EbOneTimeCodeRestoreViewModel A01;

    public C28110DMh(EbOneTimeCodeWaitFragment ebOneTimeCodeWaitFragment, EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel) {
        this.A01 = ebOneTimeCodeRestoreViewModel;
        this.A00 = ebOneTimeCodeWaitFragment;
    }

    @Override // p000X.EAA
    public void Bs6() {
        this.A01.A04();
    }

    @Override // p000X.EAA
    public void BvA(AbstractC26031CPa abstractC26031CPa) {
        EbOneTimeCodeRestoreViewModel ebOneTimeCodeRestoreViewModel = this.A01;
        this.A00.requireContext();
        ebOneTimeCodeRestoreViewModel.A07(abstractC26031CPa);
    }

    @Override // p000X.EAA
    public void BvP() {
        this.A01.A05();
    }
}
