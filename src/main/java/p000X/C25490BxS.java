package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.input.phonenumber.countrypicker.CountryIsoList;
import com.facebook.mig.input.phonenumber.countrypicker.MigCountryCodePickerDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25490BxS extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;
    public C89744Gn A04;
    public C89744Gn A05;
    public C52052Sj A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Cs8 A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC25925CJx A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BRX A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0H;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0I;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0J;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0K;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0L;
    public static final CharSequence A0N = "";
    public static final EnumC25925CJx A0M = EnumC25925CJx.A04;

    public C25490BxS() {
        super("MigPhoneNumberInput");
        this.A08 = A0M;
        this.A0L = true;
        this.A00 = 8388627;
        this.A01 = 0;
        this.A0D = "";
        this.A0J = Collections.emptyList();
        this.A0K = Collections.emptyList();
    }

    public static C24057BZe A05(C41681s6 c41681s6) {
        C25490BxS c25490BxS = new C25490BxS();
        C24057BZe c24057BZe = new C24057BZe(c25490BxS, c41681s6, 0, 0);
        c24057BZe.A03 = new String[]{"colorScheme", "fbUserSession", "fragmentManager", "placeholderText", "uniqueId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24057BZe.A02 = bitSetA1D;
        c24057BZe.A01 = c25490BxS;
        c24057BZe.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24057BZe;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        return AbstractC22357AkI.A0L(AbstractC51872Rq.A04, "inner_row");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C27250CrO c27250CrO;
        C89744Gn c89744Gn4;
        switch (c89744Gn.A01) {
            case -1974694341:
                C123565ri c123565ri = (C123565ri) obj;
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                View view = c123565ri.A00;
                boolean z = c123565ri.A01;
                boolean zA0V = C24750yX.A0V(c41681s6, view);
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22361AkM.A0H(zA0V ? 1 : 0, z), "updateState:MigPhoneNumberInput.setFocus");
                }
                C1GB c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn4 = ((C25490BxS) c1gb).A04) != null) {
                    C123565ri c123565ri2 = new C123565ri();
                    c123565ri2.A00 = view;
                    c123565ri2.A01 = z;
                    c27250CrO = c123565ri2;
                    c89744Gn3 = c89744Gn4;
                    break;
                }
                return null;
            case -1351902487:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                View view2 = ((C4b5) obj).A00;
                C25582Byw c25582Byw = (C25582Byw) AbstractC165617oR.A0K(c41681s62);
                boolean z2 = ((C25490BxS) c4aq).A0L;
                C57162hE c57162hE = c25582Byw.A00;
                C24750yX.A0J(view2, c57162hE);
                if (z2) {
                    C25508Bxk.A08(c41681s62, c57162hE);
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -232394596:
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                String str = ((C27484Cvt) obj).A01;
                C25582Byw c25582Byw2 = (C25582Byw) AbstractC165617oR.A0K(c41681s63);
                CYM cym = c25582Byw2.A01;
                boolean z3 = c25582Byw2.A03;
                int iA04 = AbstractC93754aD.A04(str, cym, 1);
                boolean zA1T = C18O.A1T(str.length());
                if (z3 != zA1T && c41681s63.A02 != null) {
                    c41681s63.A0S(AbstractC22361AkM.A0H(iA04, zA1T), "updateState:MigPhoneNumberInput.setHasPhoneNumberState");
                }
                C1GB c1gb2 = c41681s63.A02;
                if (c1gb2 != null && (c89744Gn2 = ((C25490BxS) c1gb2).A05) != null) {
                    String strA01 = AbstractC22352AkD.A0y("\\D+").A01(str, "");
                    String str2 = cym.A00;
                    String str3 = cym.A01;
                    C27250CrO c27250CrO2 = new C27250CrO();
                    c27250CrO2.A02 = strA01;
                    c27250CrO2.A00 = str2;
                    c27250CrO2.A01 = str3;
                    c27250CrO = c27250CrO2;
                    c89744Gn3 = c89744Gn2;
                    break;
                }
                return null;
            case 324102500:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s64 = c1gf2.A00;
                Object[] objArr = c89744Gn.A03;
                ImmutableList immutableList = (ImmutableList) objArr[0];
                Parcelable parcelable = (Parcelable) objArr[1];
                C25490BxS c25490BxS = (C25490BxS) c4aq2;
                C0X0 c0x0 = c25490BxS.A02;
                String str4 = c25490BxS.A0I;
                boolean z4 = c25490BxS.A0L;
                C24750yX.A0G(c41681s64, 0);
                AbstractC165637oT.A11(1, c0x0, str4, immutableList);
                C24750yX.A0G(parcelable, 5);
                if (z4) {
                    ImmutableList.m410of();
                    CountryIsoList countryIsoList = new CountryIsoList();
                    countryIsoList.A00 = immutableList;
                    AnonymousClass066.A04(!immutableList.isEmpty());
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    MigCountryCodePickerDialogFragment migCountryCodePickerDialogFragment = new MigCountryCodePickerDialogFragment();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("colorScheme", parcelable);
                    bundleA0G.putParcelable("countryIsos", countryIsoList);
                    migCountryCodePickerDialogFragment.setArguments(bundleA0G);
                    c0x0.A1I(new C23073Awe(c41681s64, 12), false);
                    migCountryCodePickerDialogFragment.A0x(c0x0, str4);
                    return null;
                }
                return null;
            case 1236338802:
                C41681s6 c41681s65 = c89744Gn.A00.A00;
                CYM cym2 = ((C27034Cnk) obj).A00;
                C57162hE c57162hE2 = ((C25582Byw) AbstractC165617oR.A0K(c41681s65)).A00;
                C18P.A1I(cym2, c57162hE2);
                if (c41681s65.A02 != null) {
                    c41681s65.A0S(AbstractC22360AkL.A0S(cym2), "updateState:MigPhoneNumberInput.updateCountry");
                }
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s65, 1490785800, c57162hE2);
                if (eventTrigger != null) {
                    AbstractC22361AkM.A1F(eventTrigger, "");
                }
                C169037vG.A0A(c41681s65, c57162hE2);
                return null;
            default:
                return null;
        }
        c89744Gn3.A00(c27250CrO);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x008d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        String str;
        C25582Byw c25582Byw = (C25582Byw) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A03;
        MigColorScheme migColorScheme = this.A0A;
        String str2 = this.A0I;
        C0X0 c0x0 = this.A02;
        CharSequence charSequence = this.A0E;
        CharSequence charSequence2 = this.A0D;
        boolean z2 = this.A0L;
        int i = this.A01;
        int i2 = this.A00;
        CharSequence charSequence3 = this.A0C;
        BRX brx = this.A09;
        EnumC25925CJx enumC25925CJx = this.A08;
        Cs8 cs8 = this.A07;
        List list = this.A0J;
        List list2 = this.A0K;
        String str3 = this.A0H;
        String str4 = this.A0F;
        CYM cym = c25582Byw.A01;
        ImmutableList immutableList = c25582Byw.A02;
        C57162hE c57162hE = c25582Byw.A00;
        C24750yX.A0G(fbUserSession, 1);
        AbstractC22363AkO.A1V(migColorScheme, str2, c0x0, charSequence, charSequence2);
        C24750yX.A0G(enumC25925CJx, 12);
        C24750yX.A0G(cym, 18);
        AbstractC22357AkI.A1S(immutableList, 19, c57162hE);
        if (enumC25925CJx == EnumC25925CJx.A05) {
            throw AnonymousClass001.A0P("Password toggle is not supported for phone number input");
        }
        MigCountryCodePickerDialogFragment migCountryCodePickerDialogFragment = (MigCountryCodePickerDialogFragment) c0x0.A0a(str2);
        if (migCountryCodePickerDialogFragment != null) {
            migCountryCodePickerDialogFragment.A00 = c41681s6.A0E(C25490BxS.class, "MigPhoneNumberInput", 1236338802);
        }
        BYH byhA05 = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        if (brx != null) {
            z = brx.A01;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1Q(AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 8.0f, migColorScheme.B7V()));
        anonymousClass273A01.A2U();
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A2C("inner_row");
        anonymousClass273A012.A2U();
        anonymousClass273A012.A0K();
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A0L();
        anonymousClass273A013.A0N();
        anonymousClass273A013.A0P();
        anonymousClass273A013.A2U();
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("+%s", cym.A00);
        C24750yX.A0C(strLocaleSafe);
        c2heA0n.A2q(strLocaleSafe);
        c2heA0n.A2c();
        c2heA0n.A27(str4);
        c2heA0n.A2U();
        anonymousClass273A013.A2O(c2heA0n);
        anonymousClass273A013.A1a(c41681s6.A0G(C25490BxS.class, "MigPhoneNumberInput", new Object[]{immutableList, migColorScheme}, 324102500));
        AbstractC165607oQ.A1M(anonymousClass273A013);
        anonymousClass273A013.A2L(c41681s6.A0P(2132025340));
        AbstractC22352AkD.A1K(anonymousClass273A013, anonymousClass273A012);
        C22722AqS c22722AqSA05 = C22723AqT.A05(c41681s6);
        c22722AqSA05.A01.A00 = 1;
        c22722AqSA05.A2P(migColorScheme);
        c22722AqSA05.A0a(18.0f);
        anonymousClass273A012.A2P(c22722AqSA05.A2N());
        C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s6);
        c24060BZhA05.A2Q(fbUserSession);
        c24060BZhA05.A1m(c57162hE);
        c24060BZhA05.A2R(migColorScheme);
        c24060BZhA05.A0K();
        c24060BZhA05.A0P();
        C25508Bxk c25508Bxk = c24060BZhA05.A01;
        c25508Bxk.A0Y = true;
        c25508Bxk.A0R = charSequence2;
        c25508Bxk.A0S = charSequence;
        c25508Bxk.A0N = enumC25925CJx;
        c25508Bxk.A0M = cs8;
        c25508Bxk.A08 = null;
        c25508Bxk.A0X = z2;
        c25508Bxk.A04 = 3;
        c25508Bxk.A02 = i;
        c25508Bxk.A01 = i2;
        c24060BZhA05.A27(str3);
        c24060BZhA05.A2S(list);
        c24060BZhA05.A2T(list2);
        c24060BZhA05.A01.A0F = c41681s6.A0E(C25490BxS.class, "MigPhoneNumberInput", -232394596);
        C89744Gn c89744GnA0A = c41681s6.A0A(C25490BxS.class, "MigPhoneNumberInput");
        C25508Bxk c25508Bxk2 = c24060BZhA05.A01;
        c25508Bxk2.A0B = c89744GnA0A;
        c25508Bxk2.A0A = null;
        c25508Bxk2.A0C = null;
        if (brx == null || (str = brx.A00) == null) {
            str = "";
        }
        c25508Bxk2.A0Q = str;
        C25508Bxk c25508BxkA2N = c24060BZhA05.A2N();
        C24750yX.A0C(c25508BxkA2N);
        anonymousClass273A012.A2P(c25508BxkA2N);
        if (z) {
            byhA05 = C25375Bvb.A05(c41681s6);
            C25375Bvb c25375Bvb = byhA05.A01;
            c25375Bvb.A00 = fbUserSession;
            BitSet bitSet = byhA05.A02;
            bitSet.set(1);
            c25375Bvb.A01 = migColorScheme;
            bitSet.set(0);
            byhA05.A0P();
        }
        anonymousClass273A012.A2O(byhA05);
        anonymousClass273A01.A2O(anonymousClass273A012);
        AbstractC165607oQ.A1N(anonymousClass273A01, c41681s6, C25490BxS.class, "MigPhoneNumberInput");
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        BZX bzxA05 = C25455Bwt.A05(c41681s6);
        bzxA05.A2O(fbUserSession);
        bzxA05.A2P(migColorScheme);
        bzxA05.A2S(AnonymousClass001.A1S(brx));
        bzxA05.A2Q(brx != null ? brx.A00 : null);
        bzxA05.A2R(charSequence3);
        bzxA05.A2H(true);
        c26uA01.A2O(bzxA05);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25582Byw();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == 1490785800) {
            C41681s6 c41681s6 = c52052Sj.A00;
            CharSequence charSequence = ((AnonymousClass815) obj).A00;
            C57162hE c57162hE = ((C25582Byw) AbstractC165617oR.A0K(c41681s6)).A00;
            C18P.A1I(charSequence, c57162hE);
            C25508Bxk.A0A(c41681s6, c57162hE, charSequence);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A06;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25582Byw c25582Byw = (C25582Byw) abstractC64162vT;
        CharSequence charSequence = this.A0D;
        String str = this.A0G;
        ImmutableList immutableListA01 = this.A0B;
        C24750yX.A0G(charSequence, 5);
        PhoneNumberUtil phoneNumberUtil = (PhoneNumberUtil) C272118f.A01(131168);
        C1D3 c1d3A0E = AbstractC22364AkP.A0E();
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        if (immutableListA01 == null || immutableListA01.isEmpty()) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C09U c09uA00 = C09T.A00(Locale.getISOCountries());
            while (c09uA00.hasNext()) {
                builder.add(c09uA00.next());
            }
            immutableListA01 = C1C4.A01(builder);
        }
        if (str == null && (str = (String) immutableListA01.get(0)) == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        CYM cymA00 = AbstractC26534CfI.A00(c1d3A0E, phoneNumberUtil, str);
        c25582Byw.A03 = Boolean.valueOf(charSequence.length() > 0).booleanValue();
        c25582Byw.A00 = c57162hEA0Q;
        c25582Byw.A01 = cymA00;
        c25582Byw.A02 = immutableListA01;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A0B, this.A0A, this.A0F, this.A07, Boolean.valueOf(this.A0L), this.A09, this.A03, this.A02, Integer.valueOf(this.A00), this.A0C, Integer.valueOf(this.A01), this.A0G, this.A0D, this.A0J, this.A0H, this.A0E, this.A0K, this.A0I};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
