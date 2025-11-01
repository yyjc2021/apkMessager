package p000X;

import java.nio.ByteBuffer;
import java.util.HashMap;

/* renamed from: X.2dS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C55212dS {
    public final InterfaceC88724Bp A00;
    public final C55222dT A01;
    public final HashMap A02;

    public C55212dS(String str, ByteBuffer byteBuffer) {
        C24750yX.A0G(str, 2);
        this.A01 = C55222dT.A00(byteBuffer);
        this.A00 = AbstractC55232dU.A00(str);
        this.A02 = new HashMap();
        C55222dT c55222dT = this.A01;
        int iA08 = c55222dT.A08(24);
        int iA0A = iA08 != 0 ? c55222dT.A0A(iA08) : 0;
        int iA082 = c55222dT.A08(26);
        int iA0A2 = iA082 != 0 ? c55222dT.A0A(iA082) : 0;
        if (iA0A != iA0A2) {
            throw AnonymousClass001.A0T(AbstractC10760Rg.A0q("Error loading flatbuffer language pack. The sizes of resource ids (", ") and resource values (", ") do not match.", iA0A, iA0A2));
        }
        if (iA0A > 0) {
            int i = iA0A - 1;
            int iA083 = c55222dT.A08(24);
            if (iA083 != 0) {
                c55222dT.A0B(c55222dT.A09(iA083) + (i * 4));
            }
            c55222dT.A0C(i);
        }
    }
}
