package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class ITC extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC44610KzU A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0I;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0K;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0L;

    public ITC() {
        super("MessengerSearchBar");
        this.A03 = 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        switch (c89744Gn.A01) {
            case -1786875001:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                InterfaceC44610KzU interfaceC44610KzU = ((ITC) c4aq).A0A;
                C24750yX.A0G(c41681s6, 0);
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC165627oS.A0W("", 0), ECE.A00(725));
                }
                if (interfaceC44610KzU != null) {
                    interfaceC44610KzU.CZJ("");
                    return null;
                }
                return null;
            case -1124185393:
                InterfaceC44610KzU interfaceC44610KzU2 = ((ITC) c89744Gn.A00.A01).A0A;
                if (interfaceC44610KzU2 != null) {
                    interfaceC44610KzU2.Bqn();
                    return null;
                }
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -428024484:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                long jA07 = AnonymousClass001.A07(c89744Gn.A03[0]);
                InterfaceC44610KzU interfaceC44610KzU3 = ((ITC) c4aq2).A0A;
                if (interfaceC44610KzU3 != null) {
                    interfaceC44610KzU3.C7W(jA07);
                    return null;
                }
                return null;
            case 889739292:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                Object[] objArr = c89744Gn.A03;
                String str = (String) objArr[0];
                EnumC28021Bz enumC28021Bz = (EnumC28021Bz) objArr[1];
                long jA072 = AnonymousClass001.A07(objArr[2]);
                InterfaceC44610KzU interfaceC44610KzU4 = ((ITC) c4aq3).A0A;
                C24750yX.A0G(enumC28021Bz, 3);
                if (interfaceC44610KzU4 != null) {
                    interfaceC44610KzU4.C7U(enumC28021Bz, str, jA072);
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        EnumC28021Bz enumC28021Bz;
        C38723IWm c38723IWm = (C38723IWm) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A09;
        MigColorScheme migColorScheme = this.A0B;
        boolean z = this.A0I;
        int i = this.A02;
        Drawable drawable = this.A06;
        Drawable drawable2 = this.A07;
        Integer num = this.A0C;
        String str = this.A0D;
        int i2 = this.A01;
        int i3 = this.A03;
        boolean z2 = this.A0H;
        InterfaceC44610KzU interfaceC44610KzU = this.A0A;
        boolean z3 = this.A0J;
        boolean z4 = this.A0K;
        Drawable drawable3 = this.A08;
        int i4 = this.A04;
        boolean z5 = this.A0F;
        boolean z6 = this.A0G;
        int i5 = this.A05;
        float f = this.A00;
        boolean z7 = this.A0L;
        String str2 = c38723IWm.A02;
        InterfaceC44411KwF interfaceC44411KwF = c38723IWm.A01;
        View.OnFocusChangeListener onFocusChangeListener = c38723IWm.A00;
        C24750yX.A0H(fbUserSession, 1, migColorScheme);
        AbstractC93754aD.A1M(drawable, drawable2);
        AbstractC165617oR.A1X(str, 8, drawable3);
        C24750yX.A0G(str2, 22);
        C24750yX.A0G(interfaceC44411KwF, 23);
        C24750yX.A0G(onFocusChangeListener, 24);
        int length = str2.length();
        int i6 = length - 1;
        int i7 = 0;
        boolean z8 = false;
        while (i7 <= i6) {
            int i8 = i6;
            if (!z8) {
                i8 = i7;
            }
            boolean zA1K = AbstractC93764aE.A1K(str2, i8);
            if (z8) {
                if (!zA1K) {
                    break;
                }
                i6--;
            } else if (zA1K) {
                i7++;
            } else {
                z8 = true;
            }
        }
        String strA0o = AbstractC93754aD.A0o(i6, i7, str2);
        IS8 is8 = new IS8();
        IHZ ihz = new IHZ(is8, c41681s6, 0, 0);
        ihz.A03 = new String[]{"backIcon", "clearIcon", "colorScheme", "fbUserSession", "hintText", "hintTextColor", "iconColor", "metaAiSend", "onFocusChangeListener", "onQueryTextListener", "query", "showBackButton"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(12);
        ihz.A02 = bitSetA1D;
        ihz.A01 = is8;
        ihz.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        is8.A0B = fbUserSession;
        bitSetA1D.set(3);
        is8.A0P = z;
        bitSetA1D.set(11);
        is8.A0Q = z3;
        is8.A0O = z2;
        is8.A0R = z4;
        is8.A0S = length == 0 && z7;
        is8.A0H = migColorScheme;
        bitSetA1D.set(2);
        is8.A02 = i;
        bitSetA1D.set(6);
        is8.A05 = drawable;
        bitSetA1D.set(0);
        is8.A07 = drawable3;
        bitSetA1D.set(7);
        is8.A0J = Integer.valueOf(i4);
        is8.A0N = z6;
        is8.A04 = i5;
        is8.A00 = f;
        is8.A06 = drawable2;
        bitSetA1D.set(1);
        is8.A0I = num;
        is8.A0K = str;
        bitSetA1D.set(4);
        is8.A01 = i2;
        bitSetA1D.set(5);
        is8.A0L = str2;
        bitSetA1D.set(10);
        is8.A0A = interfaceC44411KwF;
        bitSetA1D.set(9);
        is8.A08 = onFocusChangeListener;
        bitSetA1D.set(8);
        is8.A09 = new C42277K1i(0, fbUserSession, c41681s6, interfaceC44610KzU);
        ihz.A01.A0C = c41681s6.A0E(ITC.class, "MessengerSearchBar", -1124185393);
        ihz.A01.A0D = c41681s6.A0E(ITC.class, "MessengerSearchBar", -1786875001);
        int length2 = strA0o.length();
        EnumC28021Bz enumC28021Bz2 = length2 == 0 ? EnumC28021Bz.A27 : EnumC28021Bz.A2C;
        String str3 = null;
        Long lValueOf = Long.valueOf(length2);
        ihz.A01.A0F = c41681s6.A0G(ITC.class, "MessengerSearchBar", new Object[]{null, enumC28021Bz2, lValueOf}, 889739292);
        if (length2 == 0) {
            enumC28021Bz = EnumC28021Bz.A26;
        } else {
            str3 = strA0o;
            enumC28021Bz = EnumC28021Bz.A2B;
        }
        ihz.A01.A0E = c41681s6.A0G(ITC.class, "MessengerSearchBar", new Object[]{str3, enumC28021Bz, lValueOf}, 889739292);
        C89744Gn c89744GnA0G = c41681s6.A0G(ITC.class, "MessengerSearchBar", new Object[]{lValueOf}, -428024484);
        IS8 is82 = ihz.A01;
        is82.A0G = c89744GnA0G;
        is82.A03 = i3;
        is82.A0M = z5;
        AbstractC88894Cm.A05(ihz.A02, ihz.A03, 12);
        ihz.A0D();
        IS8 is83 = ihz.A01;
        C24750yX.A0C(is83);
        return is83;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38723IWm();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38723IWm c38723IWm = (C38723IWm) abstractC64162vT;
        String str = this.A0E;
        InterfaceC44610KzU interfaceC44610KzU = this.A0A;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(str, 4);
        C34541GbE c34541GbE = new C34541GbE(c41681s6, interfaceC44610KzU, 4);
        HV2 hv2 = new HV2(interfaceC44610KzU, 4);
        c38723IWm.A02 = str;
        c38723IWm.A01 = c34541GbE;
        c38723IWm.A00 = hv2;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A07, this.A0C, this.A0B, Boolean.valueOf(this.A0F), Boolean.valueOf(this.A0G), this.A09, this.A0D, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A0E, this.A0A, this.A08, Integer.valueOf(this.A04), Integer.valueOf(this.A05), Float.valueOf(this.A00), Boolean.valueOf(this.A0H), Boolean.valueOf(this.A0I), Boolean.valueOf(this.A0J), Boolean.valueOf(this.A0K), Boolean.valueOf(this.A0L)};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
