package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class EvY extends C1H4 {
    public FbUserSession A00;
    public C33876FxQ A01;
    public MigColorScheme A02;
    public ImmutableList A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A00;
        C8JM c8jm = (C8JM) AbstractC29061Hl.A06(fbUserSession, 68187);
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(fbUserSession, 16670);
        C56332fO c56332fOA00 = C8JM.A00(c8jm, "open_active_participants_list");
        if (c56332fOA00 != null) {
            c56332fOA00.A0C("links_link_url", C8JM.A02(c8jm));
            c56332fOA00.Beo();
        }
        AbstractC165627oS.A1P(C78343kV.A03, "open_active_participants_list", C8JM.A02(c8jm));
        ImmutableList immutableList = this.A03;
        MigColorScheme migColorScheme = this.A02;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            String str = userA0Z.A0a.displayName;
            if (str == null) {
                throw AnonymousClass001.A0O();
            }
            c1083656wA0c.A08(str);
            ECG.A1N(c1083656wA0c, userA0Z.A17);
            c1083656wA0c.A05(migColorScheme);
            c1083656wA0c.A08 = c36571hz.A0K(userA0Z.A0n);
            arrayListA1R.add(c1083656wA0c.A00());
        }
        ImmutableList immutableListA0d = C18N.A0d(arrayListA1R);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61672qw(C0RG.A01, 100.0f, 0));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A00 = C1GB.A00(c41681s6);
        C33876FxQ c33876FxQ = this.A01;
        C29X c29xA0N = AbstractC22362AkN.A0N(null, 30.0d, 0);
        C41681s6 c41681s62 = c2h4A00.A00;
        C2H4 c2h4A002 = C1GB.A00(c41681s62);
        C41681s6 c41681s63 = c2h4A002.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        c2heA05.A2h(2132024800);
        c2heA05.A2X();
        c2heA05.A2U();
        c2heA05.A0K();
        c2heA05.A2Q();
        c2heA05.A2g(2);
        c2heA05.A10(60.0f);
        AbstractC22358AkJ.A1H(c2h4A002, migColorScheme, c2heA05);
        C49332Fj c49332Fj = new C49332Fj(new C22819AsD(c33876FxQ, 26));
        String strA0C = c41681s63.A0E.A0C(2132024799);
        if (strA0C == null) {
            strA0C = "";
        }
        C2GD c2gd = C2GD.ABSOLUTE;
        Integer num = C0RG.A0Y;
        c2h4A002.A00(new C25040BpV(c49332Fj, C61682qx.A00(C61692qy.A01(null, num, c2gd, 1), num, 1, 9221401712017801216L), EnumC94054aj.A02, migColorScheme, strA0C, "", true));
        c2h4A00.A00(C2H5.A0W(c41681s62, c2h4A002, c29xA0N));
        C2Sd c2SdA05 = C2SV.A05(c41681s62);
        AbstractC22352AkD.A1I(c41681s62);
        C22600AoJ c22600AoJ = new C22600AoJ();
        c22600AoJ.A00 = fbUserSession;
        ECJ.A0n(c22600AoJ).add(immutableListA0d);
        c2SdA05.A2W(c22600AoJ);
        c2SdA05.A2a(true);
        c2SdA05.A0K();
        return AbstractC165607oQ.A0Y(c2SdA05.A2N(), c41681s6, c2h4A00, c29xA0d);
    }
}
