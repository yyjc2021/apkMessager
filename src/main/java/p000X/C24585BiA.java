package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;

/* renamed from: X.BiA */
/* loaded from: classes6.dex */
public final class C24585BiA extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C26789Cja A02;
    public MigColorScheme A03;
    public ImmutableList A04;
    public String A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c22828AsM;
        AnonymousClass271 anonymousClass271A0Y;
        C24750yX.A0G(c479229a, 0);
        ImmutableList immutableList = this.A04;
        if (immutableList == null) {
            C29Y c29y = C29X.A02;
            MigColorScheme migColorScheme = this.A03;
            C29X c29xA0Q = AbstractC165637oT.A0Q(null, C0RG.A00, migColorScheme.BHB(), 2);
            Integer num = C0RG.A01;
            C29X c29xA00 = C61672qw.A00(c29xA0Q, num, 1.0f, 1);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
            Float fValueOf = Float.valueOf(48.0f);
            c22828AsM = AbstractC165607oQ.A0Y(new C24981BoY(C61672qw.A00(null, num, 1.0f, 1), EnumC45781zm.A02, migColorScheme, EnumC49622Gn.CENTER, fValueOf), c41681s6, c2h4A0V, c29xA00);
        } else if (immutableList.isEmpty()) {
            D9f d9fA0T = AbstractC22359AkK.A0T();
            MigColorScheme migColorScheme2 = this.A03;
            int iA03 = d9fA0T.A03(COA.A0h, migColorScheme2);
            C28u c28u = C28u.CENTER;
            C29Y c29y2 = C29X.A02;
            int iBHB = migColorScheme2.BHB();
            Integer num2 = C0RG.A00;
            C29X c29xA0N = AbstractC165637oT.A0N(AbstractC165637oT.A0Q(null, num2, iBHB, 2), AbstractC165607oQ.A0q(C0RG.A01, 1.0f, 1), num2, c28u, 1);
            C41681s6 c41681s62 = c479229a.A06;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            Drawable drawableA07 = AbstractC480029j.A07(c2h4A0V3, iA03);
            C41681s6 c41681s64 = c2h4A0V3.A00;
            AbstractC165607oQ.A1Q(c2h4A0V3, AbstractC165637oT.A0X(drawableA07, c41681s64));
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s64, migColorScheme2, 0);
            AbstractC22356AkH.A1O(c2heA0n, 2132029124);
            c2heA0n.A2S();
            AnonymousClass277 anonymousClass277 = AnonymousClass277.ALL;
            c2heA0n.A1s(anonymousClass277, 16.0f);
            AbstractC93744aC.A1H(c2h4A0V3, c2heA0n);
            String str = this.A05;
            if (str != null) {
                C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s64, migColorScheme2, 0);
                AbstractC22358AkJ.A1P(c2heA0n2, str);
                c2heA0n2.A2S();
                c2heA0n2.A1s(anonymousClass277, 16.0f);
                AbstractC93744aC.A1H(c2h4A0V3, c2heA0n2);
            }
            c22828AsM = AbstractC165607oQ.A0c(C2H5.A01(c41681s63, c2h4A0V3), c41681s62, c2h4A0V2, c29xA0N);
        } else {
            C29Y c29y3 = C29X.A02;
            int iBHB2 = this.A03.BHB();
            Integer num3 = C0RG.A00;
            C29X c29xA002 = C61672qw.A00(AbstractC165637oT.A0Q(null, num3, iBHB2, 2), C0RG.A01, 1.0f, 1);
            long jA04 = AbstractC165617oR.A04();
            C29X c29xA0J = AbstractC22363AkO.A0J(null, EnumC45451zD.A05, 0);
            C41681s6 c41681s65 = c479229a.A06;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s65);
            C41681s6 c41681s66 = c2h4A0V4.A00;
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s66);
            C113425Ts c113425TsA05 = C113415Tr.A05(c2h4A0V5.A00);
            c113425TsA05.A2S(AbstractC480029j.A08(c2h4A0V5, 2132025478));
            c113425TsA05.A2R(this.A03);
            c113425TsA05.A01.A00 = 2;
            AbstractC22359AkK.A1H(c113425TsA05.A2N(), c41681s66, c2h4A0V5, c2h4A0V4);
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                E6T e6t = (E6T) it.next();
                if (e6t instanceof BVI) {
                    C29X c29xA01 = C61692qy.A01(null, num3, C28u.FLEX_START, 1);
                    C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s66);
                    C2HE c2heA0o = AbstractC165607oQ.A0o(c2h4A0V6.A00, false);
                    AbstractC22358AkJ.A1U(c2heA0o, ((BVI) e6t).A01);
                    c2heA0o.A2g(1);
                    c2heA0o.A2p(this.A03);
                    c2heA0o.A0s(16.0f);
                    AbstractC93744aC.A1H(c2h4A0V6, c2heA0o);
                    anonymousClass271A0Y = C2H5.A0Y(c41681s66, c2h4A0V6, c29xA01);
                } else if (e6t instanceof C30433EMw) {
                    ThreadSummary threadSummary = ((C30433EMw) e6t).A00;
                    long jA0w = threadSummary.A0i.A0w();
                    boolean zA1O = AnonymousClass001.A1O((jA0w > this.A00 ? 1 : (jA0w == this.A00 ? 0 : -1)));
                    FbUserSession fbUserSession = this.A01;
                    C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670);
                    C29X c29xA0W = AbstractC22360AkL.A0W(null, new C29971E3m(36, threadSummary, this), 2);
                    C2H4 c2h4A0V7 = AbstractC165627oS.A0V(c41681s66);
                    C41681s6 c41681s67 = c2h4A0V7.A00;
                    C24055BZc c24055BZcA05 = C25417BwH.A05(c41681s67);
                    c24055BZcA05.A2P(fbUserSession);
                    MigColorScheme migColorScheme3 = this.A03;
                    c24055BZcA05.A2Q(migColorScheme3);
                    c24055BZcA05.A2R(zA1O);
                    AbstractC165617oR.A1L(c24055BZcA05, new C29971E3m(37, threadSummary, this));
                    c2h4A0V7.A00(c24055BZcA05.A2N());
                    C58H c58hA05 = C58G.A05(c41681s67);
                    C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                    c1083656wA0c.A00 = jA0w;
                    c1083656wA0c.A0C = true;
                    String str2 = threadSummary.A1s;
                    if (str2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1083656wA0c.A08(str2);
                    c1083656wA0c.A05(migColorScheme3);
                    AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                    anonymousClass572.A02(migColorScheme3);
                    anonymousClass572.A01(AbstractC53282Ze.A09);
                    anonymousClass572.A03(c36571hz.A0G(threadSummary, 0, false, false));
                    c1083656wA0c.A03 = anonymousClass572.A00();
                    AbstractC22359AkK.A1L(c2h4A0V7, c1083656wA0c.A00(), c58hA05);
                    anonymousClass271A0Y = C2H5.A0Y(c41681s66, c2h4A0V7, c29xA0W);
                } else {
                    continue;
                }
                c2h4A0V4.A00(anonymousClass271A0Y);
            }
            c22828AsM = new C22828AsM(C2H5.A0F(c41681s65, c2h4A0V4, c29xA0J), c29xA002, null, null, null, null, jA04, jA04, false, false, false, false, true, true);
        }
        return c22828AsM;
    }
}
