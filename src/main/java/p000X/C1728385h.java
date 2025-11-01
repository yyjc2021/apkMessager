package p000X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.85h */
/* loaded from: classes5.dex */
public final class C1728385h extends C1H4 {
    public static final CallerContext A0h = CallerContext.A0B("VitoPhotoMessageComponent");
    public final int A00;
    public final int A01;
    public final FbUserSession A02;
    public final InterfaceC84623wX A03;
    public final JZA A04;
    public final C53V A05;
    public final C4ZN A06;
    public final C29X A07;
    public final C6BA A08;
    public final InterfaceC22180Ah9 A09;
    public final C46F A0A;
    public final InterfaceC22046Aei A0B;
    public final InterfaceC21904AcO A0C;
    public final C2ZY A0D;
    public final Photo A0E;
    public final InterfaceC22189AhI A0F;
    public final C1727985d A0G;
    public final InterfaceC22192AhL A0H;
    public final AnonymousClass277 A0I;
    public final Boolean A0J;
    public final Boolean A0K;
    public final CharSequence A0L;
    public final Long A0M;
    public final Long A0N;
    public final String A0O;
    public final String A0P;
    public final Map A0Q;
    public final Function0 A0R;
    public final Function2 A0S;
    public final C08Q A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;
    public final boolean A0a;
    public final boolean A0b;
    public final boolean A0c;
    public final boolean A0d;
    public final ContextChain A0e;
    public final InterfaceC22076AfC A0f;
    public final String A0g;

    public C1728385h(FbUserSession fbUserSession, ContextChain contextChain, InterfaceC84623wX interfaceC84623wX, JZA jza, C53V c53v, C4ZN c4zn, C29X c29x, C6BA c6ba, InterfaceC22180Ah9 interfaceC22180Ah9, C46F c46f, InterfaceC22046Aei interfaceC22046Aei, InterfaceC21904AcO interfaceC21904AcO, C2ZY c2zy, Photo photo, InterfaceC22189AhI interfaceC22189AhI, InterfaceC22076AfC interfaceC22076AfC, C1727985d c1727985d, InterfaceC22192AhL interfaceC22192AhL, AnonymousClass277 anonymousClass277, Boolean bool, Boolean bool2, CharSequence charSequence, Long l, Long l2, String str, String str2, String str3, Map map, Function0 function0, Function2 function2, C08Q c08q, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        C24750yX.A0J(photo, fbUserSession);
        C24750yX.A0G(c6ba, 16);
        C24750yX.A0G(c2zy, 21);
        C24750yX.A0G(interfaceC21904AcO, 40);
        this.A07 = c29x;
        this.A0E = photo;
        this.A02 = fbUserSession;
        this.A0W = z;
        this.A0M = l;
        this.A0c = true;
        this.A0F = interfaceC22189AhI;
        this.A09 = interfaceC22180Ah9;
        this.A0Q = map;
        this.A0L = charSequence;
        this.A0f = interfaceC22076AfC;
        this.A0b = z2;
        this.A0I = anonymousClass277;
        this.A0e = contextChain;
        this.A08 = c6ba;
        this.A0P = str;
        this.A0S = function2;
        this.A0A = c46f;
        this.A0D = c2zy;
        this.A0B = interfaceC22046Aei;
        this.A0T = c08q;
        this.A0O = str2;
        this.A0Z = z3;
        this.A0X = z4;
        this.A0R = function0;
        this.A0d = z5;
        this.A0U = z6;
        this.A0V = z7;
        this.A04 = jza;
        this.A03 = interfaceC84623wX;
        this.A05 = c53v;
        this.A00 = i;
        this.A01 = i2;
        this.A0K = bool;
        this.A0J = bool2;
        this.A06 = c4zn;
        this.A0C = interfaceC21904AcO;
        this.A0Y = z8;
        this.A0G = c1727985d;
        this.A0g = str3;
        this.A0H = interfaceC22192AhL;
        this.A0a = z9;
        this.A0N = l2;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0344  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C2YA A05(Drawable drawable, InterfaceC60151UAv interfaceC60151UAv, C53F c53f, C479229a c479229a, C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C2JG c2jg5, C1282862g c1282862g, C1282862g c1282862g2, float f) {
        Integer num;
        Drawable drawable2;
        boolean z;
        boolean z2;
        boolean z3;
        C26T c26tA0H;
        AnonymousClass271 anonymousClass271A0g;
        C2GF c2gf;
        Long l;
        int iIntValue;
        if (c1282862g != null) {
            num = c1282862g.A06;
            drawable2 = c1282862g.A00;
        } else {
            num = null;
            drawable2 = null;
        }
        if (num != null) {
            z = drawable2 != null;
        }
        C271818c c271818c = new C271818c(16710);
        boolean z4 = this.A0b;
        CallerContext callerContextA01 = z4 ? CallerContext.A01(A0h, new ContextChain(this.A0e, "i", "VitoPhotoMessageComponent")) : CallerContext.A01(A0h, this.A0e);
        if (((Boolean) c2jg.A00()).booleanValue() && z) {
            Object obj = this.A0f;
            if (obj == null) {
                obj = C21451ANf.A00;
            }
            C29Y c29y = C29X.A02;
            C29X c29x = new C29X(null, new C61672qw(C0RG.A01, 1.0f, 1));
            C41681s6 c41681s6 = c479229a.A06;
            C29X c29x2 = new C29X(c29x, new C61682qx(C0RG.A15, 0, AbstractC480029j.A05(new C479229a(c41681s6), C01882._name_removed__res_0x7f190013)));
            Drawable drawable3 = (num == null || (iIntValue = num.intValue()) == 0) ? null : c41681s6.A0C.getDrawable(iIntValue);
            Integer num2 = C0RG.A00;
            C29X c29x3 = new C29X(new C29X(c29x2, new C61692qy(num2, drawable3, 2)), new C61692qy(C0RG.A1G, new C22428AlS(29, c2jg, obj, c479229a, this), 2));
            if (this.A0E.A0C == null) {
                c29x3 = new C29X(c29x3, new C61672qw(num2, 100.0f, 0));
            }
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310632783414248L)) {
                c29x3 = new C29X(c29x3, new C61682qx(C0RG.A0u, 0, AbstractC480029j.A05(new C479229a(c41681s6), 2132344937)));
            }
            C03R[] c03rArr = {new C03R(C53582a8.class, new C53582a8(195771409088126L))};
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2S(drawable2);
            c49312FhA05.A2T(ImageView.ScaleType.FIT_XY);
            c49312FhA05.A0V(f);
            AbstractC49322Fi.A00(c49312FhA05, c29x3.A00(this.A07));
            c49312FhA05.A1l(new C49332Fj(new C187118rD(this, 34)));
            c49312FhA05.A1f(new C49332Fj(new C187118rD(this, 35)));
            return new C2YA(c49312FhA05.A2N(), c03rArr, null);
        }
        if (((Boolean) c2jg.A00()).booleanValue() && c2jg5.A00() == EnumC1728985n.A04 && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340525008885134L)) {
            C03R[] c03rArr2 = {new C03R(C53582a8.class, new C53582a8(195771409088126L))};
            boolean z5 = this.A0X;
            Integer numValueOf = Integer.valueOf(c479229a.A06.A0C.getColor(C01872._name_removed__res_0x7f1800de));
            C188018sx c188018sx = new C188018sx(22, c2jg, this);
            Function2 function2 = this.A0S;
            Photo photo = this.A0E;
            C24750yX.A0G(photo, 7);
            C195959Lq c195959Lq = new C195959Lq();
            c195959Lq.A05 = z5;
            c195959Lq.A00 = f;
            c195959Lq.A02 = numValueOf;
            c195959Lq.A03 = c188018sx;
            c195959Lq.A04 = function2;
            c195959Lq.A01 = photo;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return new C2YA(c195959Lq, c03rArr2, null);
        }
        C29Y c29y2 = C29X.A02;
        Integer num3 = C0RG.A01;
        C29X c29x4 = new C29X(null, new C61672qw(num3, 1.0f, 1));
        C41681s6 c41681s62 = c479229a.A06;
        C29X c29x5 = new C29X(c29x4, new C61682qx(C0RG.A15, 0, AbstractC480029j.A05(new C479229a(c41681s62), C01882._name_removed__res_0x7f190013)));
        Photo photo2 = this.A0E;
        C29X c29x6 = new C29X(c29x5, new C61692qy(C0RG.A0D, photo2, 2));
        Function2 function22 = this.A0S;
        boolean z6 = function22 != null;
        C187118rD c187118rD = new C187118rD(this, 39);
        Integer num4 = C0RG.A04;
        if (!z6) {
            c187118rD = null;
        }
        C29X c29x7 = new C29X(c29x6, new C61692qy(num4, c187118rD, 2));
        Integer num5 = C0RG.A1G;
        C29X c29x8 = new C29X(c29x7, new C61692qy(num5, null, 2));
        if (c2jg3.A00() != null) {
            c29x8 = new C29X(c29x8, new C50192Ix(num3, new C187118rD(c2jg3, 36)));
        }
        boolean z7 = photo2.A0K;
        if (z7 && this.A0U && ((Boolean) c2jg4.A00()).booleanValue()) {
            c29x8 = new C29X(new C29X(c29x8, new C61692qy(num4, C21836AbB.A00, 2)), new C61692qy(num5, new C187118rD(c2jg4, 37), 2));
        }
        if (z7 && !this.A0d && this.A0U) {
            z2 = true;
            if (((Boolean) c2jg4.A00()).booleanValue()) {
            }
        } else {
            z2 = false;
        }
        C03R[] c03rArr3 = {new C03R(C53582a8.class, new C53582a8(195771409088126L))};
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.CENTER;
        C29X c29x9 = new C29X(new C29X(new C29X(null, new C61672qw(num3, 1.0f, 1)), new C61692qy(num3, "android.widget.ImageView", 0)), new C61692qy(C0RG.A0u, true, 2));
        Object objA08 = this.A0L;
        if (objA08 == null) {
            objA08 = AbstractC480029j.A08(c479229a, 2132035631);
        }
        C29X c29x10 = new C29X(c29x9, new C61692qy(C0RG.A0N, objA08, 0));
        C187118rD c187118rD2 = new C187118rD(this, 38);
        Integer num6 = C0RG.A00;
        C29X c29xA00 = new C29X(c29x10, new C50192Ix(num6, c187118rD2)).A00(this.A07);
        C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
        FbUserSession fbUserSession = this.A02;
        InterfaceC22046Aei interfaceC22046Aei = this.A0B;
        String str = photo2.A0H;
        C24750yX.A0C(str);
        String strAWc = interfaceC22046Aei.AWc(this.A0D, str, this.A0P);
        String str2 = photo2.A0G;
        C24750yX.A0C(str2);
        Map mapA0E = this.A0Q;
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        C6BA c6ba = this.A08;
        if (!z || ((Boolean) c2jg2.A00()).booleanValue()) {
            z3 = false;
        } else {
            z3 = true;
            if (!this.A0c) {
            }
        }
        c2h4.A00(new C1729985y(fbUserSession, callerContextA01, interfaceC60151UAv, c53f, c29x8, c6ba, strAWc, str2, this.A0O, mapA0E, f, z3, z4, this.A0Z));
        if (z2) {
            C41681s6 c41681s63 = c2h4.A00;
            C29X c29x11 = new C29X(new C29X(new C29X(new C29X(null, new C61692qy(num5, new C187118rD(c2jg4, 41), 2)), new C61692qy(num6, drawable, 2)), new C61682qx(C0RG.A08, 0, Double.doubleToRawLongBits(C8t6.A00(num3)))), new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1));
            C28u c28u = C28u.CENTER;
            C29X c29x12 = new C29X(c29x11, new C61692qy(num6, c28u, 1));
            C2H4 c2h42 = new C2H4(c41681s63, new ArrayList());
            C2GG c2ggA05 = C2GF.A05(c41681s63);
            C24750yX.A0C(c41681s63.A0C);
            c2ggA05.A2T(C86N.A00(EnumC78663l7.A10, C0RG.A0C, num6));
            c2ggA05.A2P(-1);
            c2ggA05.A0D();
            c2h42.A00(c2ggA05.A00);
            c26tA0H = C2H5.A0H(c41681s63, c2h42, c29x12, null, null, c28u, enumC49622Gn, null, false);
        } else {
            c26tA0H = null;
        }
        c2h4.A00(c26tA0H);
        C46F c46f = this.A0A;
        c2h4.A00((c46f == null || (l = this.A0M) == null) ? null : new C1730085z(c46f, l.longValue()));
        if (this.A0d) {
            C29X c29x13 = new C29X(new C29X(new C29X(null, new C61692qy(C0RG.A0Y, C2GD.ABSOLUTE, 1)), new C61672qw(num6, 100.0f, 0)), new C61672qw(num3, 100.0f, 0));
            C41681s6 c41681s64 = c2h4.A00;
            C2H4 c2h43 = new C2H4(c41681s64, new ArrayList());
            boolean z8 = this.A0X;
            Function0 function0 = this.A0R;
            C195959Lq c195959Lq2 = new C195959Lq();
            c195959Lq2.A05 = z8;
            c195959Lq2.A00 = f;
            c195959Lq2.A02 = null;
            c195959Lq2.A03 = function0;
            c195959Lq2.A04 = function22;
            c195959Lq2.A01 = photo2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h43.A00(c195959Lq2);
            anonymousClass271A0g = C2H5.A0g(c41681s64, c2h43, c29x13, null, null, null, null, null, false);
        } else {
            anonymousClass271A0g = null;
        }
        c2h4.A00(anonymousClass271A0g);
        if (!photo2.A0L || this.A0V) {
            c2gf = null;
        } else {
            C41681s6 c41681s65 = c2h4.A00;
            C2GG c2ggA052 = C2GF.A05(c41681s65);
            c2ggA052.A25(C2GD.ABSOLUTE);
            c2ggA052.A2P(-1275068417);
            c2ggA052.A23(this.A0I, 2132344832);
            c2ggA052.A21(AnonymousClass277.TOP, 2132344832);
            c2ggA052.A2L(c41681s65.A0C.getResources().getString(2132023450));
            c2ggA052.A2S(((C45761zk) c271818c.get()).A05(EnumC34131dQ.A4G, EnumC45771zl.SIZE_32));
            c2ggA052.A0D();
            c2gf = c2ggA052.A00;
        }
        c2h4.A00(c2gf);
        c2h4.A00(c1282862g2 != null ? new C9O6((C45761zk) c271818c.get(), c1282862g2, true, false) : null);
        return new C2YA(C2H5.A0g(c41681s62, c2h4, c29xA00, null, null, null, enumC49622Gn, null, false), c03rArr3, null);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C1728685k.A00);
        C2JG c2jgA002 = C2JB.A00(c479229a, new C186528qB(this, 31));
        C2JG c2jgA003 = C2JB.A00(c479229a, C1728785l.A00);
        C2JG c2jgA004 = C2JB.A00(c479229a, new C186528qB(this, 32));
        C2JG c2jgA005 = C2JB.A00(c479229a, new C186528qB(this, 29));
        C2JG c2jgA006 = C2JB.A00(c479229a, C1728885m.A00);
        Photo photo = this.A0E;
        C1282862g c1282862g = (C1282862g) C2J4.A00(c479229a, new C186698qT(46, c479229a, this), new Object[]{photo});
        InterfaceC22189AhI interfaceC22189AhI = this.A0F;
        C1282862g c1282862g2 = (C1282862g) C2J4.A00(c479229a, new C186698qT(45, c479229a, this), new Object[]{interfaceC22189AhI, photo});
        float fFloatValue = ((Number) C2J4.A00(c479229a, new C186528qB(this, 30), new Object[]{photo, Boolean.valueOf(this.A0Y), null})).floatValue();
        Drawable drawable = (Drawable) C2J4.A00(c479229a, C1729385s.A00, new Object[0]);
        String str = this.A0O;
        String str2 = this.A0P;
        C08Q c08q = this.A0T;
        FbUserSession fbUserSession = this.A02;
        InterfaceC22180Ah9 interfaceC22180Ah9 = this.A09;
        Long l = this.A0M;
        InterfaceC60151UAv interfaceC60151UAv = (InterfaceC60151UAv) C2J4.A00(c479229a, new C186778qb(3, c479229a, this, c2jgA003, c2jgA004, c2jgA002), new Object[]{interfaceC22189AhI, str, str2, c08q, photo, fbUserSession, interfaceC22180Ah9, l, c2jgA002.A00(), c2jgA004.A00(), c2jgA003.A00()});
        JZA jza = this.A04;
        InterfaceC84623wX interfaceC84623wX = this.A03;
        C53V c53v = this.A05;
        Integer numValueOf = Integer.valueOf(this.A00);
        Integer numValueOf2 = Integer.valueOf(this.A01);
        Boolean bool = this.A0K;
        Boolean bool2 = this.A0J;
        C4ZN c4zn = this.A06;
        InterfaceC21904AcO interfaceC21904AcO = this.A0C;
        Boolean boolValueOf = Boolean.valueOf(this.A0Z);
        C53F c53f = (C53F) C2J4.A00(c479229a, new C186788qc(6, c1282862g, c2jgA00, this, c2jgA005, c479229a, c2jgA004), new Object[]{photo, fbUserSession, jza, interfaceC84623wX, c53v, numValueOf, numValueOf2, bool, bool2, c4zn, interfaceC21904AcO, boolValueOf, Boolean.valueOf(this.A0U), c2jgA00.A00(), c2jgA004.A00(), c2jgA005.A00(), Boolean.valueOf(this.A0a)});
        C2JI.A00(c479229a, new C186528qB(this, 28), new Object[]{photo, str, l, boolValueOf});
        C0Es c0Es = C0Es.A00;
        C2JI.A00(c479229a, new C186698qT(43, c1282862g2, this), new Object[]{c0Es});
        C2JI.A00(c479229a, new C186698qT(44, c2jgA006, this), new Object[]{c0Es});
        C2YA c2yaA05 = A05(drawable, interfaceC60151UAv, c53f, c479229a, c2jgA002, c2jgA003, c2jgA004, c2jgA005, c2jgA006, c1282862g2, c1282862g, fFloatValue);
        String str3 = this.A0g;
        if (str3 == null || str3.length() == 0) {
            return c2yaA05;
        }
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(null, new C61692qy(C0RG.A08, str3, 2));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        c2h4.A00(c2yaA05);
        return C2H5.A0g(c41681s6, c2h4, c29x, null, null, null, null, null, false);
    }
}
