package p000X;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class MZA {
    public byte[] A00;

    public final MZA A00(byte[] bArr) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException, IOException {
        C24750yX.A0G(bArr, 0);
        byte[] bArr2 = this.A00;
        byte[] bArr3 = new byte[32];
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(bArr3, "HmacSHA256"));
            byte[] bArrDoFinal = mac.doFinal(bArr2);
            C24750yX.A0C(bArrDoFinal);
            int i = 64;
            try {
                int iCeil = (int) Math.ceil(64.0d / 32.0d);
                byte[] bArrDoFinal2 = new byte[0];
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                for (int i2 = 1; i2 < iCeil + 1; i2++) {
                    Mac mac2 = Mac.getInstance("HmacSHA256");
                    mac2.init(new SecretKeySpec(bArrDoFinal, "HmacSHA256"));
                    mac2.update(bArrDoFinal2);
                    mac2.update(bArr);
                    mac2.update((byte) i2);
                    bArrDoFinal2 = mac2.doFinal();
                    int iMin = Math.min(i, bArrDoFinal2.length);
                    byteArrayOutputStream.write(bArrDoFinal2, 0, iMin);
                    i -= iMin;
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                C24750yX.A0C(byteArray);
                MZA mza = new MZA();
                mza.A00 = byteArray;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return mza;
            } catch (InvalidKeyException | NoSuchAlgorithmException e) {
                throw AnonymousClass001.A0J(e);
            }
        } catch (InvalidKeyException | NoSuchAlgorithmException e2) {
            throw AnonymousClass001.A0J(e2);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MZA) {
            return Arrays.equals(this.A00, ((MZA) obj).A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }
}
