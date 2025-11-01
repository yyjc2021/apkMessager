package p000X;

import java.security.KeyPairGenerator;
import java.security.Provider;

/* loaded from: classes9.dex */
public final class O5Q implements InterfaceC50488OVa {
    @Override // p000X.InterfaceC50488OVa
    public /* bridge */ /* synthetic */ Object Atp(String algorithm, Provider provider) {
        return provider == null ? KeyPairGenerator.getInstance(algorithm) : KeyPairGenerator.getInstance(algorithm, provider);
    }
}
