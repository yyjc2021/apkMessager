package p000X;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Set;

/* renamed from: X.0ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22640ti implements C0UJ {
    public C0UJ A00;
    public C0UJ A01;

    @Override // p000X.C0UJ
    public boolean CpT(C0U3 c0u3) {
        C24750yX.A0G(c0u3, 0);
        return this.A00.CpT(c0u3);
    }

    @Override // p000X.C0UJ
    public boolean D0T(C11310Tu c11310Tu) {
        C24750yX.A0G(c11310Tu, 0);
        return this.A00.D0T(c11310Tu);
    }

    @Override // p000X.C0UJ
    public C11310Tu B88(C0U3 c0u3) {
        try {
            return this.A00.B88(c0u3);
        } catch (IOException | NoSuchAlgorithmException | InvalidKeySpecException unused) {
            return this.A01.B88(c0u3);
        }
    }

    @Override // p000X.C0UJ
    public Set Bdn() {
        return this.A00.Bdn();
    }

    @Override // p000X.C0UJ
    public void D0Y(long j) {
        this.A00.D0Y(j);
    }
}
