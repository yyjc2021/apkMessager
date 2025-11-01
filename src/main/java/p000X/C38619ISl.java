package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.ISl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38619ISl extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public C38619ISl() {
        super("FigNTCardFooterComponent");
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

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        J0H j0h;
        FbUserSession fbUserSession = this.A00;
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, l02);
        C24750yX.A0G(c118825ig, 3);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 53);
        String string = l02.getString(55);
        String string2 = l02.getString(58);
        int i = 0;
        if (string2 != null && string2.length() != 0) {
            if (string2.equals("SEE_ALL")) {
                i = 1;
            } else if (string2.equals("SEE_MORE")) {
                i = 2;
            }
        }
        L02 l02B0l = l02.B0l(54);
        if (l02B0l == null) {
            j0h = null;
        } else {
            InterfaceC44453Kwv interfaceC44453KwvA06 = C36597Ha8.A06(l02B0l, c118825ig);
            C187058r7 c187058r7 = new C187058r7();
            interfaceC44453KwvA06.Cj1(new KEN(c187058r7, c41681s6, 3));
            j0h = (J0H) c187058r7.A00;
        }
        boolean z = l02.getBoolean(63, false);
        IUD iud = new IUD();
        C38299IGa c38299IGa = new C38299IGa(iud, c41681s6, 0, 0);
        c38299IGa.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(zA1a ? 1 : 0);
        c38299IGa.A02 = bitSetA1D;
        c38299IGa.A00 = iud;
        c38299IGa.A01 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iud.A02 = fbUserSession;
        bitSetA1D.set(0);
        iud.A05 = string;
        iud.A00 = j0h == null ? 0 : 1;
        iud.A04 = z ? EnumC39738Iu7.A03 : EnumC39738Iu7.A02;
        iud.A03 = j0h;
        c38299IGa.A00.A07 = l02.getBoolean(57, false);
        boolean z2 = l02.getBoolean(56, zA1a);
        IUD iud2 = c38299IGa.A00;
        iud2.A06 = z2;
        iud2.A01 = i;
        c38299IGa.A1a(abstractC41993JtOA05 == null ? null : c41681s6.A0F(C38619ISl.class, "FigNTCardFooterComponent", new Object[]{abstractC41993JtOA05}));
        AbstractC88894Cm.A05(c38299IGa.A02, c38299IGa.A03, zA1a ? 1 : 0);
        c38299IGa.A0D();
        IUD iud3 = c38299IGa.A00;
        C24750yX.A0C(iud3);
        return iud3;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
