package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BxM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25484BxM extends AbstractC63432tz {
    public static final C29T A0D = C29T.A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;
    public C89744Gn A02;
    public C89744Gn A03;
    public C89744Gn A04;
    public C52052Sj A05;
    public C52052Sj A06;
    public C52052Sj A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A0A;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C25484BxM() {
        super("MigSearchBar");
        this.A0C = true;
        this.A0B = Collections.emptyList();
    }

    public static BZF A05(C41681s6 c41681s6) {
        C25484BxM c25484BxM = new C25484BxM();
        BZF bzf = new BZF(c25484BxM, c41681s6, 0, 0);
        bzf.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bzf.A02 = bitSetA1D;
        bzf.A01 = c25484BxM;
        bzf.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzf;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            C25538ByE c25538ByE = (C25538ByE) AbstractC165617oR.A0K(c41681s6);
            boolean z = ((C25484BxM) c4aq).A0C;
            C57162hE c57162hE = c25538ByE.A00;
            C24750yX.A0J(view, c57162hE);
            C1GB c1gb = c41681s6.A02;
            if (c1gb != null && (c89744Gn2 = ((C25484BxM) c1gb).A01) != null) {
                C4b5 c4b5 = new C4b5();
                c4b5.A00 = view;
                c89744Gn2.A00(c4b5);
                return null;
            }
            if (z) {
                C25508Bxk.A08(c41681s6, c57162hE);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0064  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        C89744Gn c89744Gn;
        boolean z;
        C25538ByE c25538ByE = (C25538ByE) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A08;
        boolean z2 = this.A0C;
        String str = this.A09;
        String str2 = this.A0A;
        List list = this.A0B;
        C57162hE c57162hE = c25538ByE.A00;
        C18P.A1I(fbUserSession, migColorScheme);
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c57162hE, 7);
        C1GB c1gb = c41681s6.A02;
        if (c1gb != null) {
            c89744Gn = ((C25484BxM) c1gb).A01;
            z = false;
            if (c89744Gn == null) {
            }
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            AbstractC22353AkE.A1D(EnumC34131dQ.A4s, c45761zkA0K, c49312FhA05, migColorScheme.BCP());
            AbstractC22356AkH.A1C(c49312FhA05);
            c49312FhA05.A0L();
            AbstractC22354AkF.A1O(anonymousClass273A01, c49312FhA05);
            C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s6);
            c24060BZhA05.A2Q(fbUserSession);
            c24060BZhA05.A2R(migColorScheme);
            C25508Bxk c25508Bxk = c24060BZhA05.A01;
            c25508Bxk.A0X = z;
            c25508Bxk.A0R = str;
            c25508Bxk.A0S = str2;
            c24060BZhA05.A2T(list);
            c24060BZhA05.A01.A0L = A0D;
            c24060BZhA05.A1a(c89744Gn);
            C25508Bxk c25508Bxk2 = c24060BZhA05.A01;
            c25508Bxk2.A0A = null;
            C1GB c1gb2 = c41681s6.A02;
            c25508Bxk2.A0E = c1gb2 != null ? null : ((C25484BxM) c1gb2).A03;
            c25508Bxk2.A0B = c1gb2 != null ? null : ((C25484BxM) c1gb2).A02;
            c25508Bxk2.A0F = c1gb2 != null ? null : ((C25484BxM) c1gb2).A04;
            AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
            AbstractC165617oR.A1J(c24060BZhA05, EnumC45451zD.A05, anonymousClass277);
            c24060BZhA05.A0x(1.5f);
            c24060BZhA05.A01.A00 = AbstractC22352AkD.A01(c24060BZhA05, 0.0f);
            c24060BZhA05.A0K();
            c24060BZhA05.A1m(c57162hE);
            anonymousClass273A01.A2P(c24060BZhA05.A2N());
            anonymousClass273A01.A1Q(AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 20.0f, migColorScheme.B7V()));
            C18O.A13(anonymousClass273A01, EnumC45451zD.A04, anonymousClass277);
            C18O.A13(anonymousClass273A01, EnumC45451zD.A03, AnonymousClass277.END);
            anonymousClass273A01.A0a(40.0f);
            anonymousClass273A01.A2U();
            AbstractC165607oQ.A1N(anonymousClass273A01, c41681s6, C25484BxM.class, "MigSearchBar");
            return anonymousClass273A01.A00;
        }
        c89744Gn = null;
        z = z2;
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
        AbstractC22353AkE.A1D(EnumC34131dQ.A4s, c45761zkA0K, c49312FhA052, migColorScheme.BCP());
        AbstractC22356AkH.A1C(c49312FhA052);
        c49312FhA052.A0L();
        AbstractC22354AkF.A1O(anonymousClass273A012, c49312FhA052);
        C24060BZh c24060BZhA052 = C25508Bxk.A05(c41681s6);
        c24060BZhA052.A2Q(fbUserSession);
        c24060BZhA052.A2R(migColorScheme);
        C25508Bxk c25508Bxk3 = c24060BZhA052.A01;
        c25508Bxk3.A0X = z;
        c25508Bxk3.A0R = str;
        c25508Bxk3.A0S = str2;
        c24060BZhA052.A2T(list);
        c24060BZhA052.A01.A0L = A0D;
        c24060BZhA052.A1a(c89744Gn);
        C25508Bxk c25508Bxk22 = c24060BZhA052.A01;
        c25508Bxk22.A0A = null;
        C1GB c1gb22 = c41681s6.A02;
        c25508Bxk22.A0E = c1gb22 != null ? null : ((C25484BxM) c1gb22).A03;
        c25508Bxk22.A0B = c1gb22 != null ? null : ((C25484BxM) c1gb22).A02;
        c25508Bxk22.A0F = c1gb22 != null ? null : ((C25484BxM) c1gb22).A04;
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.START;
        AbstractC165617oR.A1J(c24060BZhA052, EnumC45451zD.A05, anonymousClass2772);
        c24060BZhA052.A0x(1.5f);
        c24060BZhA052.A01.A00 = AbstractC22352AkD.A01(c24060BZhA052, 0.0f);
        c24060BZhA052.A0K();
        c24060BZhA052.A1m(c57162hE);
        anonymousClass273A012.A2P(c24060BZhA052.A2N());
        anonymousClass273A012.A1Q(AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 20.0f, migColorScheme.B7V()));
        C18O.A13(anonymousClass273A012, EnumC45451zD.A04, anonymousClass2772);
        C18O.A13(anonymousClass273A012, EnumC45451zD.A03, AnonymousClass277.END);
        anonymousClass273A012.A0a(40.0f);
        anonymousClass273A012.A2U();
        AbstractC165607oQ.A1N(anonymousClass273A012, c41681s6, C25484BxM.class, "MigSearchBar");
        return anonymousClass273A012.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25538ByE();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == -493367959) {
            C41681s6 c41681s6 = c52052Sj.A00;
            CharSequence charSequence = ((AnonymousClass815) obj).A00;
            C57162hE c57162hE = ((C25538ByE) AbstractC165617oR.A0K(c41681s6)).A00;
            C18P.A1I(charSequence, c57162hE);
            C25508Bxk.A0A(c41681s6, c57162hE, charSequence);
        } else {
            if (i == 739922575) {
                C41681s6 c41681s62 = c52052Sj.A00;
                C57162hE c57162hE2 = ((C25538ByE) AbstractC165617oR.A0K(c41681s62)).A00;
                C24750yX.A0G(c57162hE2, 1);
                C25508Bxk.A08(c41681s62, c57162hE2);
                return null;
            }
            if (i == 1278368245) {
                C41681s6 c41681s63 = c52052Sj.A00;
                C57162hE c57162hE3 = ((C25538ByE) AbstractC165617oR.A0K(c41681s63)).A00;
                C24750yX.A0G(c57162hE3, 1);
                return C25508Bxk.A06(c41681s63, c57162hE3);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A05, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A07, this, c44501xT);
        C52052Sj c52052Sj = this.A06;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25538ByE) abstractC64162vT).A00 = AbstractC22352AkD.A0Q();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, Boolean.valueOf(this.A0C), this.A00, this.A09, this.A0A, this.A0B};
    }
}
