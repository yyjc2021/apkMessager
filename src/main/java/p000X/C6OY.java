package p000X;

import java.util.Arrays;
import java.util.List;

/* renamed from: X.6OY, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6OY {
    public final long A00;
    public final InterfaceC164057lV[] A01;

    public C6OY(List list) {
        this((InterfaceC164057lV[]) list.toArray(new InterfaceC164057lV[0]));
    }

    public C6OY A00(InterfaceC164057lV... interfaceC164057lVArr) {
        int length = interfaceC164057lVArr.length;
        if (length == 0) {
            return this;
        }
        long j = this.A00;
        InterfaceC164057lV[] interfaceC164057lVArr2 = this.A01;
        int length2 = interfaceC164057lVArr2.length;
        Object[] objArrCopyOf = Arrays.copyOf(interfaceC164057lVArr2, length2 + length);
        System.arraycopy(interfaceC164057lVArr, 0, objArrCopyOf, length2, length);
        return new C6OY((InterfaceC164057lV[]) objArrCopyOf, j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C6OY c6oy = (C6OY) obj;
                if (!Arrays.equals(this.A01, c6oy.A01) || this.A00 != c6oy.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.A01) * 31) + C18O.A00(this.A00);
    }

    public String toString() {
        String string = Arrays.toString(this.A01);
        long j = this.A00;
        return AbstractC10760Rg.A0k("entries=", string, j == -9223372036854775807L ? "" : AbstractC10760Rg.A0W(", presentationTimeUs=", j));
    }

    public C6OY(InterfaceC164057lV... interfaceC164057lVArr) {
        this(interfaceC164057lVArr, -9223372036854775807L);
    }

    public C6OY(InterfaceC164057lV[] interfaceC164057lVArr, long j) {
        this.A00 = j;
        this.A01 = interfaceC164057lVArr;
    }
}
