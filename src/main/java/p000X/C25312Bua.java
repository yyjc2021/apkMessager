package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Bua */
/* loaded from: classes6.dex */
public final class C25312Bua extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27610CyY A02;

    public C25312Bua() {
        super("CryptoKeysParticipantsList");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1236685267) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C41681s6 c41681s6 = c89744Gn.A00.A00;
        C24750yX.A0G(c41681s6, 0);
        new C14530dk().Bd4(c41681s6.A0C, C0C4.A04("https://www.facebook.com/help/786613221989782?ref=rp_calling"));
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC51172Oe enumC51172OeBJY;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        C27610CyY c27610CyY = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, migColorScheme, c27610CyY);
        AbstractC22352AkD.A1I(c41681s6);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0Y(1.0f);
        BZC bzcA05 = C25466Bx4.A05(c41681s6);
        bzcA05.A2P(fbUserSession);
        Context context = c41681s6.A0C;
        bzcA05.A2Q(context.getResources().getString(2132031893));
        bzcA05.A01.A08 = true;
        AbstractC165617oR.A1G(bzcA05, EnumC45451zD.A06);
        c26uA01.A2O(bzcA05);
        C2HE c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o.A2h(2132031894);
        c2heA0o.A2b();
        c2heA0o.A2V();
        c2heA0o.A2p(migColorScheme);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC22355AkG.A1F(c2heA0o, enumC45451zD);
        c2heA0o.A2D(true);
        AbstractC165607oQ.A1L(c26uA01, c2heA0o);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0Y(1.0f);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2a(true);
        c2SdA05.A0Z(1.0f);
        AbstractC22358AkJ.A1L(new C2SW(), new C2SY(new C44241wy(null, null, null, EnumC44251wz.A03, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false), c2SdA05);
        C22600AoJ c22600AoJ = new C22600AoJ();
        c22600AoJ.A00 = fbUserSession;
        ImmutableList immutableList = c27610CyY.A01(fbUserSession).A01;
        C24750yX.A0C(immutableList);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            CYW cyw = (CYW) it.next();
            C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
            c1083656wA0c.A08 = cyw.A00;
            c1083656wA0c.A08(cyw.A03);
            c1083656wA0c.A05(migColorScheme);
            InterfaceC78183kB interfaceC78183kB = cyw.A00;
            String strA0l = (interfaceC78183kB == null || (enumC51172OeBJY = interfaceC78183kB.BJY()) == null || enumC51172OeBJY.ordinal() != 14) ? cyw.A03 : AbstractC93744aC.A0l(context.getResources(), cyw.A03, 2132031885);
            C24750yX.A0C(strA0l);
            c1083656wA0c.A0A = strA0l;
            c1083656wA0c.A04 = new C22959AuW(19, fbUserSession, cyw, c27610CyY);
            AbstractC22355AkG.A1S(c1083656wA0c, AbstractC22601AoK.A01(EnumC45771zl.SIZE_32, migColorScheme, ""));
            builder.add((Object) AbstractC22353AkE.A0W(c1083656wA0c));
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        List listA0t = c22600AoJ.A01;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c22600AoJ.A01 = listA0t;
        }
        listA0t.add(immutableListA01);
        AbstractC22358AkJ.A1K(c22600AoJ, c2SdA05, 0);
        c26uA012.A2O(c2SdA05);
        C51542Pz c51542PzA05 = C51532Py.A05(c41681s6);
        c51542PzA05.A2R(0);
        c51542PzA05.A2P(0.5f);
        c51542PzA05.A2Q(migColorScheme.CsG(C29V.A05));
        c26uA012.A2O(c51542PzA05);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A0L();
        AbstractC22355AkG.A1F(c26uA013, enumC45451zD);
        C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
        AbstractC22356AkH.A1N(c2heA0o2, 2132031895);
        c2heA0o2.A2p(migColorScheme);
        c2heA0o2.A2D(true);
        c26uA013.A2O(c2heA0o2);
        C2HE c2heA0o3 = AbstractC165607oQ.A0o(c41681s6, false);
        c2heA0o3.A2h(2132031896);
        c2heA0o3.A2Z();
        AbstractC22352AkD.A1N(c2heA0o3);
        c2heA0o3.A1a(c41681s6.A0E(C25312Bua.class, "CryptoKeysParticipantsList", -1236685267));
        c2heA0o3.A2p(migColorScheme);
        AbstractC165607oQ.A1M(c2heA0o3);
        c26uA013.A2O(c2heA0o3);
        c22826AsKA05.A2Q(c26uA013);
        c22826AsKA05.A01.A09 = true;
        c26uA012.A2O(c22826AsKA05);
        AbstractC88894Cm abstractC88894CmA01 = AbstractC474926y.A01(c41681s6, null);
        abstractC88894CmA01.A0Y(1.0f);
        c26uA012.A2O(abstractC88894CmA01);
        c26uA01.A2O(c26uA012);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }
}
