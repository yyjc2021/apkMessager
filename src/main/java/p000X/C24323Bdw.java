package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.memory.model.MemoryData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bdw, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24323Bdw extends C1H4 {
    public FbUserSession A00;
    public BSU A01;
    public MigColorScheme A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        long jA06 = AbstractC22357AkI.A06();
        long jA0E = AbstractC165627oS.A0E();
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0K(null, AbstractC22353AkE.A0l(0, jA0E), 0, jA0E), C0RG.A04, 0, jA06);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
        BSU bsu = this.A01;
        for (MemoryData memoryData : bsu.A02) {
            C58H c58hA0X = AbstractC22353AkE.A0X(c2h4A0V2);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A05(this.A02);
            c1083656wA0c.A08(memoryData.A01);
            AbstractC22359AkK.A1L(c2h4A0V2, c1083656wA0c.A00(), c58hA0X);
        }
        for (MemoryData memoryData2 : bsu.A03) {
            C58H c58hA0X2 = AbstractC22353AkE.A0X(c2h4A0V2);
            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
            c1083656wA0c2.A05(this.A02);
            c1083656wA0c2.A08(memoryData2.A01);
            c1083656wA0c2.A07(AbstractC480029j.A08(c2h4A0V2, 2132025066));
            AbstractC22359AkK.A1L(c2h4A0V2, c1083656wA0c2.A00(), c58hA0X2);
        }
        C29X c29xA0P = AbstractC22361AkM.A0P(C61682qx.A00(null, C0RG.A08, 0, jA06), C29962E3d.A00(this, 37));
        C41681s6 c41681s62 = c2h4A0V2.A00;
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V3, 0);
        c2heA0p.A2p(this.A02);
        AbstractC165607oQ.A1S(c2heA0p, c2h4A0V3, 2132025078);
        AbstractC22352AkD.A1N(c2heA0p);
        c2heA0p.A2c();
        AbstractC93744aC.A1H(c2h4A0V3, c2heA0p);
        AbstractC165627oS.A1I(C2H5.A0Y(c41681s62, c2h4A0V3, c29xA0P), c41681s6, c2h4A0V2, c2h4A0V, c29xA00);
        return C2H5.A03(c41681s6A0N, c2h4A0V);
    }
}
