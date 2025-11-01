package p000X;

import android.location.Location;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import java.util.ArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hy0 */
/* loaded from: classes8.dex */
public final class C37818Hy0 extends C45I {

    /* renamed from: $t */
    public final int f2225$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    public C37818Hy0(Object obj, Object obj2, String str, String str2, int i) {
        this.f2225$t = i;
        this.A00 = obj2;
        this.A01 = obj;
        this.A03 = str;
        this.A02 = str2;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4A0J;
        I6M i6m;
        HT4 ht4;
        C58462jc c58462jc;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        C36798HdS c36798HdS;
        switch (this.f2225$t) {
            case 0:
                ((G38) this.A00).A01.get();
                C27689Czy.A00(this.A03, this.A02, true);
                break;
            case 1:
                EWI ewi = (EWI) this.A00;
                EWI.A03(ewi.A05, ewi, this.A03, 2132031664);
                if (ewi.A0D != null && C2TH.A08(ewi.A0C)) {
                    FbUserSession fbUserSession = ewi.A01;
                    AnonymousClass066.A00(fbUserSession);
                    Long lValueOf = Long.valueOf(ewi.A0C.A0i.A04);
                    ArrayList arrayListA03 = AbstractC29301Ir.A03(this.A02);
                    C24750yX.A0G(fbUserSession, 0);
                    C30185ECc.A0B(fbUserSession, lValueOf, arrayListA03, 38, 13);
                    break;
                }
                break;
            case 2:
                EWI ewi2 = (EWI) this.A00;
                EWI.A03(ewi2.A05, ewi2, this.A03, 2132031659);
                if (ewi2.A0D != null && C2TH.A08(ewi2.A0C)) {
                    FbUserSession fbUserSession2 = ewi2.A01;
                    AnonymousClass066.A00(fbUserSession2);
                    Long lValueOf2 = Long.valueOf(ewi2.A0C.A0i.A04);
                    ArrayList arrayListA032 = AbstractC29301Ir.A03(this.A02);
                    C30185ECc.A0B(fbUserSession2, lValueOf2, arrayListA032, 37, AbstractC93754aD.A04(fbUserSession2, arrayListA032, 0));
                    break;
                }
                break;
            case 3:
                C48673NGf c48673NGf = (C48673NGf) obj;
                C54377R3c c54377R3c = (C54377R3c) this.A00;
                String str = this.A03;
                String str2 = this.A02;
                CallerContext callerContext = C54377R3c.A06;
                AbstractC36439HSu.A0b(c54377R3c.A02).A04(new C51716Oyk(c48673NGf, c54377R3c, str), c54377R3c.A03.ATN(new Location(c48673NGf.A00), str, str2), EnumC52150Pda.GET_PLACES);
                break;
            case 4:
                C30333EIp c30333EIp = (C30333EIp) obj;
                if (!C0RG.A0N.equals(c30333EIp.A03)) {
                    U9Z u9z = (U9Z) this.A01;
                    AnonymousClass066.A00(u9z);
                    u9z.onFailure(new Throwable(ECE.A00(401)));
                    break;
                } else {
                    C34422GQo c34422GQo = (C34422GQo) this.A00;
                    C34422GQo.A01(c34422GQo.A00, (U9Z) this.A01, c34422GQo, this.A03, this.A02, c30333EIp.A05);
                    break;
                }
            case 5:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d, 0);
                C41724JmU c41724JmU = (C41724JmU) this.A01;
                boolean zA07 = ((NPR) C273418w.A0D(c41724JmU.A0B)).A07();
                HT4 ht42 = (HT4) abstractC1519679d.A03;
                if (zA07) {
                    if (ht42 != null && (ht4A0J2 = C18N.A0J(ht42, I6S.class, 666631660, -687329746)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, I6N.class, -1635691518, 1085932985)) != null && (c36798HdS = (C36798HdS) AbstractC165607oQ.A0H(ht4A0J3, C36798HdS.class, -2001937414, 1015453512)) != null) {
                        String str3 = this.A02;
                        String str4 = this.A03;
                        C40187J4b c40187J4b = new C40187J4b();
                        c40187J4b.A01 = str3;
                        c40187J4b.A02 = str4;
                        c40187J4b.A00 = c36798HdS;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c41724JmU.A0H = c40187J4b;
                        C40906JXj c40906JXj = c41724JmU.A0I;
                        if (c40906JXj != null) {
                            c40906JXj.A00(c36798HdS);
                            break;
                        }
                    }
                } else if (ht42 != null && (ht4A0J = C18N.A0J(ht42, I6S.class, 666631660, -687329746)) != null) {
                    HT4 ht4A0J4 = C18N.A0J(ht4A0J, I6P.class, 1080452988, 1064323692);
                    C124755u4 c124755u4A0g = ht4A0J4 != null ? AbstractC36438HSt.A0g(ht4A0J4) : null;
                    HT4 ht4A0J5 = C18N.A0J(ht4A0J, I6O.class, 94431075, -1962575040);
                    if (ht4A0J5 != null) {
                        i6m = (I6M) AbstractC165607oQ.A0H(ht4A0J5, I6M.class, 69956432, -1060643098);
                        if (i6m != null) {
                            ht4 = (HT4) i6m.A0S(I6L.class, 1125496911);
                        }
                        if (c124755u4A0g == null && ht4 != null) {
                            HT4 ht4A0J6 = C18N.A0J(ht4A0J, I6Q.class, -2035993834, 1202326070);
                            C58462jc c58462jc2 = ht4A0J6 != null ? (C58462jc) AbstractC165607oQ.A0H(ht4A0J6, C58462jc.class, -650232105, -988564847) : null;
                            String str5 = this.A02;
                            String str6 = this.A03;
                            C24750yX.A0G(i6m, 4);
                            J5d j5d = new J5d();
                            j5d.A03 = str5;
                            j5d.A04 = str6;
                            j5d.A01 = c124755u4A0g;
                            j5d.A02 = i6m;
                            j5d.A00 = c58462jc2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c41724JmU.A0G = j5d;
                            c41724JmU.A0J = ht4.A0t(-77796550);
                            c41724JmU.A0K = !AbstractC22353AkE.A1Y(ht4);
                            FbUserSession fbUserSession3 = (FbUserSession) this.A00;
                            HT4 ht4A0J7 = C18N.A0J(ht4A0J, I6R.class, -2052810813, 1847509262);
                            if (ht4A0J7 != null && (c58462jc = (C58462jc) AbstractC165607oQ.A0H(ht4A0J7, C58462jc.class, -650232105, -988564847)) != null) {
                                C273418w.A0E(c41724JmU.A0D).execute(new RunnableC43072KWu(fbUserSession3, c58462jc, c41724JmU));
                            }
                            C40906JXj c40906JXj2 = c41724JmU.A0I;
                            if (c40906JXj2 != null) {
                                C37780HxL c37780HxL = c40906JXj2.A00;
                                c37780HxL.A01 = c124755u4A0g;
                                C37780HxL.A01(c37780HxL, false);
                                C40906JXj c40906JXj3 = c41724JmU.A0I;
                                if (c40906JXj3 != null) {
                                    c40906JXj3.A01(i6m);
                                    break;
                                }
                            }
                        }
                    } else {
                        i6m = null;
                    }
                    ht4 = null;
                    if (c124755u4A0g == null) {
                    }
                }
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        EWI ewi;
        LithoView lithoView;
        String str;
        int i;
        switch (this.f2225$t) {
            case 1:
                ewi = (EWI) this.A00;
                lithoView = ewi.A05;
                str = this.A03;
                i = 2132031663;
                break;
            case 2:
                ewi = (EWI) this.A00;
                lithoView = ewi.A05;
                str = this.A03;
                i = 2132031658;
                break;
            case 3:
                C54377R3c c54377R3c = (C54377R3c) this.A00;
                CallerContext callerContext = C54377R3c.A06;
                QNA qna = c54377R3c.A05;
                if (qna != null) {
                    qna.A00(this.A03);
                    return;
                }
                return;
            case 4:
                U9Z u9z = (U9Z) this.A01;
                AnonymousClass066.A00(u9z);
                u9z.onFailure(th);
                return;
            case 5:
                C40906JXj c40906JXj = ((C41724JmU) this.A01).A0I;
                if (c40906JXj != null) {
                    C37780HxL.A01(c40906JXj.A00, true);
                    return;
                }
                return;
            default:
                return;
        }
        EWI.A02(lithoView, ewi, str, i);
        ewi.A0X.remove(this.A01);
        EWI.A07(ewi);
    }
}
