package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9OH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9OH extends C1H4 {
    public final int A00;
    public final FbUserSession A01;
    public final BT1 A02;
    public final MigColorScheme A03;
    public final Integer A04;
    public final Integer A05;
    public final List A06;

    public C9OH(FbUserSession fbUserSession, BT1 bt1, MigColorScheme migColorScheme, Integer num, Integer num2, List list, int i) {
        C24750yX.A0J(list, migColorScheme);
        this.A01 = fbUserSession;
        this.A06 = list;
        this.A03 = migColorScheme;
        this.A00 = i;
        this.A02 = bt1;
        this.A04 = num;
        this.A05 = num2;
    }

    private final C51532Py A05(InterfaceC881248q interfaceC881248q) {
        C51542Pz c51542PzA05 = C51532Py.A05(interfaceC881248q.AgU());
        c51542PzA05.A2Q(this.A03.Aw9());
        c51542PzA05.A2R(0);
        c51542PzA05.A2P(0.5f);
        return c51542PzA05.A2N();
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List list = (List) C2J4.A00(c479229a, new C187248rS(this, 18), new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c479229a, C21729AYq.A00);
        C29Y c29y = C29X.A02;
        C28u c28u = C28u.CENTER;
        Integer num = C0RG.A00;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, c28u, 1));
        long jA02 = AbstractC480029j.A02(c479229a);
        MigColorScheme migColorScheme = this.A03;
        int iAeB = migColorScheme.AeB();
        long jA022 = AbstractC480029j.A02(c479229a);
        C41681s6 c41681s6 = c479229a.A06;
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        c6g4A05.A2i(true);
        c6g4A05.A2W(iAeB);
        c6g4A05.A2T(AbstractC165617oR.A02(c479229a, jA02));
        AbstractC165647oU.A15(c479229a, c6g4A05, jA022, false);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BT1 bt1 = this.A02;
        if (bt1 != null) {
            C196169Ml c196169Ml = new C196169Ml();
            c196169Ml.A01 = migColorScheme;
            c196169Ml.A00 = bt1;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c196169Ml);
            c2h4A0V.A00(A05(c2h4A0V));
        }
        for (BS0 bs0 : (List) list.get(AbstractC165627oS.A08(c2jgA00))) {
            FbUserSession fbUserSession = this.A01;
            Integer num2 = this.A04;
            Integer num3 = this.A05;
            C24750yX.A0H(fbUserSession, 1, bs0);
            C25032BpN c25032BpN = new C25032BpN();
            c25032BpN.A01 = fbUserSession;
            c25032BpN.A02 = bs0;
            c25032BpN.A03 = migColorScheme;
            c25032BpN.A00 = null;
            c25032BpN.A04 = num2;
            c25032BpN.A05 = num3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c25032BpN);
            if (bs0.A04 == C9ZB.A0Y) {
                c2h4A0V.A00(A05(c2h4A0V));
            }
        }
        if (list.size() > 1) {
            c2h4A0V.A00(A05(c2h4A0V));
            FbUserSession fbUserSession2 = this.A01;
            AbstractC165607oQ.A1O(c2h4A0V.A00);
            BS0 bs02 = new BS0(C9ZB.A0c, (Integer) 2132027021, (Integer) null, (Integer) null, (String) null, (String) null, (Function0) new C187438rn(24, c2jgA00, list), 27);
            Drawable drawableA00 = C86N.A00(EnumC78663l7.A0R, C0RG.A0C, num);
            Integer num4 = this.A05;
            C24750yX.A0G(fbUserSession2, 1);
            C25032BpN c25032BpN2 = new C25032BpN();
            c25032BpN2.A01 = fbUserSession2;
            c25032BpN2.A02 = bs02;
            c25032BpN2.A03 = migColorScheme;
            c25032BpN2.A00 = drawableA00;
            c25032BpN2.A04 = 1;
            c25032BpN2.A05 = num4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c25032BpN2);
        }
        c6g4A05.A2d(C2H5.A03(c41681s6, c2h4A0V));
        AbstractC49322Fi.A00(c6g4A05, c29xA0d);
        return c6g4A05.A2N();
    }
}
