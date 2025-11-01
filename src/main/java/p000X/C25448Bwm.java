package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.BitSet;
import java.util.Collection;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bwm */
/* loaded from: classes6.dex */
public final class C25448Bwm extends AbstractC63432tz {
    public static final CallerContext A04 = CallerContext.A0B("MigNuxIllustrationSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC26053CPw A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27035Cnl A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    public C25448Bwm() {
        super("MigNuxIllustration");
    }

    public static C24069BZq A05(C41681s6 c41681s6) {
        C25448Bwm c25448Bwm = new C25448Bwm();
        C24069BZq c24069BZq = new C24069BZq(c25448Bwm, c41681s6, 0, 0);
        c24069BZq.A03 = new String[]{"colorScheme", "fbUserSession", "imageData", "layoutResolver"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c24069BZq.A02 = bitSetA1D;
        c24069BZq.A01 = c25448Bwm;
        c24069BZq.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24069BZq;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02cd  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        C1GB c1gbA2N;
        Integer numValueOf;
        C53E c53eA06;
        AnonymousClass273 anonymousClass273A01;
        int iIntValue;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A03;
        AbstractC26053CPw abstractC26053CPw = this.A01;
        C27035Cnl c27035Cnl = this.A02;
        C480929v c480929v = (C480929v) C272118f.A01(65758);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        if (abstractC26053CPw == null) {
            anonymousClass273A01 = AbstractC22353AkE.A0S(c41681s6);
            anonymousClass273A01.A2P(AbstractC22352AkD.A0P());
            anonymousClass273A01.A0r(c27035Cnl.A00 ? 24 : 32);
        } else {
            if (abstractC26053CPw instanceof CAa) {
                CAa cAa = (CAa) abstractC26053CPw;
                String strA02 = cAa.A03;
                if (strA02 == null) {
                    Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                    Integer num = cAa.A02;
                    C06D.A02(num);
                    strA02 = c480929v.A02(resourcesA09, num.intValue());
                }
                Uri uriA04 = C0C4.A04(strA02);
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A05;
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A01(interfaceC84623wX);
                c53gA0E.A04(C18P.A03(cAa.A01));
                c53gA0E.A0E = interfaceC84623wX;
                ((HTF) c53gA0E).A0A = cAa.A00;
                c53gA0E.A0D = interfaceC84623wX;
                C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
                c53eA06 = AbstractC22354AkF.A06(uriA04, c41681s6);
                c53eA06.A2R(c53fA0G);
                c53eA06.A2T(A04);
                c53eA06.A0p(c27035Cnl.A00 ? 191 : 240);
                c53eA06.A0a(c27035Cnl.A00 ? 140 : 176);
            } else if (abstractC26053CPw instanceof CAV) {
                CAV cav = (CAV) abstractC26053CPw;
                try {
                    C24070BZr c24070BZrA05 = C22537AnH.A05(c41681s6);
                    c24070BZrA05.A2O(cav.A00);
                    c24070BZrA05.A00.A06 = cav.A01;
                    c24070BZrA05.A2P(new SH6(cav, c0nh, 2));
                    c24070BZrA05.A0G();
                    c24070BZrA05.A0a(c27035Cnl.A00 ? 140 : 176);
                    c24070BZrA05.A0p(c27035Cnl.A00 ? 191 : 240);
                    c24070BZrA05.A0D();
                    c1gbA2N = c24070BZrA05.A00;
                    numValueOf = null;
                    if (c1gbA2N == null) {
                        return null;
                    }
                    anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A01.A2P(c1gbA2N);
                    anonymousClass273A01.A2V();
                    C28u c28u = C28u.CENTER;
                    anonymousClass273A01.A2R(c28u);
                    anonymousClass273A01.A2Q(c28u);
                    if (!(abstractC26053CPw instanceof CAX)) {
                        if (numValueOf != null) {
                            iIntValue = numValueOf.intValue();
                        } else {
                            iIntValue = 176;
                            if (c27035Cnl.A00) {
                                iIntValue = 140;
                            }
                        }
                        anonymousClass273A01.A0a(iIntValue);
                    }
                } catch (Exception e) {
                    c0nh.softReport("MigNuxSpec", cav.A02, e);
                    return null;
                }
            } else {
                if (abstractC26053CPw instanceof CAT) {
                    int i = ((CAT) abstractC26053CPw).A00;
                    C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA05.A2R(i);
                    c1gbA2N = c49312FhA05.A2N();
                    numValueOf = null;
                } else if (abstractC26053CPw instanceof CAZ) {
                    CAZ caz = (CAZ) abstractC26053CPw;
                    int iA03 = ((D9f) C272118f.A01(69450)).A03(caz.A00, migColorScheme);
                    C49312Fh c49312FhA052 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA052.A2R(iA03);
                    c1gbA2N = c49312FhA052.A2N();
                    numValueOf = caz.A01;
                } else if (abstractC26053CPw instanceof CAU) {
                    anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
                    c53332ZjA05.A2P(fbUserSession);
                    c53332ZjA05.A2R(migColorScheme);
                    c53332ZjA05.A2S(((CAU) abstractC26053CPw).A00);
                    c53332ZjA05.A2Q(AbstractC53282Ze.A00);
                    c53332ZjA05.A0G();
                    anonymousClass273A01.A2P(c53332ZjA05.A2N());
                    anonymousClass273A01.A0a(c27035Cnl.A00 ? 140 : 176);
                    anonymousClass273A01.A2V();
                } else if (abstractC26053CPw instanceof CAS) {
                    anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                    C56842ge c56842geA05 = C56832gd.A05(c41681s6);
                    c56842geA05.A2T(fbUserSession);
                    c56842geA05.A2U(migColorScheme);
                    c56842geA05.A2R(100.0f);
                    c56842geA05.A2S(2);
                    AbstractC22356AkH.A1M(c56842geA05, ImmutableList.copyOf((Collection) ((CAS) abstractC26053CPw).A00), null);
                    c56842geA05.A2P(4.0f);
                    c56842geA05.A2Q(20.0f);
                    anonymousClass273A01.A2P(c56842geA05.A2N());
                    anonymousClass273A01.A0a(c27035Cnl.A00 ? 97 : 130);
                    anonymousClass273A01.A0s(c27035Cnl.A00 ? 12 : 16);
                    anonymousClass273A01.A2V();
                    anonymousClass273A01.A2U();
                } else if (abstractC26053CPw instanceof CAX) {
                    CAX cax = (CAX) abstractC26053CPw;
                    int iA032 = ((D9f) C272118f.A01(69450)).A03(cax.A01, migColorScheme);
                    Context context = c41681s6.A0C;
                    Uri uriA042 = C0C4.A04(c480929v.A02(context.getResources(), iA032));
                    InterfaceC84623wX interfaceC84623wX2 = InterfaceC84623wX.A01;
                    C53G c53gA0E2 = AbstractC165607oQ.A0E();
                    c53gA0E2.A01(interfaceC84623wX2);
                    c53gA0E2.A04(iA032);
                    c53gA0E2.A0E = interfaceC84623wX2;
                    c53gA0E2.A0D = interfaceC84623wX2;
                    if (cax.A02) {
                        AbstractC22362AkN.A16(context.getResources(), c53gA0E2, C01882._name_removed__res_0x7f190009);
                    }
                    c53eA06 = AbstractC22354AkF.A06(uriA042, c41681s6);
                    AbstractC165617oR.A18(c53eA06, c53gA0E2);
                    c53eA06.A2T(A04);
                    c53eA06.A0T();
                    c53eA06.A2O(cax.A00);
                } else if (abstractC26053CPw instanceof CAW) {
                    CAW caw = (CAW) abstractC26053CPw;
                    C49312Fh c49312FhA053 = C49302Fg.A05(c41681s6, 0);
                    c49312FhA053.A2R(caw.A00);
                    c49312FhA053.A0T();
                    c49312FhA053.A2T(caw.A01);
                    c1gbA2N = c49312FhA053.A2N();
                    numValueOf = caw.A02;
                } else {
                    if (!(abstractC26053CPw instanceof CAY)) {
                        throw new IllegalArgumentException();
                    }
                    CAY cay = (CAY) abstractC26053CPw;
                    Context context2 = c41681s6.A0C;
                    Resources resources = context2.getResources();
                    int i2 = cay.A00;
                    C06D.A02(Integer.valueOf(i2));
                    Uri uriA043 = C0C4.A04(c480929v.A02(resources, i2));
                    InterfaceC84623wX interfaceC84623wX3 = InterfaceC84623wX.A01;
                    C53G c53gA0E3 = AbstractC165607oQ.A0E();
                    c53gA0E3.A01(interfaceC84623wX3);
                    c53gA0E3.A0E = interfaceC84623wX3;
                    c53gA0E3.A0D = interfaceC84623wX3;
                    if (cay.A04) {
                        AbstractC22362AkN.A16(context2.getResources(), c53gA0E3, C01882._name_removed__res_0x7f190009);
                    }
                    C53E c53eA062 = AbstractC22354AkF.A06(uriA043, c41681s6);
                    AbstractC165617oR.A18(c53eA062, c53gA0E3);
                    c53eA062.A2T(A04);
                    c53eA062.A0q(100.0f);
                    int i3 = cay.A01;
                    float f = i3;
                    c53eA062.A0a(f);
                    C53C c53cA0F = AbstractC22352AkD.A0F(c53eA062);
                    Integer num2 = cay.A03;
                    Uri uri = cay.A02;
                    C2GD c2gd = C2GD.ABSOLUTE;
                    C29Y c29y = C29X.A02;
                    C29X c29xA01 = C61692qy.A01(null, C0RG.A0Y, c2gd, 1);
                    C28u c28u2 = C28u.CENTER;
                    Integer num3 = C0RG.A00;
                    C5LK c5lk = new C5LK(null, uri, AbstractC165637oT.A0J(AbstractC22361AkM.A0M(c29xA01, AbstractC165607oQ.A0t(num3, c28u2, 1), num3, 100.0f, 0), f, 0), num2, null, "mig_nux", "mig_nux", 1.0f, -1, true);
                    AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                    anonymousClass273A012.A2P(c53cA0F);
                    anonymousClass273A012.A2P(c5lk);
                    anonymousClass273A012.A2V();
                    anonymousClass273A012.A2R(c28u2);
                    anonymousClass273A012.A2Q(c28u2);
                    c1gbA2N = anonymousClass273A012.A00;
                    numValueOf = Integer.valueOf(i3);
                }
                if (c1gbA2N == null) {
                }
            }
            c1gbA2N = AbstractC22352AkD.A0F(c53eA06);
            numValueOf = null;
            if (c1gbA2N == null) {
            }
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A03, this.A00, this.A01, this.A02};
    }
}
