package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Ex5 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33793Fvo A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C31051EgG A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C34400GPo A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public F4D A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public Ex5() {
        super("MSGRSupportInboxDetailActionListComponent");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:27:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bb A[SYNTHETIC] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A05;
        C31051EgG c31051EgG = this.A02;
        F4D f4d = this.A04;
        C34400GPo c34400GPo = this.A03;
        C33793Fvo c33793Fvo = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC22363AkO.A1V(migColorScheme, c31051EgG, f4d, c34400GPo, c33793Fvo);
        if (c31051EgG.A0t(1051363449) == null || AbstractC165607oQ.A0x(c31051EgG, C31647EqA.class, -1305527904, -1363216081).isEmpty()) {
            return new C479929i();
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2q(c31051EgG.A0t(1051363449));
        c2heA05.A2U();
        c2heA05.A2p(migColorScheme);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        c2heA05.A1t(anonymousClass277, 16.0f);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.END;
        c2heA05.A1t(anonymousClass2772, 16.0f);
        c2heA05.A0x(9.0f);
        c2heA05.A2Y();
        c2heA05.A2D(zA0Q);
        c26uA01.A2O(c2heA05);
        int size = AbstractC165607oQ.A0x(c31051EgG, C31647EqA.class, -1305527904, -1363216081).size();
        for (int i = 0; i < size; i++) {
            C31647EqA c31647EqA = (C31647EqA) AbstractC93744aC.A0g(AbstractC165607oQ.A0x(c31051EgG, C31647EqA.class, -1305527904, -1363216081), i);
            String strA0v = c31647EqA.A0w().A0w().A0v(GraphQLStringDefUtil.A00(), "GraphQLSupportInboxItemActionNameID", -193759674);
            if (strA0v != null) {
                switch (strA0v.hashCode()) {
                    case -1717948993:
                        if (strA0v.equals("OPEN_MESSENGER_COMMUNITY_STANDARDS")) {
                            C31991Ewv c31991Ewv = new C31991Ewv();
                            C31805Etg c31805Etg = new C31805Etg(c31991Ewv, c41681s6, 0, 0);
                            String[] strArr = {"actionClickListener", "colorScheme", "fbUserSession", "model"};
                            c31805Etg.A03 = strArr;
                            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                            c31805Etg.A02 = bitSetA1D;
                            c31805Etg.A01 = c31991Ewv;
                            c31805Etg.A00 = c41681s6;
                            bitSetA1D.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c31991Ewv.A00 = fbUserSession;
                            bitSetA1D.set(2);
                            c31991Ewv.A02 = f4d;
                            bitSetA1D.set(0);
                            c31991Ewv.A03 = migColorScheme;
                            bitSetA1D.set(zA0Q ? 1 : 0);
                            c31991Ewv.A01 = c31647EqA;
                            AbstractC93744aC.A1G(c31805Etg, bitSetA1D, strArr, 3, 4);
                            c1gb = c31805Etg.A01;
                            if (c1gb == null) {
                                c26uA01.A2P(c1gb);
                                if (i < ECF.A06(AbstractC165607oQ.A0x(c31051EgG, C31647EqA.class, -1305527904, -1363216081))) {
                                    AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                    anonymousClass273A01.A0a(1.0f);
                                    anonymousClass273A01.A1s(anonymousClass277, 48.0f);
                                    anonymousClass273A01.A1s(anonymousClass2772, 16.0f);
                                    anonymousClass273A01.A15(migColorScheme.Aw9());
                                    AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            break;
                        }
                    case -1104620311:
                        if (!strA0v.equals("MUTE_CONVERSATION")) {
                            break;
                        } else {
                            Ex1 ex1 = new Ex1();
                            C31809Etk c31809Etk = new C31809Etk(ex1, c41681s6, 0, 0);
                            String[] strArr2 = {"actionClickListener", "colorScheme", "fbUserSession", "model", "presenter"};
                            c31809Etk.A03 = strArr2;
                            BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
                            c31809Etk.A02 = bitSetA1D2;
                            c31809Etk.A01 = ex1;
                            c31809Etk.A00 = c41681s6;
                            bitSetA1D2.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ex1.A00 = fbUserSession;
                            bitSetA1D2.set(2);
                            ex1.A03 = f4d;
                            bitSetA1D2.set(0);
                            ex1.A04 = migColorScheme;
                            bitSetA1D2.set(zA0Q ? 1 : 0);
                            ex1.A02 = c34400GPo;
                            bitSetA1D2.set(4);
                            ex1.A01 = c31647EqA;
                            AbstractC93744aC.A1G(c31809Etk, bitSetA1D2, strArr2, 3, 5);
                            c1gb = c31809Etk.A01;
                            if (c1gb == null) {
                            }
                        }
                        break;
                    case 892055203:
                        if (!strA0v.equals("MESSENGER_APPEAL_REPORT_DECISION")) {
                            break;
                        } else {
                            Ex2 ex2 = new Ex2();
                            C31810Etl c31810Etl = new C31810Etl(ex2, c41681s6, 0, 0);
                            String[] strArr3 = {"actionClickListener", "colorScheme", "fbUserSession", "gatingUtil", "model"};
                            c31810Etl.A03 = strArr3;
                            BitSet bitSetA1D3 = AbstractC93734aB.A1D(5);
                            c31810Etl.A02 = bitSetA1D3;
                            c31810Etl.A01 = ex2;
                            c31810Etl.A00 = c41681s6;
                            bitSetA1D3.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ex2.A00 = fbUserSession;
                            bitSetA1D3.set(2);
                            ex2.A03 = f4d;
                            bitSetA1D3.set(0);
                            ex2.A04 = migColorScheme;
                            bitSetA1D3.set(zA0Q ? 1 : 0);
                            ex2.A02 = c31647EqA;
                            bitSetA1D3.set(4);
                            ex2.A01 = c33793Fvo;
                            AbstractC93744aC.A1G(c31810Etl, bitSetA1D3, strArr3, 3, 5);
                            c1gb = c31810Etl.A01;
                            if (c1gb == null) {
                            }
                        }
                        break;
                    case 1801227357:
                        if (!strA0v.equals("BLOCK_USER")) {
                            break;
                        } else {
                            Ex0 ex0 = new Ex0();
                            C31804Etf c31804Etf = new C31804Etf(ex0, c41681s6, 0, 0);
                            String[] strArr4 = {"actionClickListener", "colorScheme", "fbUserSession", "model", "presenter"};
                            c31804Etf.A03 = strArr4;
                            BitSet bitSetA1D4 = AbstractC93734aB.A1D(5);
                            c31804Etf.A02 = bitSetA1D4;
                            c31804Etf.A01 = ex0;
                            c31804Etf.A00 = c41681s6;
                            bitSetA1D4.clear();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            ex0.A00 = fbUserSession;
                            bitSetA1D4.set(2);
                            ex0.A03 = f4d;
                            bitSetA1D4.set(0);
                            ex0.A04 = migColorScheme;
                            bitSetA1D4.set(zA0Q ? 1 : 0);
                            ex0.A02 = c34400GPo;
                            bitSetA1D4.set(4);
                            ex0.A01 = c31647EqA;
                            AbstractC93744aC.A1G(c31804Etf, bitSetA1D4, strArr4, 3, 5);
                            c1gb = c31804Etf.A01;
                            if (c1gb == null) {
                            }
                        }
                        break;
                }
            }
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A05, this.A00, this.A01, this.A02, this.A03};
    }
}
