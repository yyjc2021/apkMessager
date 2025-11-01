package p000X;

import java.util.EnumMap;

/* renamed from: X.9hK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201519hK {
    public InterfaceC22033AeV A00;
    public InterfaceC21908AcS A01;
    public String A02;
    public EnumMap A03;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r1.equals(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201519hK)) {
                C201519hK c201519hK = (C201519hK) obj;
                if (C24750yX.areEqual(this.A02, c201519hK.A02)) {
                    InterfaceC21908AcS interfaceC21908AcS = this.A01;
                    InterfaceC21908AcS interfaceC21908AcS2 = c201519hK.A01;
                    if (interfaceC21908AcS == null) {
                        if (interfaceC21908AcS2 != null) {
                            return false;
                        }
                    }
                    InterfaceC22033AeV interfaceC22033AeV = this.A00;
                    InterfaceC22033AeV interfaceC22033AeV2 = c201519hK.A00;
                    if (interfaceC22033AeV != null) {
                        if (!interfaceC22033AeV.equals(interfaceC22033AeV2)) {
                            return false;
                        }
                    } else if (interfaceC22033AeV2 != null) {
                        return false;
                    }
                    EnumMap enumMap = this.A03;
                    EnumMap enumMap2 = c201519hK.A03;
                    if (enumMap != null) {
                        if (!enumMap.equals(enumMap2)) {
                            return false;
                        }
                    } else if (enumMap2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC165637oT.A08(this, this.A02, this.A01, this.A00, this.A03);
    }
}
