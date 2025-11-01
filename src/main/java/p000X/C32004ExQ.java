package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import java.util.concurrent.Executor;

/* renamed from: X.ExQ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32004ExQ extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public User A02;

    public C32004ExQ() {
        super("ContactBottomSheetContextLinesComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C32063EyN c32063EyN = (C32063EyN) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        User user = this.A02;
        MigColorScheme migColorScheme = this.A01;
        InterfaceC182638if interfaceC182638if = c32063EyN.A00;
        C18Q.A0W(fbUserSession, user, migColorScheme);
        C271918d c271918dA00 = C271918d.A00(82782);
        Executor executorA18 = ECI.A18();
        if (((AnonymousClass497) C272118f.A01(65648)).Aa9() == C0RG.A00) {
            EDM.A02(((DHW) c271918dA00.get()).A00(fbUserSession, ECF.A1H(user)), c41681s6, executorA18, 19);
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2U();
        EnumC45451zD enumC45451zD = EnumC45451zD.A09;
        c26uA00.A0z(AbstractC165607oQ.A02(enumC45451zD));
        C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, AbstractC22358AkJ.A0y(user), 0);
        c2heA0f.A2a();
        c2heA0f.A2U();
        c2heA0f.A2p(migColorScheme);
        c2heA0f.A2g(2);
        c2heA0f.A2Q();
        AbstractC165617oR.A1G(c2heA0f, enumC45451zD);
        c2heA0f.A2v(true);
        AbstractC165607oQ.A1L(c26uA00, c2heA0f);
        if (interfaceC182638if != null) {
            CharSequence charSequenceAxk = interfaceC182638if.Axk();
            if (charSequenceAxk != null) {
                C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s6, charSequenceAxk, 0);
                c2heA0f2.A2b();
                ECH.A1S(migColorScheme, c2heA0f2);
                c2heA0f2.A2v(false);
                AbstractC165607oQ.A1L(c26uA00, c2heA0f2);
            }
            if (interfaceC182638if.AnY() != null) {
                for (int i = 0; i < interfaceC182638if.AnY().size() && i < 2; i++) {
                    C2HE c2heA0f3 = AbstractC22353AkE.A0f(c41681s6, (CharSequence) AbstractC93744aC.A0g(interfaceC182638if.AnY(), i), 0);
                    c2heA0f3.A2b();
                    c2heA0f3.A2V();
                    c2heA0f3.A2g(4);
                    c2heA0f3.A2p(migColorScheme);
                    c2heA0f3.A2Q();
                    c2heA0f3.A2v(true);
                    AbstractC165607oQ.A1L(c26uA00, c2heA0f3);
                }
            }
        }
        return c26uA00.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C32063EyN();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C32063EyN) abstractC64162vT).A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00, this.A02};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
