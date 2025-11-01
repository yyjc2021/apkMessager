package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H1p, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35773H1p implements InterfaceC36431HSl, Serializable, Cloneable {
    public byte[] payload;
    public Long requestId;
    public static final C58942lE A01 = ECF.A0z("requestId", (byte) 10, 1);
    public static final C58942lE A00 = ECK.A11("payload", HIL.A00(53), (byte) 11);

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.requestId == null) {
            throw FEj.A01(this, "Required field 'requestId' was not present! Struct: ");
        }
        abstractC30253EFc.A0r();
        if (this.requestId != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.requestId);
        }
        if (this.payload != null) {
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A15(this.payload);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35773H1p) {
                    C35773H1p c35773H1p = (C35773H1p) obj;
                    Long l = this.requestId;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35773H1p.requestId;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        byte[] bArr = this.payload;
                        boolean zA1S2 = AnonymousClass001.A1S(bArr);
                        byte[] bArr2 = c35773H1p.payload;
                        if ((AnonymousClass001.A1S(bArr2) ^ zA1S2) || (zA1S2 && !Arrays.equals(bArr, bArr2))) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ECK.A05(this.requestId, this.payload);
    }

    public String toString() {
        return GTE.A00(this);
    }
}
