package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BkP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24724BkP extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public CallerContext A03;
    public BOE A04;
    public Integer A05;
    public Integer A06;
    public List A07;

    /* JADX WARN: Removed duplicated region for block: B:46:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0360  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C25436Bwa c25436Bwa;
        C26T c26tA0Z;
        int iIntValue;
        EnumC94054aj enumC94054aj;
        BOD bodA0w;
        boolean z;
        String str;
        C24750yX.A0G(c479229a, 0);
        C271918d c271918dA00 = C271918d.A00(83310);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC22355AkG.A0q(c479229a, 66204);
        FbUserSession fbUserSession = this.A02;
        C24750yX.A0G(fbUserSession, 1);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67894);
        C271818c c271818cA00 = C271818c.A00(3);
        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 69040);
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65974);
        BOE boe = this.A04;
        BOD bodA0w2 = boe.A0w();
        C24595BiK c24595BiK = null;
        if (bodA0w2 == null || bodA0w2.A0t(-737588058) == null || boe.A0l() == null) {
            return null;
        }
        if (((C22709Aq9) c29931Lm.get()).A03(boe)) {
            BXK bxkA05 = C25436Bwa.A05(c479229a.A06);
            C25436Bwa c25436Bwa2 = bxkA05.A01;
            c25436Bwa2.A01 = fbUserSession;
            BitSet bitSet = bxkA05.A02;
            bitSet.set(1);
            c25436Bwa2.A03 = boe;
            bitSet.set(0);
            c25436Bwa2.A02 = C29V.A0B;
            bitSet.set(3);
            c25436Bwa2.A00 = EnumC26023CNx.A0B;
            bitSet.set(2);
            AbstractC88894Cm.A02(bitSet, bxkA05.A03);
            bxkA05.A0D();
            c25436Bwa = bxkA05.A01;
        } else {
            c25436Bwa = null;
        }
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, jA06);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C24750yX.A0G(migColorScheme, 1);
        List<CSk> list = this.A07;
        if (list == null || list.isEmpty()) {
            c26tA0Z = null;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (CSk cSk : list) {
                if (cSk != null && (str = cSk.A00) != null && str.length() != 0) {
                    arrayListA0t.add(C18N.A0a(str));
                }
            }
            FbUserSession fbUserSession2 = this.A02;
            C56812gb c56812gb = new C56812gb(null, ImmutableList.copyOf((Collection) arrayListA0t));
            Float fValueOf = Float.valueOf(40.0f);
            long jA0B = AbstractC165627oS.A0B();
            Integer num = C0RG.A0D;
            C56822gc c56822gc = new C56822gc(fbUserSession2, C61682qx.A00(null, num, 0, jA0B), migColorScheme, c56812gb, fValueOf, null, null, null, 3, 0, true, false);
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2HE c2heA05 = C2H9.A05(c41681s62, 0);
            c2heA05.A2q(arrayListA0t.size() == 1 ? AbstractC480029j.A08(c2h4A0V, 2132021046) : AbstractC22355AkG.A0t(c2h4A0V, arrayListA0t.size(), 2132021047));
            c2heA05.A2p(migColorScheme);
            c2heA05.A2T();
            c2heA05.A2X();
            c2heA05.A0r(8.0f);
            c2heA05.A0L();
            C2H9 c2h9A2N = c2heA05.A2N();
            C2HE c2heA052 = C2H9.A05(c41681s62, 0);
            AbstractC165607oQ.A1S(c2heA052, c2h4A0V, 2132020993);
            c2heA052.A2p(migColorScheme);
            c2heA052.A2Q();
            c2heA052.A2V();
            c2heA052.A2W();
            c2heA052.A0L();
            C2H9 c2h9A2N2 = c2heA052.A2N();
            C29X c29xA0V = AbstractC22360AkL.A0V(AbstractC22360AkL.A0W(C61692qy.A01(C61682qx.A00(C61682qx.A00(null, C0RG.A0G, 0, Double.doubleToRawLongBits(30.0d)), num, 0, Double.doubleToRawLongBits(64.0d)), C0RG.A01, true, 2), new C29706Dwz(23, c2h4A0V, this), 2), C29963E3e.A00(this, 21));
            C2H4 c2h4A0O = AbstractC22360AkL.A0O(c56822gc, c41681s62);
            c2h4A0O.A00(c2h9A2N);
            c26tA0Z = AbstractC165607oQ.A0Z(c2h9A2N2, c41681s62, c2h4A0O, c29xA0V);
        }
        c2h4A0V.A00(c26tA0Z);
        C26T c26tA0Y = AbstractC165607oQ.A0Y(c25436Bwa, c41681s6, c2h4A0V, c29xA00);
        C06I c06i = (C06I) c271818cA00.get();
        C8IE c8ie = (C8IE) c29931LmA0L.get();
        C29V c29v = C29V.A0B;
        C2H9 c2h9A00 = D89.A00(fbUserSession, c41681s6, c29v, c8ie, boe, migColorScheme, c06i);
        C8IE c8ie2 = (C8IE) c29931LmA0L.get();
        C29931Lm c29931Lm2 = new C29931Lm(fbUserSession, 69040);
        if (c8ie2.A01() && !((C22709Aq9) c29931Lm2.get()).A03(boe)) {
            EnumC26023CNx enumC26023CNx = EnumC26023CNx.A0B;
            C06I c06i2 = (C06I) c271818cA00.get();
            C29X c29xA002 = C61682qx.A00(null, C0RG.A0G, 0, jA06);
            C18P.A1J(fbUserSession, c06i2);
            c24595BiK = new C24595BiK();
            c24595BiK.A01 = fbUserSession;
            c24595BiK.A03 = c29v;
            c24595BiK.A04 = c06i2;
            c24595BiK.A05 = true;
            c24595BiK.A00 = enumC26023CNx;
            c24595BiK.A02 = c29xA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        Object obj = c271918dA00.get();
        Object objA0D = C273418w.A0D(c273418wA02);
        c29931LmA0L.get();
        Object obj2 = c29931Lm.get();
        Integer num2 = this.A05;
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A0a(48.0f);
        c22824AsIA05.A0s(16.0f);
        c22824AsIA05.A0r(32.0f);
        c22824AsIA05.A0O();
        c22824AsIA05.A0i(50.0f);
        c22824AsIA05.A2R(migColorScheme);
        c22824AsIA05.A2T(AbstractC480029j.A08(c479229a, 2132020995));
        ViewOnClickListenerC48806NbJ viewOnClickListenerC48806NbJ = new ViewOnClickListenerC48806NbJ(1, fbUserSession, c479229a, obj, boe, obj2, objA0D);
        C22825AsJ c22825AsJ = c22824AsIA05.A01;
        c22825AsJ.A03 = viewOnClickListenerC48806NbJ;
        if (AbstractC22361AkM.A1S()) {
            c22824AsIA05.A2P(C01892.fb_ic_app_facebook_circle_filled_20);
            c22825AsJ.A01 = 18;
            c22825AsJ.A00 = 2132344837;
        }
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (iIntValue == 1) {
                enumC94054aj = EnumC94054aj.A03;
            }
            c22825AsJ.A05 = enumC94054aj;
            c22824AsIA05.A2M(false);
            C22825AsJ c22825AsJA2N = c22824AsIA05.A2N();
            ((C27614Cyd) AbstractC22356AkH.A0m(c41681s6, 82423)).A0A = C29677DwW.A00(this, c273418wA02, 5);
            Integer num3 = C0RG.A01;
            C29X c29xA003 = C61672qw.A00(null, num3, 100.0f, 0);
            C29706Dwz c29706Dwz = new C29706Dwz(24, c479229a, this);
            Integer num4 = C0RG.A00;
            C29X c29xA0Y = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(c29xA003, num4, c29706Dwz), num3, new C29706Dwz(25, c479229a, this));
            C28u c28u = C28u.STRETCH;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            C29X c29xA0W = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(C61692qy.A01(AbstractC22362AkN.A0P(null, 8.0d, 0), num4, C28u.FLEX_START, 1), num3, 2, true), new C29706Dwz(26, c2h4A0V2, this), 2);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s63);
            C29X c29xA004 = C61682qx.A00(null, C0RG.A02, 0, AbstractC165617oR.A03());
            C41681s6 c41681s64 = c2h4A0V3.A00;
            C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
            I1T i1tA01 = AbstractC41831JpM.A01(c2h4A0V4.A00);
            i1tA01.A0s(SY2.A5N);
            i1tA01.A0r();
            i1tA01.A0q();
            ((I13) i1tA01).A00 = migColorScheme.BCJ();
            AbstractC165627oS.A1I(i1tA01.A0T(this.A03), c41681s64, c2h4A0V4, c2h4A0V3, c29xA004);
            C2HE c2heA053 = C2H9.A05(c41681s64, 0);
            AbstractC165607oQ.A1S(c2heA053, c2h4A0V3, 2132020994);
            c2heA053.A2p(migColorScheme);
            c2heA053.A2c();
            c2heA053.A2n(c29v);
            AbstractC22359AkK.A1J(c2heA053.A2N(), c41681s63, c2h4A0V3, c2h4A0V2, c29xA0W);
            C29X c29xA005 = C61672qw.A00(null, num3, 100.0f, 0);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s63);
            String strA0l = boe.A0l();
            int i = this.A01;
            int i2 = this.A00;
            Integer num5 = this.A06;
            bodA0w = boe.A0w();
            if (bodA0w == null) {
                z = bodA0w.getBooleanValue(296874887);
            }
            C24760Bkz c24760Bkz = new C24760Bkz();
            c24760Bkz.A03 = fbUserSession;
            c24760Bkz.A06 = strA0l;
            c24760Bkz.A02 = i;
            c24760Bkz.A01 = i2;
            c24760Bkz.A05 = num5;
            c24760Bkz.A07 = true;
            c24760Bkz.A04 = migColorScheme;
            c24760Bkz.A00 = 20;
            c24760Bkz.A08 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V5.A00(c24760Bkz);
            c2h4A0V5.A00(c26tA0Y);
            c2h4A0V5.A00(c2h9A00);
            c2h4A0V5.A00(c24595BiK);
            AbstractC22358AkJ.A1E(c22825AsJA2N, c41681s63, c2h4A0V5, c2h4A0V2, c29xA005);
            return C2H5.A0I(c41681s6, c2h4A0V2, c29xA0Y, c28u);
        }
        iIntValue = -1;
        enumC94054aj = EnumC94054aj.A02;
        if (iIntValue != 2) {
            c22825AsJ.A05 = enumC94054aj;
            c22824AsIA05.A2M(true);
        } else {
            c22825AsJ.A05 = enumC94054aj;
            c22824AsIA05.A2M(false);
        }
        C22825AsJ c22825AsJA2N2 = c22824AsIA05.A2N();
        ((C27614Cyd) AbstractC22356AkH.A0m(c41681s6, 82423)).A0A = C29677DwW.A00(this, c273418wA02, 5);
        Integer num32 = C0RG.A01;
        C29X c29xA0032 = C61672qw.A00(null, num32, 100.0f, 0);
        C29706Dwz c29706Dwz2 = new C29706Dwz(24, c479229a, this);
        Integer num42 = C0RG.A00;
        C29X c29xA0Y2 = AbstractC165627oS.A0Y(AbstractC165627oS.A0Y(c29xA0032, num42, c29706Dwz2), num32, new C29706Dwz(25, c479229a, this));
        C28u c28u2 = C28u.STRETCH;
        C2H4 c2h4A0V22 = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA0W2 = AbstractC22360AkL.A0W(AbstractC165637oT.A0R(C61692qy.A01(AbstractC22362AkN.A0P(null, 8.0d, 0), num42, C28u.FLEX_START, 1), num32, 2, true), new C29706Dwz(26, c2h4A0V22, this), 2);
        C41681s6 c41681s632 = c2h4A0V22.A00;
        C2H4 c2h4A0V32 = AbstractC165627oS.A0V(c41681s632);
        C29X c29xA0042 = C61682qx.A00(null, C0RG.A02, 0, AbstractC165617oR.A03());
        C41681s6 c41681s642 = c2h4A0V32.A00;
        C2H4 c2h4A0V42 = AbstractC165627oS.A0V(c41681s642);
        I1T i1tA012 = AbstractC41831JpM.A01(c2h4A0V42.A00);
        i1tA012.A0s(SY2.A5N);
        i1tA012.A0r();
        i1tA012.A0q();
        ((I13) i1tA012).A00 = migColorScheme.BCJ();
        AbstractC165627oS.A1I(i1tA012.A0T(this.A03), c41681s642, c2h4A0V42, c2h4A0V32, c29xA0042);
        C2HE c2heA0532 = C2H9.A05(c41681s642, 0);
        AbstractC165607oQ.A1S(c2heA0532, c2h4A0V32, 2132020994);
        c2heA0532.A2p(migColorScheme);
        c2heA0532.A2c();
        c2heA0532.A2n(c29v);
        AbstractC22359AkK.A1J(c2heA0532.A2N(), c41681s632, c2h4A0V32, c2h4A0V22, c29xA0W2);
        C29X c29xA0052 = C61672qw.A00(null, num32, 100.0f, 0);
        C2H4 c2h4A0V52 = AbstractC165627oS.A0V(c41681s632);
        String strA0l2 = boe.A0l();
        int i3 = this.A01;
        int i22 = this.A00;
        Integer num52 = this.A06;
        bodA0w = boe.A0w();
        if (bodA0w == null) {
        }
        C24760Bkz c24760Bkz2 = new C24760Bkz();
        c24760Bkz2.A03 = fbUserSession;
        c24760Bkz2.A06 = strA0l2;
        c24760Bkz2.A02 = i3;
        c24760Bkz2.A01 = i22;
        c24760Bkz2.A05 = num52;
        c24760Bkz2.A07 = true;
        c24760Bkz2.A04 = migColorScheme;
        c24760Bkz2.A00 = 20;
        c24760Bkz2.A08 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V52.A00(c24760Bkz2);
        c2h4A0V52.A00(c26tA0Y);
        c2h4A0V52.A00(c2h9A00);
        c2h4A0V52.A00(c24595BiK);
        AbstractC22358AkJ.A1E(c22825AsJA2N2, c41681s632, c2h4A0V52, c2h4A0V22, c29xA0052);
        return C2H5.A0I(c41681s6, c2h4A0V22, c29xA0Y2, c28u2);
    }
}
