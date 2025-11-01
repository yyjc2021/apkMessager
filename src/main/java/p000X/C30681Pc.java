package p000X;

import com.facebook.cipher.jni.CipherHybrid;
import com.facebook.cipher.jni.DecryptHybrid;
import com.facebook.cipher.jni.EncryptHybrid;
import com.facebook.crypto.keychain.KeyChain;
import java.util.Arrays;

/* renamed from: X.1Pc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30681Pc {
    public final C30691Pd A00;
    public final C1NW A01;
    public final C30711Pf A02;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Pf] */
    public C30681Pc(final KeyChain keyChain, final C1NW c1nw, Integer num) {
        this.A00 = new C30691Pd(keyChain, c1nw, num);
        this.A02 = new Object(keyChain, c1nw) { // from class: X.1Pf
            public final KeyChain A00;
            public final C1NW A01;

            {
                this.A01 = c1nw;
                this.A00 = new C30701Pe(keyChain, null);
            }
        };
        this.A01 = c1nw;
    }

    public byte[] A00(C1O7 c1o7, byte[] bArr) throws C38O, C79173m6 {
        C30691Pd c30691Pd = this.A00;
        c30691Pd.A01.A03();
        int length = bArr.length;
        int i = length - 30;
        byte[] bArr2 = new byte[i];
        CipherHybrid cipherHybrid = new CipherHybrid((byte) 2, c30691Pd.A00);
        byte[] bArr3 = c1o7.A00;
        DecryptHybrid decryptHybridCreateDecrypt = cipherHybrid.createDecrypt(bArr3, 0, bArr3.length);
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 14);
        decryptHybridCreateDecrypt.start(bArrCopyOfRange);
        int length2 = bArrCopyOfRange.length;
        decryptHybridCreateDecrypt.read(bArr, length2, bArr2, 0, i);
        if (decryptHybridCreateDecrypt.end(Arrays.copyOfRange(bArr, length2 + i, length))) {
            return bArr2;
        }
        throw new C38O();
    }

    public byte[] A01(C1O7 c1o7, byte[] bArr) throws C79173m6 {
        C30691Pd c30691Pd = this.A00;
        c30691Pd.A01.A03();
        int length = bArr.length;
        int i = length + 30;
        byte[] bArr2 = new byte[i];
        CipherHybrid cipherHybrid = new CipherHybrid((byte) 2, c30691Pd.A00);
        byte[] bArr3 = c1o7.A00;
        EncryptHybrid encryptHybridCreateEncrypt = cipherHybrid.createEncrypt(bArr3, 0, bArr3.length);
        byte[] bArrStart = encryptHybridCreateEncrypt.start();
        int length2 = bArrStart.length;
        System.arraycopy(bArrStart, 0, bArr2, 0, length2);
        encryptHybridCreateEncrypt.write(bArr, 0, bArr2, length2, length);
        byte[] bArrEnd = encryptHybridCreateEncrypt.end();
        int length3 = bArrEnd.length;
        System.arraycopy(bArrEnd, 0, bArr2, i - length3, length3);
        return bArr2;
    }
}
