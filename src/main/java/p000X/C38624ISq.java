package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.ISq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38624ISq extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public C89744Gn A02;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "item")
    public List A03;

    public C38624ISq() {
        super("FigRadioButtonGroupComponent");
        this.A03 = Collections.emptyList();
        this.A00 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        int iA0N;
        View view;
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1352025495) {
            c41681s6 = c89744Gn.A00.A00;
            iA0N = AbstractC36437HSs.A0N(c89744Gn.A03, 0);
            view = ((C27090Coh) obj).A00;
            C24750yX.A0H(c41681s6, 0, view);
        } else {
            if (i != -1351902487) {
                if (i == -1048037474) {
                    C1GB.A04(c89744Gn, obj);
                }
                return null;
            }
            c41681s6 = c89744Gn.A00.A00;
            iA0N = AbstractC36437HSs.A0N(c89744Gn.A03, 0);
            view = ((C4b5) obj).A00;
            C24750yX.A0H(c41681s6, 0, view);
        }
        C1GB c1gb = c41681s6.A02;
        if (c1gb != null && (c89744Gn2 = ((C38624ISq) c1gb).A02) != null) {
            Integer numValueOf = Integer.valueOf(iA0N);
            C40712JPf c40712JPf = new C40712JPf();
            c40712JPf.A00 = view;
            c40712JPf.A01 = numValueOf;
            c89744Gn2.A00(c40712JPf);
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A01;
        List list = this.A03;
        int i = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(list, 2);
        C26u c26uA00 = C26D.A00(c41681s6);
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            J4B j4b = (J4B) list.get(i2);
            boolean zA1P = AnonymousClass001.A1P(i2, i);
            C89744Gn c89744GnA0G = c41681s6.A0G(C38624ISq.class, "FigRadioButtonGroupComponent", AnonymousClass001.A1Z(i2), -1352025495);
            C38379IJc c38379IJcA05 = IVR.A05(c41681s6);
            c38379IJcA05.A2P(fbUserSession);
            CharSequence charSequence = j4b.A01;
            IVR ivr = c38379IJcA05.A00;
            ivr.A0D = charSequence;
            ivr.A0C = j4b.A00;
            boolean z = j4b.A02;
            c38379IJcA05.A2M(!z);
            C25340Bv2 c25340Bv2 = new C25340Bv2();
            C38301IGc c38301IGc = new C38301IGc(c25340Bv2, c41681s6, 0, 0);
            c38301IGc.A03 = new String[]{"fbUserSession", "type"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(2);
            c38301IGc.A02 = bitSetA1D;
            c38301IGc.A00 = c25340Bv2;
            c38301IGc.A01 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25340Bv2.A01 = fbUserSession;
            bitSetA1D.set(0);
            c25340Bv2.A00 = 4;
            bitSetA1D.set(zA0Q ? 1 : 0);
            c25340Bv2.A04 = zA1P;
            c25340Bv2.A05 = zA1P;
            if (z) {
                c89744GnA0G = null;
            }
            c25340Bv2.A03 = c89744GnA0G;
            c38379IJcA05.A00.A0A = c38301IGc.A2N();
            AbstractC36436HSr.A1P(c38379IJcA05, c41681s6, C38624ISq.class, "FigRadioButtonGroupComponent", AnonymousClass001.A1Z(i2));
            IVR ivrA2N = c38379IJcA05.A2N();
            C24750yX.A0C(ivrA2N);
            c26uA00.A2P(ivrA2N);
        }
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return C18O.A1a(this.A01, this.A03, this.A00);
    }
}
