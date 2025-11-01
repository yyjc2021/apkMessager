package p000X;

import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes9.dex */
public final class OBY implements Runnable {
    public static final String __redex_internal_original_name = "PhotoCompressionOverlayController$maybeStart$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C117305fL A01;

    public OBY(FbUserSession fbUserSession, C117305fL c117305fL) {
        this.A01 = c117305fL;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C117305fL c117305fL = this.A01;
        c117305fL.A02(this.A00);
        C02M.A05("PhotoCompressionOverlayController.maybeStart", -1281351187);
        try {
            if (c117305fL.A06 && !c117305fL.A04 && c117305fL.A03) {
                c117305fL.A01();
            } else {
                TextView textView = c117305fL.A00;
                if (textView != null) {
                    textView.setVisibility(8);
                }
            }
            C02M.A00(2106936095);
        } catch (Throwable th) {
            C02M.A00(780418821);
            throw th;
        }
    }
}
