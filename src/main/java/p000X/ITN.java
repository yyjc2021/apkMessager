package p000X;

import android.content.Context;
import android.text.Layout;
import android.widget.Button;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;
import com.facebook.payments.checkout.errors.dialog.PaymentsErrorActionDialog;
import java.util.BitSet;

/* loaded from: classes8.dex */
public final class ITN extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JOD A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public ITN() {
        super("ContactUsComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC36441HSw.A07(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        Context context;
        EnumC41571rt enumC41571rt;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1840947730) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            String str = ((C27484Cvt) obj).A01;
            JOD jod = ((ITN) c4aq).A02;
            if (jod != null) {
                PaymentsErrorActionDialog paymentsErrorActionDialog = jod.A00;
                paymentsErrorActionDialog.A08 = str;
                boolean zA0A = AbstractC29281Ij.A0A(str);
                Button button = paymentsErrorActionDialog.A02.A00.A0J;
                if (zA0A) {
                    button.setEnabled(false);
                    context = paymentsErrorActionDialog.A00;
                    enumC41571rt = EnumC41571rt.A0a;
                } else {
                    button.setEnabled(true);
                    context = paymentsErrorActionDialog.A00;
                    enumC41571rt = EnumC41571rt.A01;
                }
                AbstractC36436HSr.A10(context, button, enumC41571rt, C41601rw.A02);
            }
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22360AkL.A0S(str), "updateState:ContactUsComponent.updateCurrentMessageSize");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        IW4 iw4 = (IW4) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        int i = this.A00;
        String str = this.A04;
        boolean z = this.A06;
        String str2 = this.A03;
        boolean z2 = this.A05;
        Integer num = iw4.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C38394IJr c38394IJrA05 = IVH.A05(c41681s6);
        c38394IJrA05.A2P(fbUserSession);
        c38394IJrA05.A00.A06 = ((AbstractC88894Cm) c38394IJrA05).A02.A0C(2132021269);
        BitSet bitSet = c38394IJrA05.A02;
        bitSet.set(1);
        c38394IJrA05.A2O(130);
        AbstractC88894Cm.A03(bitSet, c38394IJrA05.A03);
        c38394IJrA05.A0D();
        c26uA012.A2P(c38394IJrA05.A00);
        C37919I0p c37919I0pA00 = AbstractC40399JCq.A00(c41681s6);
        c37919I0pA00.A00 = EnumC40084Izy.A02;
        c37919I0pA00.A07 = c41681s6.A0E.A0C(2132021266);
        c37919I0pA00.A05 = str;
        AnonymousClass271 anonymousClass271 = null;
        c37919I0pA00.A02 = new C41627Jki(null, null, AnonymousClass001.A0t(), 1, Integer.MAX_VALUE, 1, z2);
        c37919I0pA00.A03 = c41681s6.A0E(ITN.class, "ContactUsComponent", 1840947730);
        AbstractC42040JuP.A0B(CallerContext.A08, c37919I0pA00, c26uA012);
        C38394IJr c38394IJrA052 = IVH.A05(c41681s6);
        c38394IJrA052.A2P(fbUserSession);
        c38394IJrA052.A2Q(AbstractC10760Rg.A0h(num.toString(), "/", i));
        c38394IJrA052.A2O(205);
        c38394IJrA052.A00.A03 = Layout.Alignment.ALIGN_OPPOSITE;
        c38394IJrA052.A1r(AnonymousClass277.RIGHT);
        c26uA012.A2O(c38394IJrA052);
        AbstractC88894Cm abstractC88894CmA05 = null;
        if (z) {
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            C2GG c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2S(C01892.fb_ic_caution_triangle_outline_16);
            c2ggA05.A2P(AbstractC22353AkE.A03(c41681s6.A0C, EnumC41571rt.A0z));
            c2ggA05.A0F();
            anonymousClass273A01.A2O(c2ggA05);
            C38394IJr c38394IJrA053 = IVH.A05(c41681s6);
            c38394IJrA053.A2P(fbUserSession);
            c38394IJrA053.A2O(183);
            c38394IJrA053.A1r(AnonymousClass277.LEFT);
            c38394IJrA053.A2Q(str2);
            anonymousClass273A01.A2P(C38394IJr.A06(c38394IJrA053));
            anonymousClass273A01.A1r(AnonymousClass277.TOP);
            anonymousClass271 = anonymousClass273A01.A00;
        }
        c26uA012.A2P(anonymousClass271);
        c26uA012.A1t(AnonymousClass277.ALL, 8.0f);
        AbstractC36440HSv.A14(c26uA012, c41681s6);
        c26uA01.A2O(c26uA012);
        if (z2) {
            abstractC88894CmA05 = C1071851s.A05(c41681s6, C01942._name_removed__res_0x7f1f06c6);
            abstractC88894CmA05.A0R();
            abstractC88894CmA05.A0G();
            abstractC88894CmA05.A0L();
            AbstractC22356AkH.A1C(abstractC88894CmA05);
        }
        c26uA01.A2O(abstractC88894CmA05);
        c26uA01.A2Q(C28u.STRETCH);
        c26uA01.A2V();
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW4();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((IW4) abstractC64162vT).A00 = AbstractC93734aB.A10();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A04, Boolean.valueOf(this.A05), Integer.valueOf(this.A00), Boolean.valueOf(this.A06)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
