package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bs3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25198Bs3 extends C1H4 {
    public Context A00;
    public EnumC131656Hr A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C27648CzJ A06;
    public ThreadKey A07;
    public C23906BQj A08;
    public MigColorScheme A09;
    public User A0A;
    public String A0B;

    public static final boolean A05(C25198Bs3 c25198Bs3) {
        int iOrdinal = c25198Bs3.A01.ordinal();
        if (iOrdinal != 12 && iOrdinal != 88 && iOrdinal != 81) {
            return false;
        }
        if (AbstractC22356AkH.A1Y(c25198Bs3.A02, c25198Bs3.A0A.A17)) {
            return false;
        }
        C23906BQj c23906BQj = c25198Bs3.A08;
        if ((c23906BQj != null ? c23906BQj.A03 : null) != C1CQ.ARE_FRIENDS) {
            if ((c23906BQj != null ? c23906BQj.A03 : null) != C1CQ.CANNOT_REQUEST) {
                if ((c23906BQj != null ? c23906BQj.A03 : null) != C1CQ.UNKNOWN) {
                    return true;
                }
            }
        }
        C273418w.A0G(c25198Bs3.A03);
        return C27746D2h.A00(c25198Bs3.A02);
    }

    public static final boolean A06(C25198Bs3 c25198Bs3, ThreadSummary threadSummary) {
        if (C18P.A1P(66155) && c25198Bs3.A0A.A02() == C2MA.NOT_BLOCKED && !((C4IH) C273418w.A0D(c25198Bs3.A04)).A03(C5T5.A02(threadSummary))) {
            return !AbstractC22356AkH.A1Y(c25198Bs3.A02, c25198Bs3.A0A.A17);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x005f  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws NumberFormatException {
        boolean z;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(68277);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s62 = c2h4A0V.A00;
        AnonymousClass050 anonymousClass050 = c41681s62.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z2 = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s62);
        User user = this.A0A;
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A09;
        C27648CzJ c27648CzJ = this.A06;
        C23906BQj c23906BQj = this.A08;
        boolean zA06 = A06(this, null);
        if (C18P.A1P(66156) && this.A0A.A02() == C2MA.NOT_BLOCKED) {
            z = true;
            if (AbstractC22356AkH.A1Y(this.A02, this.A0A.A17)) {
            }
        } else {
            z = false;
        }
        EnumC131656Hr enumC131656Hr = this.A01;
        String str = this.A0B;
        AbstractC22363AkO.A1U(user, fbUserSession, migColorScheme, c27648CzJ);
        C24750yX.A0G(enumC131656Hr, 8);
        C25104BqX c25104BqX = new C25104BqX();
        c25104BqX.A06 = user;
        c25104BqX.A01 = fbUserSession;
        c25104BqX.A05 = migColorScheme;
        c25104BqX.A03 = c27648CzJ;
        c25104BqX.A04 = c23906BQj;
        c25104BqX.A08 = zA06;
        c25104BqX.A09 = z;
        c25104BqX.A00 = enumC131656Hr;
        c25104BqX.A07 = str;
        c25104BqX.A02 = C273518x.A00(66944);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass655.A00(c25104BqX, anonymousClass655A0Y, null, false);
        ThreadKey threadKey = this.A07;
        if (threadKey != null) {
            Context contextA00 = C41681s6.A00(anonymousClass655A0Y.A00);
            AbstractC165637oT.A0Z(threadKey, AbstractC272018e.A07(contextA00, 99300)).A03(new DLw(this, anonymousClass655A0Y, 2));
        }
        if (c23906BQj != null && C18O.A1Y(c23906BQj.A04, false)) {
            String str2 = user.A17;
            long jA09 = AbstractC93734aB.A09(str2);
            C24687Bjo c24687Bjo = new C24687Bjo();
            c24687Bjo.A02 = fbUserSession;
            c24687Bjo.A05 = migColorScheme;
            c24687Bjo.A03 = c27648CzJ;
            c24687Bjo.A04 = c23906BQj;
            c24687Bjo.A01 = enumC131656Hr;
            c24687Bjo.A00 = jA09;
            c24687Bjo.A06 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24687Bjo, anonymousClass655A0Y, null, false);
            long j = Long.parseLong(str2);
            C25048Bpd c25048Bpd = new C25048Bpd();
            c25048Bpd.A02 = fbUserSession;
            c25048Bpd.A05 = migColorScheme;
            c25048Bpd.A03 = c27648CzJ;
            c25048Bpd.A04 = c23906BQj;
            c25048Bpd.A01 = enumC131656Hr;
            c25048Bpd.A00 = j;
            c25048Bpd.A06 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c25048Bpd, anonymousClass655A0Y, null, false);
        }
        if (!user.A05 && !C5UL.A00(fbUserSession, user.A0n)) {
            long jA0B = AbstractC22358AkJ.A0B(user);
            C24738Bkd c24738Bkd = new C24738Bkd();
            c24738Bkd.A06 = migColorScheme;
            c24738Bkd.A02 = fbUserSession;
            c24738Bkd.A04 = c27648CzJ;
            c24738Bkd.A05 = c23906BQj;
            c24738Bkd.A01 = enumC131656Hr;
            c24738Bkd.A00 = jA0B;
            c24738Bkd.A07 = str;
            c24738Bkd.A03 = C273518x.A00(66944);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass655.A00(c24738Bkd, anonymousClass655A0Y, null, false);
        }
        int iOrdinal = this.A01.ordinal();
        boolean z3 = true;
        if (iOrdinal != 62 && iOrdinal != 58 && iOrdinal != 61 && iOrdinal != 57) {
            z3 = false;
        }
        if (!z3) {
            if (!AbstractC22356AkH.A1Y(this.A02, this.A0A.A17)) {
                boolean zA1Y = AbstractC22356AkH.A1Y(this.A02, this.A0A.A17);
                long jA0B2 = AbstractC22358AkJ.A0B(user);
                boolean zA1X = C18N.A1X(C1CO.A08(), 36325209891952837L);
                C25086BqF c25086BqF = new C25086BqF();
                c25086BqF.A02 = fbUserSession;
                c25086BqF.A04 = migColorScheme;
                c25086BqF.A03 = c27648CzJ;
                c25086BqF.A08 = z3;
                c25086BqF.A07 = zA1Y;
                c25086BqF.A01 = enumC131656Hr;
                c25086BqF.A00 = jA0B2;
                c25086BqF.A05 = str;
                c25086BqF.A06 = zA1X;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass655.A00(c25086BqF, anonymousClass655A0Y, null, false);
            }
        }
        return AbstractC165617oR.A0H(new C120995n2(c4fk, null, null, null, null, null, null, AnonymousClass657.A06(c41681s62, c77983jn, AbstractC165617oR.A02(c2h4A0V, jA04), z2), anonymousClass655A0Y.A01, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false), c41681s6, c2h4A0V);
    }
}
