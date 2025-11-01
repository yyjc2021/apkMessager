package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bww */
/* loaded from: classes6.dex */
public final class C25458Bww extends AbstractC63432tz {
    public static final EnumC112645Ps A0B = EnumC112645Ps.A03;
    public static final EnumC94054aj A0C = EnumC94054aj.A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC112645Ps A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C25458Bww() {
        super("MigFilledLargeSecondaryButton");
        this.A05 = A0B;
        this.A0A = true;
        this.A01 = 28;
        this.A06 = A0C;
    }

    public static C24068BZp A05(C41681s6 c41681s6) {
        C25458Bww c25458Bww = new C25458Bww();
        C24068BZp c24068BZp = new C24068BZp(c25458Bww, c41681s6, 0, 0);
        c24068BZp.A03 = new String[]{"colorScheme", "fbUserSession", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24068BZp.A02 = bitSetA1D;
        c24068BZp.A01 = c25458Bww;
        c24068BZp.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24068BZp;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A04;
        CharSequence charSequence = this.A09;
        MigColorScheme migColorScheme = this.A07;
        Drawable drawable = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        EnumC112645Ps enumC112645Ps = this.A05;
        EnumC94054aj enumC94054aj = this.A06;
        boolean z = this.A0A;
        CharSequence charSequence2 = this.A08;
        View.OnClickListener onClickListener = this.A03;
        C24750yX.A0I(c41681s6, fbUserSession);
        AbstractC165637oT.A1O(enumC112645Ps, enumC94054aj);
        C22830AsO c22830AsOA06 = C22830AsO.A06(c41681s6);
        if (charSequence2 == null || charSequence2.length() == 0) {
            charSequence2 = charSequence;
        }
        c22830AsOA06.A2L(charSequence2);
        c22830AsOA06.A2P(fbUserSession);
        C24750yX.A0F(charSequence);
        c22830AsOA06.A2U(charSequence);
        c22830AsOA06.A2Q(EnumC44601xd.A09);
        c22830AsOA06.A2R(enumC112645Ps == EnumC112645Ps.A03 ? C29V.A09 : C29V.A06);
        C22831AsP c22831AsP = c22830AsOA06.A01;
        c22831AsP.A02 = drawable;
        c22831AsP.A01 = i;
        c22831AsP.A00 = i2;
        c22831AsP.A0A = EnumC45781zm.A0G;
        c22831AsP.A0C = enumC94054aj;
        c22830AsOA06.A2M(z);
        C24750yX.A0F(migColorScheme);
        c22830AsOA06.A2S(migColorScheme);
        c22831AsP.A0B = EnumC22771ArO.A02;
        c22831AsP.A03 = onClickListener;
        return c22830AsOA06.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A07, this.A08, Boolean.valueOf(this.A0A), this.A04, this.A02, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A03, this.A06, null, this.A09};
    }
}
