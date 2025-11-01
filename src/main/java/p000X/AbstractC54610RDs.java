package p000X;

import java.io.IOException;

/* renamed from: X.RDs, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC54610RDs implements InterfaceC56188Rxm {
    public int zza = 0;

    public final byte[] A0H() {
        try {
            int iDOF = DOF();
            byte[] bArr = new byte[iDOF];
            C51904PMl c51904PMlA05 = C51904PMl.A05(bArr, iDOF);
            DOC(c51904PMlA05);
            c51904PMlA05.A0A();
            return bArr;
        } catch (IOException e) {
            throw C18N.A0r(AbstractC10760Rg.A0k("Serializing ", AnonymousClass001.A0Y(this), " to a byte array threw an IOException (should never happen)."), e);
        }
    }

    public abstract int A0I(InterfaceC55988Rtp interfaceC55988Rtp);
}
