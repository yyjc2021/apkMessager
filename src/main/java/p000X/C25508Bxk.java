package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bxk */
/* loaded from: classes6.dex */
public final class C25508Bxk extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public float A00;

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

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A07;
    public C89744Gn A08;
    public C89744Gn A09;
    public C89744Gn A0A;
    public C89744Gn A0B;
    public C89744Gn A0C;
    public C89744Gn A0D;
    public C89744Gn A0E;
    public C89744Gn A0F;
    public C52052Sj A0G;
    public C52052Sj A0H;
    public C52052Sj A0I;
    public C52052Sj A0J;
    public C52052Sj A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29T A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Cs8 A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC25925CJx A0N;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BRX A0O;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0P;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0Q;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0R;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0S;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0T;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0U;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0V;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Y;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Z;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0a;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String[] A0b;
    public static final EnumC45771zl A0c = EnumC45771zl.SIZE_32;
    public static final CharSequence A0g = "";
    public static final C29T A0d = C29T.A09;
    public static final EnumC25925CJx A0e = EnumC25925CJx.A04;
    public static final CharSequence A0f = "";

    public C25508Bxk() {
        super("MigStyledTextInput");
        this.A0N = A0e;
        this.A0Q = "";
        this.A0W = false;
        this.A0X = true;
        this.A01 = 8388611;
        this.A02 = 0;
        this.A03 = 0;
        this.A0R = "";
        this.A00 = Float.MAX_VALUE;
        this.A0U = Collections.emptyList();
        this.A04 = 1;
        this.A05 = Integer.MAX_VALUE;
        this.A06 = 1;
        this.A0Z = false;
        this.A0L = A0d;
        this.A0V = Collections.emptyList();
    }

    public static C24060BZh A05(C41681s6 c41681s6) {
        C25508Bxk c25508Bxk = new C25508Bxk();
        C24060BZh c24060BZh = new C24060BZh(c25508Bxk, c41681s6, 0, 0);
        c24060BZh.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24060BZh.A02 = bitSetA1D;
        c24060BZh.A01 = c25508Bxk;
        c24060BZh.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24060BZh;
    }

    public static CharSequence A06(C41681s6 c41681s6, C57162hE c57162hE) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -1340733004, c57162hE);
        if (eventTrigger == null) {
            return null;
        }
        return (CharSequence) AbstractC22361AkM.A0m(eventTrigger);
    }

    public static void A07(C41681s6 c41681s6, C4BA c4ba) {
        boolean z = ((C25508Bxk) c4ba).A0Y;
        C57162hE c57162hE = ((C25580Byu) AbstractC165617oR.A0K(c41681s6)).A00;
        C24750yX.A0G(c57162hE, 2);
        if (!z) {
            C169037vG.A0A(c41681s6, c57162hE);
            return;
        }
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1809120537, c57162hE);
        if (eventTrigger != null) {
            AbstractC165617oR.A1N(eventTrigger, new Ca5());
        }
    }

    public static void A08(C41681s6 c41681s6, C57162hE c57162hE) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -1541823952, c57162hE);
        if (eventTrigger != null) {
            AbstractC165617oR.A1N(eventTrigger, new Ca5());
        }
    }

    public static void A09(C41681s6 c41681s6, C57162hE c57162hE, int i, int i2) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1207150415, c57162hE);
        if (eventTrigger != null) {
            AnonymousClass816 anonymousClass816 = new AnonymousClass816();
            anonymousClass816.A01 = i;
            anonymousClass816.A00 = i2;
            AbstractC165617oR.A1N(eventTrigger, anonymousClass816);
        }
    }

    public static void A0A(C41681s6 c41681s6, C57162hE c57162hE, CharSequence charSequence) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1182498088, c57162hE);
        if (eventTrigger != null) {
            AbstractC22361AkM.A1F(eventTrigger, charSequence);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C89744Gn c89744Gn4;
        C41681s6 c41681s6;
        View view;
        C1GB c1gb;
        C89744Gn c89744Gn5;
        C89744Gn c89744Gn6;
        C89744Gn c89744Gn7;
        C27030Cng c27030Cng;
        C89744Gn c89744Gn8;
        switch (c89744Gn.A01) {
            case -1974694341:
                C123565ri c123565ri = (C123565ri) obj;
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                View view2 = c123565ri.A00;
                boolean z = c123565ri.A01;
                boolean zA0V = C24750yX.A0V(c41681s62, view2);
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC22361AkM.A0H(zA0V ? 1 : 0, z), "updateState:MigStyledTextInput.setFocus");
                }
                C1GB c1gb2 = c41681s62.A02;
                if (c1gb2 != null && (c89744Gn8 = ((C25508Bxk) c1gb2).A0B) != null) {
                    C123565ri c123565ri2 = new C123565ri();
                    c123565ri2.A00 = view2;
                    c123565ri2.A01 = z;
                    c27030Cng = c123565ri2;
                    c89744Gn7 = c89744Gn8;
                    c89744Gn7.A00(c27030Cng);
                    break;
                }
                break;
            case -1688757171:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                c41681s6 = c1gf.A00;
                view = ((C4b5) obj).A00;
                C25580Byu c25580Byu = (C25580Byu) AbstractC165617oR.A0K(c41681s6);
                boolean z2 = ((C25508Bxk) c4aq).A0Y;
                C57162hE c57162hE = c25580Byu.A00;
                C24750yX.A0J(view, c57162hE);
                if (z2) {
                    C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1913336991, c57162hE);
                    if (eventTrigger != null) {
                        AbstractC22361AkM.A1F(eventTrigger, "");
                    }
                } else {
                    C169037vG.A0D(c41681s6, c57162hE, "");
                }
                A07(c41681s6, (AbstractC63432tz) c41681s6.A02);
                c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn5 = ((C25508Bxk) c1gb).A08) != null) {
                    C27030Cng c27030Cng2 = new C27030Cng();
                    c27030Cng2.A00 = view;
                    c27030Cng = c27030Cng2;
                    c89744Gn7 = c89744Gn5;
                    c89744Gn7.A00(c27030Cng);
                    break;
                }
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 378110312:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
                EditText editText = c27484Cvt.A00;
                String str = c27484Cvt.A01;
                AbstractC93764aE.A0j(0, c41681s63, editText, str);
                boolean zA1T = C18O.A1T(str.length());
                if (zA1b != zA1T && c41681s63.A02 != null) {
                    c41681s63.A0S(AbstractC22361AkM.A0H(0, zA1T), "updateState:MigStyledTextInput.setHasTextState");
                }
                C1GB c1gb3 = c41681s63.A02;
                if (c1gb3 != null && (c89744Gn6 = ((C25508Bxk) c1gb3).A0F) != null) {
                    C27484Cvt c27484Cvt2 = new C27484Cvt();
                    c27484Cvt2.A00 = editText;
                    c27484Cvt2.A01 = str;
                    c27030Cng = c27484Cvt2;
                    c89744Gn7 = c89744Gn6;
                    c89744Gn7.A00(c27030Cng);
                    break;
                }
                break;
            case 378376578:
                JRT jrt = (JRT) obj;
                C41681s6 c41681s64 = c89744Gn.A00.A00;
                TextView textView = jrt.A02;
                int i = jrt.A00;
                KeyEvent keyEvent = jrt.A01;
                boolean zA0V2 = C24750yX.A0V(c41681s64, textView);
                C1GB c1gb4 = c41681s64.A02;
                if (c1gb4 == null) {
                    c89744Gn2 = null;
                    c89744Gn3 = null;
                } else {
                    C25508Bxk c25508Bxk = (C25508Bxk) c1gb4;
                    c89744Gn2 = c25508Bxk.A0E;
                    c89744Gn3 = c25508Bxk.A0A;
                }
                if ((i == 6 || i == 2 || i == 5 || i == 3 || i == 4) && c89744Gn2 != null) {
                    c89744Gn2.A00(new C26533CfH());
                } else if (c89744Gn3 != null) {
                    JRT jrt2 = new JRT();
                    jrt2.A02 = textView;
                    jrt2.A00 = i;
                    jrt2.A01 = keyEvent;
                    Boolean bool = (Boolean) c89744Gn3.A00(jrt2);
                    C24750yX.A0F(bool);
                    zA0V2 = bool.booleanValue();
                } else {
                    zA0V2 = false;
                }
                break;
            case 1481030630:
                c41681s6 = c89744Gn.A00.A00;
                view = ((C4b5) obj).A00;
                C24750yX.A0I(c41681s6, view);
                c1gb = c41681s6.A02;
                if (c1gb != null) {
                    C27030Cng c27030Cng22 = new C27030Cng();
                    c27030Cng22.A00 = view;
                    c27030Cng = c27030Cng22;
                    c89744Gn7 = c89744Gn5;
                    c89744Gn7.A00(c27030Cng);
                    break;
                }
                break;
            case 1988048026:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s65 = c1gf2.A00;
                View view3 = ((C4b5) obj).A00;
                C25580Byu c25580Byu2 = (C25580Byu) AbstractC165617oR.A0K(c41681s65);
                boolean z3 = ((C25508Bxk) c4aq2).A0Y;
                C57162hE c57162hE2 = c25580Byu2.A00;
                C24750yX.A0J(view3, c57162hE2);
                if (c41681s65.A02 != null) {
                    c41681s65.A0T(AbstractC22352AkD.A0U(C18N.A1Z(), 2), "updateState:MigStyledTextInput.toggleShowPassword");
                }
                C1GB c1gb5 = c41681s65.A02;
                if (c1gb5 != null && (c89744Gn4 = ((C25508Bxk) c1gb5).A08) != null) {
                    C27030Cng c27030Cng3 = new C27030Cng();
                    c27030Cng3.A00 = view3;
                    c89744Gn4.A00(c27030Cng3);
                }
                AnonymousClass001.A09().post(new RunnableC28831DhU(c41681s65, c57162hE2, z3));
                break;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01c9  */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean, int] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        ?? r5;
        Class<C25508Bxk> cls;
        String str;
        C1GB c1gbA2O;
        boolean z;
        EnumC34131dQ enumC34131dQ;
        C89744Gn c89744GnA0E;
        int i;
        String strA0P;
        boolean z2;
        C25580Byu c25580Byu = (C25580Byu) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A07;
        MigColorScheme migColorScheme = this.A0P;
        boolean z3 = this.A0Y;
        CharSequence charSequence = this.A0S;
        CharSequence charSequence2 = this.A0R;
        boolean z4 = this.A0X;
        boolean z5 = this.A0a;
        int i2 = this.A06;
        int i3 = this.A05;
        int i4 = this.A04;
        int i5 = this.A02;
        int i6 = this.A01;
        C29T c29t = this.A0L;
        boolean z6 = this.A0Z;
        BRX brx = this.A0O;
        EnumC25925CJx enumC25925CJx = this.A0N;
        Cs8 cs8 = this.A0M;
        List list = this.A0U;
        List list2 = this.A0V;
        float f = this.A00;
        int i7 = this.A03;
        String[] strArr = this.A0b;
        boolean z7 = this.A0W;
        CharSequence charSequence3 = this.A0Q;
        String str2 = this.A0T;
        boolean z8 = c25580Byu.A01;
        boolean z9 = c25580Byu.A02;
        boolean z10 = c25580Byu.A03;
        C57162hE c57162hE = c25580Byu.A00;
        C18P.A1I(fbUserSession, migColorScheme);
        AbstractC22357AkI.A1R(c29t, 13, enumC25925CJx);
        C24750yX.A0G(charSequence3, 24);
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(c57162hE, 29);
        if (enumC25925CJx == EnumC25925CJx.A05) {
            if (i4 == 1) {
                i4 = 129;
                if (z10) {
                    i4 = 145;
                }
            } else {
                if (i4 != 2) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0i("Unable to make input type ", " password", i4));
                }
                if (!z10) {
                    i4 = 18;
                }
            }
        }
        float f2 = 8.0f;
        int i8 = 0;
        if (z5) {
            f2 = 12.0f;
            i8 = 5;
        }
        float f3 = f;
        if (f == Float.MAX_VALUE) {
            f3 = 12.0f;
        }
        if (f == Float.MAX_VALUE) {
            f = 12.0f;
        }
        if (z3) {
            if (z9 || z8) {
                if (f3 < f2) {
                    f3 += f2;
                }
                if (f >= f2) {
                    f -= f2;
                }
            } else {
                f2 = 0.0f;
            }
        }
        C1GB c1gb = null;
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2U();
        anonymousClass273A01.A0g(62.0f);
        if (z3) {
            C25504Bxg c25504Bxg = new C25504Bxg();
            C24061BZi c24061BZi = new C24061BZi(c25504Bxg, c41681s6, 0, 0);
            c24061BZi.A01 = c25504Bxg;
            c24061BZi.A00 = c41681s6;
            c24061BZi.A2L(charSequence3);
            c24061BZi.A1m(c57162hE);
            C25504Bxg c25504Bxg2 = c24061BZi.A01;
            c25504Bxg2.A00 = C01903.mds_input_cursor;
            C41731sB c41731sB = c24061BZi.A02;
            c25504Bxg2.A02 = c41731sB.A01(f2);
            c24061BZi.A01.A01 = c41731sB.A01(0.0f);
            c24061BZi.A0y(f3);
            c24061BZi.A0x(f);
            C25504Bxg c25504Bxg3 = c24061BZi.A01;
            c25504Bxg3.A0P = charSequence;
            c25504Bxg3.A0Q = charSequence2;
            c25504Bxg3.A0W = z4;
            c25504Bxg3.A0X = z5;
            c25504Bxg3.A08 = i2;
            c25504Bxg3.A07 = i3;
            c25504Bxg3.A06 = i4;
            c25504Bxg3.A04 = i5;
            c25504Bxg3.A03 = i6;
            if (list != null) {
                if (c25504Bxg3.A0T.isEmpty()) {
                    c25504Bxg3.A0T = list;
                } else {
                    c25504Bxg3.A0T.addAll(list);
                }
            }
            if (list2 != null) {
                C25504Bxg c25504Bxg4 = c24061BZi.A01;
                if (c25504Bxg4.A0U.isEmpty()) {
                    c25504Bxg4.A0U = list2;
                } else {
                    c25504Bxg4.A0U.addAll(list2);
                }
            }
            c24061BZi.A15(0);
            c24061BZi.A01.A0B = D14.A01(migColorScheme);
            c24061BZi.A01.A0A = D14.A00(migColorScheme);
            c24061BZi.A01.A09 = c41731sB.A02(AbstractC165607oQ.A03(c29t));
            Typeface typefaceA00 = z6 ? Typeface.MONOSPACE : AbstractC49822Hj.A04(c29t).A00(C41681s6.A00(c41681s6));
            C25504Bxg c25504Bxg5 = c24061BZi.A01;
            c25504Bxg5.A0C = typefaceA00;
            c25504Bxg5.A0D = null;
            c24061BZi.A0K();
            r5 = 1;
            cls = C25508Bxk.class;
            str = "MigStyledTextInput";
            c24061BZi.A01.A0I = c41681s6.A0G(cls, "MigStyledTextInput", AbstractC93744aC.A1a(z8), 378110312);
            C89744Gn c89744GnA0E2 = c41681s6.A0E(cls, "MigStyledTextInput", 378376578);
            C25504Bxg c25504Bxg6 = c24061BZi.A01;
            c25504Bxg6.A0F = c89744GnA0E2;
            C1GB c1gb2 = c41681s6.A02;
            c25504Bxg6.A0G = c1gb2 == null ? null : ((C25508Bxk) c1gb2).A0C;
            c24061BZi.A1b(c41681s6.A0A(cls, "MigStyledTextInput"));
            C1GB c1gb3 = c41681s6.A02;
            c24061BZi.A1a(c1gb3 == null ? null : ((C25508Bxk) c1gb3).A09);
            C1GB c1gb4 = c41681s6.A02;
            C89744Gn c89744Gn = c1gb4 == null ? null : ((C25508Bxk) c1gb4).A0D;
            C25504Bxg c25504Bxg7 = c24061BZi.A01;
            c25504Bxg7.A0H = c89744Gn;
            c25504Bxg7.A05 = i7;
            c25504Bxg7.A0Y = strArr;
            c25504Bxg7.A0V = z7;
            c25504Bxg7.A0S = str2;
            C24061BZi.A06(c24061BZi);
            c24061BZi.A0D();
            c1gbA2O = c24061BZi.A01;
        } else {
            C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
            c169057vIA05.A2L(charSequence3);
            c169057vIA05.A2B(str2);
            c169057vIA05.A1m(c57162hE);
            C169037vG c169037vG = c169057vIA05.A01;
            c169037vG.A00 = C01903.mds_input_cursor;
            c169057vIA05.A2X(charSequence);
            c169057vIA05.A2Y(charSequence2);
            c169037vG.A0h = z4;
            c169037vG.A0i = z5;
            c169037vG.A06 = i2;
            c169057vIA05.A2R(i3);
            c169037vG.A04 = i4;
            c169037vG.A02 = i5;
            c169037vG.A01 = i6;
            c169057vIA05.A2Z(list);
            c169057vIA05.A2a(list2);
            c169057vIA05.A15(0);
            c169057vIA05.A2T(D14.A01(migColorScheme));
            c169057vIA05.A2S(D14.A00(migColorScheme));
            c169057vIA05.A2P(AbstractC165607oQ.A03(c29t));
            Typeface typefaceA002 = z6 ? Typeface.MONOSPACE : AbstractC49822Hj.A04(c29t).A00(C41681s6.A00(c41681s6));
            C169037vG c169037vG2 = c169057vIA05.A01;
            c169037vG2.A0C = typefaceA002;
            c169037vG2.A0D = null;
            c169057vIA05.A0K();
            r5 = 1;
            cls = C25508Bxk.class;
            str = "MigStyledTextInput";
            c169057vIA05.A2W(c41681s6.A0G(cls, "MigStyledTextInput", AbstractC93744aC.A1a(z8), 378110312));
            C89744Gn c89744GnA0E3 = c41681s6.A0E(cls, "MigStyledTextInput", 378376578);
            C169037vG c169037vG3 = c169057vIA05.A01;
            c169037vG3.A0I = c89744GnA0E3;
            C1GB c1gb5 = c41681s6.A02;
            c169037vG3.A0J = c1gb5 == null ? null : ((C25508Bxk) c1gb5).A0C;
            c169057vIA05.A1b(c41681s6.A0A(cls, "MigStyledTextInput"));
            C1GB c1gb6 = c41681s6.A02;
            c169057vIA05.A1a(c1gb6 == null ? null : ((C25508Bxk) c1gb6).A09);
            C1GB c1gb7 = c41681s6.A02;
            C89744Gn c89744Gn2 = c1gb7 == null ? null : ((C25508Bxk) c1gb7).A0D;
            C169037vG c169037vG4 = c169057vIA05.A01;
            c169037vG4.A0L = c89744Gn2;
            c169037vG4.A03 = i7;
            c169037vG4.A0k = strArr;
            c169037vG4.A0g = z7;
            c1gbA2O = c169057vIA05.A2O();
        }
        C24750yX.A0F(c1gbA2O);
        anonymousClass273A01.A2P(c1gbA2O);
        if (brx != null) {
            z = brx.A01;
        }
        if (enumC25925CJx != EnumC25925CJx.A04 || z) {
            U9Q u9q = EnumC45781zm.A0K;
            if (z) {
                BYH byhA05 = C25375Bvb.A05(c41681s6);
                C25375Bvb c25375Bvb = byhA05.A01;
                c25375Bvb.A00 = fbUserSession;
                BitSet bitSet = byhA05.A02;
                bitSet.set(r5);
                c25375Bvb.A01 = migColorScheme;
                bitSet.set(0);
                byhA05.A0Z(0.0f);
                AbstractC88894Cm.A00(bitSet, byhA05.A03);
                byhA05.A0D();
                c1gb = byhA05.A01;
            } else {
                int iOrdinal = enumC25925CJx.ordinal();
                if (iOrdinal != r5) {
                    if (iOrdinal == 2) {
                        enumC34131dQ = z10 ? EnumC34131dQ.A31 : EnumC34131dQ.A30;
                        c89744GnA0E = c41681s6.A0E(cls, str, 1988048026);
                        i = 2132033152;
                        if (z10) {
                            i = 2132023533;
                        }
                        strA0P = c41681s6.A0P(i);
                        z2 = true;
                    } else if (iOrdinal == 3) {
                        if (cs8 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        enumC34131dQ = cs8.A00;
                        u9q = cs8.A01;
                        c89744GnA0E = c41681s6.A0E(cls, str, 1481030630);
                        strA0P = cs8.A02;
                        z2 = cs8.A03;
                    }
                } else if (z8) {
                    enumC34131dQ = EnumC34131dQ.A2K;
                    c89744GnA0E = c41681s6.A0E(cls, str, -1688757171);
                    i = 2132020065;
                    strA0P = c41681s6.A0P(i);
                    z2 = true;
                }
                int iCsG = migColorScheme.CsG(u9q);
                Drawable drawableA0B = c45761zkA0K.A0B(enumC34131dQ, A0c, iCsG);
                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                C2GG c2ggA05 = C2GF.A05(c41681s6);
                c2ggA05.A2P(iCsG);
                c2ggA05.A1Q(AbstractC50172Iv.A02(migColorScheme, 0.0f));
                c2ggA05.A2T(drawableA0B);
                c2ggA05.A2L(strA0P);
                c2ggA05.A2M(z2);
                c2ggA05.A0Z(0.0f);
                c2ggA05.A0s(i8);
                c2ggA05.A2U(ImageView.ScaleType.FIT_END);
                anonymousClass273A012.A2P(AbstractC22352AkD.A0E(c2ggA05));
                anonymousClass273A012.A1a(c89744GnA0E);
                anonymousClass273A012.A2H(r5);
                AbstractC165607oQ.A1M(anonymousClass273A012);
                c1gb = anonymousClass273A012.A00;
            }
        }
        return AbstractC22352AkD.A0S(c1gb, anonymousClass273A01);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25580Byu();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        switch (c52052Sj.A02) {
            case -1541823952:
                A07(c52052Sj.A00, c52052Sj.A01);
                return null;
            case -1340733004:
                C41681s6 c41681s6 = c52052Sj.A00;
                boolean z = ((C25508Bxk) c52052Sj.A01).A0Y;
                C57162hE c57162hE = ((C25580Byu) AbstractC165617oR.A0K(c41681s6)).A00;
                C24750yX.A0G(c57162hE, 2);
                if (!z) {
                    return C169037vG.A08(c41681s6, c57162hE);
                }
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -609894101, c57162hE);
                if (eventTrigger != null) {
                    return AbstractC22361AkM.A0m(eventTrigger);
                }
                return null;
            case 334167924:
                C41681s6 c41681s62 = c52052Sj.A00;
                C57162hE c57162hE2 = ((C25580Byu) AbstractC165617oR.A0K(c41681s62)).A00;
                C24750yX.A0G(c57162hE2, 1);
                C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s62, -1410879082, c57162hE2);
                Number number = eventTrigger2 == null ? null : (Number) eventTrigger2.A00(new Ca4(), C18N.A1Z());
                C24750yX.A0C(number);
                return Integer.valueOf(number.intValue());
            case 1182498088:
                C41681s6 c41681s63 = c52052Sj.A00;
                C4BA c4ba = c52052Sj.A01;
                CharSequence charSequence = ((AnonymousClass815) obj).A00;
                boolean z2 = ((C25508Bxk) c4ba).A0Y;
                C57162hE c57162hE3 = ((C25580Byu) AbstractC165617oR.A0K(c41681s63)).A00;
                C24750yX.A0J(charSequence, c57162hE3);
                if (!z2) {
                    C169037vG.A0D(c41681s63, c57162hE3, charSequence);
                    return null;
                }
                C52052Sj eventTrigger3 = C1GB.getEventTrigger(c41681s63, 1913336991, c57162hE3);
                if (eventTrigger3 != null) {
                    AbstractC22361AkM.A1F(eventTrigger3, charSequence);
                    return null;
                }
                return null;
            case 1207150415:
                AnonymousClass816 anonymousClass816 = (AnonymousClass816) obj;
                C41681s6 c41681s64 = c52052Sj.A00;
                C4BA c4ba2 = c52052Sj.A01;
                int i = anonymousClass816.A01;
                int i2 = anonymousClass816.A00;
                boolean z3 = ((C25508Bxk) c4ba2).A0Y;
                C57162hE c57162hE4 = ((C25580Byu) AbstractC165617oR.A0K(c41681s64)).A00;
                C24750yX.A0G(c57162hE4, 4);
                if (!z3) {
                    C169037vG.A0B(c41681s64, c57162hE4, i, i2);
                    return null;
                }
                C52052Sj eventTrigger4 = C1GB.getEventTrigger(c41681s64, 263127608, c57162hE4);
                if (eventTrigger4 != null) {
                    AnonymousClass816 anonymousClass8162 = new AnonymousClass816();
                    anonymousClass8162.A01 = i;
                    anonymousClass8162.A00 = i2;
                    AbstractC165617oR.A1N(eventTrigger4, anonymousClass8162);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0H, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0K, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0I, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0G, this, c44501xT);
        C52052Sj c52052Sj = this.A0J;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x000d  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        boolean z;
        C25580Byu c25580Byu = (C25580Byu) abstractC64162vT;
        CharSequence charSequence = this.A0R;
        if (charSequence != null) {
            z = charSequence.length() == 0;
        }
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        c25580Byu.A01 = !z;
        c25580Byu.A03 = false;
        c25580Byu.A00 = c57162hEA0Q;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0N, this.A0b, this.A0P, this.A0Q, this.A0M, Boolean.valueOf(this.A0W), Boolean.valueOf(this.A0X), Boolean.valueOf(this.A0Y), this.A0O, this.A07, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A0R, Float.valueOf(this.A00), this.A0U, Integer.valueOf(this.A04), Integer.valueOf(this.A05), Integer.valueOf(this.A06), Boolean.valueOf(this.A0Z), Boolean.valueOf(this.A0a), this.A0S, this.A0L, this.A0V, this.A0T};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
