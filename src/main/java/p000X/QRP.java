package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QRP {
    public byte[] A00;

    public static QRP A00(final byte[] data) {
        if (data == null) {
            throw AnonymousClass001.A0R("data must be non-null");
        }
        int length = data.length;
        QRP qrp = new QRP();
        byte[] bArr = new byte[length];
        qrp.A00 = bArr;
        System.arraycopy(data, 0, bArr, 0, length);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return qrp;
    }

    public byte[] A01() {
        byte[] bArr = this.A00;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public boolean equals(Object o) {
        if (o instanceof QRP) {
            return Arrays.equals(((QRP) o).A00, this.A00);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0k("Bytes(", AbstractC53617QTc.A00(this.A00), ")");
    }
}
