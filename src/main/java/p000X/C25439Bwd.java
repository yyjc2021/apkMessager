package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25439Bwd extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E7X A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    public C25439Bwd() {
        super("AvatarQuickReactionsPickerLayout");
    }

    @NeverInline
    public static final void A05(FbUserSession fbUserSession, C41681s6 c41681s6) {
        D4G.A00(fbUserSession, (D4G) AbstractC272018e.A05(82486), new C28365DWi(c41681s6), C17700kr.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        C26u c26uA01;
        C26u c26uA012;
        C25564Bye c25564Bye = (C25564Bye) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        List list = c25564Bye.A01;
        boolean z = c25564Bye.A02;
        AbstractC22360AkL.A1O(fbUserSession, list);
        if (z) {
            C1C7.A02(null, fbUserSession, 67754);
            if (C18N.A1X(C1CO.A08(), 36317113879375910L)) {
                boolean z2 = list.isEmpty();
                c26uA01 = C26D.A01(c41681s6, null, 0);
                BWW bwwA05 = C25483BxL.A05(c41681s6);
                C59F c59f = new C59F();
                c59f.A01 = AbstractC22358AkJ.A04(c41681s6.A0C) == 2 ? 7 : 4;
                bwwA05.A01.A0A = c59f.ACS();
                C1GE c1ge = C1GE.A02;
                bwwA05.A01.A07 = c41681s6.A0D(C25439Bwd.class, "AvatarQuickReactionsPickerLayout", 1357096896);
                C89744Gn c89744GnA06 = c41681s6.A06(c1ge, C25439Bwd.class, "AvatarQuickReactionsPickerLayout", AnonymousClass001.A1Z(i), -1365100522);
                C25483BxL c25483BxL = bwwA05.A01;
                c25483BxL.A08 = c89744GnA06;
                bwwA05.A0b(100.0f);
                bwwA05.A0q(100.0f);
                c25483BxL.A0B = true;
                c26uA01.A2O(bwwA05);
                if (z2) {
                    c26uA012 = C26D.A01(c41681s6, null, 0);
                    c26uA012.A2V();
                    c26uA012.A0R();
                    c26uA012.A0b(100.0f);
                    c26uA012.A0q(100.0f);
                    C22408Al8 c22408Al8A08 = C22408Al8.A08(c41681s6, fbUserSession, 16);
                    IKZ ikz = new IKZ();
                    ikz.A00 = fbUserSession;
                    ikz.A01 = c22408Al8A08;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c26uA012.A2P(ikz);
                } else {
                    c26uA012 = null;
                }
                c26uA01.A2O(c26uA012);
                c26uA01.A0q(100.0f);
                c26uA01.A0b(100.0f);
                c26uA01.A1l(c41681s6.A0C(C25439Bwd.class, "AvatarQuickReactionsPickerLayout"));
                c26uA01.A1f(c41681s6.A09(C25439Bwd.class, "AvatarQuickReactionsPickerLayout"));
            }
        } else {
            c26uA01 = C26D.A00(c41681s6);
            c26uA01.A0q(100.0f);
            c26uA01.A0b(100.0f);
        }
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1932591986:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c1gf.A00.A0I();
                FbUserSession fbUserSession = ((C25439Bwd) c4aq).A00;
                C24750yX.A0G(fbUserSession, 1);
                ((C26823Ck8) C1C7.A02(null, fbUserSession, 82487)).A00 = null;
                return null;
            case -1365100522:
                C27094Col c27094Col = (C27094Col) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s6 = c1gf2.A00;
                C44101wk c44101wk = c27094Col.A00;
                String str = c27094Col.A01;
                C25439Bwd c25439Bwd = (C25439Bwd) c4aq2;
                C25564Bye c25564Bye = (C25564Bye) AbstractC165617oR.A0K(c41681s6);
                E7X e7x = c25439Bwd.A01;
                MigColorScheme migColorScheme = c25439Bwd.A02;
                String str2 = c25439Bwd.A03;
                FbUserSession fbUserSession2 = c25439Bwd.A00;
                List<BWS> list = c25564Bye.A01;
                AbstractC22363AkO.A1V(e7x, migColorScheme, str2, fbUserSession2, list);
                AbstractC22360AkL.A1Q(c44101wk, str);
                C1C7.A02(null, fbUserSession2, 67754);
                boolean zA1X = C18N.A1X(C1CO.A08(), 36317113879048228L);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (zA1X) {
                    for (BWS bws : list) {
                        if (C24750yX.areEqual(bws.emoji.A00(), str) || AbstractC18130li.A0V(bws.label, str, false)) {
                            boolean zAreEqual = C24750yX.areEqual(bws.emoji.A00(), str2);
                            BWR bwr = new BWR();
                            bwr.sticker = bws;
                            bwr.active = zAreEqual;
                            bwr.urlWithFallback = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(bwr);
                        }
                    }
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                }
                C25609BzN c25609BzN = new C25609BzN();
                c25609BzN.A03 = new C28362DWf(e7x);
                c25609BzN.A01 = AbstractC50172Iv.A05(20.0f, migColorScheme.BCk());
                c25609BzN.A02 = AbstractC50172Iv.A03(20.0f, 0, migColorScheme.BCk());
                c25609BzN.A04 = arrayListA0t;
                c25609BzN.A00 = 1;
                return c25609BzN;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 1357096896:
                C1GF c1gf3 = c89744Gn.A00;
                C4AQ c4aq3 = c1gf3.A01;
                C41681s6 c41681s62 = c1gf3.A00;
                C89744Gn c89744Gn2 = ((C26740Cin) obj).A00;
                C25439Bwd c25439Bwd2 = (C25439Bwd) c4aq3;
                FbUserSession fbUserSession3 = c25439Bwd2.A00;
                MigColorScheme migColorScheme2 = c25439Bwd2.A02;
                C24750yX.A0G(c41681s62, 0);
                C18P.A1I(fbUserSession3, migColorScheme2);
                C24750yX.A0G(c89744Gn2, 3);
                C480129k c480129kA05 = C29h.A05(c41681s62);
                c480129kA05.A2P(fbUserSession3);
                C35293Gpa c35293Gpa = new C35293Gpa(c41681s62, c89744Gn2, 0);
                C29h c29h = c480129kA05.A01;
                c29h.A05 = c35293Gpa;
                AbstractC22356AkH.A1I(c480129kA05, migColorScheme2);
                c29h.A00 = 3;
                c29h.A0C = false;
                AbstractC165617oR.A1C(c480129kA05, EnumC45451zD.A05);
                c480129kA05.A15(migColorScheme2.AlR());
                return c480129kA05.A2N();
            case 1803022739:
                C1GF c1gf4 = c89744Gn.A00;
                C4AQ c4aq4 = c1gf4.A01;
                C25564Bye c25564Bye2 = (C25564Bye) AbstractC165617oR.A0K(c1gf4.A00);
                FbUserSession fbUserSession4 = ((C25439Bwd) c4aq4).A00;
                E6S e6s = c25564Bye2.A00;
                C18P.A1I(fbUserSession4, e6s);
                ((C26823Ck8) C1C7.A02(null, fbUserSession4, 82487)).A00 = e6s;
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25564Bye();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25564Bye c25564Bye = (C25564Bye) abstractC64162vT;
        FbUserSession fbUserSession = this.A00;
        C18O.A1N(c41681s6, 0, fbUserSession);
        C17700kr c17700kr = C17700kr.A00;
        C3RQ c3rq = new C3RQ(fbUserSession, c41681s6);
        A05(fbUserSession, c41681s6);
        c25564Bye.A01 = c17700kr;
        c25564Bye.A02 = false;
        c25564Bye.A00 = c3rq;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A03};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
