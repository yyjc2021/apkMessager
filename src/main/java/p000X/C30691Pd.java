package p000X;

import com.facebook.cipher.jni.CipherHybrid;
import com.facebook.cipher.jni.DecryptHybrid;
import com.facebook.crypto.keychain.KeyChain;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: X.1Pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C30691Pd {
    public final KeyChain A00;
    public final C1NW A01;

    public C30691Pd(KeyChain keyChain, C1NW c1nw, Integer num) {
        this.A01 = c1nw;
        this.A00 = new C30701Pe(keyChain, num);
    }

    public C46544MEr A00(C1O7 c1o7, InputStream inputStream) throws IOException, C79173m6 {
        this.A01.A03();
        CipherHybrid cipherHybrid = new CipherHybrid((byte) 2, this.A00);
        byte[] bArr = c1o7.A00;
        DecryptHybrid decryptHybridCreateDecrypt = cipherHybrid.createDecrypt(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[14];
        new DataInputStream(inputStream).readFully(bArr2);
        decryptHybridCreateDecrypt.start(bArr2);
        return new C46544MEr(decryptHybridCreateDecrypt, inputStream);
    }
}
