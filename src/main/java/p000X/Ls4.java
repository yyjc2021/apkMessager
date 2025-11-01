package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes9.dex */
public final class Ls4 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52082Sn A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C47729MnE A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    public Ls4() {
        super("AccountLoginRecSelectAccountRootComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        FbUserSession fbUserSession = this.A00;
        AbstractC48665NFq abstractC48665NFq = this.A03;
        ImmutableList immutableList = this.A04;
        C52082Sn c52082Sn = this.A01;
        int size = View.MeasureSpec.getSize(i2);
        C26u c26uA0N = AbstractC44814L6t.A0N(c41681s6);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA0N, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        C18O.A13(c26uA0N, enumC45451zD, anonymousClass2772);
        c26uA0N.A10(AbstractC165607oQ.A02(enumC45451zD));
        c26uA0N.A19(size);
        C18O.A13(c26uA0N, enumC45451zD, anonymousClass277);
        C46134Lro c46134LroA07 = C46134Lro.A07(fbUserSession, c41681s6, abstractC48665NFq);
        c46134LroA07.A2P(2132017838);
        C46132Lrm c46132LrmA06 = C46134Lro.A06(fbUserSession, c26uA0N, c41681s6, abstractC48665NFq, c46134LroA07);
        c46132LrmA06.A2O(2132017837);
        C46132Lrm.A06(c26uA0N, c46132LrmA06);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2a(true);
        c2SdA05.A2X(c52082Sn);
        c2SdA05.A0K();
        c2SdA05.A0Z(0.0f);
        new C44101wk(c41681s6);
        C25590Bz4 c25590Bz4 = new C25590Bz4();
        c25590Bz4.A00 = fbUserSession;
        if (immutableList != null) {
            List listA0t = c25590Bz4.A01;
            if (listA0t == Collections.EMPTY_LIST) {
                listA0t = AnonymousClass001.A0t();
                c25590Bz4.A01 = listA0t;
            }
            listA0t.add(immutableList);
        }
        c2SdA05.A2W(c25590Bz4);
        c26uA0N.A2P(c2SdA05.A2N());
        float fA02 = AbstractC165607oQ.A02(EnumC45451zD.A03);
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A2P(2132017821);
        bzlA0J.A2A("not_my_accounts_button");
        bzlA0J.A1s(anonymousClass277, fA02);
        bzlA0J.A1s(anonymousClass2772, 0.0f);
        AbstractC44812L6r.A1P(c26uA0N, c41681s6.A0E(Ls4.class, "AccountLoginRecSelectAccountRootComponent", -1880424122), bzlA0J);
        return c26uA0N.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C46203LtD c46203LtD;
        Context context;
        int i = c89744Gn.A01;
        if (i == -1880424122) {
            C47729MnE c47729MnE = ((Ls4) c89744Gn.A00.A01).A02;
            if (c47729MnE != null && (context = (c46203LtD = c47729MnE.A00).getContext()) != null) {
                C09a.A00().A06().A0B(context, (Intent) c46203LtD.A04.get());
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01, this.A04, this.A02, this.A03};
    }
}
