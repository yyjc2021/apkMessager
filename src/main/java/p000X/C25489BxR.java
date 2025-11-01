package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.text.SimpleDateFormat;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BxR */
/* loaded from: classes6.dex */
public final class C25489BxR extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;
    public C89744Gn A03;
    public C89744Gn A04;
    public C52052Sj A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public BRX A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public SimpleDateFormat A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Date A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Date A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Date A0E;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0F;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;
    public static final Date A0J = AbstractC22354AkF.A0z(Calendar.getInstance());
    public static final SimpleDateFormat A0I = new SimpleDateFormat("MM/dd/yyyy", Locale.US);

    public C25489BxR() {
        super("MigDatePickerInput");
        this.A0B = A0I;
        this.A00 = 8388627;
        this.A0C = A0J;
        this.A0F = Collections.emptyList();
        this.A0G = Collections.emptyList();
    }

    public static C24056BZd A05(C41681s6 c41681s6) {
        C25489BxR c25489BxR = new C25489BxR();
        C24056BZd c24056BZd = new C24056BZd(c25489BxR, c41681s6, 0, 0);
        c24056BZd.A03 = new String[]{"colorScheme", "fbUserSession", "fragmentManager", "placeholderText", "uniqueId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24056BZd.A02 = bitSetA1D;
        c24056BZd.A01 = c25489BxR;
        c24056BZd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24056BZd;
    }

    @Override // p000X.AbstractC63432tz
    public AbstractC51872Rq A0P(C41681s6 c41681s6) {
        return AbstractC22357AkI.A0L(AbstractC51872Rq.A04, "styled_input");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C4b5 c4b5;
        C89744Gn c89744Gn4;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            View view = ((C4b5) obj).A00;
            C25489BxR c25489BxR = (C25489BxR) c4aq;
            C25579Byt c25579Byt = (C25579Byt) AbstractC165617oR.A0K(c41681s6);
            C0X0 c0x0 = c25489BxR.A01;
            String str = c25489BxR.A0A;
            MigColorScheme migColorScheme = c25489BxR.A07;
            CharSequence charSequence = c25489BxR.A09;
            Date date = c25489BxR.A0E;
            Date date2 = c25489BxR.A0D;
            long j = c25579Byt.A00;
            AbstractC22363AkO.A1U(c0x0, str, migColorScheme, charSequence);
            C24750yX.A0G(view, 8);
            C37434Hqa c37434HqaA01 = AbstractC41933Jrz.A01(c0x0, migColorScheme, new C28508Dby(c41681s6), charSequence, date, date2, j);
            c37434HqaA01.A0t(c0x0, str);
            Context contextA00 = C41681s6.A00(c41681s6);
            AbstractC41933Jrz.A02(contextA00, c37434HqaA01);
            AbstractC41933Jrz.A03(contextA00, c37434HqaA01);
            C1GB c1gb = c41681s6.A02;
            if (c1gb != null && (c89744Gn2 = ((C25489BxR) c1gb).A03) != null) {
                C4b5 c4b52 = new C4b5();
                c4b52.A00 = view;
                c4b5 = c4b52;
                c89744Gn3 = c89744Gn2;
                c89744Gn3.A00(c4b5);
            }
        } else {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 1551254504) {
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                Date date3 = ((C27031Cnh) obj).A00;
                C25579Byt c25579Byt2 = (C25579Byt) AbstractC165617oR.A0K(c41681s62);
                SimpleDateFormat simpleDateFormat = ((C25489BxR) c4aq2).A0B;
                C57162hE c57162hE = c25579Byt2.A01;
                C18Q.A0W(simpleDateFormat, c57162hE, date3);
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC22359AkK.A0M(), "updateState:MigDatePickerInput.turnOnHasDateTextState");
                }
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                C25508Bxk.A0A(c41681s62, c57162hE, simpleDateFormat.format(date3));
                C1GB c1gb2 = c41681s62.A02;
                if (c1gb2 != null && (c89744Gn4 = ((C25489BxR) c1gb2).A04) != null) {
                    C27031Cnh c27031Cnh = new C27031Cnh();
                    c27031Cnh.A00 = date3;
                    c4b5 = c27031Cnh;
                    c89744Gn3 = c89744Gn4;
                    c89744Gn3.A00(c4b5);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z;
        BYH byhA05;
        C25579Byt c25579Byt = (C25579Byt) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A02;
        MigColorScheme migColorScheme = this.A07;
        String str = this.A0A;
        C0X0 c0x0 = this.A01;
        CharSequence charSequence = this.A09;
        Date date = this.A0C;
        boolean z2 = this.A0H;
        SimpleDateFormat simpleDateFormat = this.A0B;
        int i = this.A00;
        CharSequence charSequence2 = this.A08;
        BRX brx = this.A06;
        List list = this.A0F;
        List list2 = this.A0G;
        Date date2 = c25579Byt.A02;
        C57162hE c57162hE = c25579Byt.A01;
        boolean zA1W = AbstractC93744aC.A1W(fbUserSession);
        AbstractC22363AkO.A1V(migColorScheme, str, c0x0, charSequence, date);
        AbstractC165617oR.A1X(simpleDateFormat, 8, date2);
        C24750yX.A0G(c57162hE, 16);
        AbstractC165627oS.A0N().A06(new RunnableC28830DhT(c0x0, c41681s6, str));
        C26u c26uA01 = C26D.A01(c41681s6, null, zA1W ? 1 : 0);
        if (brx != null) {
            z = brx.A01;
        }
        String str2 = z2 ? simpleDateFormat.format(date2) : "";
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1Q(AbstractC22357AkI.A0D(C41681s6.A00(c41681s6), 8.0f, migColorScheme.B7V()));
        anonymousClass273A01.A0P();
        anonymousClass273A01.A2U();
        C24060BZh c24060BZhA05 = C25508Bxk.A05(c41681s6);
        c24060BZhA05.A2Q(fbUserSession);
        c24060BZhA05.A1m(c57162hE);
        c24060BZhA05.A2C("styled_input");
        c24060BZhA05.A0K();
        c24060BZhA05.A2R(migColorScheme);
        C25508Bxk c25508Bxk = c24060BZhA05.A01;
        c25508Bxk.A0Y = true;
        c25508Bxk.A0R = str2;
        c25508Bxk.A0X = zA1W;
        c25508Bxk.A0S = charSequence;
        c25508Bxk.A01 = i;
        c24060BZhA05.A2S(list);
        c24060BZhA05.A2T(list2);
        c24060BZhA05.A01.A09 = c41681s6.A0B(C25489BxR.class, "MigDatePickerInput");
        anonymousClass273A01.A2O(c24060BZhA05);
        if (z) {
            byhA05 = C25375Bvb.A05(c41681s6);
            C25375Bvb c25375Bvb = byhA05.A01;
            c25375Bvb.A00 = fbUserSession;
            BitSet bitSet = byhA05.A02;
            bitSet.set(1);
            c25375Bvb.A01 = migColorScheme;
            bitSet.set(zA1W ? 1 : 0);
        } else {
            byhA05 = null;
        }
        anonymousClass273A01.A2O(byhA05);
        AbstractC165607oQ.A1N(anonymousClass273A01, c41681s6, C25489BxR.class, "MigDatePickerInput");
        AbstractC165607oQ.A1K(c26uA01, anonymousClass273A01);
        BZX bzxA05 = C25455Bwt.A05(c41681s6);
        bzxA05.A2O(fbUserSession);
        bzxA05.A2P(migColorScheme);
        bzxA05.A2S(AnonymousClass001.A1S(brx));
        bzxA05.A2R(charSequence2);
        bzxA05.A2Q(brx != null ? brx.A00 : null);
        c26uA01.A2O(bzxA05);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25579Byt();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == 512529611) {
            C41681s6 c41681s6 = c52052Sj.A00;
            Date date = ((C27032Cni) obj).A00;
            C57162hE c57162hE = ((C25579Byt) AbstractC165617oR.A0K(c41681s6)).A01;
            C24750yX.A0G(date, 1);
            C25508Bxk.A0A(c41681s6, c57162hE, A0I.format(date));
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A05;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0026  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25579Byt c25579Byt = (C25579Byt) abstractC64162vT;
        Date date = this.A0C;
        boolean z = this.A0H;
        Date date2 = this.A0E;
        Date date3 = this.A0D;
        C24750yX.A0G(date, 5);
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        if ((date2 != null || date3 != null) && !D13.A00(date, date2, date3)) {
            if (date2 != null) {
                date = (date3 == null || !D13.A01(date, date2, date3)) ? date2 : date3;
            } else if (date3 != null) {
            }
        }
        long jA00 = AbstractC41933Jrz.A00(date);
        Boolean boolValueOf = Boolean.valueOf(z);
        c25579Byt.A00 = jA00;
        c25579Byt.A01 = c57162hEA0Q;
        c25579Byt.A02 = date;
        c25579Byt.A03 = boolValueOf.booleanValue();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A07, this.A0B, Boolean.valueOf(this.A0H), this.A06, this.A02, this.A01, Integer.valueOf(this.A00), this.A08, this.A0C, this.A0F, this.A0D, this.A0E, this.A09, this.A0G, this.A0A};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
