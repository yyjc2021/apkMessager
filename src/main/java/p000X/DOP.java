package p000X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class DOP implements InterfaceC44443Kwl {
    public final /* synthetic */ B4F A00;

    public DOP(B4F b4f) {
        this.A00 = b4f;
    }

    @Override // p000X.InterfaceC44443Kwl
    public void Byz(Rect rect, RectF rectF, C2D2 c2d2, int i) throws IOException {
        String str;
        B4F b4f = this.A00;
        if (b4f.A03 == null) {
            str = "cropResizeController";
        } else {
            FbUserSession fbUserSession = b4f.A01;
            if (fbUserSession != null) {
                File fileA00 = C27684Czt.A00(fbUserSession, c2d2);
                if (fileA00 != null) {
                    InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(b4f);
                    B50 b50 = new B50();
                    AbstractC22362AkN.A1A(b50, "from_gallery", true, C18N.A17("photo_uri", Uri.fromFile(fileA00)));
                    interfaceC875145mA0J.CqG(b50, B50.__redex_internal_original_name);
                    C273418w.A0C(((C27742D2d) b4f.A0A.getValue()).A00).markerPoint(744822533, "PHOTO_PREVIEWED");
                    return;
                }
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44443Kwl
    public void onDismiss() {
        Window window;
        B4F b4f = this.A00;
        C93814aK c93814aK = b4f.A02;
        if (c93814aK == null) {
            C24750yX.A0O("viewOrientationLockHelper");
            throw C0RU.createAndThrow();
        }
        c93814aK.A05(-1);
        FragmentActivity activity = b4f.getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.clearFlags(5381);
        window.setFlags(4352, 4352);
    }
}
