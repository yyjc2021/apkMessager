package p000X;

import java.security.Provider;
import javax.crypto.Mac;

/* loaded from: classes9.dex */
public final class O5R implements InterfaceC50488OVa {
    @Override // p000X.InterfaceC50488OVa
    public /* bridge */ /* synthetic */ Object Atp(String algorithm, Provider provider) {
        return provider == null ? Mac.getInstance(algorithm) : Mac.getInstance(algorithm, provider);
    }
}
