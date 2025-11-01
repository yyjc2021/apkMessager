package p000X;

import com.facebook.crypto.keychain.KeyChain;
import java.security.SecureRandom;

/* renamed from: X.7c4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7c4 implements KeyChain {
    public SecureRandom A00;
    public byte[] A01;

    @Override // com.facebook.crypto.keychain.KeyChain
    public byte[] getCipherKey() {
        return this.A01;
    }

    @Override // com.facebook.crypto.keychain.KeyChain
    public byte[] getMacKey() {
        throw AnonymousClass001.A0p();
    }

    @Override // com.facebook.crypto.keychain.KeyChain
    public byte[] getNewIV() {
        byte[] bArr = new byte[12];
        this.A00.nextBytes(bArr);
        return bArr;
    }
}
