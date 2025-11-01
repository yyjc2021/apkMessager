package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.8aA */
/* loaded from: classes5.dex */
public final class C178428aA extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC187048r6 A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C178458aD A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44461Kx3 A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44335Kuv A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C178428aA() {
        super("TextComponent");
        this.A00 = 2132344837;
    }

    public static C178438aB A05(C41681s6 c41681s6) {
        return new C178438aB(c41681s6, new C178428aA());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A03;
        C178458aD c178458aD = this.A05;
        InterfaceC187048r6 interfaceC187048r6 = this.A04;
        CharSequence charSequence = this.A09;
        int iB2J = this.A01;
        boolean z = this.A0B;
        InterfaceC44461Kx3 interfaceC44461Kx3 = this.A06;
        InterfaceC44335Kuv interfaceC44335Kuv = this.A07;
        int i = this.A02;
        int i2 = this.A00;
        boolean z2 = this.A0A;
        CharSequence charSequence2 = this.A08;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c178458aD, 2);
        C24750yX.A0G(interfaceC187048r6, 3);
        C24750yX.A0G(charSequence, 4);
        C271918d c271918d = new C271918d(68314);
        if (charSequence.length() <= 0) {
            charSequence = "";
        }
        SpannableString spannableString = new SpannableString(charSequence);
        boolean z3 = c178458aD.A0J;
        if (z3 || c178458aD.A0F || c178458aD.A04 || c178458aD.A08) {
            spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
        }
        if (iB2J == 0) {
            C135306Wa c135306Wa = (C135306Wa) c271918d.get();
            if (z2) {
                iB2J = c135306Wa.A02(interfaceC187048r6).BCT();
            } else {
                iB2J = interfaceC187048r6.B2J(c178458aD.A0B ? C0RG.A00 : C0RG.A01, AbstractC179558cF.A00(c178458aD.A0I, false, z3, c178458aD.A07, c178458aD.A0F, c178458aD.A06));
            }
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2s(true);
        c2heA05.A2l(C29W.A08);
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A01;
        C2H9 c2h9 = c2heA05.A01;
        c2h9.A0E = interfaceC90634Ku;
        c2heA05.A2t(false);
        c2h9.A0X = false;
        c2h9.A0W = true;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        c2h9.A0A = C0CS.A00(context, 20.0f);
        c2heA05.A2q(spannableString);
        c2heA05.A2n(new C2O6(iB2J, iB2J));
        boolean z4 = c178458aD.A0I;
        boolean z5 = c178458aD.A07;
        boolean z6 = c178458aD.A0F;
        boolean z7 = c178458aD.A0A;
        Integer numA00 = AbstractC179558cF.A00(z4, z2, z3, z5, z6, z7);
        c2heA05.A2o(numA00 == C0RG.A01 ? C29T.A04 : (numA00 == C0RG.A0C || numA00 == C0RG.A0Y) ? C29T.A02 : C29T.A09);
        c2heA05.A2p(interfaceC187048r6.B0P());
        c2h9.A0J = new C2O6(iB2J, iB2J);
        c2heA05.A1o(C28u.CENTER);
        c2h9.A0O = interfaceC44461Kx3;
        c2h9.A0P = interfaceC44335Kuv;
        c2heA05.A2L(null);
        int i3 = c178458aD.A00;
        if (i3 > 0) {
            c2heA05.A2g(i3);
            c2heA05.A2R();
            if (charSequence2 != null) {
                c2h9.A0Q = charSequence2;
            }
        }
        if (z) {
            c2heA05.A0E();
        }
        if (!c178458aD.A0D || z7) {
            c2heA05.A21(AnonymousClass277.HORIZONTAL, C01882._name_removed__res_0x7f19001b);
            c2heA05.A21(AnonymousClass277.TOP, C01882._name_removed__res_0x7f190058);
            c2heA05.A21(AnonymousClass277.BOTTOM, i2);
        }
        if (i != 0) {
            c2heA05.A2g(i);
            c2heA05.A2i(TextUtils.TruncateAt.END);
        }
        if (!c178458aD.A0H) {
            return c2heA05.A2N();
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C195049Ib c195049IbA05 = C9PU.A05(c41681s6);
        c195049IbA05.A1r(AnonymousClass277.VERTICAL);
        c195049IbA05.A00.A00 = ((AbstractC88894Cm) c195049IbA05).A02.A01(2.0f);
        BitSet bitSet = c195049IbA05.A02;
        bitSet.set(0);
        Integer numValueOf = Integer.valueOf(iB2J);
        C9PU c9pu = c195049IbA05.A00;
        c9pu.A02 = numValueOf;
        c9pu.A03 = 1;
        c9pu.A01 = 1;
        AbstractC88894Cm.A05(bitSet, c195049IbA05.A03, 1);
        c195049IbA05.A0D();
        C9PU c9pu2 = c195049IbA05.A00;
        C24750yX.A0C(c9pu2);
        anonymousClass273A01.A2P(c9pu2);
        anonymousClass273A01.A2P(c2heA05.A2N());
        anonymousClass273A01.A1r(AnonymousClass277.LEFT);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A08, Boolean.valueOf(this.A0A), this.A03, Integer.valueOf(this.A01), Boolean.valueOf(this.A0B), this.A05, Integer.valueOf(this.A02), this.A06, this.A09, null, this.A04, this.A07};
    }
}
