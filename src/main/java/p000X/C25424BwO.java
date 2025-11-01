package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.BwO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25424BwO extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MFO A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EAL A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C25424BwO() {
        super("MigQuickPromotionBanner");
    }

    public static BYM A05(C41681s6 c41681s6) {
        C25424BwO c25424BwO = new C25424BwO();
        BYM bym = new BYM(c25424BwO, c41681s6, 0, 0);
        bym.A03 = AbstractC22356AkH.A1a();
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        bym.A02 = bitSetA1D;
        bym.A01 = c25424BwO;
        bym.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bym;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        CharSequence charSequence = this.A07;
        C1GB c1gb = this.A01;
        CharSequence charSequence2 = this.A0A;
        InterfaceC78183kB interfaceC78183kB = this.A05;
        CharSequence charSequence3 = this.A06;
        CharSequence charSequence4 = this.A08;
        CharSequence charSequence5 = this.A09;
        boolean z = this.A0B;
        boolean z2 = this.A0C;
        EAL eal = this.A03;
        MFO mfo = this.A02;
        Preconditions.checkNotNull(migColorScheme);
        boolean zIsEmpty = TextUtils.isEmpty(charSequence4);
        boolean zIsEmpty2 = TextUtils.isEmpty(charSequence5);
        if (mfo == null) {
            mfo = MFO.PRIMARY;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (!zIsEmpty2) {
            Preconditions.checkNotNull(charSequence5);
            arrayListA0t.add(new C27294Cs9(DFH.A01(eal, 160), MFO.SECONDARY, charSequence5));
        }
        if (!zIsEmpty) {
            Preconditions.checkNotNull(charSequence4);
            arrayListA0t.add(new C27294Cs9(DFH.A01(eal, 161), mfo, charSequence4));
        }
        BZQ bzqA06 = C25494BxW.A06(c41681s6);
        bzqA06.A2P(fbUserSession);
        bzqA06.A2Q(migColorScheme);
        C25494BxW c25494BxW = bzqA06.A01;
        c25494BxW.A07 = charSequence;
        c25494BxW.A02 = AbstractC165627oS.A0U(c1gb);
        C25494BxW c25494BxW2 = bzqA06.A01;
        c25494BxW2.A08 = charSequence2;
        c25494BxW2.A05 = interfaceC78183kB;
        c25494BxW2.A06 = charSequence3;
        bzqA06.A2R(arrayListA0t);
        C25494BxW c25494BxW3 = bzqA06.A01;
        c25494BxW3.A0A = z;
        c25494BxW3.A0B = z2;
        c25494BxW3.A03 = new DSO(eal);
        return bzqA06.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A06, Boolean.valueOf(this.A0B), this.A00, this.A01, 0, this.A07, Boolean.valueOf(this.A0C), this.A03, this.A08, this.A02, this.A09, false, this.A05, this.A0A, false};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25424BwO c25424BwO = (C25424BwO) super.makeShallowCopy();
        c25424BwO.A01 = AbstractC93754aD.A0R(c25424BwO.A01);
        return c25424BwO;
    }
}
