package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.6KZ, reason: invalid class name */
/* loaded from: classes4.dex */
public interface C6KZ {
    public static final ByteBuffer A00 = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    C132246Kc AHR(C132246Kc c132246Kc);

    ByteBuffer B3i();

    boolean BV1();

    boolean BX2();

    void CkR();

    void CkS(ByteBuffer byteBuffer);

    void flush();

    void reset();
}
