package p000X;

import android.util.DisplayMetrics;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxG, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25478BxG extends AbstractC63432tz {
    public static final int A06 = AbstractC26532CfG.A00(C0RG.A0u);

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CJ9 A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BW5 A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BW6 A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public C25478BxG() {
        super("MigNuxChild");
    }

    public static C2H9 A05(C41681s6 c41681s6, MigColorScheme migColorScheme, Boolean bool, CharSequence charSequence) {
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, charSequence, 0);
        c2heA0h.A2V();
        c2heA0h.A2W();
        c2heA0h.A2g(bool.booleanValue() ? 4 : Integer.MAX_VALUE);
        c2heA0h.A2Q();
        c2heA0h.A01.A0X = false;
        AbstractC165617oR.A1G(c2heA0h, EnumC45451zD.A05);
        AbstractC165617oR.A1H(c2heA0h, EnumC45451zD.A03);
        c2heA0h.A2I(true);
        c2heA0h.A2s(true);
        return c2heA0h.A2N();
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x03aa A[PHI: r0
      0x03aa: PHI (r0v34 java.lang.Integer) = (r0v32 java.lang.Integer), (r0v45 java.lang.Integer) binds: [B:75:0x03a5, B:68:0x0377] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) {
        int iBHB;
        Integer numB42;
        int iIntValue;
        C2H9 c2h9A2N;
        C2H9 c2h9A2N2;
        C22789Arg c22789Arg;
        Bu9 bu9;
        C1GB c1gb;
        C25537ByD c25537ByD = (C25537ByD) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        boolean z = this.A05;
        CJ9 cj9 = this.A01;
        EB4 eb4 = this.A02;
        EB4 eb42 = this.A03;
        boolean z2 = c25537ByD.A00;
        C27035Cnl c27035Cnl = (C27035Cnl) AbstractC272018e.A05(82103);
        DisplayMetrics displayMetricsA0J = AbstractC22358AkJ.A0J(c41681s6);
        float f = displayMetricsA0J.widthPixels / displayMetricsA0J.xdpi;
        float f2 = displayMetricsA0J.heightPixels / displayMetricsA0J.ydpi;
        c27035Cnl.A00 = AbstractC93754aD.A1S((((float) Math.sqrt((f * f) + (f2 * f2))) > 5.0f ? 1 : (((float) Math.sqrt((f * f) + (f2 * f2))) == 5.0f ? 0 : -1)));
        if (eb4 != null) {
            eb42 = eb4;
        }
        int iOrdinal = cj9.ordinal();
        if (iOrdinal == 0) {
            iBHB = migColorScheme.BHB();
        } else {
            if (iOrdinal != 1) {
                throw AbstractC10760Rg.A04("Unsupported background mode: ", cj9.name());
            }
            iBHB = 0;
        }
        C22789Arg c22789Arg2 = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C1GB c1gb2 = eb42 instanceof BW6 ? ((BW6) eb42).A00 : null;
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        AbstractC26053CPw abstractC26053CPwAsM = eb42.AsM();
        C24069BZq c24069BZqA05 = C25448Bwm.A05(c41681s6);
        c24069BZqA05.A2O(fbUserSession);
        c24069BZqA05.A01.A03 = migColorScheme;
        c24069BZqA05.A02.set(0);
        c24069BZqA05.A01.A01 = abstractC26053CPwAsM;
        c24069BZqA05.A02.set(2);
        c24069BZqA05.A01.A02 = c27035Cnl;
        c24069BZqA05.A02.set(3);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
        c24069BZqA05.A1s(anonymousClass277, c27035Cnl.A00 ? 24 : 32);
        c26uA012.A2P(C24069BZq.A06(c24069BZqA05));
        CharSequence title = eb42.getTitle();
        if (title == null) {
            c2h9A2N = null;
        } else {
            C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, title, 0);
            c2heA0h.A2U();
            c2heA0h.A2a();
            c2heA0h.A2g(eb42.AmK() ? 3 : Integer.MAX_VALUE);
            c2heA0h.A2R();
            c2heA0h.A2Q();
            c2heA0h.A01.A0X = false;
            AnonymousClass277 anonymousClass2772 = AnonymousClass277.HORIZONTAL;
            if (c27035Cnl.A00) {
                numB42 = eb42.B43();
                iIntValue = numB42 == null ? 16 : numB42.intValue();
                c2heA0h.A1t(anonymousClass2772, iIntValue);
                c2heA0h.A0O();
                c2heA0h.A1s(anonymousClass277, AbstractC29281Ij.A0A(eb42.BGn()) ? 24 : 16);
                c2heA0h.A2D(true);
                c2heA0h.A2I(true);
                c2h9A2N = c2heA0h.A2N();
            } else {
                numB42 = eb42.B42();
                if (numB42 == null) {
                    iIntValue = 24;
                }
                c2heA0h.A1t(anonymousClass2772, iIntValue);
                c2heA0h.A0O();
                c2heA0h.A1s(anonymousClass277, AbstractC29281Ij.A0A(eb42.BGn()) ? 24 : 16);
                c2heA0h.A2D(true);
                c2heA0h.A2I(true);
                c2h9A2N = c2heA0h.A2N();
            }
        }
        c26uA012.A2P(c2h9A2N);
        CharSequence charSequenceBGn = eb42.BGn();
        if (charSequenceBGn == null) {
            c2h9A2N2 = null;
        } else {
            C2HE c2heA0h2 = AbstractC22359AkK.A0h(c41681s6, migColorScheme, charSequenceBGn, 0);
            c2heA0h2.A2V();
            c2heA0h2.A2c();
            c2heA0h2.A2Q();
            AnonymousClass277 anonymousClass2773 = AnonymousClass277.HORIZONTAL;
            c2heA0h2.A1t(anonymousClass2773, 24.0f);
            c2heA0h2.A1s(anonymousClass277, 20.0f);
            AbstractC165617oR.A1J(c2heA0h2, EnumC45451zD.A03, anonymousClass2773);
            c2heA0h2.A2s(true);
            c2heA0h2.A2I(true);
            c2h9A2N2 = c2heA0h2.A2N();
        }
        c26uA012.A2P(c2h9A2N2);
        List<BSR> items = eb42.getItems();
        if (items == null) {
            c22789Arg = null;
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (BSR bsr : items) {
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                BYK bykA05 = C25389Bvp.A05(c41681s6);
                C25389Bvp c25389Bvp = bykA05.A01;
                c25389Bvp.A00 = fbUserSession;
                BitSet bitSet = bykA05.A02;
                bitSet.set(2);
                c25389Bvp.A03 = migColorScheme;
                bitSet.set(0);
                c25389Bvp.A01 = bsr;
                bitSet.set(1);
                c25389Bvp.A02 = c27035Cnl;
                bitSet.set(3);
                AbstractC88894Cm.A02(bitSet, bykA05.A03);
                bykA05.A0D();
                anonymousClass273A01.A2P(bykA05.A01);
                anonymousClass273A01.A2I(true);
                arrayListA0t.add(anonymousClass273A01.A00);
            }
            C22790Arh c22790ArhA05 = C22789Arg.A05(c41681s6);
            c22790ArhA05.A2R(arrayListA0t);
            c22790ArhA05.A2O(20.0f);
            AbstractC165617oR.A1H(c22790ArhA05, EnumC45451zD.A03);
            c22790ArhA05.A1s(anonymousClass277, c27035Cnl.A00 ? 24 : 32);
            c22790ArhA05.A0D();
            c22789Arg = c22790ArhA05.A01;
        }
        c26uA012.A2P(c22789Arg);
        c26uA012.A2P(c1gb2);
        c26uA012.A0K();
        C1GB c1gbA2N = c26uA012.A00;
        if (c1gb2 == null) {
            C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
            c22826AsKA05.A2R(c1gbA2N);
            c22826AsKA05.A01.A01 = new C48874NcV(c41681s6, 3);
            c22826AsKA05.A0K();
            c1gbA2N = c22826AsKA05.A2N();
        }
        c26uA01.A2P(c1gbA2N);
        BT7 bt7Acn = eb42.Acn();
        if (bt7Acn != null) {
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A2P(new C25172Brd(bt7Acn.A00, migColorScheme, bt7Acn.A02, "", z, bt7Acn.A05));
            c26uA013.A0K();
            C26T c26t = c26uA013.A00;
            CharSequence charSequence = bt7Acn.A03;
            if (AbstractC29281Ij.A0A(charSequence)) {
                bu9 = null;
            } else {
                Bu9 bu92 = new Bu9();
                BYL byl = new BYL(bu92, c41681s6, 0, 0);
                byl.A03 = new String[]{"colorScheme", "fbUserSession", "text"};
                BitSet bitSetA1D = AbstractC93734aB.A1D(3);
                byl.A02 = bitSetA1D;
                byl.A01 = bu92;
                byl.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                bu92.A01 = fbUserSession;
                bitSetA1D.set(1);
                bu92.A02 = migColorScheme;
                bitSetA1D.set(0);
                bu92.A03 = charSequence;
                bitSetA1D.set(2);
                bu92.A00 = bt7Acn.A01;
                AbstractC93744aC.A1E(byl, EnumC45451zD.A05);
                byl.A0K();
                AbstractC88894Cm.A05(byl.A02, byl.A03, 3);
                byl.A0D();
                bu9 = byl.A01;
            }
            if (bt7Acn.A04 || bu9 == null) {
                CharSequence charSequenceApJ = eb42.ApJ();
                C2H9 c2h9A05 = charSequenceApJ != null ? A05(c41681s6, migColorScheme, Boolean.valueOf(eb42.AmJ()), charSequenceApJ) : null;
                C22790Arh c22790ArhA052 = C22789Arg.A05(c41681s6);
                c22790ArhA052.A2Q(c2h9A05);
                c22790ArhA052.A2Q(c26t);
                c22790ArhA052.A2Q(bu9);
                c22790ArhA052.A2O(AbstractC165607oQ.A02(EnumC45451zD.A07));
                EnumC45451zD enumC45451zD = EnumC45451zD.A03;
                AbstractC165617oR.A1D(c22790ArhA052, enumC45451zD);
                C18O.A13(c22790ArhA052, EnumC45451zD.A05, anonymousClass277);
                AbstractC93744aC.A1D(c22790ArhA052, enumC45451zD);
                c22790ArhA052.A15(iBHB);
                c22790ArhA052.A27("mig_nux_vertical_button_container");
                c22790ArhA052.A0D();
                c1gb = c22790ArhA052.A01;
            } else {
                C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c41681s6);
                c24068BZpA06.A2L("");
                c24068BZpA06.A2R(migColorScheme);
                c24068BZpA06.A2T(charSequence);
                c24068BZpA06.A01.A03 = bt7Acn.A01;
                c24068BZpA06.A0K();
                C25458Bww c25458BwwA2N = c24068BZpA06.A2N();
                CharSequence charSequenceApJ2 = eb42.ApJ();
                C26u c26uA0W = AbstractC165607oQ.A0W(charSequenceApJ2 != null ? A05(c41681s6, migColorScheme, Boolean.valueOf(eb42.AmJ()), charSequenceApJ2) : null, c41681s6);
                C25337Buz c25337Buz = new C25337Buz();
                BYI byi = new BYI(c25337Buz, c41681s6, 0, 0);
                byi.A03 = new String[]{"primaryButton", "secondaryButtonForHorizontal", "secondaryButtonForVertical"};
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
                byi.A02 = bitSetA1D2;
                byi.A01 = c25337Buz;
                byi.A00 = c41681s6;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25337Buz.A01 = AbstractC165627oS.A0U(c26t);
                byi.A02.set(0);
                byi.A01.A03 = bu9.makeShallowCopy();
                byi.A02.set(2);
                byi.A01.A02 = AbstractC165627oS.A0U(c25458BwwA2N);
                byi.A02.set(1);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
                byi.A01.A00 = AbstractC22352AkD.A01(byi, AbstractC165607oQ.A02(enumC45451zD2));
                AbstractC88894Cm.A05(byi.A02, byi.A03, 3);
                byi.A0D();
                c26uA0W.A2P(byi.A01);
                EnumC45451zD enumC45451zD3 = EnumC45451zD.A03;
                AbstractC165617oR.A1D(c26uA0W, enumC45451zD3);
                C18O.A13(c26uA0W, enumC45451zD2, anonymousClass277);
                AbstractC93744aC.A1D(c26uA0W, enumC45451zD3);
                c26uA0W.A15(iBHB);
                c1gb = c26uA0W.A00;
            }
            C22790Arh c22790ArhA053 = C22789Arg.A05(c41681s6);
            c22790ArhA053.A2Q(c1gb);
            c22790ArhA053.A0L();
            if (!z2 && cj9 != CJ9.A03) {
                c22790ArhA053.A0l(A06);
                AbstractC1283062i.A00(c22790ArhA053);
            }
            c22790ArhA053.A0D();
            c22789Arg2 = c22790ArhA053.A01;
        }
        c26uA01.A2P(c22789Arg2);
        c26uA01.A15(iBHB);
        c26uA01.A28("android.widget.AbsListView");
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25537ByD();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25537ByD) abstractC64162vT).A00 = true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A04, this.A02, this.A03, this.A00, Boolean.valueOf(this.A05)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
