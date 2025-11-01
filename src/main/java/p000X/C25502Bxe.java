package p000X;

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

/* renamed from: X.Bxe, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25502Bxe extends AbstractC63432tz {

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

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A06;
    public C89744Gn A07;
    public C89744Gn A08;
    public C89744Gn A09;
    public C89744Gn A0A;
    public C89744Gn A0B;
    public C89744Gn A0C;
    public C52052Sj A0D;
    public C52052Sj A0E;
    public C52052Sj A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Cs8 A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC25925CJx A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BRX A0I;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0L;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0M;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0N;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;
    public static final CharSequence A0S = "";
    public static final EnumC25925CJx A0R = EnumC25925CJx.A04;

    public C25502Bxe() {
        super("MigMultiLineTextInput");
        this.A0H = A0R;
        this.A0P = true;
        this.A00 = 8388611;
        this.A01 = 0;
        this.A0L = "";
        this.A0N = Collections.emptyList();
        this.A02 = 1;
        this.A03 = Integer.MAX_VALUE;
        this.A04 = Integer.MAX_VALUE;
        this.A05 = 1;
        this.A0O = Collections.emptyList();
    }

    public static C24073BZu A05(C41681s6 c41681s6) {
        C25502Bxe c25502Bxe = new C25502Bxe();
        C24073BZu c24073BZu = new C24073BZu(c25502Bxe, c41681s6, 0, 0);
        c24073BZu.A03 = new String[]{"colorScheme", "fbUserSession", "placeholderText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24073BZu.A02 = bitSetA1D;
        c24073BZu.A01 = c25502Bxe;
        c24073BZu.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24073BZu;
    }

    @NeverInline
    public static void A06(C41681s6 c41681s6, C57162hE c57162hE) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1609528372, c57162hE);
        if (eventTrigger != null) {
            AbstractC165617oR.A1N(eventTrigger, new Ca5());
        }
    }

    @NeverInline
    public static void A07(C41681s6 c41681s6, C57162hE c57162hE, CharSequence charSequence) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1795389604, c57162hE);
        if (eventTrigger != null) {
            AbstractC22361AkM.A1F(eventTrigger, charSequence);
        }
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            C25568Byi c25568Byi = (C25568Byi) AbstractC165617oR.A0K(c41681s6);
            boolean z = ((C25502Bxe) c4aq).A0P;
            C57162hE c57162hE = c25568Byi.A02;
            C18P.A1K(view, c57162hE);
            C1GB c1gb = c41681s6.A02;
            if (c1gb != null && (c89744Gn2 = ((C25502Bxe) c1gb).A08) != null) {
                C4b5 c4b5 = new C4b5();
                c4b5.A00 = view;
                c89744Gn2.A00(c4b5);
                return null;
            }
            if (z) {
                C25508Bxk.A08(c41681s6, c57162hE);
                return null;
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 378110312) {
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                EditText editText = c27484Cvt.A00;
                String str = c27484Cvt.A01;
                C25502Bxe c25502Bxe = (C25502Bxe) c4aq2;
                C25568Byi c25568Byi2 = (C25568Byi) AbstractC165617oR.A0K(c41681s62);
                boolean z2 = c25502Bxe.A0Q;
                int i2 = c25502Bxe.A03;
                Handler handler = c25568Byi2.A01;
                C18P.A1I(editText, str);
                C24750yX.A0G(handler, 5);
                int length = str.length();
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC22360AkL.A0S(Integer.valueOf(length)), "updateState:MigMultiLineTextInput.setCurrentCharacterCount");
                }
                C1GB c1gb2 = c41681s62.A02;
                if (c1gb2 != null && (c89744Gn3 = ((C25502Bxe) c1gb2).A0C) != null) {
                    C27484Cvt c27484Cvt2 = new C27484Cvt();
                    c27484Cvt2.A00 = editText;
                    c27484Cvt2.A01 = str;
                    c89744Gn3.A00(c27484Cvt2);
                }
                boolean zA00 = AbstractC879047q.A00(c41681s62.A0C);
                if (z2 && zA00) {
                    RunnableC28828DhR runnableC28828DhR = new RunnableC28828DhR(editText, c41681s62, i2 - length);
                    handler.removeCallbacksAndMessages(null);
                    handler.postDelayed(runnableC28828DhR, 1000L);
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0074  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        C25568Byi c25568Byi = (C25568Byi) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A06;
        MigColorScheme migColorScheme = this.A0J;
        CharSequence charSequence = this.A0M;
        CharSequence charSequence2 = this.A0L;
        boolean z2 = this.A0P;
        int i = this.A00;
        int i2 = this.A05;
        int i3 = this.A04;
        boolean z3 = this.A0Q;
        int i4 = this.A03;
        int i5 = this.A02;
        int i6 = this.A01;
        EnumC25925CJx enumC25925CJx = this.A0H;
        Cs8 cs8 = this.A0G;
        List list = this.A0N;
        List list2 = this.A0O;
        CharSequence charSequence3 = this.A0K;
        BRX brx = this.A0I;
        int i7 = c25568Byi.A00;
        C57162hE c57162hE = c25568Byi.A02;
        Handler handler = c25568Byi.A01;
        C18Q.A0J(1, fbUserSession, migColorScheme, charSequence, charSequence2);
        C24750yX.A0G(enumC25925CJx, 13);
        C24750yX.A0G(c57162hE, 20);
        C24750yX.A0G(handler, 21);
        C25391Bvr c25391Bvr = null;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C1GB c1gb = c41681s6.A02;
        C89744Gn c89744Gn = c1gb == null ? null : ((C25502Bxe) c1gb).A08;
        if (z2) {
            z = c89744Gn == null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1Q(AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 8.0f, migColorScheme.B7V()));
        anonymousClass273A01.A0P();
        anonymousClass273A01.A2U();
        C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s6);
        c24060BZhA05.A2Q(fbUserSession);
        c24060BZhA05.A1m(c57162hE);
        c24060BZhA05.A0K();
        c24060BZhA05.A2R(migColorScheme);
        C25508Bxk c25508Bxk = c24060BZhA05.A01;
        c25508Bxk.A0S = charSequence;
        c25508Bxk.A0R = charSequence2;
        c25508Bxk.A01 = i;
        c25508Bxk.A0X = z;
        c25508Bxk.A0Y = true;
        c25508Bxk.A0a = true;
        c25508Bxk.A06 = i2;
        c25508Bxk.A05 = i3;
        c25508Bxk.A04 = i5;
        c25508Bxk.A02 = i6;
        c24060BZhA05.A2S(list);
        c24060BZhA05.A2T(list2);
        EnumC25925CJx enumC25925CJxValueOf = EnumC25925CJx.valueOf(enumC25925CJx.name());
        C25508Bxk c25508Bxk2 = c24060BZhA05.A01;
        c25508Bxk2.A0N = enumC25925CJxValueOf;
        c25508Bxk2.A0M = cs8;
        C89744Gn c89744GnA07 = c41681s6.A07(C25502Bxe.class, "MigMultiLineTextInput");
        C25508Bxk c25508Bxk3 = c24060BZhA05.A01;
        c25508Bxk3.A0F = c89744GnA07;
        C1GB c1gb2 = c41681s6.A02;
        c25508Bxk3.A0A = c1gb2 == null ? null : ((C25502Bxe) c1gb2).A09;
        c25508Bxk3.A0C = c1gb2 == null ? null : ((C25502Bxe) c1gb2).A0A;
        c24060BZhA05.A1b(null);
        c25508Bxk3.A0E = c1gb2 == null ? null : ((C25502Bxe) c1gb2).A0B;
        c25508Bxk3.A08 = c1gb2 == null ? null : ((C25502Bxe) c1gb2).A07;
        c24060BZhA05.A01.A09 = c41681s6.A0B(C25502Bxe.class, "MigMultiLineTextInput");
        c24060BZhA05.A01.A0T = z3 ? AbstractC165607oQ.A09(c41681s6).getString(2132026882, AnonymousClass001.A1a(Integer.valueOf(i7), i4)) : null;
        anonymousClass273A01.A2O(c24060BZhA05);
        AbstractC165607oQ.A1N(anonymousClass273A01, c41681s6, C25502Bxe.class, "MigMultiLineTextInput");
        c26uA01.A2O(anonymousClass273A01);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A013.A0K();
        BZX bzxA05 = C25455Bwt.A05(c41681s6);
        bzxA05.A2O(fbUserSession);
        bzxA05.A2P(migColorScheme);
        bzxA05.A2S(AnonymousClass001.A1S(brx));
        bzxA05.A2Q(brx != null ? brx.A00 : null);
        bzxA05.A2R(charSequence3);
        bzxA05.A01.A06 = z3;
        bzxA05.A2I(true);
        AbstractC88894Cm.A04(bzxA05.A02, bzxA05.A03);
        bzxA05.A0D();
        anonymousClass273A013.A2P(bzxA05.A01);
        anonymousClass273A012.A2O(anonymousClass273A013);
        if (z3) {
            BYG bygA05 = C25391Bvr.A05(c41681s6);
            C25391Bvr c25391Bvr2 = bygA05.A01;
            c25391Bvr2.A02 = fbUserSession;
            BitSet bitSet = bygA05.A02;
            bitSet.set(2);
            c25391Bvr2.A03 = migColorScheme;
            bitSet.set(0);
            c25391Bvr2.A01 = i4;
            bitSet.set(3);
            c25391Bvr2.A00 = i7;
            bitSet.set(1);
            c25391Bvr2.A04 = (charSequence3 == null && brx == null) ? false : true;
            bygA05.A2I(true);
            AbstractC88894Cm.A02(bitSet, bygA05.A03);
            bygA05.A0D();
            c25391Bvr = bygA05.A01;
        }
        AbstractC22355AkG.A1D(c26uA01, c25391Bvr, anonymousClass273A012);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25568Byi();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == -727841488) {
            C41681s6 c41681s6 = c52052Sj.A00;
            C57162hE c57162hE = ((C25568Byi) AbstractC165617oR.A0K(c41681s6)).A02;
            C24750yX.A0G(c57162hE, 1);
            CharSequence charSequenceA06 = C25508Bxk.A06(c41681s6, c57162hE);
            C24750yX.A0C(charSequenceA06);
            return charSequenceA06;
        }
        if (i == 1609528372) {
            C41681s6 c41681s62 = c52052Sj.A00;
            C57162hE c57162hE2 = ((C25568Byi) AbstractC165617oR.A0K(c41681s62)).A02;
            C24750yX.A0G(c57162hE2, 1);
            C25508Bxk.A08(c41681s62, c57162hE2);
            return null;
        }
        if (i == 1795389604) {
            C41681s6 c41681s63 = c52052Sj.A00;
            CharSequence charSequence = ((AnonymousClass815) obj).A00;
            C57162hE c57162hE3 = ((C25568Byi) AbstractC165617oR.A0K(c41681s63)).A02;
            C18P.A1I(charSequence, c57162hE3);
            C25508Bxk.A0A(c41681s63, c57162hE3, charSequence);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0D, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0F, this, c44501xT);
        C52052Sj c52052Sj = this.A0E;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25568Byi c25568Byi = (C25568Byi) abstractC64162vT;
        CharSequence charSequence = this.A0L;
        C24750yX.A0G(charSequence, 4);
        int length = charSequence.length();
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        Handler handlerA09 = AnonymousClass001.A09();
        c25568Byi.A00 = length;
        c25568Byi.A02 = c57162hEA0Q;
        c25568Byi.A01 = handlerA09;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0H, this.A0J, this.A0G, Boolean.valueOf(this.A0P), this.A0I, this.A06, Integer.valueOf(this.A00), this.A0K, Integer.valueOf(this.A01), this.A0L, this.A0N, Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05), this.A0M, Boolean.valueOf(this.A0Q), this.A0O};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
