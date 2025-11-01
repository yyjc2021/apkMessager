package p000X;

import java.util.Arrays;

/* loaded from: classes10.dex */
public final class PcD extends AbstractC54207QyL {
    public byte[] A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                PcD pcD = (PcD) obj;
                if (!super.A00.equals(((AbstractC54207QyL) pcD).A00) || !Arrays.equals(this.A00, pcD.A00)) {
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
