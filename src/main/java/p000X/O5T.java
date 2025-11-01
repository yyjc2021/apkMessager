package p000X;

import java.security.Provider;
import java.security.Signature;

/* loaded from: classes9.dex */
public final class O5T implements InterfaceC50488OVa {
    @Override // p000X.InterfaceC50488OVa
    public /* bridge */ /* synthetic */ Object Atp(String algorithm, Provider provider) {
        return provider == null ? Signature.getInstance(algorithm) : Signature.getInstance(algorithm, provider);
    }
}
