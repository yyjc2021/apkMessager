package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.BvV */
/* loaded from: classes6.dex */
public final class C25369BvV extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C52052Sj A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C33788Fvj A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25369BvV() {
        super("MigTitleBarClearableEditText");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x007c, code lost:
    
        if (r0 != false) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0057  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C41681s6 c41681s6;
        C57162hE c57162hE;
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -612397567:
                c41681s6 = c89744Gn.A00.A00;
                c57162hE = ((C25551ByR) AbstractC165617oR.A0K(c41681s6)).A00;
                Boolean boolA0g = C18N.A0g();
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(boolA0g), "updateState:MigTitleBarClearableEditText.showClearTextButton");
                }
                C25508Bxk.A0A(c41681s6, c57162hE, "");
                break;
            case 378110312:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                String str = ((C27484Cvt) obj).A01;
                C33788Fvj c33788Fvj = ((C25369BvV) c4aq).A02;
                C24750yX.A0G(c41681s62, 0);
                if (c33788Fvj != null) {
                    String str2 = str;
                    if (str == null || str.length() == 0) {
                        str2 = null;
                    }
                    c33788Fvj.A00.A1f(str2, true);
                }
                if (str != null) {
                    boolean z = str.length() == 0;
                    Boolean boolA0q = AbstractC22353AkE.A0q(z);
                    if (c41681s62.A02 != null) {
                        c41681s62.A0S(AbstractC22360AkL.A0S(boolA0q), "updateState:MigTitleBarClearableEditText.showClearTextButton");
                        return null;
                    }
                }
                return null;
            case 1803022739:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                c41681s6 = c1gf2.A00;
                C25551ByR c25551ByR = (C25551ByR) AbstractC165617oR.A0K(c41681s6);
                boolean z2 = ((C25369BvV) c4aq2).A06;
                c57162hE = c25551ByR.A00;
                break;
            default:
                return null;
        }
        C25508Bxk.A08(c41681s6, c57162hE);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25551ByR c25551ByR = (C25551ByR) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        String str = this.A04;
        String str2 = this.A05;
        boolean z = c25551ByR.A01;
        C57162hE c57162hE = c25551ByR.A00;
        C18P.A1I(fbUserSession, migColorScheme);
        C24750yX.A0G(c57162hE, 8);
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s6);
        c24060BZhA05.A2Q(fbUserSession);
        c24060BZhA05.A0K();
        c24060BZhA05.A2R(migColorScheme);
        if (str2 == null || str2.length() == 0) {
            str2 = "";
        }
        C25508Bxk c25508Bxk = c24060BZhA05.A01;
        c25508Bxk.A0R = str2;
        c25508Bxk.A0S = str;
        c25508Bxk.A02 = 6;
        c24060BZhA05.A1m(c57162hE);
        c25508Bxk.A0X = true;
        c24060BZhA05.A01.A00 = AbstractC22352AkD.A01(c24060BZhA05, 0.0f);
        c24060BZhA05.A0K();
        C29T c29t = C29T.A09;
        C25508Bxk c25508Bxk2 = c24060BZhA05.A01;
        c25508Bxk2.A0L = c29t;
        c25508Bxk2.A0a = false;
        c25508Bxk2.A0N = z ? EnumC25925CJx.A03 : EnumC25925CJx.A04;
        c24060BZhA05.A01.A0M = new Cs8(EnumC34131dQ.A2M, EnumC45781zm.A0K, c41681s6.A0P(R.string._name_removed__res_0x7f140217), true);
        c24060BZhA05.A01.A0F = c41681s6.A07(C25369BvV.class, "MigTitleBarClearableEditText");
        c24060BZhA05.A01.A08 = c41681s6.A0E(C25369BvV.class, "MigTitleBarClearableEditText", -612397567);
        anonymousClass273A0S.A2P(c24060BZhA05.A2N());
        anonymousClass273A0S.A1l(c41681s6.A0C(C25369BvV.class, "MigTitleBarClearableEditText"));
        return anonymousClass273A0S.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25551ByR();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == 1597260695) {
            C41681s6 c41681s6 = c52052Sj.A00;
            C25508Bxk.A08(c41681s6, ((C25551ByR) AbstractC165617oR.A0K(c41681s6)).A00);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A01;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25551ByR c25551ByR = (C25551ByR) abstractC64162vT;
        String str = this.A05;
        C24750yX.A0G(c41681s6, 0);
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        Boolean boolA0q = AbstractC22353AkE.A0q(str == null || str.length() == 0);
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(boolA0q), "updateState:MigTitleBarClearableEditText.showClearTextButton");
        }
        c25551ByR.A00 = c57162hEA0Q;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A04, this.A05, this.A02, Boolean.valueOf(this.A06)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
