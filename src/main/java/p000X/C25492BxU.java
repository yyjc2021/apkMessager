package p000X;

import android.R;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.base.Platform;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25492BxU extends AbstractC63432tz {
    public static final CallerContext A0C = CallerContext.A0B("ProfileHeaderComponentSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EBN A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C25492BxU() {
        super("ProfileHeaderComponent");
        this.A08 = true;
        this.A0A = true;
        this.A0B = true;
    }

    public static C89744Gn A05(C41681s6 c41681s6, String str) {
        return c41681s6.A0G(C25492BxU.class, "ProfileHeaderComponent", new Object[]{str}, 41825311);
    }

    public static C24014BXn A06(C41681s6 c41681s6) {
        C25492BxU c25492BxU = new C25492BxU();
        C24014BXn c24014BXn = new C24014BXn(c25492BxU, c41681s6, 0, 0);
        c24014BXn.A03 = new String[]{"colorScheme", "contextualProfileActionsListener", "coverPhotoUri", "fbUserSession", "name", "profileId", "profilePhotoUri"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c24014BXn.A02 = bitSetA1D;
        c24014BXn.A01 = c25492BxU;
        c24014BXn.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24014BXn;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i != 41825311) {
            if (i != 1046174140) {
                return null;
            }
            ((C25492BxU) c89744Gn.A00.A01).A01.C13("close_button");
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        String str = (String) AbstractC22354AkF.A0v(c89744Gn);
        C25492BxU c25492BxU = (C25492BxU) c4aq;
        c25492BxU.A01.Bvf(null, c25492BxU.A05, str);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C53C c53cA0F;
        String str = this.A04;
        MigColorScheme migColorScheme = this.A02;
        String str2 = this.A03;
        String str3 = this.A06;
        String str4 = this.A07;
        boolean z = this.A0B;
        boolean z2 = this.A08;
        boolean z3 = this.A0A;
        boolean z4 = this.A09;
        C26u c26uA0Q = AbstractC22353AkE.A0Q(c41681s6, 0);
        c26uA0Q.A0T();
        C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
        c26uA0X.A2U();
        c26uA0X.A25(C2GD.RELATIVE);
        if (str2 == null) {
            c53cA0F = null;
        } else {
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
            AbstractC22358AkJ.A19(c53eA06, c53gA0E, C53U.A01(resourcesA09.getDimension(C01882._name_removed__res_0x7f19000a), resourcesA09.getDimension(C01882._name_removed__res_0x7f19000a), 0.0f, 0.0f));
            c53eA06.A0R();
            c53eA06.A0T();
            c53eA06.A0a(128.0f);
            AbstractC22354AkF.A1G(c53eA06, str2);
            c53eA06.A2T(A0C);
            c53eA06.A1a(z2 ? A05(c41681s6, AbstractC93724aA.A00(76)) : null);
            c53eA06.A2H(true);
            c53eA06.A17(2132020901);
            c53cA0F = AbstractC22352AkD.A0F(c53eA06);
        }
        c26uA0X.A2P(c53cA0F);
        boolean z5 = !Platform.stringIsNullOrEmpty(str2);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0R();
        anonymousClass273A01.A1v(AnonymousClass277.END, 8.0f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        anonymousClass273A01.A1v(anonymousClass277, 2.0f);
        anonymousClass273A01.A0z(12.0f);
        C195349Jh c195349JhA05 = C196989Pr.A05(c41681s6);
        c195349JhA05.A2L("");
        c195349JhA05.A01.A04 = z5;
        c195349JhA05.A2P(migColorScheme);
        AbstractC165607oQ.A1M(c195349JhA05);
        anonymousClass273A01.A2P(c195349JhA05.A2N());
        AbstractC22354AkF.A1H(anonymousClass273A01, c41681s6, C25492BxU.class, "ProfileHeaderComponent", 1046174140);
        AbstractC165607oQ.A1K(c26uA0X, anonymousClass273A01);
        C53E c53eA062 = C53C.A06(c41681s6);
        C53G c53gA0F = AbstractC22364AkP.A0F();
        ((HTF) c53gA0F).A04 = new JZA(C0CS.A00(c41681s6.A0C, 4.0f), 0.0f, migColorScheme.AeB(), true);
        AbstractC165617oR.A18(c53eA062, c53gA0F);
        c53eA062.A0p(108.0f);
        c53eA062.A0a(108.0f);
        c53eA062.A1s(anonymousClass277, str2 != null ? 74 : 52);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c53eA062.A1s(anonymousClass2772, 2.0f);
        C2HE c2heA0o = null;
        AbstractC22354AkF.A1G(c53eA062, str3);
        c53eA062.A2T(A0C);
        c53eA062.A1a(z3 ? A05(c41681s6, "profile_picture") : null);
        c53eA062.A2H(true);
        c53eA062.A17(2132020908);
        c26uA0X.A2P(AbstractC22352AkD.A0F(c53eA062));
        c26uA0Q.A2O(c26uA0X);
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str, false);
        c2heA0i.A2o(C29T.A06);
        c2heA0i.A2U();
        c2heA0i.A2g(2);
        c2heA0i.A1a(z4 ? A05(c41681s6, "profile_name") : null);
        c2heA0i.A14(z ? R.attr.selectableItemBackground : 0);
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A0T();
        c2heA0i.A2Q();
        c2heA0i.A10(8.0f);
        c2heA0i.A1t(anonymousClass277, 8.0f);
        c2heA0i.A1t(anonymousClass2772, str4 == null ? 8.0f : 0.0f);
        c26uA0Q.A2O(c2heA0i);
        if (str4 != null) {
            c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
            AbstractC22358AkJ.A1P(c2heA0o, str4);
            c2heA0o.A2g(2);
            c2heA0o.A2p(migColorScheme);
            c2heA0o.A0T();
            c2heA0o.A2Q();
            c2heA0o.A10(8.0f);
            c2heA0o.A1t(anonymousClass277, 0.0f);
            c2heA0o.A1t(anonymousClass2772, 8.0f);
        }
        c26uA0Q.A2O(c2heA0o);
        return c26uA0Q.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A01, this.A03, this.A00, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09), Boolean.valueOf(this.A0A), this.A04, this.A05, this.A06, Boolean.valueOf(this.A0B), this.A07};
    }
}
