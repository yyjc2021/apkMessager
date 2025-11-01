package p000X;

import com.facebook.smartcapture.view.IdCaptureActivity;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.NoSuchPaddingException;

/* loaded from: classes10.dex */
public final class RNR implements Runnable {
    public static final String __redex_internal_original_name = "IdCaptureActivity$onCreate$2";
    public final /* synthetic */ IdCaptureActivity A00;

    public RNR(IdCaptureActivity idCaptureActivity) {
        this.A00 = idCaptureActivity;
    }

    @Override // java.lang.Runnable
    public final void run() throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        R8C r8c = this.A00.A03;
        if (r8c == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        r8c.A05();
    }
}
