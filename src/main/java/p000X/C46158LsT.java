package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.Layout;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.LsT */
/* loaded from: classes9.dex */
public final class C46158LsT extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public OYd A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC46555MFg A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC48665NFq A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;
    public static final EnumC46555MFg A0F = EnumC46555MFg.MESSENGER;
    public static final int A0D = EnumC45451zD.A06.A00();
    public static final int A0A = EnumC45451zD.A03.A00();
    public static final int A0B = AbstractC22353AkE.A02();
    public static final int A0C = AbstractC22353AkE.A00();
    public static final int A0E = EnumC45451zD.A07.A00();

    public C46158LsT() {
        super("AccountSSORootComponent");
        this.A03 = A0F;
    }

    public static AbstractC63432tz A05(C41681s6 c41681s6, MigColorScheme migColorScheme, float f, float f2, float f3, int i, boolean z) {
        if (i <= 0) {
            return AbstractC44814L6t.A0N(c41681s6).A00;
        }
        C29T c29t = C29T.A09;
        Context context = c41681s6.A0C;
        String strA00 = AbstractC139756gQ.A00(context, i);
        Resources resources = context.getResources();
        String quantityString = z ? resources.getQuantityString(R.plurals._name_removed__res_0x7f120003, i) : AbstractC22360AkL.A0r(resources, i, R.plurals._name_removed__res_0x7f120002);
        AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
        C2IM c2imA0H = AbstractC44815L6u.A0H(c41681s6, c29t, strA00);
        c2imA0H.A10(AbstractC44815L6u.A01(c2imA0H, i));
        c2imA0H.A16(C01903.orca_settings_row_badge);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        c2imA0H.A2w(alignment);
        c2imA0H.A31(EnumC49722Gy.A03);
        c2imA0H.A0L();
        anonymousClass273A05.A2P(c2imA0H.A2N());
        C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
        c2heA0c.A2q(quantityString);
        c2heA0c.A2o(c29t);
        c2heA0c.A2V();
        c2heA0c.A2O(alignment);
        c2heA0c.A1s(AnonymousClass277.LEFT, f3);
        c2heA0c.A0L();
        AbstractC22355AkG.A1O(anonymousClass273A05, c2heA0c);
        anonymousClass273A05.A0K();
        anonymousClass273A05.A0s(f);
        anonymousClass273A05.A0r(f2);
        anonymousClass273A05.A2V();
        return anonymousClass273A05.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C6G3 A06(FbUserSession fbUserSession, FirstPartySsoSessionInfo firstPartySsoSessionInfo, C41681s6 c41681s6, C89744Gn c89744Gn, C46902MVn c46902MVn, MigColorScheme migColorScheme, float f) throws Resources.NotFoundException {
        C1GB c1gb;
        String strA00;
        String string;
        StringBuffer stringBuffer;
        Resources resources;
        int i;
        int i2;
        boolean z;
        Resources resources2;
        int i3;
        int i4;
        C2IK c2ikA2N;
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        C6G3 c6g3 = c6g4A05.A01;
        C41731sB c41731sB = ((AbstractC88894Cm) c6g4A05).A02;
        c6g3.A04 = c41731sB.A03(C01872._name_removed__res_0x7f180003);
        float fA00 = AbstractC44815L6u.A00(c6g4A05, c6g3, c41731sB, f, c41731sB.A03(C01872._name_removed__res_0x7f180003));
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0b(fA00);
        c26uA01.A2V();
        AnonymousClass273 anonymousClass273A05 = AnonymousClass271.A05(c41681s6);
        anonymousClass273A05.A2U();
        anonymousClass273A05.A0w(12.0f);
        anonymousClass273A05.A0t(12.0f);
        C53402Zq c53402ZqA05 = C53382Zo.A05(c41681s6);
        c53402ZqA05.A2P(fbUserSession);
        c53402ZqA05.A0p(56.0f);
        c53402ZqA05.A0a(56.0f);
        c53402ZqA05.A2S(C18N.A0a(firstPartySsoSessionInfo.A08));
        c53402ZqA05.A2R(c46902MVn.A03);
        anonymousClass273A05.A2P(c53402ZqA05.A2N());
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0w(6.0f);
        c26uA012.A0t(6.0f);
        C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
        c2heA0c.A2q(firstPartySsoSessionInfo.A06);
        c2heA0c.A28(C18M.A00(158));
        c2heA0c.A2d();
        c2heA0c.A2U();
        c2heA0c.A0w(12.0f);
        AbstractC165607oQ.A1L(c26uA012, c2heA0c);
        boolean z2 = c46902MVn.A08;
        int i5 = A0E;
        if (z2) {
            float f2 = i5;
            float f3 = A0C;
            int i6 = firstPartySsoSessionInfo.A01;
            if (i6 == 0 && firstPartySsoSessionInfo.A02 == 0 && firstPartySsoSessionInfo.A00 == 0 && firstPartySsoSessionInfo.A03 == 0) {
                c1gb = C26D.A01(c41681s6, null, 0).A00;
            } else {
                C29T c29t = C29T.A09;
                int i7 = firstPartySsoSessionInfo.A02;
                if (i7 > 0) {
                    Context context = c41681s6.A0C;
                    strA00 = AbstractC139756gQ.A00(context, i7);
                    resources2 = context.getResources();
                    i3 = R.plurals._name_removed__res_0x7f120004;
                    i4 = firstPartySsoSessionInfo.A02;
                } else if (i6 > 0) {
                    i7 = i6;
                    Context context2 = c41681s6.A0C;
                    strA00 = AbstractC139756gQ.A00(context2, i6);
                    resources2 = context2.getResources();
                    i3 = R.plurals._name_removed__res_0x7f120003;
                    i4 = firstPartySsoSessionInfo.A01;
                } else {
                    int i8 = firstPartySsoSessionInfo.A03;
                    if (i8 > 0) {
                        Context context3 = c41681s6.A0C;
                        strA00 = AbstractC139756gQ.A00(context3, i8);
                        stringBuffer = new StringBuffer(strA00);
                        stringBuffer.append(" ");
                        resources = context3.getResources();
                        i = R.plurals._name_removed__res_0x7f120001;
                        i2 = firstPartySsoSessionInfo.A03;
                    } else {
                        int i9 = firstPartySsoSessionInfo.A00;
                        if (i9 > 0) {
                            Context context4 = c41681s6.A0C;
                            strA00 = AbstractC139756gQ.A00(context4, i9);
                            stringBuffer = new StringBuffer(strA00);
                            stringBuffer.append(" ");
                            resources = context4.getResources();
                            i = R.plurals._name_removed__res_0x7f120000;
                            i2 = firstPartySsoSessionInfo.A00;
                        } else {
                            strA00 = "";
                            string = "";
                            i7 = 0;
                            z = true;
                            AnonymousClass273 anonymousClass273A052 = AnonymousClass271.A05(c41681s6);
                            if (z) {
                                c2ikA2N = null;
                            } else {
                                C2IM c2imA0H = AbstractC44815L6u.A0H(c41681s6, c29t, strA00);
                                c2imA0H.A10(AbstractC44815L6u.A01(c2imA0H, i7));
                                c2imA0H.A16(C01903.orca_settings_row_badge);
                                c2imA0H.A2W();
                                c2imA0H.A31(EnumC49722Gy.A03);
                                c2imA0H.A0L();
                                c2ikA2N = c2imA0H.A2N();
                            }
                            anonymousClass273A052.A2P(c2ikA2N);
                            C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
                            c2heA0c2.A2q(string);
                            c2heA0c2.A2o(c29t);
                            c2heA0c2.A2V();
                            c2heA0c2.A2Q();
                            AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
                            if (z) {
                                f3 = 0.0f;
                            }
                            c2heA0c2.A1s(anonymousClass277, f3);
                            c2heA0c2.A0L();
                            AbstractC22355AkG.A1O(anonymousClass273A052, c2heA0c2);
                            anonymousClass273A052.A0K();
                            anonymousClass273A052.A0s(f2);
                            anonymousClass273A052.A0r(f2);
                            anonymousClass273A052.A0w(A0B);
                            c1gb = anonymousClass273A052.A00;
                        }
                    }
                    stringBuffer.append(resources.getQuantityString(i, i2));
                    string = stringBuffer.toString();
                    i7 = 0;
                    z = true;
                    AnonymousClass273 anonymousClass273A0522 = AnonymousClass271.A05(c41681s6);
                    if (z) {
                    }
                    anonymousClass273A0522.A2P(c2ikA2N);
                    C2HE c2heA0c22 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
                    c2heA0c22.A2q(string);
                    c2heA0c22.A2o(c29t);
                    c2heA0c22.A2V();
                    c2heA0c22.A2Q();
                    AnonymousClass277 anonymousClass2772 = AnonymousClass277.LEFT;
                    if (z) {
                    }
                    c2heA0c22.A1s(anonymousClass2772, f3);
                    c2heA0c22.A0L();
                    AbstractC22355AkG.A1O(anonymousClass273A0522, c2heA0c22);
                    anonymousClass273A0522.A0K();
                    anonymousClass273A0522.A0s(f2);
                    anonymousClass273A0522.A0r(f2);
                    anonymousClass273A0522.A0w(A0B);
                    c1gb = anonymousClass273A0522.A00;
                }
                string = resources2.getQuantityString(i3, i4);
                z = false;
                AnonymousClass273 anonymousClass273A05222 = AnonymousClass271.A05(c41681s6);
                if (z) {
                }
                anonymousClass273A05222.A2P(c2ikA2N);
                C2HE c2heA0c222 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
                c2heA0c222.A2q(string);
                c2heA0c222.A2o(c29t);
                c2heA0c222.A2V();
                c2heA0c222.A2Q();
                AnonymousClass277 anonymousClass27722 = AnonymousClass277.LEFT;
                if (z) {
                }
                c2heA0c222.A1s(anonymousClass27722, f3);
                c2heA0c222.A0L();
                AbstractC22355AkG.A1O(anonymousClass273A05222, c2heA0c222);
                anonymousClass273A05222.A0K();
                anonymousClass273A05222.A0s(f2);
                anonymousClass273A05222.A0r(f2);
                anonymousClass273A05222.A0w(A0B);
                c1gb = anonymousClass273A05222.A00;
            }
        }
        AbstractC44814L6t.A1F(c26uA012, c1gb, anonymousClass273A05);
        c26uA01.A2O(anonymousClass273A05);
        c6g4A05.A2d(c26uA01.A00);
        c6g4A05.A1a(c89744Gn);
        return c6g4A05.A2N();
    }

    public static LrY A07(C41681s6 c41681s6) {
        C46158LsT c46158LsT = new C46158LsT();
        LrY lrY = new LrY(c46158LsT, c41681s6, 0, 0);
        lrY.A03 = new String[]{"colorScheme", "fbUserSession", "loginStyle", "showMultiSsoWithRichContext"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        lrY.A02 = bitSetA1D;
        lrY.A01 = c46158LsT;
        lrY.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return lrY;
    }

    public static C25456Bwu A08(FbUserSession fbUserSession, C41681s6 c41681s6, C46902MVn c46902MVn, float f, float f2, boolean z) {
        String str;
        EnumC46575MGc enumC46575MGc = c46902MVn.A02 == EnumC46555MFg.FACEBOOK ? EnumC46575MGc.FACEBOOK : EnumC46575MGc.PRIMARY;
        BZL bzlA05 = C25456Bwu.A05(c41681s6);
        bzlA05.A2Q(fbUserSession);
        bzlA05.A2R(enumC46575MGc);
        bzlA05.A2A("continue_as_button");
        C25456Bwu c25456Bwu = bzlA05.A01;
        c25456Bwu.A00 = 2132017861;
        c25456Bwu.A05 = (!z || (str = c46902MVn.A04) == null) ? c46902MVn.A04 : str.split(" ")[0];
        AbstractC22354AkF.A1H(bzlA05, c41681s6, C46158LsT.class, "AccountSSORootComponent", 1371937264);
        bzlA05.A0s(f);
        bzlA05.A0r(f2);
        return bzlA05.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        C1GB c1gbA2N;
        C26u c26uA01;
        C25456Bwu c25456BwuA2N;
        C1GB c1gbA0P;
        C1GB c1gbA2N2;
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A05;
        EnumC46555MFg enumC46555MFg = this.A03;
        String str = this.A06;
        List list = this.A08;
        String str2 = this.A07;
        int i3 = this.A00;
        boolean z = this.A09;
        C45661za c45661za = (C45661za) C272118f.A01(16709);
        int size = View.MeasureSpec.getSize(i2);
        Context context = c41681s6.A0C;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(2132344973);
        boolean zA1W = AbstractC165627oS.A1W(dimensionPixelSize, size);
        C46902MVn c46902MVn = new C46902MVn();
        c46902MVn.A02 = enumC46555MFg;
        c46902MVn.A04 = str;
        c46902MVn.A06 = list;
        c46902MVn.A05 = str2;
        c46902MVn.A00 = i3;
        c46902MVn.A08 = z;
        c46902MVn.A07 = zA1W;
        c46902MVn.A01 = c45661za;
        c46902MVn.A03 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        EnumC45451zD enumC45451zD = EnumC45451zD.A06;
        C18O.A13(c26uA012, enumC45451zD, anonymousClass277);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        C18O.A13(c26uA012, enumC45451zD, anonymousClass2772);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.HORIZONTAL;
        C18O.A13(c26uA012, enumC45451zD, anonymousClass2773);
        if (size == 0) {
            size = dimensionPixelSize;
        }
        c26uA012.A19(size);
        if (c46902MVn.A02 == EnumC46555MFg.FACEBOOK_MULTI_ACCOUNT) {
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            List list2 = c46902MVn.A06;
            if (list2.size() > 0) {
                c26uA013.A2P(A06(fbUserSession, (FirstPartySsoSessionInfo) list2.get(0), c41681s6, c41681s6.A0E(C46158LsT.class, "AccountSSORootComponent", -1031035739), c46902MVn, migColorScheme, 0.0f));
            }
            if (list2.size() > 1) {
                c26uA013.A2P(A06(fbUserSession, (FirstPartySsoSessionInfo) list2.get(1), c41681s6, c41681s6.A0E(C46158LsT.class, "AccountSSORootComponent", -1002406588), c46902MVn, migColorScheme, A0B));
            }
            if (list2.size() > 2) {
                c26uA013.A2P(A06(fbUserSession, (FirstPartySsoSessionInfo) list2.get(2), c41681s6, c41681s6.A0E(C46158LsT.class, "AccountSSORootComponent", -973777437), c46902MVn, migColorScheme, A0B));
            }
            C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
            C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, 0);
            C26u c26uA014 = C26D.A01(c41681s6, null, 0);
            c26uA014.A1s(anonymousClass277, AnonymousClass001.A1P(AbstractC22358AkJ.A04(context), 2) ? 0.0f : 40.0f);
            if (c46902MVn.A07) {
                c1gbA2N2 = C26D.A01(c41681s6, null, 0).A00;
            } else {
                C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                c49312FhA05.A2S(AbstractC47244Mer.A00(context, c46902MVn.A03));
                c49312FhA05.A1s(anonymousClass277, 0.0f);
                c49312FhA05.A1s(anonymousClass2772, 0.0f);
                c49312FhA05.A0a(62.0f);
                c1gbA2N2 = c49312FhA05.A2N();
            }
            AbstractC22355AkG.A1C(c26uA014, c26uA0h, c1gbA2N2);
            C26u c26uA015 = C26D.A01(c41681s6, null, 0);
            C2HE c2heA0c = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c.A2h(2132024904);
            c2heA0c.A2d();
            c2heA0c.A2U();
            c2heA0c.A1s(anonymousClass277, 0.0f);
            c2heA0c.A1s(anonymousClass2772, 0.0f);
            c2heA0c.A2Q();
            AbstractC165607oQ.A1L(c26uA015, c2heA0c);
            C2HE c2heA0c2 = AbstractC44812L6r.A0c(c41681s6, migColorScheme);
            c2heA0c2.A2h(2132024894);
            c2heA0c2.A2Z();
            c2heA0c2.A2V();
            c2heA0c2.A1s(anonymousClass277, 0.0f);
            c2heA0c2.A1s(anonymousClass2772, 0.0f);
            c2heA0c2.A2Q();
            AbstractC165607oQ.A1L(c26uA015, c2heA0c2);
            float f = A0A;
            c26uA015.A1s(anonymousClass277, f);
            AbstractC22352AkD.A1G(c26uA015, c26uA0h);
            C26u c26uA016 = C26D.A01(c41681s6, null, 0);
            AbstractC22352AkD.A1G(c26uA013, c26uA016);
            c26uA016.A1s(anonymousClass277, 32.0f);
            c26uA016.A1u(anonymousClass2773, AbstractC22358AkJ.A04(context) == 2 ? 20.0f : 0.0f);
            AbstractC44815L6u.A1H(c26uA0h, c26uA016.A00, c41681s6);
            C26u c26uA017 = C26D.A01(c41681s6, null, 0);
            float f2 = A0D;
            BZL bzlA0J = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
            bzlA0J.A2P(2132024893);
            bzlA0J.A2A("skip_button");
            bzlA0J.A1s(anonymousClass277, f2);
            bzlA0J.A1s(anonymousClass2772, f);
            AbstractC44812L6r.A1P(c26uA017, c41681s6.A0E(C46158LsT.class, "AccountSSORootComponent", 2037761066), bzlA0J);
            AbstractC22352AkD.A1G(c26uA017, c26uA0h);
            c1gbA0P = AbstractC44814L6t.A0P(c26uA0h, c22826AsKA05);
        } else {
            String str3 = c46902MVn.A05;
            C26u c26uA018 = C26D.A01(c41681s6, null, 0);
            c26uA018.A0K();
            C26u c26uA019 = C26D.A01(c41681s6, null, 0);
            if (str3 != null) {
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
                AbstractC165617oR.A1J(c26uA019, enumC45451zD2, anonymousClass277);
                c26uA019.A0K();
                ImmutableList immutableListM411of = ImmutableList.m411of((Object) C18N.A0a(c46902MVn.A05));
                ImmutableList immutableListM410of = ImmutableList.m410of();
                C53292Zf c53292Zf = AbstractC53282Ze.A01;
                EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0F;
                EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
                EnumC53342Zk enumC53342Zk2 = EnumC53342Zk.A0G;
                C28u c28u = C28u.CENTER;
                C79893nP c79893nP = new C79893nP();
                c79893nP.A00(c28u);
                c79893nP.A01(anonymousClass277, AbstractC22358AkJ.A04(context) == 2 ? 0.0f : 129.0f);
                c79893nP.A01(anonymousClass2772, AbstractC165607oQ.A02(enumC45451zD2));
                c79893nP.A00(c28u);
                c26uA019.A2P(new C33Q(fbUserSession, null, c79893nP.A00, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk2, migColorScheme, immutableListM411of, immutableListM410of, -1, false, false));
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A2p(migColorScheme);
                c2heA05.A2H(true);
                c2heA05.A2v(false);
                c2heA05.A2q(c46902MVn.A04);
                c2heA05.A2o(C29T.A06);
                c2heA05.A2D(true);
                float f3 = A0C;
                c2heA05.A1s(anonymousClass277, f3);
                c2heA05.A2Q();
                c2heA05.A2U();
                AbstractC165607oQ.A1L(c26uA019, c2heA05);
                float f4 = A0E;
                AbstractC22355AkG.A1C(c26uA019, c26uA018, A05(c41681s6, migColorScheme, f4, f4, f3, c46902MVn.A00, true));
                c26uA01 = C26D.A01(c41681s6, null, 0);
                float f5 = A0B;
                c26uA01.A2P(A08(fbUserSession, c41681s6, c46902MVn, f5, f4, true));
                BZL bzlA0J2 = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
                bzlA0J2.A2P(2132024902);
                bzlA0J2.A2A("skip_button");
                bzlA0J2.A0s(f5);
                bzlA0J2.A0r(f4);
                AbstractC22354AkF.A1H(bzlA0J2, c41681s6, C46158LsT.class, "AccountSSORootComponent", 2037761066);
                c25456BwuA2N = bzlA0J2.A2N();
            } else {
                c26uA019.A0K();
                c26uA019.A2V();
                if (c46902MVn.A07) {
                    c1gbA2N = C26D.A01(c41681s6, null, 0).A00;
                } else {
                    C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA052.A2S(AbstractC47244Mer.A00(context, c46902MVn.A03));
                    c49312FhA052.A1s(anonymousClass277, 0.0f);
                    c49312FhA052.A1s(anonymousClass2772, 0.0f);
                    c49312FhA052.A0a(158.0f);
                    c1gbA2N = c49312FhA052.A2N();
                }
                AbstractC22355AkG.A1C(c26uA019, c26uA018, c1gbA2N);
                c26uA01 = C26D.A01(c41681s6, null, 0);
                float f6 = A0B;
                float f7 = A0E;
                c26uA01.A2P(A08(fbUserSession, c41681s6, c46902MVn, f6, f7, false));
                c26uA01.A2P(A05(c41681s6, migColorScheme, f6, f7, f6, c46902MVn.A00, false));
                BZL bzlA0J3 = AbstractC44815L6u.A0J(fbUserSession, c41681s6);
                bzlA0J3.A2P(2132024902);
                bzlA0J3.A2A("skip_button");
                bzlA0J3.A0s(f6);
                bzlA0J3.A0r(f7);
                AbstractC22354AkF.A1H(bzlA0J3, c41681s6, C46158LsT.class, "AccountSSORootComponent", 2037761066);
                c25456BwuA2N = bzlA0J3.A2N();
            }
            c26uA01.A2P(c25456BwuA2N);
            c26uA01.A1s(anonymousClass277, A0A);
            AbstractC22352AkD.A1G(c26uA01, c26uA018);
            c1gbA0P = c26uA018.A00;
        }
        c26uA012.A2P(c1gbA0P);
        return c26uA012.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -1031035739:
                OYd oYd = ((C46158LsT) c89744Gn.A00.A01).A02;
                if (oYd != null) {
                    oYd.BnK();
                    return null;
                }
                return null;
            case -1002406588:
                OYd oYd2 = ((C46158LsT) c89744Gn.A00.A01).A02;
                if (oYd2 != null) {
                    oYd2.BnL();
                    return null;
                }
                return null;
            case -973777437:
                OYd oYd3 = ((C46158LsT) c89744Gn.A00.A01).A02;
                if (oYd3 != null) {
                    oYd3.BnM();
                    return null;
                }
                return null;
            case 1371937264:
                OYd oYd4 = ((C46158LsT) c89744Gn.A00.A01).A02;
                if (oYd4 != null) {
                    oYd4.ByG();
                    return null;
                }
                return null;
            case 1566867166:
                OYd oYd5 = ((C46158LsT) c89744Gn.A00.A01).A02;
                if (oYd5 != null) {
                    oYd5.CDI();
                    return null;
                }
                return null;
            case 2037761066:
                OYd oYd6 = ((C46158LsT) c89744Gn.A00.A01).A02;
                if (oYd6 != null) {
                    oYd6.CUn();
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, this.A06, this.A05, this.A01, this.A02, this.A04, Boolean.valueOf(this.A09), this.A03, Integer.valueOf(this.A00), this.A07};
    }
}
