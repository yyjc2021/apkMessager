package p000X;

import java.util.Arrays;

/* loaded from: classes11.dex */
public final class TGZ {
    public final TGQ A00;
    public final byte[] A01;

    public TGZ(TGQ tgq, byte[] bArr) {
        if (bArr == null) {
            throw AnonymousClass001.A0R("bytes is null");
        }
        this.A00 = tgq;
        this.A01 = bArr;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TGZ)) {
            return false;
        }
        TGZ tgz = (TGZ) obj;
        if (this.A00.equals(tgz.A00)) {
            return Arrays.equals(this.A01, tgz.A01);
        }
        return false;
    }

    public int hashCode() {
        return ((this.A00.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EncodedPayload{encoding=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(", bytes=[...]}", sbA0k);
    }
}
