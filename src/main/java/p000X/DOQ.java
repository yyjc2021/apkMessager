package p000X;

import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.Community;
import java.io.File;
import java.io.IOException;

/* loaded from: classes6.dex */
public final class DOQ implements InterfaceC44443Kwl {
    public final /* synthetic */ B4I A00;

    public DOQ(B4I b4i) {
        this.A00 = b4i;
    }

    @Override // p000X.InterfaceC44443Kwl
    public void Byz(Rect rect, RectF rectF, C2D2 c2d2, int i) throws IOException {
        String str;
        B4I b4i = this.A00;
        b4i.A09 = true;
        FbUserSession fbUserSessionA0L = C18P.A0L(b4i);
        if (b4i.A03 == null) {
            str = "cropResizeController";
        } else {
            File fileA00 = C27684Czt.A00(fbUserSessionA0L, c2d2);
            if (fileA00 == null) {
                return;
            }
            InterfaceC875145m interfaceC875145mA0J = AbstractC22356AkH.A0J(b4i);
            boolean z = b4i.A08;
            Community community = b4i.A06;
            if (community != null) {
                C23347B4s c23347B4s = new C23347B4s();
                c23347B4s.A05 = z;
                AbstractC22362AkN.A1B(c23347B4s, "community", community, C18N.A17("photo_uri", Uri.fromFile(fileA00)), AbstractC22357AkI.A13("from_gallery", true));
                interfaceC875145mA0J.CqG(c23347B4s, C23347B4s.__redex_internal_original_name);
                return;
            }
            str = "community";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC44443Kwl
    public void onDismiss() {
        String str;
        Window window;
        B4I b4i = this.A00;
        C93814aK c93814aK = b4i.A02;
        if (c93814aK == null) {
            str = "viewOrientationLockHelper";
        } else {
            c93814aK.A05(-1);
            FragmentActivity activity = b4i.getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                window.clearFlags(5381);
                window.setFlags(4352, 4352);
            }
            D4P d4p = b4i.A05;
            if (d4p != null) {
                Community community = b4i.A06;
                if (community != null) {
                    long jA0B = AbstractC22357AkI.A0B(community);
                    Community community2 = b4i.A06;
                    if (community2 != null) {
                        D4P.A00(d4p, null, null, b4i.A09 ? 13 : 14, AbstractC165627oS.A00(b4i.A08 ? 1 : 0), jA0B, AbstractC22358AkJ.A09(community2), AbstractC22362AkN.A05(b4i.A0D));
                        return;
                    }
                }
                C24750yX.A0O("community");
                throw C0RU.createAndThrow();
            }
            str = "communityProfileLogger";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
