package p000X;

import android.text.InputFilter;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25486BxO extends AbstractC63432tz {
    public static final InputFilter A08 = new InputFilter.LengthFilter(140);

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

    public C25486BxO() {
        super("PollListItemMultiLineTextInput");
    }

    public static C57162hE A05(C41681s6 c41681s6) {
        String strA0O = c41681s6.A0O();
        C26191CXt c26191CXt = new C26191CXt();
        c26191CXt.A00 = strA0O;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C57162hE c57162hE = (C57162hE) c41681s6.A0N(c26191CXt, strA0O, 0);
        if (c57162hE != null) {
            return c57162hE;
        }
        C57162hE c57162hEA0Q = AbstractC22352AkD.A0Q();
        c41681s6.A0U(c26191CXt, c57162hEA0Q, strA0O, 0);
        return c57162hEA0Q;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        CharSequence charSequence;
        switch (c89744Gn.A01) {
            case -1974694341:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C57162hE c57162hE = (C57162hE) c89744Gn.A03[0];
                boolean z2 = ((C123565ri) obj).A01;
                C25486BxO c25486BxO = (C25486BxO) c4aq;
                C25529By5 c25529By5 = (C25529By5) AbstractC165617oR.A0K(c41681s6);
                EAY eay = c25486BxO.A03;
                boolean z3 = c25486BxO.A07;
                int i = c25486BxO.A00;
                boolean z4 = c25529By5.A00;
                C18P.A1I(c57162hE, eay);
                eay.C6S(i, z2);
                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -727841488, c57162hE);
                if (eventTrigger == null || (charSequence = (CharSequence) AbstractC22361AkM.A0m(eventTrigger)) == null) {
                    z = true;
                    if (z4 != (z2 ? false : z3 ? true : !z)) {
                        boolean z5 = !z4;
                        if (c41681s6.A02 != null) {
                            c41681s6.A0S(AbstractC22361AkM.A0H(0, z5), "updateState:PollListItemMultiLineTextInput.updateDeleteButtonVisibility");
                            return null;
                        }
                    }
                } else {
                    z = false;
                    if (charSequence.length() == 0) {
                    }
                    if (z4 != (z2 ? false : z3 ? true : !z)) {
                    }
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -468765257:
                C25486BxO c25486BxO2 = (C25486BxO) c89744Gn.A00.A01;
                EAY eay2 = c25486BxO2.A03;
                int i2 = c25486BxO2.A00;
                C24750yX.A0G(eay2, 1);
                eay2.Bzh(i2);
                return null;
            case 378110312:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq2 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
                String str = ((C27484Cvt) obj).A01;
                C25486BxO c25486BxO3 = (C25486BxO) c4aq2;
                EAY eay3 = c25486BxO3.A03;
                int i3 = c25486BxO3.A00;
                boolean z6 = c25486BxO3.A07;
                C24750yX.A0H(c41681s62, 0, eay3);
                C24750yX.A0G(str, 6);
                if (zA1b != (z6 ? true : !AnonymousClass001.A1O(str.length()))) {
                    boolean z7 = !zA1b;
                    if (c41681s62.A02 != null) {
                        c41681s62.A0S(AbstractC22361AkM.A0H(0, z7), "updateState:PollListItemMultiLineTextInput.updateDeleteButtonVisibility");
                    }
                }
                eay3.CZF(i3, str);
                return null;
            case 378376578:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                int i4 = ((JRT) obj).A00;
                EAY eay4 = ((C25486BxO) c4aq3).A03;
                C24750yX.A0G(eay4, 1);
                if (i4 == 5) {
                    eay4.C92();
                }
                return false;
            case 1480427007:
                C80A c80a = (C80A) obj;
                InputConnection inputConnection = c80a.A01;
                EditorInfo editorInfo = c80a.A00;
                C18P.A1I(inputConnection, editorInfo);
                editorInfo.imeOptions &= -1073741825;
                return inputConnection;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25529By5 c25529By5 = (C25529By5) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A01;
        String str = this.A06;
        String str2 = this.A05;
        MigColorScheme migColorScheme = this.A04;
        C57162hE c57162hEA05 = A05(c41681s6);
        boolean z = c25529By5.A00;
        AbstractC93764aE.A0k(1, fbUserSession, str2, migColorScheme);
        AbstractC152337Aq abstractC152337Aq = (AbstractC152337Aq) C272118f.A01(66291);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s6);
        c24073BZuA06.A1m(c57162hEA05);
        c24073BZuA06.A2X(migColorScheme);
        if (str == null) {
            str = "";
        }
        c24073BZuA06.A2Y(str);
        c24073BZuA06.A2Z(str2);
        C25502Bxe c25502Bxe = c24073BZuA06.A01;
        c25502Bxe.A01 = 5;
        c25502Bxe.A02 = 16385;
        c24073BZuA06.A2R(1);
        c24073BZuA06.A2Q(5);
        c24073BZuA06.A2S(A08);
        c24073BZuA06.A1b(c41681s6.A0G(C25486BxO.class, "PollListItemMultiLineTextInput", new Object[]{c57162hEA05}, -1974694341));
        c24073BZuA06.A2T(abstractC152337Aq);
        c24073BZuA06.A2V(c41681s6.A0G(C25486BxO.class, "PollListItemMultiLineTextInput", AbstractC93744aC.A1a(z), 378110312));
        c24073BZuA06.A01.A09 = c41681s6.A0E(C25486BxO.class, "PollListItemMultiLineTextInput", 378376578);
        c24073BZuA06.A01.A0A = c41681s6.A0E(C25486BxO.class, "PollListItemMultiLineTextInput", 1480427007);
        AbstractC165617oR.A1C(c24073BZuA06, EnumC45451zD.A09);
        c24073BZuA06.A0K();
        if (z) {
            c24073BZuA06.A2W(EnumC25925CJx.A02);
            c24073BZuA06.A01.A07 = c41681s6.A0E(C25486BxO.class, "PollListItemMultiLineTextInput", -468765257);
        }
        C25502Bxe c25502BxeA2N = c24073BZuA06.A2N();
        C24750yX.A0C(c25502BxeA2N);
        return c25502BxeA2N;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25529By5();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        if (c52052Sj.A02 == -874695761) {
            C41681s6 c41681s6 = c52052Sj.A00;
            C57162hE c57162hEA05 = A05(c41681s6);
            C24750yX.A0G(c41681s6, 0);
            C25502Bxe.A06(c41681s6, c57162hEA05);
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
        ((C25529By5) abstractC64162vT).A00 = false;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A01, this.A05, Integer.valueOf(this.A00), this.A06, C18N.A0g(), this.A03, Boolean.valueOf(this.A07)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
