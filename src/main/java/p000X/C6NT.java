package p000X;

import java.util.Arrays;

/* renamed from: X.6NT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6NT {
    public int A00;
    public final int A01;
    public final InterfaceC132646Lr[] A02;

    public C6NT(InterfaceC132646Lr... interfaceC132646LrArr) {
        this.A02 = interfaceC132646LrArr;
        this.A01 = interfaceC132646LrArr.length;
    }

    public InterfaceC132646Lr[] A00() {
        return (InterfaceC132646Lr[]) this.A02.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.A02, ((C6NT) obj).A02);
    }

    public int hashCode() {
        int i = this.A00;
        if (i != 0) {
            return i;
        }
        int iHashCode = 527 + Arrays.hashCode(this.A02);
        this.A00 = iHashCode;
        return iHashCode;
    }
}
