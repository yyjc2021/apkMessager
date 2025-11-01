package p000X;

import android.content.Intent;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import java.util.EnumMap;

/* loaded from: classes5.dex */
public final class AAG implements InterfaceC162087iA {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;

    /* JADX WARN: Removed duplicated region for block: B:82:0x00f5  */
    @Override // p000X.InterfaceC162087iA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean CtB(C51K c51k) throws Resources.NotFoundException {
        int intExtra;
        boolean z = false;
        C24750yX.A0G(c51k, 0);
        FbUserSession fbUserSessionA00 = c51k.A00();
        C24750yX.A0C(fbUserSessionA00);
        InterfaceC76673fl interfaceC76673fl = this.A00.A00.A00;
        if (((C40531pn) ((C49W) C1C7.A03(interfaceC76673fl, fbUserSessionA00, 65713))).A00 == 0) {
            z = true;
            int i = 0;
            C273418w.A0G(this.A02);
            long jAxM = C273418w.A0B(this.A03).AxM(AbstractC103204s7.A0j, 0L);
            long jA00 = jAxM > 0 ? C273418w.A00(this.A01) - jAxM : 0L;
            boolean z2 = false;
            if (1 <= jA00 && jA00 < 15552000001L) {
                z2 = true;
            }
            if (z2) {
                C106024yc c106024yc = c51k.A03;
                C99234kL c99234kL = c106024yc.A02;
                if ((!c99234kL.A04(15) ? EnumC106124ym.A01 : null) == EnumC106124ym.A01 && C105944yT.A00(c106024yc.A04) == EnumC106214yv.CONNECTED_UNMETERED) {
                    Intent intentA00 = C99234kL.A00(c99234kL);
                    if (((intentA00 == null || !((intExtra = intentA00.getIntExtra("status", 1)) == 2 || intExtra == 5)) ? null : AnonymousClass513.A01) == AnonymousClass513.A01) {
                        c209279xH = ((C123985sb) AbstractC272018e.A09(interfaceC76673fl, 69391)).A03(fbUserSessionA00) ? new C209279xH(C8I3.AVATAR_SDK_PRESETS, (int) C18N.A0A(C1DO.A0A, C1CO.A08(), 36595376220670724L)) : null;
                        i = 3;
                    }
                } else {
                    i = 1;
                }
            }
            C209279xH c209279xH = new C209279xH(C8I3.THIRD_PARTY, i);
            C209279xH c209279xH2 = new C209279xH(C8I3.MULTIPEER, i);
            C175488Hc c175488Hc = (C175488Hc) C1C7.A03(interfaceC76673fl, fbUserSessionA00, 67691);
            C9Y2 c9y2 = C9Y2.A03;
            C8I5 c8i5 = C8I5.A04;
            EnumMap enumMap = new EnumMap(C8I3.class);
            enumMap.put((EnumMap) c209279xH.A01, (C8I3) c209279xH);
            enumMap.put((EnumMap) c209279xH2.A01, (C8I3) c209279xH2);
            if (c209279xH != null) {
                enumMap.put((EnumMap) c209279xH.A01, (C8I3) c209279xH);
            }
            c175488Hc.A06(new C209399xV(c8i5, c9y2, AbstractC165607oQ.A0y(enumMap), null, null));
        }
        return z;
    }
}
