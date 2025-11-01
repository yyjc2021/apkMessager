package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.1GP */
/* loaded from: classes2.dex */
public final class C1GP extends AbstractC70163Jo {
    public static final Charset A05;
    public final int A00;
    public final ByteBuffer A01;
    public final int A02;
    public final String A03;
    public final Set A04;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        C24750yX.A0C(charsetForName);
        A05 = charsetForName;
    }

    public C1GP(ByteBuffer byteBuffer, String str) {
        this.A01 = byteBuffer;
        this.A03 = str;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        int i = byteBuffer.getInt(0);
        if (i != 1129534022) {
            throw new RuntimeException(AbstractC10760Rg.A0Z("Invalid FRSC format. Incorrect magic number: 0x", Integer.toHexString(i)));
        }
        int i2 = byteBuffer.getInt(4);
        this.A02 = i2;
        if (i2 < 0) {
            throw C18N.A0k();
        }
        int i3 = byteBuffer.getInt(8);
        this.A00 = i3;
        if (i3 < 12) {
            throw C18N.A0k();
        }
        this.A04 = new HashSet();
    }

    @Override // p000X.AbstractC70163Jo
    public String A03(int i, int i2) {
        boolean zAreEqual = C24750yX.areEqual(this.A03, Locale.ENGLISH.getLanguage());
        if (i == 2132020306 && zAreEqual) {
            return "%1$s is having trouble with Google Play services. Please try again.";
        }
        int i3 = i & 65535;
        int i4 = this.A02 - 1;
        int i5 = 0;
        while (i5 <= i4) {
            int i6 = (i5 + i4) >> 1;
            int i7 = (i6 * 6) + 12;
            ByteBuffer byteBuffer = this.A01;
            int i8 = byteBuffer.getShort(i7) & 65535;
            int i9 = byteBuffer.getShort(i7 + 2) & 65535;
            int i10 = byteBuffer.getShort(i7 + 4) & 65535;
            if (i3 >= i8 && i3 < i9 + i8) {
                int i11 = byteBuffer.getInt(this.A00 + (((i3 - i8) + i10) * 4));
                int i12 = byteBuffer.getShort(i11) & 65535;
                int i13 = i11 + 2;
                if (byteBuffer.hasArray()) {
                    byte[] bArrArray = byteBuffer.array();
                    C24750yX.A0C(bArrArray);
                    return new String(bArrArray, byteBuffer.arrayOffset() + i13, i12, A05);
                }
                byte[] bArr = new byte[i12];
                for (int i14 = 0; i14 < i12; i14++) {
                    bArr[i14] = byteBuffer.get(i13 + i14);
                }
                return new String(bArr, A05);
            }
            if (i3 < i8) {
                i4 = i6 - 1;
            } else {
                i5 = i6 + 1;
            }
        }
        if (!zAreEqual) {
            return null;
        }
        Set set = this.A04;
        Integer numValueOf = Integer.valueOf(i);
        if (set.contains(numValueOf)) {
            return null;
        }
        set.add(numValueOf);
        C18960nH.A0O("FrscLanguagePack", "FRSC English string not found for ID #0x%s", Integer.toHexString(i));
        return null;
    }
}
