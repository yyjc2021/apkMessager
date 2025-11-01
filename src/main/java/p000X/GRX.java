package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes7.dex */
public final class GRX {
    public AnonymousClass033 A00;
    public AnonymousClass033 A01;
    public AnonymousClass033 A02;
    public AnonymousClass033 A03;
    public FbUserSession A04;

    public static final FOR A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return FOR.A01;
            case 2:
                return FOR.A09;
            case 3:
                return FOR.A08;
            case 4:
                return FOR.A0A;
            case 5:
                return FOR.A0B;
            case 6:
                return FOR.A0D;
            case 7:
                return FOR.A06;
            default:
                return FOR.A0C;
        }
    }

    public static final void A01(C56332fO c56332fO, FOR r9, C31729ErU c31729ErU) {
        EQS eqs = new EQS();
        String strA1C = ECK.A1C(eqs);
        eqs.A06("rank", C18O.A0Z());
        AbstractC165607oQ.A1I(eqs, "type", 64);
        AbstractC165607oQ.A1I(eqs, Property.SYMBOL_Z_ORDER_SOURCE, 14);
        AbstractC165607oQ.A1I(eqs, "service_type", 0);
        EQR eqr = new EQR();
        Long lA0l = C18N.A0l(c31729ErU.A00);
        eqr.A06("absolute_position", lA0l);
        ECK.A1Q(eqr, lA0l, strA1C, c31729ErU.A01);
        eqr.A01(r9, "type");
        eqr.A01(C2w4.NONE, "item_presence");
        EQQ eqq = new EQQ();
        eqq.A06("time_on_screen", ECI.A0s());
        EQP eqp = new EQP();
        eqp.A07("type", "community");
        eqp.A06("member_cnt", Long.valueOf(c31729ErU.A02));
        eqp.A07("membership", c31729ErU.A03 ? "yes" : "no");
        c56332fO.A09(eqs, "unit");
        c56332fO.A09(eqr, "item");
        c56332fO.A09(eqq, "impression");
        c56332fO.A09(eqp, "community");
        c56332fO.Beo();
    }

    public static final void A02(C56332fO c56332fO, FOR r12, C31730ErV c31730ErV) {
        EQS eqs = new EQS();
        String strA1C = ECK.A1C(eqs);
        eqs.A06("rank", 0L);
        AbstractC165607oQ.A1I(eqs, "type", 63);
        AbstractC165607oQ.A1I(eqs, Property.SYMBOL_Z_ORDER_SOURCE, 14);
        AbstractC165607oQ.A1I(eqs, "service_type", 0);
        EQR eqr = new EQR();
        Long lA0l = C18N.A0l(c31730ErV.A00);
        eqr.A06("absolute_position", lA0l);
        ECK.A1Q(eqr, lA0l, strA1C, c31730ErV.A03);
        eqr.A01(r12, "type");
        long j = c31730ErV.A02;
        eqr.A01(j > 0 ? C2w4.ACTIVE_NOW : C2w4.NONE, "item_presence");
        EQQ eqq = new EQQ();
        eqq.A06("time_on_screen", ECI.A0s());
        EQP eqp = new EQP();
        eqp.A07("type", "channel");
        ECL.A0G(eqp, c31730ErV.A01, j);
        eqp.A07("membership", c31730ErV.A04 ? "yes" : "no");
        c56332fO.A09(eqs, "unit");
        c56332fO.A09(eqr, "item");
        c56332fO.A09(eqq, "impression");
        c56332fO.A09(eqp, "community");
        c56332fO.Beo();
    }

    public static final void A03(FbUserSession fbUserSession, int i) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC22354AkF.A04(fbUserSession, 0), "ls_inbox2_click");
        if (c62112rgA0A.isSampled()) {
            EQN eqn = new EQN();
            String strA1C = ECK.A1C(eqn);
            Long lA0Z = C18O.A0Z();
            eqn.A06("rank", lA0Z);
            AbstractC165607oQ.A1I(eqn, "type", i);
            AbstractC165607oQ.A1I(eqn, "service_type", 0);
            c62112rgA0A.A7h(eqn, "unit");
            EQM eqm = new EQM();
            eqm.A06("absolute_position", lA0Z);
            eqm.A07(strA1C, "");
            eqm.A06("relative_position", lA0Z);
            eqm.A01(FOR.A07, "type");
            c62112rgA0A.A7h(eqm, "item");
            c62112rgA0A.Beo();
        }
    }

    public final void A04(int i) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(AbstractC187008qz.A00(), AbstractC22351AkC.A00(591)), 74);
        if (C0JZ.A00(c56332fO)) {
            EQS eqs = new EQS();
            String strA1C = ECK.A1C(eqs);
            Long lA0Z = C18O.A0Z();
            eqs.A06("rank", lA0Z);
            AbstractC165607oQ.A1I(eqs, "type", i);
            AbstractC165607oQ.A1I(eqs, "service_type", 0);
            c56332fO.A09(eqs, "unit");
            EQR eqr = new EQR();
            eqr.A06("absolute_position", lA0Z);
            eqr.A07(strA1C, "");
            eqr.A06("relative_position", lA0Z);
            eqr.A01(FOR.A07, "type");
            c56332fO.A09(eqr, "item");
            EQQ eqq = new EQQ();
            eqq.A06("time_on_screen", ECI.A0s());
            c56332fO.A09(eqq, "impression");
            c56332fO.Beo();
        }
    }
}
