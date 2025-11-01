package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.8yz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191018yz extends AbstractC63432tz {
    public static final C273418w A03 = C273518x.A00(98439);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22198AhW A01;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A02;

    public C191018yz() {
        super("ContextRepliesComponent");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        List list = this.A02;
        C24750yX.A0I(c41681s6, list);
        int i = (int) (-(AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f19001a) * 0.2d));
        int size = list.size();
        C2S4[] c2s4Arr = new C2S4[size];
        for (int i2 = 0; i2 < size; i2++) {
            String strA0V = AbstractC10760Rg.A0V("ContextualReply", i2);
            EnumC51922Rv enumC51922Rv = AbstractC51872Rq.A04;
            C51932Rw c51932RwA00 = AbstractC51872Rq.A00(enumC51922Rv, strA0V);
            c51932RwA00.A03(C2IU.A00);
            c51932RwA00.A01(0.0f);
            c51932RwA00.A02 = new C2S0(200);
            C51932Rw c51932RwA002 = AbstractC51872Rq.A00(enumC51922Rv, AbstractC10760Rg.A0V("ContextualReply", i2));
            c51932RwA002.A03(C2IU.A08);
            c51932RwA002.A04(new C125505vU(C0RG.A01, i));
            c51932RwA002.A02 = new C51912Ru(150.0d, 8.0d);
            c2s4Arr[i2] = new C123295rH(c51932RwA00, c51932RwA002);
        }
        return new C123295rH((AbstractC51872Rq[]) Arrays.copyOf(c2s4Arr, size), 75);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1755229903) {
            C4AQ c4aq = c89744Gn.A00.A01;
            EJS ejs = (EJS) c89744Gn.A03[0];
            View view = ((C4b5) obj).A00;
            InterfaceC22198AhW interfaceC22198AhW = ((C191018yz) c4aq).A01;
            C24750yX.A0G(ejs, 2);
            if (view != null) {
                view.performHapticFeedback(1);
            }
            if (interfaceC22198AhW == null) {
                return null;
            }
            interfaceC22198AhW.Buk(ejs);
            return null;
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i != 1620922701) {
            return null;
        }
        C4AQ c4aq2 = c89744Gn.A00.A01;
        EJS ejs2 = (EJS) c89744Gn.A03[0];
        View view2 = ((C208549vb) obj).A00;
        InterfaceC22198AhW interfaceC22198AhW2 = ((C191018yz) c4aq2).A01;
        C24750yX.A0J(ejs2, view2);
        if (interfaceC22198AhW2 != null) {
            interfaceC22198AhW2.CDP(view2, ejs2);
        }
        return AnonymousClass001.A0K();
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        List list = this.A02;
        InterfaceC22198AhW interfaceC22198AhW = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        Context context = c41681s6.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66204);
        if (list == null || list.isEmpty()) {
            return null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0T();
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        anonymousClass273A01.A2S(enumC49622Gn);
        anonymousClass273A01.A2F(false);
        anonymousClass273A01.A1d(AbstractC165607oQ.A0b(new C22660ApM(20, list, interfaceC22198AhW)));
        boolean zA1X = C18N.A1X(AbstractC165617oR.A0Q(A03), 72340842839087085L);
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            EJS ejs = (EJS) obj;
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            c26uA01.A16(C01903.msgr_montage_viewer_contextual_reply_pill_background);
            c26uA01.A2R(c28u);
            c26uA01.A1A(C01882._name_removed__res_0x7f19001a);
            C1GE c1ge = C1GE.A03;
            c26uA01.A1a(c41681s6.A06(c1ge, C191018yz.class, "ContextRepliesComponent", new Object[]{ejs}, -1755229903));
            c26uA01.A1g(c41681s6.A06(c1ge, C191018yz.class, "ContextRepliesComponent", new Object[]{ejs}, 1620922701));
            c26uA01.A28("android.widget.Button");
            String str = ejs.A01;
            c26uA01.A2L(c41681s6.A0Q(2132027237, str));
            c26uA01.A2S(enumC49622Gn);
            AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
            c26uA01.A1z(anonymousClass277, 2132344832);
            c26uA01.A21(anonymousClass277, C01882._name_removed__res_0x7f19001b);
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2q(str);
            c2heA05.A2p(migColorSchemeA0Z);
            c2heA05.A2n(C29V.A0G);
            c2heA05.A2g(zA0Q ? 1 : 0);
            c2heA05.A2l(C29W.A02);
            c2heA05.A2o(C29T.A0C);
            if (zA1X) {
                c2heA05.A2f(4.0f);
                C2H9 c2h9 = c2heA05.A01;
                c2h9.A04 = ((AbstractC88894Cm) c2heA05).A02.A01(2.0f);
                c2h9.A0B = context.getColor(C01872._name_removed__res_0x7f180007);
            }
            c26uA01.A2O(c2heA05);
            c26uA01.A2C(AbstractC10760Rg.A0V("ContextualReply", i));
            anonymousClass273A01.A2P(c26uA01.A00);
            i = i2;
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}
