package p000X;

import android.net.Uri;
import com.facebook.common.dextricks.Constants;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.io.File;
import java.io.FileInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* renamed from: X.5fR */
/* loaded from: classes4.dex */
public final class C117365fR {
    public final C4IN A02;
    public final C0M4 A01 = new C271818c(16424);
    public final C0M4 A00 = new C271818c(131281);

    public C117365fR() {
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A04(2073600000L, TimeUnit.MILLISECONDS);
        this.A02 = c31701Wa.A01(new C3Jf() { // from class: X.5fS
            @Override // p000X.C3Jf
            public /* bridge */ /* synthetic */ Object A01(Object obj) throws NoSuchAlgorithmException, InvalidKeyException {
                File fileA03;
                String lowerCase;
                AbstractC93764aE.A0i();
                C117365fR c117365fR = this.A00;
                Uri uri = ((GLD) obj).A06;
                synchronized (c117365fR) {
                    fileA03 = ((L9O) c117365fR.A00.get()).A03(uri);
                }
                if (fileA03 == null) {
                    C18960nH.A0C(C117365fR.class, "Couldn't resolve backing file for media resource: %s", uri);
                    return "";
                }
                String strBGE = ((MobileConfigUnsafeContext) C1CO.A08()).BGE(36873398042755124L, C18M.A00(723));
                try {
                    Mac mac = Mac.getInstance("HmacSHA256");
                    mac.init(new SecretKeySpec(strBGE.getBytes(), "HmacSHA256"));
                    long length = fileA03.length();
                    boolean z = true;
                    long j = 0;
                    C101564oY c101564oY = new C101564oY(fileA03);
                    C101574oZ c101574oZ = new C101574oZ(C101574oZ.A03);
                    try {
                        FileInputStream fileInputStream = new FileInputStream(c101564oY.A00);
                        c101574oZ.A00(fileInputStream);
                        byte[] bArr = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
                        while (true) {
                            int i = fileInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            int i2 = 0;
                            while (true) {
                                boolean z2 = true;
                                if (!z || i2 >= i) {
                                    break;
                                }
                                if (bArr[i2] != 0) {
                                    z2 = false;
                                }
                                z = z2;
                                i2++;
                            }
                            j += i;
                            mac.update(bArr, 0, i);
                        }
                        if (z || j != length) {
                            C18960nH.A0C(C117365fR.class, "Read bytes failed. IsAllBytesZero: %b, TotalBytesRead: %d, FileSize: %d", Boolean.valueOf(z), Long.valueOf(j), Long.valueOf(length));
                            lowerCase = "";
                        } else {
                            lowerCase = C0DH.A00(mac.doFinal(), false).toLowerCase(Locale.US);
                        }
                        return lowerCase == null ? "" : lowerCase;
                    } finally {
                    }
                } catch (Exception e) {
                    C18960nH.A09(C117365fR.class, "Couldn't generate sha256 hash of file: %s with salt: %s", e, uri, strBGE);
                    return "";
                }
            }
        });
    }

    public static String A00(C117365fR c117365fR, GLD gld) {
        C18O.A12(c117365fR.A01);
        try {
            String str = (String) c117365fR.A02.get(gld);
            return str != null ? str : "";
        } catch (Exception e) {
            C18960nH.A09(C117365fR.class, "Couldn't get sha256 hash for media resource: %s", e, gld.A06);
            return "";
        }
    }

    public String A01(MediaResource mediaResource) {
        return (String) this.A02.AsH(GLD.A00(mediaResource));
    }
}
