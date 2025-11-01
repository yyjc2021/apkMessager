package p000X;

import java.util.Arrays;

/* renamed from: X.Otu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51473Otu extends AbstractC51147Okx {
    public byte[] A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C51473Otu c51473Otu = (C51473Otu) obj;
                if (!super.A00.equals(((AbstractC51147Okx) c51473Otu).A00) || !Arrays.equals(this.A00, c51473Otu.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A00, AnonymousClass001.A04(super.A00, 527));
    }
}
