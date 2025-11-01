package p000X;

import android.content.Context;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUt */
/* loaded from: classes8.dex */
public final class C38678IUt extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public SparseArray A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterstitialTrigger A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public QuickPromotionDefinition A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC50471OUi A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Runnable A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C38678IUt() {
        super("QuickPromotionServerRendererComponent");
        this.A07 = true;
    }

    public static C38389IJm A05(C41681s6 c41681s6) {
        C38678IUt c38678IUt = new C38678IUt();
        C38389IJm c38389IJm = new C38389IJm(c38678IUt, c41681s6, 0, 0);
        c38389IJm.A03 = new String[]{"fbUserSession", "interstitialTrigger", "nuxId", "onDismissRunnable", "quickPromotionDefinition"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c38389IJm.A02 = bitSetA1D;
        c38389IJm.A01 = c38678IUt;
        c38389IJm.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38389IJm;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        AbstractC36437HSs.A1R(c45111yWA00, 318185073067333L);
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1707592276) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            Object obj2 = c89744Gn.A03[0];
            C38678IUt c38678IUt = (C38678IUt) c4aq;
            IWY iwy = (IWY) AbstractC165617oR.A0K(c41681s6);
            FbUserSession fbUserSession = c38678IUt.A01;
            boolean z = c38678IUt.A07;
            boolean z2 = iwy.A00;
            AbstractC22360AkL.A1N(fbUserSession, obj2);
            ((InterfaceC16420iF) C272118f.A01(66013)).markerPoint("nt_quick_promotion_visible");
            if (z && !z2 && c41681s6.A02 != null) {
                c41681s6.A0T(AbstractC22352AkD.A0U(new Object[]{fbUserSession, obj2}, 0), "updateState:QuickPromotionServerRendererComponent.logImpression");
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x004f  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws J01 {
        boolean z;
        C38393IJq c38393IJq;
        C36800HdU c36800HdUA0w;
        C36801HdV c36801HdVA0w;
        FbUserSession fbUserSession = this.A01;
        QuickPromotionDefinition quickPromotionDefinition = this.A03;
        String str = this.A06;
        InterstitialTrigger interstitialTrigger = this.A02;
        Runnable runnable = this.A05;
        InterfaceC50471OUi interfaceC50471OUi = this.A04;
        SparseArray sparseArrayA0f = this.A00;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(runnable, 5);
        if (quickPromotionDefinition == null) {
            return null;
        }
        Context contextA00 = C41681s6.A00(c41681s6);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 115632);
        boolean zA08 = quickPromotionDefinition.A08();
        if (quickPromotionDefinition.A01() != null) {
            C272118f.A01(148104);
            if (C18N.A1X(C1CO.A08(), 2342153530317537707L)) {
                c271918dA0J.get();
                z = true;
            } else {
                z = false;
            }
        }
        if (!zA08 && !z) {
            return null;
        }
        NM5 nm5A1H = AbstractC22355AkG.A0H(448).A1H(contextA00, fbUserSession, interstitialTrigger, quickPromotionDefinition.A05(), quickPromotionDefinition, str);
        if (z) {
            AbstractC272018e.A05(131687);
            JNn jNn = (JNn) c271918dA0J.get();
            C58462jc c58462jcA01 = quickPromotionDefinition.A01();
            if (c58462jcA01 == null) {
                throw AnonymousClass001.A0O();
            }
            C36798HdS c36798HdS = (C36798HdS) c58462jcA01.A0K(-2001937414, C36798HdS.class, 1015453512);
            C24750yX.A0C(c36798HdS);
            C24750yX.A0F(nm5A1H);
            J62 j62 = new J62();
            j62.A00 = fbUserSession;
            j62.A03 = quickPromotionDefinition;
            j62.A05 = nm5A1H;
            j62.A06 = runnable;
            j62.A04 = interfaceC50471OUi;
            j62.A01 = C273518x.A00(65727);
            j62.A02 = C273318u.A00(115634);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C273418w.A0G(jNn.A00);
            C40214J5c c40214J5c = new C40214J5c();
            c40214J5c.A01 = fbUserSession;
            c40214J5c.A04 = j62;
            c40214J5c.A00 = contextA00;
            c40214J5c.A03 = C273318u.A01(contextA00, 164127);
            c40214J5c.A02 = C273518x.A00(65727);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (sparseArrayA0f == null) {
                sparseArrayA0f = AbstractC36435HSq.A0f();
            }
            sparseArrayA0f.put(R.id._name_removed__res_0x7f0b1260, c40214J5c);
            C36799HdT c36799HdTA0w = c36798HdS.A0w();
            if (c36799HdTA0w == null || (c36800HdUA0w = c36799HdTA0w.A0w()) == null || (c36801HdVA0w = c36800HdUA0w.A0w()) == null) {
                throw new J01("Invalid bloks payload");
            }
            C2GO c2goA00 = C2GL.A00(c41681s6);
            c2goA00.A2P(new HXW(sparseArrayA0f, fbUserSession, null, c36801HdVA0w.A0w().A0t(1502950793), null));
            c38393IJq = c2goA00;
        } else {
            C38393IJq c38393IJqA05 = C38677IUs.A05(c41681s6);
            c38393IJqA05.A2P(quickPromotionDefinition.A04());
            c38393IJq = c38393IJqA05;
        }
        c38393IJq.A2A("qp_server_rendered");
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c38393IJq.A29(quickPromotionDefinition._promotionId);
        c38393IJq.A1l(c41681s6.A0G(C38678IUt.class, "QuickPromotionServerRendererComponent", new Object[]{nm5A1H}, 1707592276));
        c26uA01.A2P(c38393IJq.A2N());
        ITY ity = new ITY();
        IIW iiw = new IIW(ity, c41681s6, 0, 0);
        String[] strArr = {"additionalActionHandler", "fbUserSession", "onDismissRunnable", "quickPromotionDefinition", "quickPromotionViewHelper"};
        iiw.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        iiw.A02 = bitSetA1D;
        iiw.A01 = ity;
        iiw.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ity.A00 = fbUserSession;
        bitSetA1D.set(zA0Q ? 1 : 0);
        ity.A03 = nm5A1H;
        bitSetA1D.set(4);
        ity.A01 = quickPromotionDefinition;
        bitSetA1D.set(3);
        ity.A04 = runnable;
        bitSetA1D.set(2);
        ity.A02 = interfaceC50471OUi;
        AbstractC93744aC.A1G(iiw, bitSetA1D, strArr, 0, 5);
        return AbstractC165607oQ.A0X(c26uA01, iiw.A01);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWY();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWY iwy = (IWY) abstractC64162vT;
        iwy.A00 = false;
        iwy.A01 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, null, this.A00, null, this.A01, this.A02, this.A06, this.A05, this.A03, Boolean.valueOf(this.A07)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
