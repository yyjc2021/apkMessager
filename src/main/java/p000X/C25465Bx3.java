package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bx3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25465Bx3 extends AbstractC63432tz {
    public static final EnumC34121dP A09 = EnumC34121dP.A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30118E9e A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34121dP A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C25465Bx3() {
        super("OmnipickerHeader");
        this.A03 = A09;
        this.A08 = true;
    }

    public static C24044BYr A05(C41681s6 c41681s6) {
        C25465Bx3 c25465Bx3 = new C25465Bx3();
        C24044BYr c24044BYr = new C24044BYr(c25465Bx3, c41681s6, 0, 0);
        c24044BYr.A03 = new String[]{"buttonText", "colorScheme", "fbUserSession", "isButtonEnabled", "listener", "titleText"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c24044BYr.A02 = bitSetA1D;
        c24044BYr.A01 = c25465Bx3;
        c24044BYr.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24044BYr;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 1280007661) {
            InterfaceC30118E9e interfaceC30118E9e = ((C25465Bx3) c89744Gn.A00.A01).A01;
            C24750yX.A0G(interfaceC30118E9e, 1);
            interfaceC30118E9e.CGo();
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C93954aZ c93954aZ;
        FbUserSession fbUserSession = this.A00;
        CharSequence charSequence = this.A05;
        CharSequence charSequence2 = this.A04;
        boolean z = this.A07;
        InterfaceC30118E9e interfaceC30118E9e = this.A01;
        MigColorScheme migColorScheme = this.A02;
        EnumC34121dP enumC34121dP = this.A03;
        String str = this.A06;
        boolean z2 = this.A08;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, charSequence, charSequence2);
        AbstractC165617oR.A1U(migColorScheme, 6, enumC34121dP);
        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, false);
        c93934aXA0X.A2X(charSequence);
        c93934aXA0X.A01.A09 = null;
        C28260DSg.A01(c93934aXA0X, interfaceC30118E9e, 12);
        if (z2) {
            int i = AbstractC93944aY.A00;
            LightColorScheme.A00();
            DSI dsiA01 = DSI.A01(interfaceC30118E9e, 76);
            if (str == null) {
                str = "";
            }
            c93954aZ = new C93954aZ(null, dsiA01, migColorScheme, charSequence2, null, charSequence2, str, z);
        } else {
            c93954aZ = null;
        }
        c93934aXA0X.A2W(c93954aZ);
        c93934aXA0X.A2U(enumC34121dP);
        c93934aXA0X.A2T(migColorScheme);
        return c93934aXA0X.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, this.A06, this.A00, Boolean.valueOf(this.A07), this.A01, this.A03, Boolean.valueOf(this.A08), null, this.A05};
    }
}
