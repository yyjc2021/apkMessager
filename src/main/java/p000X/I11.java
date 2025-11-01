package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;

/* loaded from: classes8.dex */
public final class I11 extends AbstractC37931I1b {
    public C40155J2u A00;
    public C40155J2u A01;
    public C37935I1f A02;

    public static final int A00(C40155J2u c40155J2u, C1GB c1gb, C41681s6 c41681s6) {
        C44301x5 c44301x5 = new C44301x5();
        if (c40155J2u != null) {
            if (c40155J2u.A01 == null) {
                c1gb.measureMightNotCacheInternalNode(c41681s6, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
            } else {
                c44301x5.A01 = JCC.A00(C41681s6.A00(c41681s6), r0.intValue());
            }
        }
        return c44301x5.A01;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00cd  */
    @Override // p000X.AbstractC37931I1b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm A0S(C40334JAd c40334JAd) {
        int i;
        InterfaceC44609KzT interfaceC44609KzT;
        InterfaceC44609KzT interfaceC44609KzT2;
        C24750yX.A0G(c40334JAd, 0);
        C37935I1f c37935I1f = this.A02;
        if (c37935I1f == null) {
            throw AnonymousClass001.A0O();
        }
        C41681s6 c41681s6 = this.A04;
        Context contextA00 = C41681s6.A00(c41681s6);
        AbstractC88894Cm abstractC88894CmACd = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C40155J2u c40155J2u = this.A00;
        c26uA01.A2O((c40155J2u == null || (interfaceC44609KzT2 = c40155J2u.A00) == null) ? null : interfaceC44609KzT2.ACd(c40334JAd));
        c26uA01.A2R(C28u.FLEX_START);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C40155J2u c40155J2u2 = this.A01;
        c26uA012.A2O((c40155J2u2 == null || (interfaceC44609KzT = c40155J2u2.A00) == null) ? null : interfaceC44609KzT.ACd(c40334JAd));
        c26uA012.A2R(C28u.FLEX_END);
        C40155J2u c40155J2u3 = this.A00;
        C26T c26t = c26uA01.A00;
        C24750yX.A0C(c26t);
        int iA00 = A00(c40155J2u3, c26t, c41681s6);
        C40155J2u c40155J2u4 = this.A01;
        C24750yX.A0C(c26uA012.A00);
        int iMax = (int) Math.max(iA00, A00(c40155J2u4, r0, c41681s6));
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0g(52.0f);
        anonymousClass273A01.A2V();
        anonymousClass273A01.A2U();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        EnumC40031Iyv enumC40031Iyv = EnumC40031Iyv.A0v;
        anonymousClass273A01.A1t(anonymousClass277, AbstractC41930Jrv.A02(enumC40031Iyv, c41681s6));
        c26uA01.A0Y(1.0f);
        c26uA01.A0L();
        float f = iMax;
        c26uA01.A0X(Math.round(f / AbstractC36438HSt.A05(contextA00)));
        anonymousClass273A01.A2O(c26uA01);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        CharSequence charSequence = c37935I1f.A02;
        if (charSequence != null) {
            I14 i14 = new I14(c41681s6);
            i14.A06 = charSequence;
            i14.A04 = EnumC40022Iym.A0I;
            i14.A0o(true);
            C41921Jrm c41921JrmA00 = C41921Jrm.A00();
            c41921JrmA00.A03();
            c41921JrmA00.A01 = 1;
            c41921JrmA00.A05(TextUtils.TruncateAt.END);
            AbstractC42040JuP.A0O(i14, c41921JrmA00);
            abstractC88894CmACd = i14.ACd(c40334JAd);
        }
        c26uA013.A2O(abstractC88894CmACd);
        c26uA013.A11(16.0f);
        if (this.A00 == null) {
            i = this.A01 != null ? 8 : 0;
        }
        c26uA013.A1t(anonymousClass277, i);
        c26uA013.A0Y(1.0f);
        c26uA013.A0Z(1.0f);
        anonymousClass273A01.A2O(c26uA013);
        c26uA012.A0Y(1.0f);
        c26uA012.A0L();
        c26uA012.A0X(Math.round(f / AbstractC36438HSt.A05(contextA00)));
        anonymousClass273A01.A2O(c26uA012);
        anonymousClass273A01.A0L();
        C26u c26uA014 = C26D.A01(c41681s6, "FDSInternalBottomSheetHeader", 0);
        c26uA014.A0L();
        c26uA014.A2O(anonymousClass273A01);
        C37912I0f c37912I0f = new C37912I0f(c41681s6);
        c37912I0f.A0e(anonymousClass277, AbstractC41930Jrv.A02(enumC40031Iyv, c41681s6));
        c26uA014.A2O(c37912I0f.ACd(c40334JAd));
        return c26uA014;
    }

    public final void A0q(int i) {
        String strA0C = this.A05.A0C(i);
        if (strA0C == null) {
            ((AbstractC42040JuP) this).A00 = true;
            return;
        }
        C37935I1f c37935I1f = this.A02;
        c37935I1f.A02 = strA0C;
        c37935I1f.A03 = true;
    }

    public final void A0r(CharSequence charSequence) {
        C37935I1f c37935I1f = this.A02;
        if (charSequence == null) {
            ((AbstractC42040JuP) this).A00 = true;
            charSequence = null;
        }
        c37935I1f.A02 = charSequence;
    }
}
