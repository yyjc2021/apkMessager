package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class K4A implements InterfaceC56117RwH {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C41799Jnm A01;

    public K4A(FbUserSession fbUserSession, C41799Jnm c41799Jnm) {
        this.A01 = c41799Jnm;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC56117RwH
    public void Brx(Bitmap bitmap) throws IOException {
        if (bitmap != null) {
            int iMin = Math.min(bitmap.getWidth(), bitmap.getHeight());
            C41799Jnm c41799Jnm = this.A01;
            C2D2 c2d2A05 = ((C4KU) C273418w.A0D(c41799Jnm.A06)).A05(bitmap, (bitmap.getWidth() - iMin) / 2, (bitmap.getHeight() - iMin) / 2, iMin, iMin);
            C273418w.A0G(c41799Jnm.A07);
            File fileA00 = C27684Czt.A00(this.A00, c2d2A05);
            if (fileA00 == null) {
                BtV(null);
                return;
            }
            Function1 function1 = c41799Jnm.A03;
            if (function1 != null) {
                function1.invoke(fileA00);
            }
        }
    }

    @Override // p000X.InterfaceC55791Rph
    public void BtS() {
    }

    @Override // p000X.InterfaceC55791Rph
    public void BtV(Exception exc) {
        C18960nH.A0H("TakeProfilePictureCameraController", "failed to capture Photo", exc);
    }
}
