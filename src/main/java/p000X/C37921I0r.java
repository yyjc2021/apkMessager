package p000X;

import android.text.Layout;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.I0r, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37921I0r extends AbstractC37931I1b {
    public EnumC39920Ix3 A00;
    public EnumC39905Iwo A01;
    public EnumC39914Iwx A02;
    public C40129J1t A03;
    public J5W A04;
    public C37934I1e A05;
    public C37935I1f A06;

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    @Override // p000X.AbstractC37931I1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        boolean z;
        EnumC41571rt enumC41571rt;
        int i;
        C49302Fg c49302FgA2N;
        EnumC41571rt enumC41571rt2;
        EnumC41571rt enumC41571rt3;
        AbstractC88894Cm abstractC88894CmACd;
        Integer num;
        I0Q i0q;
        C24750yX.A0G(c40334JAd, 0);
        if (C273418w.A0D(A0R().A02) == null) {
            return null;
        }
        C41681s6 c41681s6 = super.A04;
        C40129J1t c40129J1t = this.A03;
        AbstractC88894Cm abstractC88894CmACd2 = (c40129J1t == null || (i0q = c40129J1t.A00) == null) ? null : i0q.ACd(c40334JAd);
        C4A5 c4a5A00 = C41868Jqo.A00();
        EnumC39914Iwx enumC39914Iwx = this.A02;
        EnumC39914Iwx enumC39914Iwx2 = EnumC39914Iwx.A02;
        if (enumC39914Iwx == enumC39914Iwx2) {
            z = C18N.A1X(c4a5A00, 72342565118026636L);
        }
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        c26uA0h.A0Z(0.0f);
        J5W j5w = this.A04;
        if (j5w == null || (enumC41571rt = j5w.A01) == null) {
            enumC41571rt = this.A00.backgroundColor;
        }
        c26uA0h.A15(c40334JAd.A00(enumC41571rt));
        c26uA0h.A2V();
        c26uA0h.A2U();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c26uA0h.A1t(anonymousClass277, 20.0f);
        c26uA0h.A10(AbstractC41930Jrv.A02(EnumC40031Iyv.A0v, c41681s6));
        EnumC39914Iwx enumC39914Iwx3 = this.A02;
        EnumC39905Iwo enumC39905Iwo = this.A01;
        J5W j5w2 = this.A04;
        float fAkK = (float) ((MobileConfigUnsafeContext) c4a5A00).AkK(73187651473768769L, 132.0d);
        int iA0D = AbstractC36436HSr.A0D(enumC39914Iwx3.iconSize, 0);
        if (iA0D == 0) {
            i = 72;
        } else {
            if (iA0D != 1) {
                throw C18N.A16();
            }
            i = 112;
        }
        float f = i;
        if (enumC39905Iwo != null) {
            if (enumC39914Iwx3 == enumC39914Iwx2) {
                if (fAkK == 132.0f) {
                    fAkK = 132.0f;
                }
                f = fAkK;
            }
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2R((j5w2 == null || (num = j5w2.A04) == null) ? enumC39905Iwo.iconResId : num.intValue());
            c49312FhA05.A0p(f);
            c49312FhA05.A0a(f);
            c49302FgA2N = c49312FhA05.A2N();
        } else {
            c49302FgA2N = null;
        }
        c26uA0h.A2P(c49302FgA2N);
        if (this.A06 == null && this.A05 == null) {
            abstractC88894CmACd = null;
        } else {
            I1A i1aA00 = AbstractC40400JCr.A00(c41681s6);
            EnumC39791Iuy enumC39791Iuy = this.A02.fdsHierarchyLevel;
            C24750yX.A0G(enumC39791Iuy, 0);
            i1aA00.A00 = enumC39791Iuy;
            AbstractC42040JuP.A0J(i1aA00, ((AbstractC37931I1b) i1aA00).A05, anonymousClass277, AbstractC41930Jrv.A02(EnumC40031Iyv.A1o, c41681s6));
            AbstractC42040JuP.A0J(i1aA00, ((AbstractC37931I1b) i1aA00).A05, AnonymousClass277.BOTTOM, 20.0f);
            C37935I1f c37935I1f = this.A06;
            i1aA00.A0s(c37935I1f != null ? new C37938I1i(c37935I1f) : null);
            C41921Jrm c41921JrmA00 = C41921Jrm.A00();
            J5W j5w3 = this.A04;
            if (j5w3 == null || (enumC41571rt2 = j5w3.A03) == null) {
                enumC41571rt2 = z ? EnumC41571rt.A1X : this.A00.textColor;
            }
            c41921JrmA00.A06(enumC41571rt2);
            C41921Jrm.A01(c41921JrmA00, i1aA00.A0H);
            i1aA00.A0B = C0RG.A01;
            i1aA00.A0D = true;
            i1aA00.A0F = false;
            C37934I1e c37934I1e = this.A05;
            i1aA00.A0r(c37934I1e != null ? new C37937I1h(c37934I1e) : null);
            C41921Jrm c41921JrmA002 = C41921Jrm.A00();
            J5W j5w4 = this.A04;
            if (j5w4 == null || (enumC41571rt3 = j5w4.A02) == null) {
                enumC41571rt3 = this.A00.textColor;
            }
            c41921JrmA002.A06(enumC41571rt3);
            C41921Jrm.A01(c41921JrmA002, i1aA00.A0G);
            i1aA00.A0q(Layout.Alignment.ALIGN_CENTER);
            i1aA00.A0p(C466423l.A00(C41681s6.A00(c41681s6)));
            if (z) {
                i1aA00.A07 = EnumC40022Iym.A0D;
                i1aA00.A06 = EnumC40022Iym.A06;
            }
            i1aA00.AUx(0.0f);
            abstractC88894CmACd = i1aA00.ACd(c40334JAd);
        }
        c26uA0h.A2O(abstractC88894CmACd);
        if (abstractC88894CmACd2 != null) {
            abstractC88894CmACd2.A0r(20.0f);
        } else {
            abstractC88894CmACd2 = null;
        }
        c26uA0h.A2O(abstractC88894CmACd2);
        return c26uA0h;
    }

    public final void A0q(int i) {
        String strA0C = super.A05.A0C(i);
        if (strA0C != null) {
            C37935I1f c37935I1f = new C37935I1f();
            c37935I1f.A02 = strA0C;
            c37935I1f.A03 = true;
            this.A06 = c37935I1f;
        }
    }
}
