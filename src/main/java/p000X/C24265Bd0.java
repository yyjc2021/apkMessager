package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.Bd0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24265Bd0 extends C1H4 {
    public FbUserSession A00;
    public C45761zk A01;
    public MigColorScheme A02;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean zA1b = AbstractC93734aB.A1b(c479229a);
        C29X c29xA0Q = AbstractC22361AkM.A0Q(C0RG.A0A, zA1b ? 1 : 0, Double.doubleToRawLongBits(25.0d));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BY1 by1A05 = C25407Bw7.A05(c2h4A0V.A00);
        FbUserSession fbUserSession = this.A00;
        C25407Bw7 c25407Bw7 = by1A05.A01;
        c25407Bw7.A01 = fbUserSession;
        by1A05.A02.set(zA1b ? 1 : 0);
        c25407Bw7.A00 = AbstractC22352AkD.A01(by1A05, 60.0f);
        int iA04 = this.A01.A04(EnumC34131dQ.A51);
        MigColorScheme migColorScheme = this.A02;
        by1A05.A01.A02 = AbstractC27714D0z.A01("", iA04, migColorScheme.BCJ(), migColorScheme.Abf());
        BitSet bitSet = by1A05.A02;
        bitSet.set(1);
        AbstractC88894Cm.A00(bitSet, by1A05.A03);
        by1A05.A0D();
        return AbstractC22354AkF.A0b(by1A05.A01, c41681s6, c2h4A0V, c29xA0Q);
    }
}
