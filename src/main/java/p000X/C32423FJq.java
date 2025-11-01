package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.FJq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32423FJq extends ECQ {
    public static C32423FJq A00(ByteBuffer byteBuffer) {
        C32423FJq c32423FJq = new C32423FJq();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        c32423FJq.A00 = byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position();
        c32423FJq.A01 = byteBuffer;
        return c32423FJq;
    }

    public C32421FJo A0C() {
        C32421FJo c32421FJo = new C32421FJo();
        int iA06 = A06();
        if (iA06 == 0) {
            return null;
        }
        AbstractC165647oU.A1G(this, c32421FJo, iA06);
        return c32421FJo;
    }

    public C32408FJb A0D() {
        C32408FJb c32408FJb = new C32408FJb();
        int iA08 = A08(64);
        if (iA08 == 0) {
            return null;
        }
        AbstractC165647oU.A1G(this, c32408FJb, iA08);
        return c32408FJb;
    }

    public String A0E() {
        int iA05 = A05();
        if (iA05 != 0) {
            return C18O.A0i(this, iA05);
        }
        return null;
    }
}
