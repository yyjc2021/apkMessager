package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.nio.ByteBuffer;

/* loaded from: classes7.dex */
public final class GFB {
    public static final long A00(FbUserSession fbUserSession, C32421FJo c32421FJo) {
        String strA03;
        String strA0C;
        boolean z;
        short sA0q;
        short sA0q2;
        int iA04 = c32421FJo.A04();
        if (iA04 != 0) {
            int iA07 = AbstractC165647oU.A07(c32421FJo, iA04);
            ByteBuffer byteBuffer = c32421FJo.A01;
            ByteBuffer byteBuffer2 = null;
            int iA0A = 0;
            int iA09 = C18N.A09(byteBuffer, iA07);
            if (4 >= byteBuffer.getShort(iA09) || (sA0q2 = ECJ.A0q(byteBuffer, iA09)) == 0) {
                z = false;
            } else {
                iA0A = ECK.A0A(byteBuffer, sA0q2, iA07);
                byteBuffer2 = byteBuffer;
                z = true;
            }
            if (!z) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            int iA092 = C18N.A09(byteBuffer2, iA0A);
            if (4 >= byteBuffer2.getShort(iA092) || (sA0q = ECJ.A0q(byteBuffer2, iA092)) == 0) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            strA03 = ECQ.A03(byteBuffer2, sA0q + iA0A);
        } else {
            strA03 = "";
        }
        if (AbstractC22355AkG.A1Z(fbUserSession, strA03)) {
            int iA08 = c32421FJo.A08(6);
            if (iA08 == 0 || (strA0C = C18O.A0i(c32421FJo, iA08)) == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            strA0C = c32421FJo.A0C();
            if (strA0C == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        return Long.parseLong(strA0C);
    }
}
