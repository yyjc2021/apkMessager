package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ISm, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38620ISm extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38620ISm() {
        super("FigNTCardHeaderComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0014  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) c89744Gn.A03[0];
            if (abstractC41993JtO != null) {
                abstractC41993JtO.A06();
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 2036748691) {
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.5ig, X.Kvr, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.Kwv] */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        L02 l02 = this.A01;
        C118825ig c118825igA06 = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, l02, c118825igA06);
        IUF iuf = new IUF();
        C38300IGb c38300IGb = new C38300IGb(iuf, c41681s6, 0, 0);
        c38300IGb.A03 = new String[]{"fbUserSession", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c38300IGb.A02 = bitSetA1D;
        c38300IGb.A00 = iuf;
        c38300IGb.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iuf.A07 = fbUserSession;
        bitSetA1D.set(0);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825igA06, 53);
        AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c118825igA06, 53);
        String string = l02.getString(65);
        int i = l02.getInt(58, -1);
        String string2 = l02.getString(56);
        int i2 = 0;
        boolean z = l02.getBoolean(63, false);
        boolean z2 = l02.getBoolean(62, false);
        InterfaceC44453Kwv interfaceC44453KwvA06 = null;
        try {
            L02 l02B0l = l02.B0l(55);
            if (l02B0l != null) {
                interfaceC44453KwvA06 = C36597Ha8.A06(l02B0l, c118825igA06);
            }
        } catch (Exception e) {
            AbstractC41934Js0.A00(c118825igA06, e);
        }
        if (string2 != null && string2.length() != 0) {
            i2 = 1;
        } else if (interfaceC44453KwvA06 != null) {
            i2 = 4;
        }
        c38300IGb.A00.A02 = l02.Af3(c118825igA06, 61, 71, AbstractC22353AkE.A03(c118825igA06.A00, EnumC41571rt.A1U));
        try {
            L02 l02B0l2 = l02.B0l(59);
            if (l02B0l2 != null) {
                c118825igA06 = C36597Ha8.A06(l02B0l2, c118825igA06);
                c118825igA06.Cj1(new KEN(c38300IGb, c41681s6, 0));
            }
        } catch (Exception e2) {
            AbstractC41934Js0.A00(c118825igA06, e2);
        }
        if (string == null) {
            string = "";
        }
        IUF iuf2 = c38300IGb.A00;
        iuf2.A0A = string;
        c38300IGb.A02.set(1);
        iuf2.A00 = i2;
        iuf2.A09 = string2;
        iuf2.A01 = i;
        iuf2.A0C = z;
        iuf2.A0B = z2;
        c38300IGb.A00.A08 = abstractC41993JtOA052 == null ? null : c41681s6.A0G(C38620ISm.class, "FigNTCardHeaderComponent", new Object[]{abstractC41993JtOA052}, 2036748691);
        if (interfaceC44453KwvA06 != null) {
            interfaceC44453KwvA06.Cj1(new KEN(c38300IGb, c41681s6, 1));
        }
        c38300IGb.A1a(abstractC41993JtOA05 != null ? c41681s6.A0F(C38620ISm.class, "FigNTCardHeaderComponent", new Object[]{abstractC41993JtOA05}) : null);
        AbstractC88894Cm.A05(c38300IGb.A02, c38300IGb.A03, 2);
        c38300IGb.A0D();
        IUF iuf3 = c38300IGb.A00;
        C24750yX.A0C(iuf3);
        return iuf3;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
