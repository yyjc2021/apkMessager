package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.widget.FrameLayout;
import com.facebook.avatar.autogen.flow.AESelfieCaptureConfig;
import java.net.URI;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Timer;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes9.dex */
public final class N3K {
    public Context A00;
    public FrameLayout A01;
    public C47889Mpz A02;
    public N7I A03;
    public AESelfieCaptureConfig A04;
    public C49176Nib A05;
    public InterfaceC55626Rlo A06;
    public R7L A07;
    public boolean A08;

    public static final Activity A00(Context context, N3K n3k) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context contextA0R = AbstractC36435HSq.A0R(context);
        C24750yX.A0C(contextA0R);
        return A00(contextA0R, n3k);
    }

    public void A01() throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        URI uri;
        HashMap mapA0w = AnonymousClass001.A0w();
        AESelfieCaptureConfig aESelfieCaptureConfig = this.A04;
        String str = aESelfieCaptureConfig.A05;
        if (str != null && (uri = AnonymousClass001.A0G(str).toURI()) != null) {
            String strA00 = C44899LBa.A00(new C48967NeE(uri), C44899LBa.A01);
            if (strA00 != null) {
                uri = new URI(strA00);
            }
            mapA0w.put("selfie_photo", C24750yX.A03(uri));
        }
        R7L r7l = this.A07;
        if (r7l != null) {
            r7l.pause();
        }
        new Timer("onSuccessTimer", false).schedule(new OLE(this, mapA0w), AbstractC22359AkK.A1Y(aESelfieCaptureConfig.A02) ? 0L : 800L);
    }

    public final void A02(Activity activity) {
        if (activity == null || activity.equals(this.A00)) {
            R7L r7l = this.A07;
            if (r7l != null) {
                r7l.pause();
            }
            Activity activityA00 = A00(this.A00, this);
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            C44832L7p.A01(activityA00, AbstractC42831uN.A02(AbstractC42631u1.A00), 40);
        }
    }

    public void A03(Integer num) {
        String str;
        C24750yX.A0G(num, 0);
        C47889Mpz c47889Mpz = this.A02;
        switch (num.intValue()) {
            case 0:
                str = "save_image_failed";
                break;
            case 1:
                str = "image_creation_failed";
                break;
            case 2:
                str = "library_load_failed";
                break;
            case 3:
                str = "model_fetch_failed";
                break;
            case 4:
                str = "model_fetch_timeout";
                break;
            default:
                str = "unsupported_preview_format";
                break;
        }
        Ma9.A00(c47889Mpz.A00, c47889Mpz.A01, str, 36);
    }
}
