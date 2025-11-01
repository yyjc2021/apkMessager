package p000X;

import java.security.Provider;
import javax.crypto.Cipher;

/* loaded from: classes9.dex */
public final class O5N implements InterfaceC50488OVa {
    @Override // p000X.InterfaceC50488OVa
    public /* bridge */ /* synthetic */ Object Atp(String algorithm, Provider provider) {
        return provider == null ? Cipher.getInstance(algorithm) : Cipher.getInstance(algorithm, provider);
    }
}
