package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BjQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24663BjQ extends C1H4 {
    public FbUserSession A00;
    public C29X A01;
    public CJ9 A02;
    public BW5 A03;
    public BW6 A04;
    public MigColorScheme A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C25478BxG c25478BxG = new C25478BxG();
        BYJ byj = new BYJ(c25478BxG, c41681s6A0N, 0, 0);
        byj.A03 = new String[]{"backgroundMode", "colorScheme", "fbUserSession", "primaryButtonIsLoading"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        byj.A02 = bitSetA1D;
        byj.A01 = c25478BxG;
        byj.A00 = c41681s6A0N;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25478BxG.A00 = this.A00;
        bitSetA1D.set(2);
        c25478BxG.A04 = this.A05;
        bitSetA1D.set(1);
        c25478BxG.A05 = this.A06;
        bitSetA1D.set(3);
        c25478BxG.A01 = this.A02;
        bitSetA1D.set(0);
        c25478BxG.A02 = this.A03;
        c25478BxG.A03 = this.A04;
        AbstractC49322Fi.A00(byj, this.A01);
        AbstractC88894Cm.A05(byj.A02, byj.A03, 4);
        byj.A0D();
        C25478BxG c25478BxG2 = byj.A01;
        C24750yX.A0C(c25478BxG2);
        return c25478BxG2;
    }
}
