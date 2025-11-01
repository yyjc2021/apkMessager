package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.2dV */
/* loaded from: classes2.dex */
public final class C55242dV extends AbstractC70163Jo {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final C55222dT A06;
    public final C55202dR A07;

    public C55242dV(C55202dR c55202dR, ByteBuffer byteBuffer) {
        C55222dT c55222dTA00 = C55222dT.A00(byteBuffer);
        this.A06 = c55222dTA00;
        int iA08 = c55222dTA00.A08(6);
        this.A04 = iA08 != 0 ? ((ECQ) c55222dTA00).A01.getInt(iA08 + ((ECQ) c55222dTA00).A00) : 0;
        int iA082 = c55222dTA00.A08(12);
        this.A00 = iA082 != 0 ? ((ECQ) c55222dTA00).A01.getInt(iA082 + ((ECQ) c55222dTA00).A00) : 0;
        int iA083 = c55222dTA00.A08(18);
        this.A02 = iA083 != 0 ? ((ECQ) c55222dTA00).A01.getInt(iA083 + ((ECQ) c55222dTA00).A00) : 0;
        int iA084 = c55222dTA00.A08(10);
        this.A05 = iA084 != 0 ? c55222dTA00.A0A(iA084) : 0;
        int iA085 = c55222dTA00.A08(16);
        this.A01 = iA085 != 0 ? c55222dTA00.A0A(iA085) : 0;
        int iA086 = c55222dTA00.A08(22);
        this.A03 = iA086 != 0 ? c55222dTA00.A0A(iA086) : 0;
        this.A07 = c55202dR;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x001e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String A00(C55392dk c55392dk, int i) {
        int i2;
        int iA08;
        if (i == 0) {
            i2 = 4;
        } else {
            if (i != 1) {
                if (i == 2) {
                    i2 = 6;
                }
                iA08 = c55392dk.A08(4);
                if (iA08 == 0) {
                    return null;
                }
                return c55392dk.A0B(iA08 + c55392dk.A00);
            }
            i2 = 8;
        }
        iA08 = c55392dk.A08(i2);
        if (iA08 == 0) {
            iA08 = c55392dk.A08(4);
            if (iA08 == 0) {
            }
        }
        return c55392dk.A0B(iA08 + c55392dk.A00);
    }
}
