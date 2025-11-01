package p000X;

import java.nio.ByteBuffer;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.JEg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40437JEg {
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A00(C42620KEp c42620KEp, L02 l02, Integer num, ByteBuffer byteBuffer, int i) {
        byte b = byteBuffer.get();
        boolean z = false;
        switch (b) {
            case 0:
                return Integer.valueOf(byteBuffer.getInt());
            case 1:
                return Float.valueOf(byteBuffer.getFloat());
            case 2:
                int i2 = byteBuffer.getInt();
                byte[] bArr = new byte[i2];
                byteBuffer.get(bArr, 0, i2);
                return new String(bArr, 0, i2, "UTF-8");
            case 3:
                int i3 = byteBuffer.getInt();
                byte[] bArr2 = new byte[i3];
                byteBuffer.get(bArr2, 0, i3);
                return c42620KEp.Ack(new String(bArr2, 0, i3, "UTF-8"));
            case 4:
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        int i4 = 35;
                        switch (l02.BGX()) {
                            case 50146:
                                if (i == 43 || i == 61 || i == 89 || i == 104 || i == 45 || i == 46 || i == 65 || i == 66 || i == 84 || i == 85) {
                                    num = C0RG.A01;
                                    C118825ig c118825ig = c42620KEp.A04;
                                    C41676Jlb c41676Jlb = new C41676Jlb();
                                    C36599HaA c36599HaA = new C36599HaA();
                                    InterfaceC44313KuY interfaceC44313KuY = c42620KEp.A03;
                                    C41623Jke c41623Jke = c42620KEp.A00;
                                    C42620KEp c42620KEp2 = new C42620KEp();
                                    c42620KEp2.A06 = C18N.A11();
                                    c42620KEp2.A05 = C18N.A11();
                                    c42620KEp2.A04 = c118825ig;
                                    c42620KEp2.A01 = c41676Jlb;
                                    c42620KEp2.A02 = c36599HaA;
                                    c42620KEp2.A03 = interfaceC44313KuY;
                                    c42620KEp2.A00 = c41623Jke;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c42620KEp.A02.A02(c36599HaA);
                                    c42620KEp = c42620KEp2;
                                    z = true;
                                    break;
                                }
                                break;
                            case 50194:
                                i4 = 38;
                            case 50147:
                            case 50186:
                                if (i == i4) {
                                }
                                break;
                        }
                    }
                } else {
                    num = AbstractC41992JtN.A00(l02.BGX(), i) ? C0RG.A00 : C0RG.A01;
                }
                int i5 = byteBuffer.getInt();
                ArrayList arrayListA0u = AnonymousClass001.A0u(i5);
                for (int i6 = 0; i6 < i5; i6++) {
                    arrayListA0u.add(A00(c42620KEp, l02, num, byteBuffer, i));
                }
                return z ? c42620KEp.A00(arrayListA0u) : arrayListA0u;
            case 5:
                char c = byteBuffer.getChar();
                int i7 = byteBuffer.getInt();
                C42731KJe c42731KJeA00 = AbstractC40440JEj.A00(c, i7);
                for (int i8 = 0; i8 < i7; i8++) {
                    char c2 = byteBuffer.getChar();
                    c42731KJeA00.put(c2, A00(c42620KEp, c42731KJeA00, num, byteBuffer, c2));
                }
                if (num != C0RG.A01) {
                    return c42731KJeA00;
                }
                AbstractC42003Jtb.A03(c42620KEp, c42731KJeA00);
                return c42731KJeA00;
            case 6:
                return Long.valueOf(byteBuffer.getLong());
            default:
                throw AnonymousClass001.A0P(String.format("Unknown type: %d", Byte.valueOf(b)));
        }
    }
}
