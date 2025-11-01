package p000X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.2dT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55222dT extends ECQ {
    public int A00;
    public int A01;
    public int A02;

    public static C55222dT A00(ByteBuffer byteBuffer) {
        C55222dT c55222dT = new C55222dT();
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        ((ECQ) c55222dT).A00 = byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position();
        ((ECQ) c55222dT).A01 = byteBuffer;
        int iA08 = c55222dT.A08(8) + ((ECQ) c55222dT).A00;
        c55222dT.A02 = iA08 + ((ECQ) c55222dT).A01.getInt(iA08);
        int iA082 = c55222dT.A08(14) + ((ECQ) c55222dT).A00;
        c55222dT.A00 = iA082 + ((ECQ) c55222dT).A01.getInt(iA082);
        int iA083 = c55222dT.A08(20) + ((ECQ) c55222dT).A00;
        c55222dT.A01 = iA083 + ((ECQ) c55222dT).A01.getInt(iA083);
        return c55222dT;
    }

    public C679637x A0C(int i) {
        C679637x c679637x = new C679637x();
        int iA08 = A08(26);
        if (iA08 == 0) {
            return null;
        }
        int iA09 = A09(iA08) + (i * 4);
        int i2 = iA09 + super.A01.getInt(iA09);
        ByteBuffer byteBuffer = super.A01;
        c679637x.A00 = i2;
        c679637x.A01 = byteBuffer;
        return c679637x;
    }
}
