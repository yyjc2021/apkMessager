package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GDb */
/* loaded from: classes7.dex */
public final class C34218GDb {
    public Long A00;
    public Long A01;
    public Long A02;
    public String A03;
    public String A04;
    public String A05;

    public static final int A00(String str) {
        switch (str.hashCode()) {
            case -1159054018:
                return str.equals(AbstractC22351AkC.A00(471)) ? 14 : 3;
            case -1016826411:
                return str.equals(AbstractC22351AkC.A00(135)) ? 15 : 3;
            case 305545807:
                return str.equals("cm_community_member_profile") ? 9 : 3;
            case 1413843670:
                return str.equals(AbstractC165597oP.A00(488)) ? 1 : 3;
            case 1899690882:
                return str.equals("one_on_one_null_thread") ? 11 : 3;
            case 2032101325:
                return str.equals(AbstractC22351AkC.A00(494)) ? 4 : 3;
            default:
                return 3;
        }
    }

    public final void A01(FbUserSession fbUserSession, String str) {
        C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSession), C18M.A00(1868));
        String str2 = this.A03;
        if (str2 == null || this.A04 == null || !c62112rgA0A.isSampled()) {
            return;
        }
        C62112rg.A07(c62112rgA0A, "entry_point", A00(str2));
        String str3 = this.A05;
        if (str3 == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        AbstractC93734aB.A1L(c62112rgA0A, str3);
        String str4 = this.A04;
        if (str4 != null) {
            c62112rgA0A.A6X("target_profile_id", C18O.A0c(str4));
            c62112rgA0A.A5q(FNP.valueOf(str), "sector");
            c62112rgA0A.A6X("thread_id", Long.valueOf(AbstractC93754aD.A0A(this.A02)));
            c62112rgA0A.A6X("community_id", Long.valueOf(AbstractC93754aD.A0A(this.A00)));
            Long l = this.A01;
            c62112rgA0A.A6X("group_id", Long.valueOf(l != null ? l.longValue() : 0L));
            c62112rgA0A.Beo();
        }
    }

    public final void A02(Long l, Long l2, Long l3, String str) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1871));
        String str2 = this.A03;
        if (str2 == null || this.A04 == null || !c62112rgA0A.isSampled()) {
            return;
        }
        C62112rg.A07(c62112rgA0A, "entry_point", A00(str2));
        String str3 = this.A05;
        if (str3 == null) {
            C24750yX.A0O("sessionId");
            throw C0RU.createAndThrow();
        }
        AbstractC93734aB.A1L(c62112rgA0A, str3);
        String str4 = this.A04;
        if (str4 != null) {
            c62112rgA0A.A6X("target_profile_id", C18O.A0c(str4));
            c62112rgA0A.A5q(FNP.valueOf(str), "sector");
            c62112rgA0A.A6X("thread_id", Long.valueOf(AbstractC93754aD.A0A(l)));
            c62112rgA0A.A6X("community_id", Long.valueOf(AbstractC93754aD.A0A(l2)));
            c62112rgA0A.A6X("group_id", Long.valueOf(l3 != null ? l3.longValue() : 0L));
            c62112rgA0A.Beo();
        }
    }

    public final void A03(Long l, Long l2, Long l3, String str, String str2) {
        this.A03 = str2;
        this.A04 = str;
        this.A05 = C18O.A0e();
        this.A02 = l;
        this.A00 = l2;
        this.A01 = l3;
    }
}
