package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.5Af */
/* loaded from: classes4.dex */
public final class C109105Af implements InterfaceC163577kg {
    public static final C29X A00(int i) {
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61672qw.A00(AbstractC93754aD.A0S(C0RG.A00, 33.333332f, 0), C0RG.A0Y, 1.0f, 1);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(3.0d);
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 0;
            }
        }
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(i2);
        int i3 = 2;
        if (i != 0) {
            i3 = 1;
            if (i != 1) {
                i3 = 0;
            }
        }
        return C61682qx.A00(C61682qx.A00(C61682qx.A00(c29xA00, C0RG.A09, 0, jDoubleToRawLongBits2), C0RG.A0B, 0, Double.doubleToRawLongBits(i3)), C0RG.A0D, 0, jDoubleToRawLongBits);
    }

    @Override // p000X.InterfaceC163577kg
    public /* bridge */ /* synthetic */ C1GB AJh(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC163557ke interfaceC163557ke) {
        C109115Ag c109115Ag = (C109115Ag) interfaceC163557ke;
        C24750yX.A0G(fbUserSession, 0);
        C18P.A1I(c41681s6, c109115Ag);
        C27016CnS c27016CnS = new C27016CnS(c109115Ag);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0K();
        anonymousClass273A01.A0T();
        int i = c109115Ag.A00;
        int i2 = c109115Ag.A01;
        List list = c109115Ag.A04;
        int iMin = Math.min(i2, list.size() - i);
        AbstractC188088tg abstractC188088tg = (AbstractC188088tg) C1C7.A02(null, fbUserSession, 66092);
        C1727985d c1727985d = (C1727985d) C1C7.A02(null, fbUserSession, 67618);
        int i3 = i + iMin;
        for (int i4 = i; i4 < i3; i4++) {
            C29X c29xA00 = A00(i4 - i);
            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) list.get(i4);
            C18O.A1P(interfaceC164647mX, 3, abstractC188088tg);
            C24750yX.A0G(c1727985d, 8);
            C25078Bq7 c25078Bq7 = new C25078Bq7();
            c25078Bq7.A00 = fbUserSession;
            c25078Bq7.A01 = c29xA00;
            c25078Bq7.A04 = interfaceC164647mX;
            c25078Bq7.A07 = list;
            c25078Bq7.A03 = c27016CnS;
            c25078Bq7.A06 = abstractC188088tg;
            c25078Bq7.A05 = c1727985d;
            c25078Bq7.A02 = (C26513Cem) C272118f.A01(83103);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass273A01.A2P(c25078Bq7);
        }
        while (iMin < 3) {
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            AbstractC49322Fi.A00(c26uA01, A00(iMin));
            anonymousClass273A01.A2P(c26uA01.A00);
            iMin++;
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.InterfaceC163577kg
    public Class BH9() {
        return C109115Ag.class;
    }
}
