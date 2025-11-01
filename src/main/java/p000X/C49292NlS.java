package p000X;

import com.facebook.crypto.keychain.KeyChain;
import java.util.Random;

/* renamed from: X.NlS, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49292NlS implements KeyChain {
    public C273418w A00;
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
        ((Random) C273418w.A0D(this.A00)).nextBytes(bArr);
        return bArr;
    }
}
