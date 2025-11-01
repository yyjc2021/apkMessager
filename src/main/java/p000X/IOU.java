package p000X;

import android.os.SystemClock;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class IOU extends C1H4 {
    public String A00;
    public Function0 A01;

    public static final AnonymousClass271 A05(C45441zC c45441zC, InterfaceC881248q interfaceC881248q, String str) {
        C29Y c29y = C29X.A02;
        C29X c29xA0O = AbstractC22359AkK.A0O(c45441zC, C61682qx.A00(C61682qx.A00(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1)), C0RG.A0N, 1, 9221401712017801216L), C0RG.A0C, 0, AbstractC22358AkJ.A07()), C0RG.A03);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
        if (str != null && str.length() != 0) {
            EnumC40028Iys enumC40028Iys = EnumC40028Iys.A0a;
            c2h4A0V.A00(new IQY(null, null, EnumC65342xb.TEXT_START, null, EnumC40033Iyx.A2Q, enumC40028Iys, C39687ItF.A00, str, null, null, null, 1, 0, false));
        }
        return C2H5.A0Y(c41681s6AgU, c2h4A0V, c29xA0O);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C17970lO c17970lO = new C17970lO(new InterfaceC17960lN() { // from class: X.K52
            @Override // p000X.InterfaceC17960lN
            public final long now() {
                return SystemClock.uptimeMillis();
            }
        });
        C2JG c2jgA00 = C2JB.A00(c479229a, C43562KhT.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, C43564KhV.A00);
        float fA00 = AbstractC22358AkJ.A00(c479229a, new C43749KkX(c479229a, 4), new Object[0]);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C43563KhU.A00);
        C1075453g c1075453gA002 = C5EN.A00(c479229a, C43561KhS.A00);
        Float fValueOf = Float.valueOf(fA00);
        C45441zC c45441zCA01 = AbstractC120625mK.A01(c479229a, fValueOf);
        C45441zC c45441zCA012 = AbstractC120625mK.A01(c479229a, fValueOf);
        C1075453g c1075453gA003 = C5EN.A00(c479229a, new C43400Kem(c17970lO, c45441zCA01, c45441zCA012, c1075453gA002, c1075453gA00, c2jgA00, c2jgA002, this, fA00));
        C2JI.A00(c479229a, new C22498Amc(3, c17970lO, c1075453gA002, c1075453gA00, this, c2jgA00, c2jgA002, c45441zCA01, c45441zCA012, c1075453gA003), new Object[]{this.A00});
        return new C38508IOb(EnumC39955Ixc.A02, new C22552AnX(22, c2jgA002, c45441zCA012, c479229a, this, c2jgA00, c45441zCA01));
    }
}
