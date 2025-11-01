package p000X;

import com.facebook.messaging.accountpassword.AccountPasswordSetupActivity;

/* loaded from: classes7.dex */
public final class H9R implements Runnable {
    public static final String __redex_internal_original_name = "AccountPasswordSetupActivity$1$1";
    public final /* synthetic */ C33702Fu6 A00;

    public H9R(C33702Fu6 c33702Fu6) {
        this.A00 = c33702Fu6;
    }

    @Override // java.lang.Runnable
    public void run() {
        AccountPasswordSetupActivity accountPasswordSetupActivity = this.A00.A00;
        if (accountPasswordSetupActivity.isFinishing()) {
            return;
        }
        AbstractC165617oR.A1T((C133746Pz) C28231Dh.A01(accountPasswordSetupActivity, 49494), 2132023194);
        accountPasswordSetupActivity.finish();
    }
}
