package p000X;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bxf */
/* loaded from: classes6.dex */
public final class C25503Bxf extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;
    public C89744Gn A06;
    public C89744Gn A07;
    public C89744Gn A08;
    public C89744Gn A09;
    public C89744Gn A0A;
    public C89744Gn A0B;
    public C52052Sj A0C;
    public C52052Sj A0D;
    public C52052Sj A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29T A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CJ7 A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Cs8 A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC25925CJx A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BRX A0J;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0M;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0O;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0P;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0U;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String[] A0V;
    public static final CharSequence A0a = "";
    public static final CJ7 A0Y = CJ7.A02;
    public static final EnumC25925CJx A0Z = EnumC25925CJx.A04;
    public static final int A0W = AbstractC22353AkE.A01();
    public static final C29T A0X = C29T.A09;

    public C25503Bxf() {
        super("MigSingleLineTextInput");
        this.A0I = A0Z;
        this.A0G = A0Y;
        this.A0S = true;
        this.A00 = 8388627;
        this.A01 = A0W;
        this.A02 = 0;
        this.A03 = 0;
        this.A0M = "";
        this.A0P = Collections.emptyList();
        this.A04 = 1;
        this.A0F = A0X;
        this.A0Q = Collections.emptyList();
    }

    public static C24072BZt A05(C41681s6 c41681s6) {
        C25503Bxf c25503Bxf = new C25503Bxf();
        C24072BZt c24072BZt = new C24072BZt(c25503Bxf, c41681s6, 0, 0);
        c24072BZt.A03 = new String[]{"colorScheme", "placeholderText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24072BZt.A02 = bitSetA1D;
        c24072BZt.A01 = c25503Bxf;
        c24072BZt.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24072BZt;
    }

    @NeverInline
    public static void A06(C41681s6 c41681s6, C57162hE c57162hE) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 485775545, c57162hE);
        if (eventTrigger != null) {
            AbstractC165617oR.A1N(eventTrigger, new Ca5());
        }
    }

    @NeverInline
    public static void A07(C41681s6 c41681s6, C57162hE c57162hE, CharSequence charSequence) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -1805052673, c57162hE);
        if (eventTrigger != null) {
            AbstractC22361AkM.A1F(eventTrigger, charSequence);
        }
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        return AbstractC22357AkI.A0L(AbstractC51872Rq.A04, "styled_input");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C4b5 c4b5;
        C89744Gn c89744Gn4;
        switch (c89744Gn.A01) {
            case -1974694341:
                C123565ri c123565ri = (C123565ri) obj;
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                View view = c123565ri.A00;
                boolean z = c123565ri.A01;
                C24750yX.A0I(c41681s6, view);
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22352AkD.A0U(AbstractC93744aC.A1a(z), 2), "updateState:MigSingleLineTextInput.setFocus");
                }
                C1GB c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn4 = ((C25503Bxf) c1gb).A09) != null) {
                    C123565ri c123565ri2 = new C123565ri();
                    c123565ri2.A00 = view;
                    c123565ri2.A01 = z;
                    c4b5 = c123565ri2;
                    c89744Gn3 = c89744Gn4;
                    break;
                }
                return null;
            case -1351902487:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s62 = c1gf.A00;
                View view2 = ((C4b5) obj).A00;
                C89744Gn c89744Gn5 = (C89744Gn) AbstractC22354AkF.A0v(c89744Gn);
                C25586Bz0 c25586Bz0 = (C25586Bz0) AbstractC165617oR.A0K(c41681s62);
                boolean z2 = ((C25503Bxf) c4aq).A0S;
                C57162hE c57162hE = c25586Bz0.A02;
                C24750yX.A0J(view2, c57162hE);
                if (c89744Gn5 == null) {
                    if (z2) {
                        C25508Bxk.A08(c41681s62, c57162hE);
                        return null;
                    }
                    return null;
                }
                C4b5 c4b52 = new C4b5();
                c4b52.A00 = view2;
                c4b5 = c4b52;
                c89744Gn3 = c89744Gn5;
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 378110312:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s63 = c1gf2.A00;
                EditText editText = c27484Cvt.A00;
                String str = c27484Cvt.A01;
                C25503Bxf c25503Bxf = (C25503Bxf) c4aq2;
                C25586Bz0 c25586Bz02 = (C25586Bz0) AbstractC165617oR.A0K(c41681s63);
                boolean z3 = c25503Bxf.A0U;
                int i = c25503Bxf.A05;
                boolean z4 = c25586Bz02.A03;
                Handler handler = c25586Bz02.A01;
                C24750yX.A0G(editText, 3);
                AbstractC93754aD.A1M(str, handler);
                int length = str.length();
                boolean zA1T = C18O.A1T(length);
                if (z4 != zA1T && c41681s63.A02 != null) {
                    c41681s63.A0S(AbstractC22361AkM.A0H(1, zA1T), "updateState:MigSingleLineTextInput.setHasTextState");
                }
                if (c41681s63.A02 != null) {
                    c41681s63.A0S(AbstractC22360AkL.A0S(Integer.valueOf(length)), "updateState:MigSingleLineTextInput.setCurrentCharacterCount");
                }
                C1GB c1gb2 = c41681s63.A02;
                if (c1gb2 != null && (c89744Gn2 = ((C25503Bxf) c1gb2).A0B) != null) {
                    C27484Cvt c27484Cvt2 = new C27484Cvt();
                    c27484Cvt2.A00 = editText;
                    c27484Cvt2.A01 = str;
                    c89744Gn2.A00(c27484Cvt2);
                }
                boolean zA00 = AbstractC879047q.A00(c41681s63.A0C);
                if (z3 && zA00) {
                    RunnableC28829DhS runnableC28829DhS = new RunnableC28829DhS(editText, c41681s63, i - length);
                    handler.removeCallbacksAndMessages(null);
                    handler.postDelayed(runnableC28829DhS, 1000L);
                    return null;
                }
                return null;
            default:
                return null;
        }
        c89744Gn3.A00(c4b5);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01f1  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        boolean z2;
        C25586Bz0 c25586Bz0 = (C25586Bz0) AbstractC165617oR.A0K(c41681s6);
        MigColorScheme migColorScheme = this.A0K;
        CharSequence charSequence = this.A0N;
        CharSequence charSequence2 = this.A0M;
        boolean z3 = this.A0S;
        boolean z4 = this.A0U;
        int i = this.A05;
        int i2 = this.A04;
        int i3 = this.A02;
        int i4 = this.A00;
        CharSequence charSequence3 = this.A0L;
        BRX brx = this.A0J;
        EnumC25925CJx enumC25925CJx = this.A0I;
        Cs8 cs8 = this.A0H;
        CJ7 cj7 = this.A0G;
        List list = this.A0P;
        List list2 = this.A0Q;
        String str = this.A0O;
        int i5 = this.A03;
        String[] strArr = this.A0V;
        int i6 = this.A01;
        C29T c29t = this.A0F;
        boolean z5 = this.A0R;
        boolean z6 = this.A0T;
        int i7 = c25586Bz0.A00;
        C57162hE c57162hE = c25586Bz0.A02;
        Handler handler = c25586Bz0.A01;
        C24750yX.A0G(migColorScheme, 1);
        C18O.A1L(charSequence, 2, charSequence2);
        C24750yX.A0G(enumC25925CJx, 12);
        C24750yX.A0G(cj7, 14);
        C24750yX.A0G(c29t, 21);
        C24750yX.A0G(c57162hE, 28);
        C24750yX.A0G(handler, 29);
        Context context = c41681s6.A0C;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(context);
        C25391Bvr c25391Bvr = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1Q(cj7 == CJ7.A02 ? AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 8.0f, migColorScheme.B7V()) : null);
        anonymousClass273A01.A10(i6);
        anonymousClass273A01.A2U();
        C1GB c1gb = c41681s6.A02;
        C89744Gn c89744Gn = c1gb == null ? null : ((C25503Bxf) c1gb).A07;
        if (z3) {
            z = c89744Gn == null;
        }
        C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s6);
        c24060BZhA05.A2Q(fbUserSessionA0G);
        c24060BZhA05.A1m(c57162hE);
        c24060BZhA05.A2C(z5 ? "" : "styled_input");
        c24060BZhA05.A0K();
        c24060BZhA05.A2R(migColorScheme);
        if (charSequence.length() != 0) {
            z2 = z6 ? false : true;
        }
        C25508Bxk c25508Bxk = c24060BZhA05.A01;
        c25508Bxk.A0Y = z2;
        c25508Bxk.A0S = charSequence;
        c25508Bxk.A0R = charSequence2;
        c25508Bxk.A0X = z;
        c25508Bxk.A04 = i2;
        c25508Bxk.A02 = i3;
        c25508Bxk.A01 = i4;
        c24060BZhA05.A2S(list);
        c24060BZhA05.A2T(list2);
        EnumC25925CJx enumC25925CJxValueOf = EnumC25925CJx.valueOf(enumC25925CJx.name());
        C25508Bxk c25508Bxk2 = c24060BZhA05.A01;
        c25508Bxk2.A0N = enumC25925CJxValueOf;
        c25508Bxk2.A0M = cs8;
        c25508Bxk2.A0O = brx;
        c24060BZhA05.A01.A0F = c41681s6.A07(C25503Bxf.class, "MigSingleLineTextInput");
        c24060BZhA05.A27(str);
        C89744Gn c89744GnA0A = c41681s6.A0A(C25503Bxf.class, "MigSingleLineTextInput");
        C25508Bxk c25508Bxk3 = c24060BZhA05.A01;
        c25508Bxk3.A0B = c89744GnA0A;
        C1GB c1gb2 = c41681s6.A02;
        c25508Bxk3.A0E = c1gb2 == null ? null : ((C25503Bxf) c1gb2).A0A;
        c25508Bxk3.A0A = c1gb2 == null ? null : ((C25503Bxf) c1gb2).A08;
        c25508Bxk3.A0C = null;
        C89744Gn c89744GnA0F = c41681s6.A0F(C25503Bxf.class, "MigSingleLineTextInput", new Object[]{c89744Gn});
        C25508Bxk c25508Bxk4 = c24060BZhA05.A01;
        c25508Bxk4.A09 = c89744GnA0F;
        C1GB c1gb3 = c41681s6.A02;
        c25508Bxk4.A08 = c1gb3 == null ? null : ((C25503Bxf) c1gb3).A06;
        c25508Bxk4.A03 = i5;
        c25508Bxk4.A0L = c29t;
        String string = z4 ? context.getResources().getString(2132026882, AnonymousClass001.A1a(Integer.valueOf(i7), i)) : null;
        C25508Bxk c25508Bxk5 = c24060BZhA05.A01;
        c25508Bxk5.A0T = string;
        c25508Bxk5.A0b = strArr;
        C25508Bxk c25508BxkA2N = c24060BZhA05.A2N();
        C24750yX.A0C(c25508BxkA2N);
        anonymousClass273A01.A2P(c25508BxkA2N);
        c26uA01.A2O(anonymousClass273A01);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A0K();
        BZX bzxA05 = C25455Bwt.A05(c41681s6);
        bzxA05.A2O(fbUserSessionA0G);
        bzxA05.A2P(migColorScheme);
        bzxA05.A2S(AnonymousClass001.A1S(brx));
        bzxA05.A2Q(brx != null ? brx.A00 : null);
        bzxA05.A2R(charSequence3);
        bzxA05.A01.A06 = z4;
        bzxA05.A2I(true);
        AbstractC88894Cm.A04(bzxA05.A02, bzxA05.A03);
        bzxA05.A0D();
        anonymousClass273A013.A2P(bzxA05.A01);
        anonymousClass273A012.A2O(anonymousClass273A013);
        if (z4) {
            BYG bygA05 = C25391Bvr.A05(c41681s6);
            C25391Bvr c25391Bvr2 = bygA05.A01;
            c25391Bvr2.A02 = fbUserSessionA0G;
            BitSet bitSet = bygA05.A02;
            bitSet.set(2);
            c25391Bvr2.A03 = migColorScheme;
            bitSet.set(0);
            c25391Bvr2.A01 = i;
            bitSet.set(3);
            c25391Bvr2.A00 = i7;
            bitSet.set(1);
            if (charSequence3 == null) {
                boolean z7 = brx != null;
                c25391Bvr2.A04 = z7;
                bygA05.A2I(true);
                AbstractC88894Cm.A02(bitSet, bygA05.A03);
                bygA05.A0D();
                c25391Bvr = bygA05.A01;
            }
        }
        AbstractC22355AkG.A1D(c26uA01, c25391Bvr, anonymousClass273A012);
        C1GB c1gb4 = c41681s6.A02;
        c26uA01.A1a(c41681s6.A0F(C25503Bxf.class, "MigSingleLineTextInput", new Object[]{c1gb4 == null ? null : ((C25503Bxf) c1gb4).A07}));
        c26uA01.A1B(2);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25586Bz0();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == -1805052673) {
            C41681s6 c41681s6 = c52052Sj.A00;
            CharSequence charSequence = ((AnonymousClass815) obj).A00;
            C57162hE c57162hE = ((C25586Bz0) AbstractC165617oR.A0K(c41681s6)).A02;
            C18P.A1I(charSequence, c57162hE);
            C25508Bxk.A0A(c41681s6, c57162hE, charSequence);
            return null;
        }
        if (i != -33316469) {
            if (i == 485775545) {
                C41681s6 c41681s62 = c52052Sj.A00;
                C57162hE c57162hE2 = ((C25586Bz0) AbstractC165617oR.A0K(c41681s62)).A02;
                C24750yX.A0G(c57162hE2, 1);
                C25508Bxk.A08(c41681s62, c57162hE2);
            }
            return null;
        }
        C41681s6 c41681s63 = c52052Sj.A00;
        C57162hE c57162hE3 = ((C25586Bz0) AbstractC165617oR.A0K(c41681s63)).A02;
        C24750yX.A0G(c57162hE3, 1);
        CharSequence charSequenceA06 = C25508Bxk.A06(c41681s63, c57162hE3);
        C24750yX.A0C(charSequenceA06);
        return charSequenceA06;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0C, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0E, this, c44501xT);
        C52052Sj c52052Sj = this.A0D;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25586Bz0 c25586Bz0 = (C25586Bz0) abstractC64162vT;
        CharSequence charSequence = this.A0M;
        C24750yX.A0G(charSequence, 6);
        boolean z = !AnonymousClass001.A1O(charSequence.length());
        int length = charSequence.length();
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        Handler handlerA09 = AnonymousClass001.A09();
        c25586Bz0.A03 = z;
        c25586Bz0.A05 = false;
        c25586Bz0.A00 = length;
        c25586Bz0.A02 = c57162hEA0Q;
        c25586Bz0.A01 = handlerA09;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0I, this.A0V, this.A0G, this.A0K, this.A0H, Boolean.valueOf(this.A0R), Boolean.valueOf(this.A0S), this.A0J, Boolean.valueOf(this.A0T), Integer.valueOf(this.A00), this.A0L, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A0M, this.A0P, Integer.valueOf(this.A04), Integer.valueOf(this.A05), this.A0N, Boolean.valueOf(this.A0U), this.A0O, this.A0F, this.A0Q};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
