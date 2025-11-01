package p000X;

import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ISt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38627ISt extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C40334JAd A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC39733Iu2 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C40126J1p A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C40606JKx A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C40607JKy A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C40127J1q A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C37937I1h A06;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A08;

    public C38627ISt() {
        super("FDSInstantFeedbackComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        AbstractC88894Cm abstractC88894CmACd;
        boolean z;
        float f;
        float f2;
        boolean z2;
        C4KA c4kaA01;
        C26u c26uA00;
        Object[] objArr;
        C1GE c1ge;
        Class<C38627ISt> cls;
        String str;
        AnonymousClass205 anonymousClass205;
        C42051so c42051so;
        C89744Gn c89744Gn;
        InterfaceC44609KzT interfaceC44609KzT;
        AbstractC88894Cm abstractC88894CmACd2;
        InterfaceC44609KzT interfaceC44609KzT2;
        C40334JAd c40334JAd = this.A00;
        C37937I1h c37937I1h = this.A06;
        EnumC39733Iu2 enumC39733Iu2 = this.A01;
        String str2 = this.A08;
        C40126J1p c40126J1p = this.A02;
        C40127J1q c40127J1q = this.A05;
        C40606JKx c40606JKx = this.A03;
        C18Q.A0J(0, c41681s6, c40334JAd, c37937I1h, enumC39733Iu2);
        C24750yX.A0G(str2, 5);
        CharSequence charSequence = c37937I1h.A02;
        if (charSequence == null) {
            throw AnonymousClass001.A0O();
        }
        J7c j7cA02 = c40334JAd.A02();
        j7cA02.A02 = EnumC39791Iuy.A04;
        C41601rw c41601rwA0e = j7cA02.A03;
        if (c41601rwA0e == null) {
            c41601rwA0e = AbstractC36437HSs.A0e(C41681s6.A00(j7cA02.A05));
        }
        j7cA02.A03 = c41601rwA0e.A01();
        C40334JAd c40334JAdA00 = j7cA02.A00();
        if (c40126J1p == null || (interfaceC44609KzT2 = c40126J1p.A00) == null) {
            abstractC88894CmACd = null;
        } else {
            interfaceC44609KzT2.Bi7(AnonymousClass277.END, 12.0f);
            interfaceC44609KzT2.A89(C28u.CENTER);
            abstractC88894CmACd = interfaceC44609KzT2.ACd(c40334JAdA00);
        }
        I14 i14 = new I14(c41681s6);
        i14.A06 = charSequence;
        i14.A04 = EnumC40022Iym.A06;
        i14.A0k(charSequence);
        C41921Jrm c41921JrmA00 = C41921Jrm.A00();
        c41921JrmA00.A06(EnumC41571rt.A1X);
        c41921JrmA00.A01 = c37937I1h.A00;
        AbstractC42040JuP.A0O(i14, c41921JrmA00);
        i14.A89(C28u.CENTER);
        i14.A0s(AnonymousClass277.END, c40127J1q != null ? 12 : 0);
        AbstractC88894Cm abstractC88894CmACd3 = i14.ACd(c40334JAdA00);
        if (abstractC88894CmACd != null) {
            AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
            anonymousClass273A00.A2O(abstractC88894CmACd);
            anonymousClass273A00.A2O(abstractC88894CmACd3);
            abstractC88894CmACd3 = anonymousClass273A00;
        }
        C1GB c1gbA2N = (c40127J1q == null || (interfaceC44609KzT = c40127J1q.A00) == null || (abstractC88894CmACd2 = interfaceC44609KzT.ACd(c40334JAdA00)) == null) ? null : abstractC88894CmACd2.A2N();
        if (c40606JKx != null && c1gbA2N != null && (anonymousClass205 = ((AbstractC63432tz) c1gbA2N).A00) != null && (c42051so = anonymousClass205.A08) != null && (c89744Gn = c42051so.A0K) != null) {
            C49332Fj c49332FjA0b = AbstractC165607oQ.A0b(new C43993Koo(35, c40606JKx, c89744Gn));
            C2GO c2goA0e = AbstractC165607oQ.A0e(c1gbA2N, c41681s6);
            c2goA0e.A1a(c49332FjA0b);
            c1gbA2N = c2goA0e.A2N();
        }
        EnumC39733Iu2 enumC39733Iu22 = EnumC39733Iu2.A03;
        if (enumC39733Iu2 != enumC39733Iu22 || c1gbA2N == null) {
            z = false;
            f = 0.0f;
            f2 = 1.0f;
        } else {
            C44301x5 c44301x5 = new C44301x5();
            f2 = 1.0f;
            f = 0.0f;
            C26u c26uA002 = C26D.A00(c41681s6);
            c26uA002.A2V();
            c26uA002.A2R(C28u.FLEX_END);
            c26uA002.A0L();
            c26uA002.A0K();
            c26uA002.A0f(25.0f);
            z = false;
            AbstractC22360AkL.A1E(AbstractC165607oQ.A0X(c26uA002, c1gbA2N), c41681s6, c44301x5, 0);
            if (c44301x5.A01 >= (View.MeasureSpec.getSize(i) - (c41681s6.A0E.A01(C41966Jsb.A02(c41681s6).A02(EnumC40031Iyv.A0v)) * 2)) * 0.25f) {
                z = true;
            }
        }
        if (enumC39733Iu2 == enumC39733Iu22 && z) {
            c4kaA01 = C26D.A01(c41681s6, str2, 0);
            c4kaA01.A2Q(C28u.FLEX_START);
            c4kaA01.A0Y(f2);
            c4kaA01.A11(16.0f);
            c4kaA01.A10(AbstractC41930Jrv.A01(EnumC40031Iyv.A0v, c41681s6));
            if (abstractC88894CmACd3 != null) {
                abstractC88894CmACd3.A0Y(f2);
            } else {
                abstractC88894CmACd3 = null;
            }
            c4kaA01.A2O(abstractC88894CmACd3);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A2S(EnumC49622Gn.FLEX_END);
            anonymousClass273A01.A2R(C28u.FLEX_END);
            anonymousClass273A01.A0Z(f);
            anonymousClass273A01.A0Y(f2);
            anonymousClass273A01.A0y(16.0f);
            anonymousClass273A01.A2P(c1gbA2N);
            c4kaA01.A2O(anonymousClass273A01);
            objArr = null;
            C62O c62oA0T = AbstractC22353AkE.A0T();
            c62oA0T.setColor(c40334JAdA00.A00(EnumC41571rt.A0I));
            AbstractC36440HSv.A0t(c62oA0T, c40334JAdA00.A04, EnumC40026Iyq.A0S, c41681s6);
            c4kaA01.A1Q(c62oA0T);
            c1ge = C1GE.A03;
            cls = C38627ISt.class;
            str = "FDSInstantFeedbackComponent";
            AbstractC36436HSr.A1O(c4kaA01, c41681s6, cls, "FDSInstantFeedbackComponent");
            c4kaA01.A2L(charSequence);
            z2 = true;
        } else {
            z2 = true;
            c4kaA01 = AbstractC474926y.A01(c41681s6, str2);
            c4kaA01.A0g(52.0f);
            c4kaA01.A2Q(C28u.FLEX_START);
            c4kaA01.A0Y(f2);
            c4kaA01.A11(16.0f);
            c4kaA01.A10(AbstractC41930Jrv.A01(EnumC40031Iyv.A0v, c41681s6));
            if (abstractC88894CmACd3 != null) {
                abstractC88894CmACd3.A0Y(f2);
            } else {
                abstractC88894CmACd3 = null;
            }
            c4kaA01.A2O(abstractC88894CmACd3);
            if (c40127J1q == null) {
                c26uA00 = null;
            } else {
                c26uA00 = C26D.A00(c41681s6);
                c26uA00.A2V();
                c26uA00.A2R(C28u.FLEX_END);
                c26uA00.A0Z(f);
                c26uA00.A0Y(f2);
                c26uA00.A0f(25.0f);
                c26uA00.A2P(c1gbA2N);
            }
            c4kaA01.A2O(c26uA00);
            objArr = null;
            C62O c62oA0T2 = AbstractC22353AkE.A0T();
            c62oA0T2.setColor(c40334JAdA00.A00(EnumC41571rt.A0I));
            AbstractC36440HSv.A0t(c62oA0T2, c40334JAdA00.A04, EnumC40026Iyq.A0S, c41681s6);
            c4kaA01.A1Q(c62oA0T2);
            c1ge = C1GE.A03;
            cls = C38627ISt.class;
            str = "FDSInstantFeedbackComponent";
            AbstractC36436HSr.A1O(c4kaA01, c41681s6, cls, "FDSInstantFeedbackComponent");
            c4kaA01.A2L(charSequence);
        }
        c4kaA01.A2H(z2);
        c4kaA01.A28("android.widget.Toast$TN");
        c4kaA01.A1a(c41681s6.A06(c1ge, cls, str, objArr, -1755229903));
        c4kaA01.A0l(EnumC39948IxV.A02.releasedElevationDip);
        c4kaA01.A1T(new C37257Hly(C0CS.A00(C41681s6.A00(c41681s6), 8.0f), 2));
        return c4kaA01.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1755229903) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            C38627ISt c38627ISt = (C38627ISt) c4aq;
            C40607JKy c40607JKy = c38627ISt.A04;
            C89744Gn c89744Gn2 = c38627ISt.A07;
            AbstractC93754aD.A1L(c41681s6, view);
            if (c89744Gn2 != null) {
                C4b5 c4b5 = new C4b5();
                c4b5.A00 = view;
                c89744Gn2.A00(c4b5);
            }
            if (c40607JKy != null && AbstractC879047q.A00(c41681s6.A0C)) {
                c40607JKy.A00.A00();
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 466811311) {
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                View view2 = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                C24750yX.A0G(c41681s62, 0);
                AbstractC93764aE.A0j(1, view2, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view2, accessibilityNodeInfoCompat);
                accessibilityNodeInfoCompat.A0L(true);
                C0QJ c0qj = C0QJ.A08;
                AbstractC165627oS.A1D(accessibilityNodeInfoCompat, c41681s62.A0P(2132021607));
            }
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A07, this.A08, this.A06, this.A00, this.A02, this.A05, this.A03, this.A01};
    }
}
