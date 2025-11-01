package p000X;

import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;

/* renamed from: X.CvF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27446CvF {
    public final /* synthetic */ C25714C6l A00;

    public C27446CvF(C25714C6l c25714C6l) {
        this.A00 = c25714C6l;
    }

    public void A00() {
        C25714C6l c25714C6l = this.A00;
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData = c25714C6l.A03;
        if (encryptedBackupsSettingFragmentViewData == null) {
            AbstractC22352AkD.A11();
            throw C0RU.createAndThrow();
        }
        AbstractC22355AkG.A13(c25714C6l.requireContext(), encryptedBackupsSettingFragmentViewData.A01, (GTB) C273418w.A0D(encryptedBackupsSettingFragmentViewData.A0C), "https://www.facebook.com/help/messenger-app/440669631343608/?ref=learn_more");
    }
}
