package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Bj2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24639Bj2 extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public InterfaceC36401HRb A02;
    public List A03;
    public Set A04;
    public Function1 A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C22605AoO.A01(this, 43));
        C2JG c2jgA002 = C2JB.A00(c479229a, C29478DtH.A00);
        C41681s6 c41681s6 = c479229a.A06;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2X(c41681s6.A0P(2132033057));
        c93934aXA05.A2b(true);
        c93934aXA05.A2a(false);
        MigColorScheme migColorScheme = this.A01;
        c93934aXA05.A2T(migColorScheme);
        int i = AbstractC93944aY.A00;
        DBA dba = new DBA(c41681s6.A0P(2132033053));
        dba.A03 = c41681s6.A0P(2132033054);
        DBA.A07(dba, c2jgA00, 89);
        dba.A05 = true;
        DBA.A04(c93934aXA05, dba);
        c93934aXA05.A2V(this.A02);
        arrayListA0t.add(c93934aXA05.A2N());
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s6);
        List list = this.A03;
        C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(this.A00, 16670);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ParticipantInfo participantInfo = AbstractC93734aB.A0j(it).A05;
            UserKey userKey = participantInfo.A0G;
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A00 = new Random().nextLong();
            c1083656wA0c.A08 = c36571hz.A0K(userKey);
            String str = participantInfo.A0A.A00;
            c1083656wA0c.A08(String.valueOf(str));
            c1083656wA0c.A04(EnumC1083756x.MEDIUM);
            MigColorScheme migColorScheme2 = this.A01;
            c1083656wA0c.A05(migColorScheme2);
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) C24750yX.A07(AbstractC26529CfD.A00(new DSK(userKey, c2jgA00, 2), migColorScheme2, String.valueOf(str), 0, ((Set) c2jgA00.A00()).contains(userKey.f3830id))));
            C24750yX.A0C(immutableListCopyOf);
            c1083656wA0c.A06(immutableListCopyOf);
            c1083656wA0c.A0C = true;
            AbstractC22354AkF.A1V(c1083656wA0c, builderA0x);
        }
        C22957AuU.A07(c22957AuUA05, builderA0x);
        c22957AuUA05.A01.A04 = true;
        c22957AuUA05.A01.A02 = new C51982Sb(null, null, new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false), 1, Integer.MIN_VALUE, false, false);
        c22957AuUA05.A0x(AbstractC165627oS.A1Y(c2jgA002) ? 124.0f : 0.0f);
        AbstractC22355AkG.A1H(c22957AuUA05, C29975E3q.A01(c2jgA002, 26));
        c22957AuUA05.A0D();
        C22945AuI c22945AuI = c22957AuUA05.A01;
        if (c22945AuI != null) {
            arrayListA0t.add(c22945AuI);
        }
        if (AbstractC165627oS.A1Y(c2jgA002)) {
            String strA0P = c41681s6.A0P(2132033056);
            String strA0P2 = c41681s6.A0P(2132033055);
            C29Y c29y = C29X.A02;
            C29X c29xA0R = AbstractC22362AkN.A0R(null, AbstractC165607oQ.A0s(C0RG.A0I, 0, AbstractC165627oS.A0G()));
            C28u c28u = C28u.CENTER;
            Integer num = C0RG.A00;
            arrayListA0t.add(new C25096BqP(null, C22538AnI.A00(c2jgA00, this, 43), C61672qw.A00(AbstractC165637oT.A0I(C61692qy.A01(c29xA0R, num, c28u, 1), 0.0d, 1), num, 90.0f, 0), EnumC112645Ps.A03, EnumC94054aj.A02, migColorScheme, strA0P, strA0P2, true));
        }
        return new C26T(null, null, null, null, null, arrayListA0t, false);
    }
}
