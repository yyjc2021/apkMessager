package p000X;

import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueAutoIdentificationOauthContinueAs;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$style.C01942;

/* renamed from: X.LsK, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46149LsK extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AccountCandidateModel A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47724Mn9 A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MHA A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;
    public static final int A08 = EnumC45451zD.A06.A00();
    public static final int A06 = AbstractC22353AkE.A02();
    public static final int A07 = AbstractC22353AkE.A00();
    public static final int A09 = EnumC45451zD.A07.A00();

    public C46149LsK() {
        super("AccountAutoIdentificationOauthContinueAsComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        boolean z;
        Uri uriA00;
        C1GB c1gbA2N;
        FbUserSession fbUserSession = this.A01;
        AccountCandidateModel accountCandidateModel = this.A00;
        String str = this.A05;
        MigColorScheme migColorScheme = this.A04;
        AbstractC272018e.A05(132700);
        C36571hz c36571hz = (C36571hz) C1C7.A04(fbUserSession, 16670);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass2772);
        if (accountCandidateModel.firstName != null) {
            z = true;
            try {
                uriA00 = C0C4.A04(accountCandidateModel.profilePictureUri);
            } catch (SecurityException | UnsupportedOperationException unused) {
                uriA00 = null;
            }
        } else {
            z = false;
            uriA00 = C0CP.A00(C01892.default_avatar_neutral);
        }
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        float f = A06;
        c26uA012.A0s(f);
        c26uA012.A0K();
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        if (!z || uriA00 == null) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(AbstractC47244Mer.A00(c41681s6.A0C, migColorScheme));
            c49312FhA05.A0s(129.0f);
            AbstractC165617oR.A1J(c49312FhA05, EnumC45451zD.A04, anonymousClass277);
            EnumC45481zG enumC45481zG = EnumC45481zG.A04;
            c49312FhA05.A1A(enumC45481zG.resId);
            c49312FhA05.A1K(enumC45481zG.resId);
            c1gbA2N = c49312FhA05.A2N();
        } else {
            C195299Jc c195299JcA05 = C179298bo.A05(c41681s6, C01942._name_removed__res_0x7f1f021a);
            c195299JcA05.A2P(fbUserSession);
            c195299JcA05.A01.A01 = ((AbstractC88894Cm) c195299JcA05).A02.A05(EnumC45481zG.A04.resId);
            c195299JcA05.A2Q(c36571hz.A0E(uriA00, EnumC51172Oe.A0T));
            c195299JcA05.A0s(129.0f);
            AbstractC165617oR.A1J(c195299JcA05, EnumC45451zD.A04, anonymousClass277);
            c195299JcA05.A1o(c28u);
            c1gbA2N = c195299JcA05.A2N();
        }
        c26uA012.A2P(c1gbA2N);
        String str2 = str;
        C2HE c2heA0d = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        if (z) {
            str2 = accountCandidateModel.name;
        }
        c2heA0d.A2q(AbstractC165617oR.A0u(c41681s6, str2, 2132018865));
        c2heA0d.A2o(C29T.A06);
        c2heA0d.A2D(true);
        c2heA0d.A2U();
        c2heA0d.A0s(f);
        c2heA0d.A1s(anonymousClass277, f);
        c2heA0d.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA0d);
        C2HE c2heA0d2 = AbstractC44812L6r.A0d(c41681s6, migColorScheme);
        AbstractC22358AkJ.A1R(c2heA0d2, AbstractC165617oR.A0u(c41681s6, str, z ? 2132018864 : 2132018863));
        c2heA0d2.A0s(f);
        c2heA0d2.A1s(anonymousClass277, f);
        c2heA0d2.A2Q();
        AbstractC22355AkG.A1C(c26uA012, c26uA0h, c2heA0d2.A2N());
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        BZL bzlA0I = AbstractC44815L6u.A0I(fbUserSession, c41681s6);
        int i3 = z ? 2132018855 : 2132018856;
        C25456Bwu c25456Bwu = bzlA0I.A01;
        c25456Bwu.A00 = i3;
        if (z) {
            str = accountCandidateModel.firstName;
        }
        c25456Bwu.A05 = str;
        bzlA0I.A0s(A07);
        float f2 = A09;
        bzlA0I.A1s(anonymousClass277, f2);
        bzlA0I.A1s(anonymousClass2772, f2);
        AbstractC44812L6r.A1P(c26uA013, c41681s6.A0E(C46149LsK.class, "AccountAutoIdentificationOauthContinueAsComponent", -1047175806), bzlA0I);
        BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
        bzlA0J.A2P(2132024902);
        bzlA0J.A0s(f);
        bzlA0J.A1s(anonymousClass277, f2);
        AbstractC44812L6r.A1P(c26uA013, c41681s6.A0E(C46149LsK.class, "AccountAutoIdentificationOauthContinueAsComponent", 2037761066), bzlA0J);
        c26uA013.A0s(A08);
        AbstractC22355AkG.A1C(c26uA0h, c26uA01, c26uA013.A00);
        c26uA01.A19(View.MeasureSpec.getSize(i2));
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -1047175806) {
            C46185Lsv c46185Lsv = ((C46149LsK) c89744Gn.A00.A01).A02.A00;
            AbstractC44810L6p.A0J(c46185Lsv.A02).A0F(EnumC46611MHt.A0x, c46185Lsv.A1e());
            FragmentActivity activity = c46185Lsv.getActivity();
            if (activity != null) {
                HTL htl = (HTL) c46185Lsv.A06.get();
                FbUserSession fbUserSession = c46185Lsv.A00;
                AnonymousClass066.A00(fbUserSession);
                NNZ nnzA0F = htl.A0F(activity, fbUserSession, c46185Lsv.A09, C0RG.A0j, C0RG.A00, ((AccountLoginSegueAutoIdentificationOauthContinueAs) ((AbstractC44967LEr) c46185Lsv).A02).A08, "", c46185Lsv.A1e());
                FbUserSession fbUserSession2 = c46185Lsv.A00;
                AnonymousClass066.A00(fbUserSession2);
                nnzA0F.A06(fbUserSession2, false, true);
                return null;
            }
        } else if (i == 2037761066) {
            C46185Lsv c46185Lsv2 = ((C46149LsK) c89744Gn.A00.A01).A02.A00;
            AbstractC44810L6p.A0J(c46185Lsv2.A02).A0F(EnumC46611MHt.A0v, c46185Lsv2.A1e());
            c46185Lsv2.A1b(EnumC46585MGs.A07);
        }
        return null;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01, this.A03, this.A04, this.A05};
    }
}
