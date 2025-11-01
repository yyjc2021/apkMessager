package p000X;

import android.content.Context;
import com.facebook.messaging.browser.MessengerBrowserLiteCallbackService;
import com.facebook.messaging.business.bmcconsiderationgrowth.sellerprofile.plugins.inproductcontrolrows.MessengerThreadSettingsInProductControlRows;
import com.facebook.payments.p2m.asynccontroller.AsyncControllerFragmentActivity;

/* renamed from: X.O5d */
/* loaded from: classes9.dex */
public final class C49944O5d implements OXG {

    /* renamed from: $t */
    public final int f3012$t;
    public final Object A00;

    public C49944O5d(Object obj, int i) {
        this.f3012$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.OXG
    public void onFailure(Throwable th) {
        MessengerBrowserLiteCallbackService.P2MTransparentActivity p2MTransparentActivity;
        String localizedMessage;
        switch (this.f3012$t) {
            case 0:
                MessengerBrowserLiteCallbackService.P2MTransparentActivity p2MTransparentActivity2 = (MessengerBrowserLiteCallbackService.P2MTransparentActivity) this.A00;
                p2MTransparentActivity2.A00 = true;
                p2MTransparentActivity = p2MTransparentActivity2;
                break;
            case 1:
                MessengerThreadSettingsInProductControlRows.A01((Context) this.A00);
                return;
            case 2:
                AsyncControllerFragmentActivity asyncControllerFragmentActivity = (AsyncControllerFragmentActivity) this.A00;
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = asyncControllerFragmentActivity.A00;
                if (dialogInterfaceC37358Hog != null) {
                    dialogInterfaceC37358Hog.dismiss();
                }
                asyncControllerFragmentActivity.A00 = null;
                p2MTransparentActivity = asyncControllerFragmentActivity;
                break;
            default:
                AbstractC46991MZm abstractC46991MZm = (AbstractC46991MZm) this.A00;
                if (th == null || (localizedMessage = th.getLocalizedMessage()) == null) {
                    localizedMessage = "async controller launch failed";
                }
                abstractC46991MZm.A05(localizedMessage);
                abstractC46991MZm.A02();
                return;
        }
        p2MTransparentActivity.finish();
    }

    @Override // p000X.OXG
    public void onSuccess() {
        switch (this.f3012$t) {
            case 0:
                ((MessengerBrowserLiteCallbackService.P2MTransparentActivity) this.A00).A00 = true;
                break;
            case 1:
                MessengerThreadSettingsInProductControlRows.A01((Context) this.A00);
                break;
            case 2:
                AsyncControllerFragmentActivity asyncControllerFragmentActivity = (AsyncControllerFragmentActivity) this.A00;
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = asyncControllerFragmentActivity.A00;
                if (dialogInterfaceC37358Hog != null) {
                    dialogInterfaceC37358Hog.dismiss();
                }
                asyncControllerFragmentActivity.A00 = null;
                break;
            default:
                AbstractC46991MZm abstractC46991MZm = (AbstractC46991MZm) this.A00;
                abstractC46991MZm.A03();
                abstractC46991MZm.A02();
                break;
        }
    }
}
