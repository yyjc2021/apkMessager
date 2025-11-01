package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.5Tr */
/* loaded from: classes4.dex */
public final class C113415Tr extends AbstractC63432tz {
    public static final InterfaceC90634Ku A09 = AbstractC43861wL.A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnLongClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC90634Ku A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C113415Tr() {
        super("MigSectionHeader");
        this.A00 = 1;
        this.A03 = A09;
    }

    public static C113425Ts A05(C41681s6 c41681s6) {
        C113415Tr c113415Tr = new C113415Tr();
        C113425Ts c113425Ts = new C113425Ts(c113415Tr, c41681s6, 0, 0);
        c113425Ts.A03 = new String[]{"colorScheme", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c113425Ts.A02 = bitSetA1D;
        c113425Ts.A01 = c113415Tr;
        c113425Ts.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c113425Ts;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1330268919) {
            C4AQ c4aq = c89744Gn.A00.A01;
            View view = ((C208549vb) obj).A00;
            C113415Tr c113415Tr = (C113415Tr) c4aq;
            View.OnLongClickListener onLongClickListener = c113415Tr.A02;
            boolean z = c113415Tr.A08;
            C24750yX.A0G(view, 3);
            return Boolean.valueOf((onLongClickListener == null || !z) ? false : onLongClickListener.onLongClick(view));
        }
        if (i == 2036748691) {
            C4AQ c4aq2 = c89744Gn.A00.A01;
            View view2 = ((C4b5) obj).A00;
            C113415Tr c113415Tr2 = (C113415Tr) c4aq2;
            View.OnClickListener onClickListener = c113415Tr2.A01;
            boolean z2 = c113415Tr2.A08;
            C24750yX.A0G(view2, 3);
            if (onClickListener != null && z2) {
                onClickListener.onClick(view2);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25491BxT c25491BxTA2N;
        MigColorScheme migColorScheme = this.A04;
        CharSequence charSequence = this.A07;
        CharSequence charSequence2 = this.A05;
        CharSequence charSequence3 = this.A06;
        boolean z = this.A08;
        InterfaceC90634Ku interfaceC90634Ku = this.A03;
        int i = this.A00;
        AbstractC93764aE.A13(c41681s6, migColorScheme, charSequence);
        C24750yX.A0G(interfaceC90634Ku, 6);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        if (charSequence2 == null || charSequence2.length() == 0) {
            c25491BxTA2N = null;
        } else {
            BZM bzmA06 = C25491BxT.A06(c41681s6);
            bzmA06.A2R(charSequence2);
            bzmA06.A01.A05 = z;
            bzmA06.A2Q(migColorScheme);
            bzmA06.A2P(c41681s6.A0E(C113415Tr.class, "MigSectionHeader", 2036748691));
            C89744Gn c89744GnA0E = c41681s6.A0E(C113415Tr.class, "MigSectionHeader", 1330268919);
            C25491BxT c25491BxT = bzmA06.A01;
            c25491BxT.A01 = c89744GnA0E;
            c25491BxT.A03 = charSequence3;
            c25491BxTA2N = bzmA06.A2N();
            C24750yX.A0C(c25491BxTA2N);
        }
        C24750yX.A0G(fbUserSessionA09, 1);
        C154747Kl c154747Kl = new C154747Kl();
        c154747Kl.A02 = fbUserSessionA09;
        c154747Kl.A04 = migColorScheme;
        c154747Kl.A05 = charSequence;
        c154747Kl.A03 = c25491BxTA2N;
        c154747Kl.A01 = interfaceC90634Ku;
        c154747Kl.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c154747Kl;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A01, Boolean.valueOf(this.A08), this.A02, this.A04, this.A06, Integer.valueOf(this.A00), this.A03, this.A07};
    }
}
