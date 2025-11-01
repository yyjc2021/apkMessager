package p000X;

import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* renamed from: X.Nyb, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49772Nyb implements OYB {
    public final /* synthetic */ QuicksilverWebviewService A00;

    public C49772Nyb(QuicksilverWebviewService quicksilverWebviewService) {
        this.A00 = quicksilverWebviewService;
    }

    @Override // p000X.OYB
    public void C7P() {
        this.A00.A09();
    }

    @Override // p000X.OYB
    public void CcL(String str, String str2) {
        NQ6 nq6 = this.A00.A0F;
        if (nq6 != null) {
            nq6.A0M = str;
            nq6.A0N = str2;
        }
    }

    @Override // p000X.OYB
    public void DIc(int i) {
        FbFragmentActivity fbFragmentActivity;
        WeakReference weakReference = QuicksilverWebviewService.A00(this.A00).A0E;
        if (weakReference == null || (fbFragmentActivity = (FbFragmentActivity) weakReference.get()) == null) {
            return;
        }
        fbFragmentActivity.setRequestedOrientation(11);
    }

    @Override // p000X.OYB
    public void onPermissionsGranted() throws JSONException {
        NQ6 nq6 = this.A00.A0F;
        if (nq6 != null) {
            nq6.A0D.A0P = true;
            NQ6.A03(nq6);
        }
    }
}
