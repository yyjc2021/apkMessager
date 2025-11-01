package p000X;

import java.security.Provider;
import javax.crypto.KeyAgreement;

/* loaded from: classes9.dex */
public final class O5O implements InterfaceC50488OVa {
    @Override // p000X.InterfaceC50488OVa
    public /* bridge */ /* synthetic */ Object Atp(String algorithm, Provider provider) {
        return provider == null ? KeyAgreement.getInstance(algorithm) : KeyAgreement.getInstance(algorithm, provider);
    }
}
