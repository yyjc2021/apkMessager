package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.Bno, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24935Bno extends C1H4 {
    public final float A00;
    public final int A01;
    public final int A02;
    public final C29X A03;

    public C24935Bno(C29X c29x, float f, int i, int i2) {
        this.A02 = i;
        this.A01 = i2;
        this.A00 = f;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        BYE byeA05 = C25450Bwo.A05(c41681s6);
        C25450Bwo c25450Bwo = byeA05.A01;
        c25450Bwo.A04 = fbUserSessionA0G;
        BitSet bitSet = byeA05.A02;
        bitSet.set(0);
        c25450Bwo.A03 = this.A02;
        bitSet.set(1);
        c25450Bwo.A02 = this.A01;
        c25450Bwo.A01 = 0;
        c25450Bwo.A00 = this.A00;
        AbstractC49322Fi.A00(byeA05, this.A03);
        AbstractC88894Cm.A00(byeA05.A02, byeA05.A03);
        byeA05.A0D();
        C25450Bwo c25450Bwo2 = byeA05.A01;
        C24750yX.A0C(c25450Bwo2);
        return c25450Bwo2;
    }
}
