package p000X;

import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.crypto.Mac;

/* loaded from: classes9.dex */
public final class O5J implements OVY {
    public static final MF8 A04 = MF8.A01;
    public final String A00;
    public final Key A01;
    public final int A02;
    public final ThreadLocal A03;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public O5J(String algorithm, Key key) throws GeneralSecurityException {
        int i;
        C50290OKl c50290OKl = new C50290OKl(this);
        this.A03 = c50290OKl;
        if (!A04.A00()) {
            throw AbstractC44810L6p.A0w(AbstractC50862Ofx.A00(148));
        }
        this.A00 = algorithm;
        this.A01 = key;
        if (key.getEncoded().length < 16) {
            throw new InvalidAlgorithmParameterException("key size too small, need at least 16 bytes");
        }
        switch (algorithm.hashCode()) {
            case -1823053428:
                if (algorithm.equals("HMACSHA1")) {
                    i = 20;
                    break;
                }
                throw new NoSuchAlgorithmException(AbstractC10760Rg.A0Z("unknown Hmac algorithm: ", algorithm));
            case 392315023:
                if (algorithm.equals("HMACSHA224")) {
                    i = 28;
                    break;
                }
                throw new NoSuchAlgorithmException(AbstractC10760Rg.A0Z("unknown Hmac algorithm: ", algorithm));
            case 392315118:
                if (algorithm.equals("HMACSHA256")) {
                    i = 32;
                    break;
                }
                throw new NoSuchAlgorithmException(AbstractC10760Rg.A0Z("unknown Hmac algorithm: ", algorithm));
            case 392316170:
                if (algorithm.equals("HMACSHA384")) {
                    i = 48;
                    break;
                }
                throw new NoSuchAlgorithmException(AbstractC10760Rg.A0Z("unknown Hmac algorithm: ", algorithm));
            case 392317873:
                if (algorithm.equals("HMACSHA512")) {
                    i = 64;
                    break;
                }
                throw new NoSuchAlgorithmException(AbstractC10760Rg.A0Z("unknown Hmac algorithm: ", algorithm));
            default:
                throw new NoSuchAlgorithmException(AbstractC10760Rg.A0Z("unknown Hmac algorithm: ", algorithm));
        }
        this.A02 = i;
        c50290OKl.get();
    }

    @Override // p000X.OVY
    public byte[] AHJ(byte[] data, int outputLength) throws IllegalStateException, InvalidAlgorithmParameterException {
        if (outputLength > this.A02) {
            throw new InvalidAlgorithmParameterException("tag size too big");
        }
        ThreadLocal threadLocal = this.A03;
        ((Mac) threadLocal.get()).update(data);
        return Arrays.copyOf(((Mac) threadLocal.get()).doFinal(), outputLength);
    }
}
