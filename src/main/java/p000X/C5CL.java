package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.5CL */
/* loaded from: classes4.dex */
public final class C5CL extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1086458l A01;

    public C5CL() {
        super("TwoLineListItemModelWrapper");
    }

    public static final C5CN A05(C41681s6 c41681s6, @Prop FbUserSession fbUserSession, @Prop C1086458l c1086458l) {
        C5CO c5coA2N;
        C5CQ c5cqA2N;
        AnonymousClass271 anonymousClass271;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c1086458l, 2);
        C41731sB c41731sB = c41681s6.A0E;
        C5CF c5cf = c1086458l.A04;
        int iA01 = c41731sB.A01(c5cf.A02);
        int iA012 = c41731sB.A01(c5cf.A04);
        int iA013 = c41731sB.A01(c5cf.A06);
        int iA014 = c41731sB.A01(c5cf.A01);
        int iA015 = c41731sB.A01(c5cf.A05);
        int iA016 = c41731sB.A01(c5cf.A00);
        int iA017 = c41731sB.A01(c5cf.A03);
        E7D e7d = c1086458l.A03;
        C79793nF c79793nF = c5cf.A09;
        if (e7d == null) {
            c5coA2N = null;
        } else {
            C5CP c5cpA05 = C5CO.A05(c41681s6);
            c5cpA05.A2P(fbUserSession);
            c5cpA05.A2Q(e7d);
            c5cpA05.A2R(c79793nF);
            c5coA2N = c5cpA05.A2N();
        }
        InterfaceC162287iU interfaceC162287iU = c1086458l.A01;
        C5CG c5cg = c5cf.A07;
        if (interfaceC162287iU == null) {
            c5cqA2N = null;
        } else {
            C5CR c5crA05 = C5CQ.A05(c41681s6);
            c5crA05.A2P(fbUserSession);
            c5crA05.A2Q(interfaceC162287iU);
            c5crA05.A2R(c5cg);
            c5cqA2N = c5crA05.A2N();
        }
        InterfaceC162297iV interfaceC162297iV = c1086458l.A02;
        C5CH c5ch = c5cf.A08;
        if (interfaceC162297iV == null) {
            anonymousClass271 = null;
        } else {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            C5CT c5ctA05 = C5CS.A05(c41681s6);
            c5ctA05.A2P(fbUserSession);
            c5ctA05.A2Q(interfaceC162297iV);
            c5ctA05.A2R(c5ch);
            anonymousClass273A01.A2O(c5ctA05);
            anonymousClass271 = anonymousClass273A01.A00;
        }
        List listA04 = AbstractC29301Ir.A04(new C190778yY(fbUserSession, c41681s6, 9), c1086458l.A05);
        C29X c29x = C29X.A02;
        CharSequence charSequence = c1086458l.A06;
        if (charSequence != null) {
            c29x = new C29X(null, new C61692qy(C0RG.A0N, charSequence, 0));
        }
        C5CN c5cn = new C5CN();
        c5cn.A02 = iA01;
        c5cn.A04 = iA012;
        c5cn.A06 = iA013;
        c5cn.A01 = iA014;
        c5cn.A05 = iA015;
        c5cn.A00 = iA016;
        c5cn.A03 = iA017;
        c5cn.A09 = c5coA2N;
        c5cn.A07 = c5cqA2N;
        c5cn.A08 = anonymousClass271;
        c5cn.A0B = listA04;
        c5cn.A0A = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5cn;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        return A05(c41681s6, this.A00, this.A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
