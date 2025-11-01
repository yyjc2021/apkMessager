package p000X;

/* renamed from: X.2Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48752Db implements C4B3 {
    public static final int A00;
    public static final byte[] A01;
    public static final byte[] A02;

    static {
        byte[] bArrA01 = AbstractC48762Dc.A01("KEYF");
        A02 = bArrA01;
        A01 = AbstractC48762Dc.A01("KYF3");
        A00 = bArrA01.length;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    @Override // p000X.C4B3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2Da AOA(byte[] bArr, int i) {
        int length;
        byte[] bArr2 = A02;
        int length2 = bArr2.length;
        int length3 = bArr.length;
        if (length2 > length3) {
            byte[] bArr3 = A01;
            length = bArr3.length;
            if (length <= length3) {
            }
            return C2Da.A02;
        }
        for (int i2 = 0; i2 < length2; i2++) {
            if (bArr[i2 + 4] != bArr2[i2]) {
                byte[] bArr32 = A01;
                length = bArr32.length;
                if (length <= length3) {
                    for (int i3 = 0; i3 < length; i3++) {
                        if (bArr[i3 + 4] == bArr32[i3]) {
                        }
                    }
                }
                return C2Da.A02;
            }
        }
        return C2DZ.A00;
    }

    @Override // p000X.C4B3
    public int ArJ() {
        return A00;
    }
}
