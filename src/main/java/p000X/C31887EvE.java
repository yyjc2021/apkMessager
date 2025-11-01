package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import java.util.BitSet;

/* renamed from: X.EvE, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31887EvE extends C1H4 {
    public FbUserSession A00;
    public C35447GsR A01;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(80.0d);
        C29X c29xA00 = C61682qx.A00(C61682qx.A00(null, C0RG.A00, zA1b ? 1 : 0, jDoubleToRawLongBits), C0RG.A0C, zA1b ? 1 : 0, jDoubleToRawLongBits);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C31831Eu6 c31831Eu6A05 = C32040Ey0.A05(c2h4A00.A00);
        FbUserSession fbUserSession = this.A00;
        C32040Ey0 c32040Ey0 = c31831Eu6A05.A01;
        c32040Ey0.A00 = fbUserSession;
        BitSet bitSet = c31831Eu6A05.A02;
        bitSet.set(zA1b ? 1 : 0);
        Message message = this.A01.A00;
        FV3 fv3 = new FV3();
        fv3.A00 = message;
        c32040Ey0.A02 = fv3;
        bitSet.set(1);
        c31831Eu6A05.A0J();
        AbstractC88894Cm.A00(bitSet, c31831Eu6A05.A03);
        c31831Eu6A05.A0D();
        c2h4A00.A00(c31831Eu6A05.A01);
        return C2H5.A0Y(c41681s6, c2h4A00, c29xA00);
    }
}
