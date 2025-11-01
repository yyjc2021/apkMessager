package p000X;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01925;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BvP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25363BvP extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public NE8 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CallerContext A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public S2B A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C25363BvP() {
        super("MessengerBugReporterMenuComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View view;
        S2B s2b;
        int i;
        switch (c89744Gn.A01) {
            case -2032778179:
                C4AQ c4aq = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                s2b = ((C25363BvP) c4aq).A03;
                C24750yX.A0G(s2b, 2);
                i = 3;
                C24750yX.A0G(view, i);
                s2b.onClick(view);
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -1007515048:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                s2b = ((C25363BvP) c4aq2).A07;
                C24750yX.A0G(s2b, 1);
                i = 2;
                C24750yX.A0G(view, i);
                s2b.onClick(view);
                break;
            case -124907060:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                s2b = ((C25363BvP) c4aq3).A05;
                C24750yX.A0G(s2b, 1);
                i = 2;
                C24750yX.A0G(view, i);
                s2b.onClick(view);
                break;
            case 183191767:
                C4AQ c4aq4 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                s2b = ((C25363BvP) c4aq4).A04;
                C24750yX.A0G(s2b, 1);
                i = 2;
                C24750yX.A0G(view, i);
                s2b.onClick(view);
                break;
            case 1301699505:
                C4AQ c4aq5 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                s2b = ((C25363BvP) c4aq5).A06;
                C24750yX.A0G(s2b, 1);
                i = 2;
                C24750yX.A0G(view, i);
                s2b.onClick(view);
                break;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01f9 A[LOOP:0: B:19:0x01f3->B:21:0x01f9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x031d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gbA00;
        int i;
        int i2;
        CharSequence charSequenceA0K;
        C22934Au6 c22934Au6A05;
        int i3;
        int i4;
        C25535ByB c25535ByB = (C25535ByB) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        List<C26121CSs> list = this.A0A;
        MigColorScheme migColorScheme = this.A08;
        S2B s2b = this.A04;
        S2B s2b2 = this.A03;
        CallerContext callerContext = this.A02;
        S2B s2b3 = this.A07;
        S2B s2b4 = this.A06;
        S2B s2b5 = this.A05;
        boolean z = this.A0B;
        boolean z2 = this.A0C;
        NE8 ne8 = this.A01;
        String str = this.A09;
        boolean z3 = c25535ByB.A00;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(list, migColorScheme, s2b, s2b2, callerContext);
        AbstractC22362AkN.A1U(s2b3, s2b4, s2b5);
        C24750yX.A0G(str, 13);
        Context context = c41681s6.A0C;
        CU9 cu9 = (CU9) AbstractC165607oQ.A13(context, 82353);
        ECa eCa = new ECa(c41681s6, 37);
        C29978E3t c29978E3tA00 = C29978E3t.A00(c41681s6, fbUserSession, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2S(EnumC49622Gn.SPACE_AROUND);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        if (C18N.A1X(C1CO.A08(), 36314725877490433L)) {
            CharSequence charSequenceA0K2 = c41681s6.A0K(2132026002);
            c1gbA00 = new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, null, null, EnumC49722Gy.A04, C29V.A09, null, C29T.A09, migColorScheme, null, charSequenceA0K2, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false);
        } else {
            C58H c58hA05 = C58G.A05(c41681s6);
            DAl dAlA01 = DAl.A01();
            dAlA01.A07 = migColorScheme;
            dAlA01.A08(context.getString(2132026002));
            c1gbA00 = DAl.A00(c58hA05, dAlA01);
            C24750yX.A0F(c1gbA00);
        }
        anonymousClass273A01.A2P(c1gbA00);
        C23982BWe c23982BWeA05 = C25381Bvh.A05(c41681s6);
        c23982BWeA05.A0H();
        c23982BWeA05.A01.A02 = z3;
        c23982BWeA05.A27("switch_btn_tag");
        c23982BWeA05.A01.A01 = AbstractC165607oQ.A0b(C29979E3u.A00(c41681s6, migColorScheme, cu9, c29978E3tA00, 47));
        c23982BWeA05.A01.A00 = z3 ? migColorScheme.BJQ() : migColorScheme.BJP();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c23982BWeA05.A1t(anonymousClass277, 8.0f);
        c23982BWeA05.A1s(anonymousClass277, 4.0f);
        anonymousClass273A01.A2O(c23982BWeA05);
        AnonymousClass271 anonymousClass271 = anonymousClass273A01.A00;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
        c195349JhA05.A2P(migColorScheme);
        c195349JhA05.A2E(true);
        c195349JhA05.A2L("close button");
        c195349JhA05.A1a((C89744Gn) eCa.invoke(c41681s6));
        c195349JhA05.A01.A00 = C9YR.A04;
        c195349JhA05.A0H();
        c195349JhA05.A1t(anonymousClass277, 4.0f);
        c195349JhA05.A1s(anonymousClass277, 8.0f);
        c26uA01.A2O(c195349JhA05);
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, C01925.bug_reporting_assets_rageshakeanimationmessenger);
        int iA03 = AbstractC22362AkN.A03(c33291beA0Z, migColorScheme, C01925.bug_reporting_assets_rageshakedarkmodeanimationmessenger);
        C24070BZr c24070BZrA05 = C22537AnH.A05(c41681s6);
        c24070BZrA05.A00.A06 = "bug_reporting_assets";
        c24070BZrA05.A2O(iA03);
        C24070BZr.A07(c24070BZrA05, 6);
        c24070BZrA05.A0s(4.0f);
        c24070BZrA05.A0r(2.0f);
        c24070BZrA05.A1o(c28u);
        c24070BZrA05.A0p(160.0f);
        c24070BZrA05.A0a(200.0f);
        c26uA01.A2P(C24070BZr.A06(c24070BZrA05));
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A2R(c28u);
        c26uA012.A1t(anonymousClass277, 24.0f);
        c26uA012.A11(4.0f);
        if (z) {
            i = 2132026004;
        } else {
            i = 2132025998;
            if (!z2) {
                i = 2132026000;
            }
        }
        CharSequence charSequenceA0K3 = c41681s6.A0K(i);
        C24750yX.A0F(charSequenceA0K3);
        C29T c29t = C29T.A0C;
        C29V c29v = C29V.A09;
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
        EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
        c26uA012.A2P(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t, migColorScheme, null, charSequenceA0K3, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        if (z) {
            i2 = 2132026003;
        } else {
            if (z2) {
                SpannableString spannableString = new SpannableString(AbstractC165617oR.A0u(c41681s6, AbstractC22360AkL.A0q(context), 2132025997));
                spannableString.setSpan(new C23031Avk(8, migColorScheme, fbUserSession, cu9), spannableString.length() - 10, spannableString.length(), 33);
                charSequenceA0K = spannableString;
                AbstractC22355AkG.A1C(c26uA012, c26uA01, new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                if (!((FbUserSessionImpl) C273418w.A05(cu9.A01)).A04) {
                    c26uA01.A2P(anonymousClass271);
                }
                for (C26121CSs c26121CSs : list) {
                    C25311BuZ c25311BuZ = new C25311BuZ();
                    BY6 by6 = new BY6(c25311BuZ, c41681s6, 0, 0);
                    by6.A03 = new String[]{"colorScheme", "fbUserSession", "item"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                    by6.A02 = bitSetA1D;
                    by6.A01 = c25311BuZ;
                    by6.A00 = c41681s6;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c25311BuZ.A00 = fbUserSession;
                    bitSetA1D.set(1);
                    c25311BuZ.A01 = c26121CSs;
                    bitSetA1D.set(2);
                    c25311BuZ.A02 = migColorScheme;
                    bitSetA1D.set(0);
                    c26uA01.A2O(by6);
                }
                if (z) {
                    if (z2) {
                        C22935Au7 c22935Au7A05 = C22936Au8.A05(c41681s6);
                        c22935Au7A05.A2Q(migColorScheme);
                        c22935Au7A05.A2S(c41681s6.A0P(2132019478));
                        c22935Au7A05.A01.A01 = s2b;
                        c22935Au7A05.A1o(c28u);
                        c26uA01.A2P(c22935Au7A05.A2N());
                        return c26uA01.A00;
                    }
                    C22935Au7 c22935Au7A052 = C22936Au8.A05(c41681s6);
                    c22935Au7A052.A2Q(migColorScheme);
                    c22935Au7A052.A2S(c41681s6.A0P(2132025995));
                    c22935Au7A052.A01.A01 = s2b2;
                    c22935Au7A052.A1o(c28u);
                    c26uA01.A2O(c22935Au7A052);
                    c22934Au6A05 = C22933Au5.A05(c41681s6);
                    c22934Au6A05.A2R(migColorScheme);
                    if (ne8 == null || ne8.A06 == null) {
                        i3 = 2132026001;
                        c22934Au6A05.A2T(c41681s6.A0P(i3));
                        i4 = 114;
                    } else {
                        i3 = 2132019444;
                        if (!C18N.A1X(C1CO.A08(), 36322435343403905L)) {
                        }
                        c22934Au6A05.A2T(c41681s6.A0P(i3));
                        i4 = 114;
                    }
                    return c26uA01.A00;
                }
                C22935Au7 c22935Au7A053 = C22936Au8.A05(c41681s6);
                c22935Au7A053.A2Q(migColorScheme);
                c22935Au7A053.A2S(AbstractC165617oR.A0u(c41681s6, str, 2132019481));
                c22935Au7A053.A01.A01 = s2b3;
                c22935Au7A053.A1o(c28u);
                c26uA01.A2O(c22935Au7A053);
                c22934Au6A05 = C22933Au5.A05(c41681s6);
                c22934Au6A05.A2R(migColorScheme);
                c22934Au6A05.A2T(c41681s6.A0P(2132019478));
                i4 = 113;
                c22934Au6A05.A2Q(DFH.A01(s2b, i4));
                c22934Au6A05.A1o(c28u);
                c22934Au6A05.A0z(4.0f);
                c26uA01.A2O(c22934Au6A05);
                return c26uA01.A00;
            }
            i2 = 2132025999;
        }
        charSequenceA0K = c41681s6.A0K(i2);
        AbstractC22355AkG.A1C(c26uA012, c26uA01, new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, C29V.A0B, null, C29T.A02, migColorScheme, null, charSequenceA0K, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
        if (!((FbUserSessionImpl) C273418w.A05(cu9.A01)).A04) {
        }
        while (r16.hasNext()) {
        }
        if (z) {
        }
        c22934Au6A05.A2Q(DFH.A01(s2b, i4));
        c22934Au6A05.A1o(c28u);
        c22934Au6A05.A0z(4.0f);
        c26uA01.A2O(c22934Au6A05);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25535ByB();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25535ByB) abstractC64162vT).A00 = C18P.A1P(100717);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A09, this.A02, this.A03, this.A08, this.A00, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), this.A0A, this.A01, this.A04, this.A05, this.A06, this.A07};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
