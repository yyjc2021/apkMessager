package p000X;

import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;

/* renamed from: X.9iC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC201979iC {
    public static ImmutableList A00(InterfaceC21935Acu interfaceC21935Acu, C198069Xa c198069Xa) {
        ImmutableList.Builder builder = ImmutableList.builder();
        int iA08 = c198069Xa.A08(14);
        if (iA08 != 0) {
            int iA0A = c198069Xa.A0A(iA08);
            for (int i = 0; i < iA0A; i++) {
                C198079Xb c198079Xb = new C198079Xb();
                int iA082 = c198069Xa.A08(14);
                if (iA082 != 0) {
                    int iA01 = C18P.A01(c198069Xa, iA082, i);
                    ByteBuffer byteBuffer = c198069Xa.A01;
                    c198079Xb.A00 = iA01;
                    c198079Xb.A01 = byteBuffer;
                    C198089Xc c198089Xc = new C198089Xc();
                    int iA083 = c198079Xb.A08(6);
                    if (iA083 != 0) {
                        AbstractC165647oU.A1G(c198079Xb, c198089Xc, iA083);
                        C9Xh c9Xh = new C9Xh();
                        int iA06 = c198089Xc.A06();
                        if (iA06 != 0) {
                            AbstractC165647oU.A1G(c198089Xc, c9Xh, iA06);
                            builder.add(interfaceC21935Acu.AIK(c198079Xb, c198089Xc, c9Xh));
                        }
                    }
                }
            }
        }
        return builder.build();
    }
}
