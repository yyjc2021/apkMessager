package com.facebook.fds.contextualmessage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22361AkM;
import p000X.AbstractC36440HSv;
import p000X.AbstractC41680Jlf;
import p000X.AbstractC41930Jrv;
import p000X.AbstractC474926y;
import p000X.AbstractC51872Rq;
import p000X.AbstractC63432tz;
import p000X.AbstractC64162vT;
import p000X.AbstractC879047q;
import p000X.AbstractC88894Cm;
import p000X.AnonymousClass205;
import p000X.AnonymousClass273;
import p000X.AnonymousClass277;
import p000X.C18N;
import p000X.C18Q;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26u;
import p000X.C28u;
import p000X.C37924I0u;
import p000X.C37925I0v;
import p000X.C37934I1e;
import p000X.C37935I1f;
import p000X.C37937I1h;
import p000X.C37938I1i;
import p000X.C38701IVq;
import p000X.C40121J1k;
import p000X.C40160J2z;
import p000X.C40334JAd;
import p000X.C41681s6;
import p000X.C41868Jqo;
import p000X.C41921Jrm;
import p000X.C41922Jrn;
import p000X.C41966Jsb;
import p000X.C43820Kls;
import p000X.C4b5;
import p000X.C62O;
import p000X.C89744Gn;
import p000X.EnumC39791Iuy;
import p000X.EnumC39876IwL;
import p000X.EnumC39928IxB;
import p000X.EnumC39929IxC;
import p000X.EnumC39937IxK;
import p000X.EnumC39939IxM;
import p000X.EnumC40026Iyq;
import p000X.EnumC40031Iyv;
import p000X.EnumC40081Izv;
import p000X.EnumC40082Izw;
import p000X.EnumC41571rt;
import p000X.EnumC680238d;
import p000X.I0Y;
import p000X.I1A;
import p000X.InterfaceC44609KzT;
import p000X.JCP;
import p000X.JSV;
import p000X.SY2;

/* loaded from: classes8.dex */
public final class FDSContextualMessageImplComponent extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39939IxM A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40160J2z A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40121J1k A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C37937I1h A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C37938I1i A05;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    public FDSContextualMessageImplComponent() {
        super("FDSContextualMessageImplComponent");
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        C38701IVq c38701IVq = (C38701IVq) AbstractC165617oR.A0K(c41681s6);
        EnumC39939IxM enumC39939IxM = this.A00;
        boolean z = c38701IVq.A00;
        C24750yX.A0G(enumC39939IxM, 1);
        return z ? enumC39939IxM.closedTransition : enumC39939IxM.openTransition;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -360530675) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            C89744Gn c89744Gn2 = (C89744Gn) c89744Gn.A03[0];
            View view = ((C4b5) obj).A00;
            C24750yX.A0H(c41681s6, 0, view);
            if (c41681s6.A02 != null) {
                c41681s6.A0S(AbstractC22361AkM.A0H(0, true), "updateState:FDSContextualMessageImplComponent.updateClosed");
            }
            if (c89744Gn2 != null) {
                C4b5 c4b5 = new C4b5();
                c4b5.A00 = view;
                c89744Gn2.A00(c4b5);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v8, types: [X.I17, X.I1b] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v4 */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        AbstractC88894Cm abstractC88894CmACd;
        AbstractC88894Cm abstractC88894CmACd2;
        AbstractC88894Cm abstractC88894CmACd3;
        AbstractC88894Cm abstractC88894CmACd4;
        AbstractC88894Cm abstractC88894Cm;
        ?? r6;
        InterfaceC44609KzT interfaceC44609KzT;
        C37924I0u c37924I0u;
        InterfaceC44609KzT interfaceC44609KzT2;
        AbstractC88894Cm abstractC88894CmACd5;
        AbstractC88894Cm abstractC88894Cm2;
        C38701IVq c38701IVq = (C38701IVq) AbstractC165617oR.A0K(c41681s6);
        C40334JAd c40334JAd = this.A03;
        EnumC39939IxM enumC39939IxM = this.A00;
        C37938I1i c37938I1i = this.A05;
        C37937I1h c37937I1h = this.A04;
        boolean z = this.A07;
        C40121J1k c40121J1k = this.A02;
        C40160J2z c40160J2z = this.A01;
        C89744Gn c89744Gn = this.A06;
        boolean z2 = c38701IVq.A00;
        C18Q.A0J(1, c40334JAd, enumC39939IxM, c37938I1i, c37937I1h);
        float fA01 = AbstractC41930Jrv.A01(EnumC40031Iyv.A0v, c41681s6);
        boolean zA1X = C18N.A1X(C41868Jqo.A00(), 72339167800393913L);
        if (z2) {
            r6 = null;
            abstractC88894CmACd5 = null;
        } else {
            I1A i1a = new I1A(c41681s6);
            EnumC39791Iuy enumC39791Iuy = c40334JAd.A02;
            if (enumC39791Iuy == null) {
                enumC39791Iuy = EnumC39791Iuy.A04;
            }
            i1a.A00 = enumC39791Iuy;
            C37935I1f c37935I1f = new C37935I1f();
            CharSequence charSequence = c37938I1i.A02;
            c37935I1f.A02 = charSequence;
            Context context = c41681s6.A0C;
            Resources resources = context.getResources();
            Configuration configuration = resources.getConfiguration();
            C24750yX.A0C(configuration);
            ((JSV) c37935I1f).A00 = JCP.A00(configuration, ((AbstractC41680Jlf) c37938I1i).A00);
            c37935I1f.A01 = c37938I1i.A01;
            c37935I1f.A03 = c37938I1i.A03;
            i1a.A0s(new C37938I1i(c37935I1f));
            i1a.A0B = c37938I1i.A00;
            i1a.A0D = true;
            i1a.A0F = false;
            C37934I1e c37934I1e = new C37934I1e();
            CharSequence charSequence2 = c37937I1h.A02;
            c37934I1e.A02 = charSequence2;
            Configuration configuration2 = resources.getConfiguration();
            C24750yX.A0C(configuration2);
            c37934I1e.A00 = JCP.A00(configuration2, c37937I1h.A00);
            c37934I1e.A01 = c37937I1h.A01;
            c37934I1e.A03 = c37937I1h.A03;
            i1a.A0r(new C37937I1h(c37934I1e));
            C41921Jrm c41921JrmA00 = C41921Jrm.A00();
            EnumC39939IxM enumC39939IxM2 = EnumC39939IxM.A04;
            c41921JrmA00.A06(enumC39939IxM == enumC39939IxM2 ? EnumC41571rt.A1Z : EnumC41571rt.A1X);
            C41921Jrm.A01(c41921JrmA00, i1a.A0G);
            C41921Jrm c41921JrmA002 = C41921Jrm.A00();
            c41921JrmA002.A06(enumC39939IxM == enumC39939IxM2 ? EnumC41571rt.A1Z : EnumC41571rt.A1X);
            C41921Jrm.A01(c41921JrmA002, i1a.A0H);
            i1a.A0J.A2V();
            i1a.A89(C28u.STRETCH);
            i1a.A0V(1.0f);
            if (c40121J1k == null || (interfaceC44609KzT2 = c40121J1k.A00) == null) {
                abstractC88894CmACd = null;
            } else {
                interfaceC44609KzT2.Bi7(AnonymousClass277.END, C41966Jsb.A02(c41681s6).A02(EnumC40031Iyv.A1W));
                interfaceC44609KzT2.AUw();
                interfaceC44609KzT2.AUx(0.0f);
                abstractC88894CmACd = interfaceC44609KzT2.ACd(c40334JAd);
            }
            if (z) {
                EnumC40082Izw enumC40082Izw = enumC39939IxM == enumC39939IxM2 ? EnumC40082Izw.A04 : EnumC40082Izw.A02;
                if (zA1X) {
                    ?? i0y = new I0Y(c41681s6);
                    i0y.A0q(SY2.A6a);
                    i0y.A0a(2132021596);
                    i0y.A02 = EnumC39929IxC.A04;
                    i0y.A06 = c41681s6.A0G(FDSContextualMessageImplComponent.class, "FDSContextualMessageImplComponent", new Object[]{c89744Gn}, -360530675);
                    c37924I0u = i0y;
                } else {
                    C37924I0u c37924I0u2 = new C37924I0u(c41681s6);
                    c37924I0u2.A02 = EnumC40082Izw.A02;
                    c37924I0u2.A01 = EnumC40081Izv.FILLED;
                    c37924I0u2.A08 = true;
                    c37924I0u2.A0q(SY2.A6a);
                    c37924I0u2.A03 = EnumC39928IxB.A04;
                    c37924I0u2.A02 = enumC40082Izw;
                    c37924I0u2.A05 = c41681s6.A0G(FDSContextualMessageImplComponent.class, "FDSContextualMessageImplComponent", new Object[]{c89744Gn}, -360530675);
                    c37924I0u2.A0a(2132021596);
                    c37924I0u = c37924I0u2;
                }
                abstractC88894CmACd2 = c37924I0u.ACd(c40334JAd);
                if (abstractC88894CmACd2 != null) {
                    EnumC40031Iyv enumC40031Iyv = EnumC40031Iyv.A1W;
                    abstractC88894CmACd2.A0w(C41966Jsb.A02(c41681s6).A02(enumC40031Iyv));
                    abstractC88894CmACd2.A0t(zA1X ? -fA01 : C41966Jsb.A02(c41681s6).A02(enumC40031Iyv) - fA01);
                    abstractC88894CmACd2.A0s(zA1X ? -fA01 : C41966Jsb.A02(c41681s6).A02(enumC40031Iyv) - fA01);
                }
            } else {
                abstractC88894CmACd2 = null;
            }
            if (abstractC88894CmACd == null && abstractC88894CmACd2 == null) {
                abstractC88894CmACd3 = i1a.ACd(c40334JAd);
            } else {
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A00.A2O(abstractC88894CmACd);
                anonymousClass273A00.A2O(i1a.ACd(c40334JAd));
                anonymousClass273A00.A2O(abstractC88894CmACd2);
                abstractC88894CmACd3 = anonymousClass273A00;
                if (charSequence == null || charSequence2 == null) {
                    anonymousClass273A00.A2U();
                    abstractC88894CmACd3 = anonymousClass273A00;
                }
            }
            if (c40160J2z == null || (interfaceC44609KzT = c40160J2z.A00) == null) {
                abstractC88894CmACd4 = null;
            } else {
                interfaceC44609KzT.A89(c40160J2z.A01);
                interfaceC44609KzT.Bi7(AnonymousClass277.TOP, C41966Jsb.A02(c41681s6).A02(EnumC40031Iyv.A1W));
                interfaceC44609KzT.DKR("fds_bottom_add_on");
                abstractC88894CmACd4 = interfaceC44609KzT.ACd(c40334JAd);
            }
            if (abstractC88894CmACd3 == null) {
                return null;
            }
            if (abstractC88894CmACd4 == null) {
                abstractC88894CmACd3.A2C("FDSContextualMessageTransitionKey");
                abstractC88894Cm = abstractC88894CmACd3;
            } else {
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A2C("FDSContextualMessageTransitionKey");
                c26uA01.A2O(abstractC88894CmACd3);
                c26uA01.A2O(abstractC88894CmACd4);
                abstractC88894Cm = c26uA01;
            }
            C41922Jrn c41922Jrn = c40334JAd.A04;
            C62O c62oA0T = AbstractC22353AkE.A0T();
            c62oA0T.setShape(0);
            AbstractC36440HSv.A0t(c62oA0T, c41922Jrn, EnumC40026Iyq.A0D, c41681s6);
            c62oA0T.setColor(c40334JAd.A01(c40334JAd.A01));
            abstractC88894Cm.A1Q(c62oA0T);
            if (AbstractC879047q.A01(context, true) && abstractC88894CmACd2 != null && abstractC88894CmACd4 != null) {
                abstractC88894CmACd4.A27("fds_bottom_add_on");
                abstractC88894CmACd2.A1h(AbstractC165607oQ.A0b(C43820Kls.A00));
            }
            if (enumC39939IxM == EnumC39939IxM.A06) {
                r6 = null;
                abstractC88894CmACd5 = abstractC88894Cm;
            } else {
                C37925I0v c37925I0v = new C37925I0v(c41681s6);
                c37925I0v.A02 = EnumC39937IxK.A02;
                c37925I0v.A01 = EnumC39876IwL.A03;
                c37925I0v.A03 = abstractC88894Cm;
                boolean z3 = false;
                AnonymousClass205 anonymousClass205 = abstractC88894Cm.A00.A00;
                if (anonymousClass205 != null && anonymousClass205.A04 != null) {
                    z3 = true;
                }
                c37925I0v.A06 = z3;
                EnumC39937IxK enumC39937IxK = enumC39939IxM.style;
                C24750yX.A0G(enumC39937IxK, 0);
                c37925I0v.A02 = enumC39937IxK;
                r6 = null;
                c37925I0v.A04 = null;
                C37925I0v c37925I0vA0k = c37925I0v.A0k(null);
                c37925I0vA0k.A01 = EnumC39876IwL.A02;
                abstractC88894CmACd5 = c37925I0vA0k.ACd(c40334JAd);
            }
        }
        C26u c26uA012 = C26D.A01(c41681s6, r6, 0);
        if (abstractC88894CmACd5 != null) {
            EnumC40031Iyv enumC40031Iyv2 = EnumC40031Iyv.A1W;
            abstractC88894CmACd5.A11(AbstractC41930Jrv.A01(enumC40031Iyv2, c41681s6));
            abstractC88894CmACd5.A10(AbstractC41930Jrv.A01(enumC40031Iyv2, c41681s6));
            abstractC88894Cm2 = abstractC88894CmACd5;
        } else {
            abstractC88894Cm2 = r6;
        }
        c26uA012.A2O(abstractC88894Cm2);
        c26uA012.A2A("fds_contextual_message_impl_component");
        return c26uA012.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38701IVq();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C38701IVq) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A01, this.A06, this.A00, this.A03, this.A05, this.A02, null, null, Boolean.valueOf(this.A07)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
