package p000X;

import android.text.InputFilter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bxb */
/* loaded from: classes6.dex */
public final class C25499Bxb extends AbstractC63432tz {
    public static final InputFilter A09 = new InputFilter.LengthFilter(140);

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;
    public C52052Sj A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EAY A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C25499Bxb() {
        super("PollListItemTextInput");
        this.A00 = -1;
        this.A07 = false;
    }

    public static C57162hE A05(C41681s6 c41681s6) {
        String strA0O = c41681s6.A0O();
        C26192CXu c26192CXu = new C26192CXu();
        c26192CXu.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57162hE c57162hE = (C57162hE) c41681s6.A0N(c26192CXu, strA0O, 0);
        if (c57162hE != null) {
            return c57162hE;
        }
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        c41681s6.A0U(c26192CXu, c57162hEA0Q, strA0O, 0);
        return c57162hEA0Q;
    }

    public static C24045BYs A06(C41681s6 c41681s6) {
        C25499Bxb c25499Bxb = new C25499Bxb();
        C24045BYs c24045BYs = new C24045BYs(c25499Bxb, c41681s6, 0, 0);
        c24045BYs.A03 = new String[]{"colorScheme", "fbUserSession", "hint", "initialText", "listener"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c24045BYs.A02 = bitSetA1D;
        c24045BYs.A01 = c25499Bxb;
        c24045BYs.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24045BYs;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0095  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        CharSequence charSequence;
        C52052Sj eventTrigger;
        int i = c89744Gn.A01;
        if (i == -1974694341) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            boolean z2 = ((C123565ri) obj).A01;
            C25499Bxb c25499Bxb = (C25499Bxb) c4aq;
            C25530By6 c25530By6 = (C25530By6) AbstractC165617oR.A0K(c41681s6);
            EAY eay = c25499Bxb.A03;
            boolean z3 = c25499Bxb.A08;
            int i2 = c25499Bxb.A00;
            boolean z4 = c25499Bxb.A07;
            boolean z5 = c25530By6.A00;
            C24750yX.A0G(eay, 1);
            eay.C6S(i2, z2);
            if (!z4) {
                C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s6, -94520834, "PollListItemTextInput");
                if (eventTrigger2 == null || (charSequence = (CharSequence) AbstractC22361AkM.A0m(eventTrigger2)) == null) {
                    z = true;
                    if (z5 != (z2 ? false : z3 ? true : !z)) {
                        boolean z6 = !z5;
                        if (c41681s6.A02 != null) {
                            c41681s6.A0S(AbstractC22360AkL.A0S(Boolean.valueOf(z6)), "updateState:PollListItemTextInput.updateDeleteButtonVisibility");
                            return null;
                        }
                    }
                } else {
                    z = false;
                    if (charSequence.length() == 0) {
                    }
                    if (z5 != (z2 ? false : z3 ? true : !z)) {
                    }
                }
            }
        } else if (i == -1264536501) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            C25499Bxb c25499Bxb2 = (C25499Bxb) c4aq2;
            EAY eay2 = c25499Bxb2.A03;
            int i3 = c25499Bxb2.A00;
            C24750yX.A0I(c41681s62, eay2);
            if (!eay2.Bzh(i3) && (eventTrigger = C1GB.getEventTrigger(c41681s62, -1866257038, "PollListItemTextInput")) != null) {
                AbstractC22361AkM.A1F(eventTrigger, "");
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C2GG c2ggA05;
        C25530By6 c25530By6 = (C25530By6) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        String str = this.A06;
        String str2 = this.A05;
        MigColorScheme migColorScheme = this.A04;
        EAY eay = this.A03;
        boolean z = this.A08;
        int i = this.A00;
        C57162hE c57162hEA05 = A05(c41681s6);
        boolean z2 = c25530By6.A00;
        C18P.A1J(fbUserSession, str2);
        C24750yX.A0G(migColorScheme, 4);
        C45761zk c45761zkA0K = AbstractC22360AkL.A0K(eay, 5);
        C8Ya c8Ya = (C8Ya) AbstractC272018e.A05(68088);
        Object objA01 = C272118f.A01(66291);
        if (c8Ya.A01()) {
            C25486BxO c25486BxO = new C25486BxO();
            C24009BXi c24009BXi = new C24009BXi(c25486BxO, c41681s6, 0, 0);
            String[] strArr = {"colorScheme", "fbUserSession", "hint", "initialText", "listener"};
            c24009BXi.A03 = strArr;
            BitSet bitSetA1D = AbstractC93734aB.A1D(5);
            c24009BXi.A02 = bitSetA1D;
            c24009BXi.A01 = c25486BxO;
            c24009BXi.A00 = c41681s6;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c25486BxO.A01 = fbUserSession;
            bitSetA1D.set(1);
            c25486BxO.A04 = migColorScheme;
            bitSetA1D.set(0);
            c25486BxO.A05 = str2;
            bitSetA1D.set(2);
            c25486BxO.A06 = str;
            bitSetA1D.set(3);
            c25486BxO.A03 = eay;
            bitSetA1D.set(4);
            c25486BxO.A07 = z;
            c25486BxO.A00 = i;
            c24009BXi.A1m(c57162hEA05);
            AbstractC88894Cm.A04(bitSetA1D, strArr);
            C25486BxO c25486BxO2 = c24009BXi.A01;
            C52052Sj c52052SjNewEventTrigger = c25486BxO2.A02;
            if (c52052SjNewEventTrigger == null) {
                c52052SjNewEventTrigger = C1GB.newEventTrigger(c24009BXi.A00, c25486BxO2, -874695761);
            }
            c24009BXi.A01.A02 = c52052SjNewEventTrigger;
            c24009BXi.A0D();
            C25486BxO c25486BxO3 = c24009BXi.A01;
            C24750yX.A0C(c25486BxO3);
            return c25486BxO3;
        }
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A2U();
        C24047BYu c24047BYuA05 = C25474BxC.A05(c41681s6);
        c24047BYuA05.A01.A03 = fbUserSession;
        c24047BYuA05.A02.set(1);
        c24047BYuA05.A29("PollListItemTextInput");
        if (str == null) {
            str = "";
        }
        C25474BxC c25474BxC = c24047BYuA05.A01;
        c25474BxC.A0A = str;
        c25474BxC.A09 = str2;
        c25474BxC.A00 = 5;
        c25474BxC.A01 = 16385;
        c25474BxC.A0D = true;
        c25474BxC.A02 = 5;
        InputFilter inputFilter = A09;
        List listA0t = c25474BxC.A0B;
        if (listA0t == null || listA0t == C25474BxC.A0I) {
            listA0t = AnonymousClass001.A0t();
            c25474BxC.A0B = listA0t;
        }
        listA0t.add(inputFilter);
        c24047BYuA05.A01.A08 = migColorScheme;
        c24047BYuA05.A02.set(0);
        c24047BYuA05.A1b(c41681s6.A0A(C25499Bxb.class, "PollListItemTextInput"));
        C25474BxC c25474BxC2 = c24047BYuA05.A01;
        c25474BxC2.A0E = true;
        if (objA01 != null) {
            List listA0t2 = c25474BxC2.A0C;
            if (listA0t2 == null || listA0t2 == C25474BxC.A0H) {
                listA0t2 = AnonymousClass001.A0t();
                c25474BxC2.A0C = listA0t2;
            }
            listA0t2.add(objA01);
        }
        c24047BYuA05.A01.A07 = new C9x(c41681s6, eay, i, z2, z);
        c24047BYuA05.A02.set(2);
        c24047BYuA05.A11(18.0f);
        c24047BYuA05.A0K();
        anonymousClass273A0S.A2O(c24047BYuA05);
        if (z2) {
            c2ggA05 = C2GF.A05(c41681s6);
            c2ggA05.A2T(AbstractC22356AkH.A09(EnumC34131dQ.A2J, c45761zkA0K, migColorScheme));
            c2ggA05.A28("android.widget.ImageView");
            AbstractC22354AkF.A1C(c2ggA05, migColorScheme);
            c2ggA05.A0p(28.0f);
            AbstractC165617oR.A1J(c2ggA05, EnumC45451zD.A05, AnonymousClass277.LEFT);
            AbstractC22354AkF.A1H(c2ggA05, c41681s6, C25499Bxb.class, "PollListItemTextInput", -1264536501);
            c2ggA05.A17(2132030623);
            c2ggA05.A0L();
        } else {
            c2ggA05 = null;
        }
        anonymousClass273A0S.A2O(c2ggA05);
        return anonymousClass273A0S.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25530By6();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == 1301724706) {
            C41681s6 c41681s6 = c52052Sj.A00;
            C57162hE c57162hEA05 = A05(c41681s6);
            C24750yX.A0G(c41681s6, 0);
            C52052Sj eventTrigger = ((C8Ya) AbstractC272018e.A05(68088)).A01() ? C1GB.getEventTrigger(c41681s6, -874695761, c57162hEA05) : C1GB.getEventTrigger(c41681s6, -2123984858, "PollListItemTextInput");
            if (eventTrigger != null) {
                AbstractC22352AkD.A1J(eventTrigger, new Ca5());
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A02;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25530By6) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A01, this.A05, Integer.valueOf(this.A00), this.A06, Boolean.valueOf(this.A07), this.A03, Boolean.valueOf(this.A08)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
