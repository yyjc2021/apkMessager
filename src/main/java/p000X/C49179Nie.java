package p000X;

import android.graphics.Rect;
import android.os.Environment;
import com.facebook.avatar.autogen.flow.AESelfieCaptureConfig;
import com.facebook.avatar.autogen.presenter.AECapturePresenter$saveImage$1;
import java.io.File;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;

/* renamed from: X.Nie, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49179Nie implements InterfaceC55626Rlo {
    public final /* synthetic */ N3K A00;

    public C49179Nie(N3K n3k) {
        this.A00 = n3k;
    }

    @Override // p000X.InterfaceC55626Rlo
    public final void onPreviewFrame(C52720PsD c52720PsD) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, IOException, InvalidKeyException, InvalidAlgorithmParameterException {
        C24750yX.A0G(c52720PsD, 0);
        N3K n3k = this.A00;
        if (!n3k.A08) {
            InterfaceC55626Rlo interfaceC55626Rlo = n3k.A06;
            if (interfaceC55626Rlo != null) {
                interfaceC55626Rlo.onPreviewFrame(c52720PsD);
                return;
            }
            return;
        }
        C49176Nib c49176Nib = n3k.A05;
        if (c49176Nib == null || c49176Nib.A08) {
            return;
        }
        c49176Nib.A08 = true;
        N3K n3k2 = c49176Nib.A03;
        EnumC46597MHf enumC46597MHf = EnumC46597MHf.A03;
        C47889Mpz c47889Mpz = n3k2.A02;
        String str = enumC46597MHf.key;
        C24750yX.A0G(str, 0);
        Ma9.A00(c47889Mpz.A00, c47889Mpz.A01, str, 38);
        AESelfieCaptureConfig aESelfieCaptureConfig = c49176Nib.A01;
        if (aESelfieCaptureConfig != null && C18O.A1Y(aESelfieCaptureConfig.A03, true)) {
            File fileA0G = AnonymousClass001.A0G(aESelfieCaptureConfig.A05);
            File fileA0G2 = AnonymousClass001.A0G(AbstractC10760Rg.A0Z(Environment.getExternalStorageDirectory().getPath(), "/e2e/media/fineYoungGentleman.jpg"));
            if (fileA0G2.exists()) {
                fileA0G2.getCanonicalPath();
                fileA0G.getCanonicalPath();
                AbstractC265215m.A04(fileA0G2, fileA0G, false);
            } else {
                fileA0G2.getCanonicalPath();
            }
            n3k2.A01();
            return;
        }
        byte[] bArr = Q7U.A00(c52720PsD).A0A;
        if (bArr != null) {
            int i = c52720PsD.A03;
            int i2 = c52720PsD.A00;
            Rect rect = new Rect(0, 0, i, i2);
            int i3 = c52720PsD.A02;
            C4D0 c4d0 = c49176Nib.A05;
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            AbstractC42681u7.A02(null, C8RU.A01, new AECapturePresenter$saveImage$1(rect, c49176Nib, null, bArr, i, i2, i3), c4d0, 2);
        }
    }
}
