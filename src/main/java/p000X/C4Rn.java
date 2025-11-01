package p000X;

import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.4Rn, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4Rn extends AbstractC90344Jm {
    public static final C4Rn A00;
    public static final long serialVersionUID = 2;
    public byte[] _data;

    static {
        C4Rn c4Rn = new C4Rn();
        c4Rn._data = new byte[0];
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A00 = c4Rn;
    }

    @Override // p000X.AbstractC38141kx
    public EnumC56012eo A0I() {
        return EnumC56012eo.BINARY;
    }

    @Override // p000X.AbstractC38141kx
    public String A0L() {
        return C38291lC.A01.A06(this._data);
    }

    @Override // p000X.AbstractC38141kx
    public byte[] A0g() {
        return this._data;
    }

    @Override // p000X.AbstractC38141kx
    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj == null || !(obj instanceof C4Rn)) {
                return false;
            }
            byte[] bArr = ((C4Rn) obj)._data;
            byte[] bArr2 = this._data;
            if (bArr2 != bArr) {
                if (bArr2 == null || bArr == null) {
                    return false;
                }
                return Arrays.equals(bArr2, bArr);
            }
        }
        return true;
    }

    @Override // p000X.C45C
    public int hashCode() {
        byte[] bArr = this._data;
        if (bArr == null) {
            return -1;
        }
        return bArr.length;
    }
}
