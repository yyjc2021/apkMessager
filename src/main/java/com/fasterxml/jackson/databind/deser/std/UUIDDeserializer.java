package com.fasterxml.jackson.databind.deser.std;

import com.facebook.common.dextricks.StringTreeSet;
import java.util.Arrays;
import java.util.UUID;
import p000X.AbstractC10760Rg;
import p000X.C0RU;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C91974Ri;

/* loaded from: classes3.dex */
public class UUIDDeserializer extends FromStringDeserializer {
    public static final int[] A00;
    public static final long serialVersionUID = 1;

    static {
        int[] iArr;
        int[] iArr2 = new int[StringTreeSet.OFFSET_BASE_ENCODING];
        A00 = iArr2;
        Arrays.fill(iArr2, -1);
        int i = 0;
        int i2 = 0;
        do {
            iArr = A00;
            iArr[i2 + 48] = i2;
            i2++;
        } while (i2 < 10);
        do {
            int i3 = i + 10;
            iArr[i + 97] = i3;
            iArr[i + 65] = i3;
            i++;
        } while (i < 6);
    }

    public UUIDDeserializer() {
        super(UUID.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int A00(C4MV c4mv, UUIDDeserializer uUIDDeserializer, String str, int i) throws C91974Ri {
        Class clsA0Y;
        Object[] objArr;
        char c;
        String hexString;
        char cCharAt = str.charAt(i);
        char cCharAt2 = str.charAt(i + 1);
        if (cCharAt > '\u007f') {
            clsA0Y = uUIDDeserializer.A0Y();
            objArr = new Object[2];
            objArr[0] = Character.valueOf(cCharAt);
            c = 1;
            hexString = Integer.toHexString(cCharAt);
        } else {
            if (cCharAt2 <= '\u007f') {
                int[] iArr = A00;
                int i2 = iArr[cCharAt2] | (iArr[cCharAt] << 4);
                if (i2 >= 0) {
                    return i2;
                }
            }
            if (A00[cCharAt] >= 0) {
                clsA0Y = uUIDDeserializer.A0Y();
                objArr = new Object[2];
                objArr[0] = Character.valueOf(cCharAt2);
                c = 1;
                hexString = Integer.toHexString(cCharAt2);
            }
        }
        objArr[c] = hexString;
        throw c4mv.A0Q(clsA0Y, str, String.format("Non-hex character '%c' (value 0x%s), not valid for UUID String", objArr));
    }

    public static long A02(byte[] bArr, int i) {
        int i2 = i + 4;
        return ((((bArr[i2 + 3] & 255) | (((bArr[i2] << 24) | ((bArr[i2 + 1] & 255) << 16)) | ((bArr[i2 + 2] & 255) << 8))) << 32) >>> 32) | (((bArr[i + 3] & 255) | (((bArr[i] << 24) | ((bArr[i + 1] & 255) << 16)) | ((bArr[i + 2] & 255) << 8))) << 32);
    }

    public static UUID A03(C4MV c4mv, UUIDDeserializer uUIDDeserializer, byte[] bArr) throws C91974Ri {
        int length = bArr.length;
        if (length == 16) {
            return new UUID(A02(bArr, 0), A02(bArr, 8));
        }
        throw new C91974Ri(c4mv.A00, uUIDDeserializer.A0Y(), bArr, AbstractC10760Rg.A0i("Can only construct UUIDs from byte[16]; got ", " bytes", length));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return new UUID(0L, 0L);
    }

    @Override // com.fasterxml.jackson.databind.deser.std.FromStringDeserializer
    public /* bridge */ /* synthetic */ Object A15(C4MV c4mv, Object obj) throws C4R4 {
        if (obj instanceof byte[]) {
            return A03(c4mv, this, (byte[]) obj);
        }
        super.A15(c4mv, obj);
        throw C0RU.createAndThrow();
    }
}
