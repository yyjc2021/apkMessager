package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bhq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24565Bhq extends C1H4 {
    public FbUserSession A00;
    public C27186CqH A01;
    public AnonymousClass705 A02;
    public C147186tn A03;
    public Function1 A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        if (!this.A02.A03) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C80W c80wA05 = C80V.A05(c41681s6);
        c80wA05.A2R(this.A00);
        C29Y c29y = C29X.A02;
        AbstractC49322Fi.A00(c80wA05, AbstractC22360AkL.A0T(C61692qy.A01(C61672qw.A00(null, C0RG.A01, 0.0f, 1), C0RG.A00, C28u.CENTER, 1), 0, AbstractC480029j.A02(c479229a)));
        c80wA05.A1Q(AbstractC168877uz.A00(C41681s6.A00(c41681s6)));
        c80wA05.A2S(this.A02.A03);
        int iCsH = this.A03.A03.CsH(C0RG.A0L);
        C80V c80v = c80wA05.A01;
        c80v.A00 = iCsH;
        c80wA05.A2P(AbstractC165607oQ.A00());
        c80wA05.A2Q(AbstractC22355AkG.A0F().A04(EnumC34131dQ.A6g));
        c80v.A06 = AbstractC165607oQ.A0b(new C22477AmH(7, this, c479229a));
        return c80wA05.A2N();
    }
}
