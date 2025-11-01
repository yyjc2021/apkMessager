package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.9NP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NP extends C1H4 {
    public final Function0 A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final FbUserSession A04;
    public final EnumC34131dQ A05;

    public C9NP(FbUserSession fbUserSession, EnumC34131dQ enumC34131dQ, Function0 function0, float f, int i, int i2) {
        C18O.A1N(fbUserSession, 1, function0);
        this.A04 = fbUserSession;
        this.A02 = i;
        this.A05 = enumC34131dQ;
        this.A03 = i2;
        this.A00 = function0;
        this.A01 = f;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C29960E3b(this, 15));
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A0B, 0, Double.doubleToRawLongBits(this.A01));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C9IY c9iyA05 = C9PV.A05(c41681s62);
        c9iyA05.A00.A02 = this.A02;
        c9iyA05.A02.set(0);
        c9iyA05.A0p(36.0f);
        c9iyA05.A0a(36.0f);
        c9iyA05.A00.A03 = ((AbstractC88894Cm) c9iyA05).A02.A01(100.0f);
        BitSet bitSet = c9iyA05.A02;
        bitSet.set(1);
        AbstractC88894Cm.A00(bitSet, c9iyA05.A03);
        c9iyA05.A0D();
        c2h4A0V.A00(c9iyA05.A00);
        C2GG c2ggA05 = C2GF.A05(c41681s62);
        int i = this.A03;
        c2ggA05.A2P(i);
        c2ggA05.A2T(c45761zkA0O.A0A(this.A05, i));
        AbstractC49322Fi.A00(c2ggA05, AbstractC165637oT.A0T(C61692qy.A01(C61692qy.A01(null, C0RG.A0Y, C2GD.ABSOLUTE, 1), C0RG.A00, C28u.CENTER, 1), C0RG.A1G, function1A01));
        AbstractC165617oR.A17(c2ggA05, c2h4A0V);
        return C2H5.A0C(c41681s6, c2h4A0V, c29xA00);
    }
}
