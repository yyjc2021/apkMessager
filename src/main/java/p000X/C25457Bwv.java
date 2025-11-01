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
/* renamed from: X.Bwv */
/* loaded from: classes6.dex */
public final class C25457Bwv extends AbstractC63432tz {
    public static final EnumC112645Ps A0A = EnumC112645Ps.A03;
    public static final EnumC94054aj A0B = EnumC94054aj.A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC112645Ps A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C25457Bwv() {
        super("MigFilledPrimaryButton");
        this.A04 = A0A;
        this.A09 = true;
        this.A00 = Integer.MIN_VALUE;
        this.A05 = A0B;
    }

    public static C24067BZo A05(C41681s6 c41681s6) {
        C25457Bwv c25457Bwv = new C25457Bwv();
        C24067BZo c24067BZo = new C24067BZo(c25457Bwv, c41681s6, 0, 0);
        c24067BZo.A03 = new String[]{"colorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(2);
        c24067BZo.A02 = bitSetA1D;
        c24067BZo.A01 = c25457Bwv;
        c24067BZo.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24067BZo;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A08;
        MigColorScheme migColorScheme = this.A06;
        boolean z = this.A09;
        int i = this.A00;
        EnumC112645Ps enumC112645Ps = this.A04;
        EnumC94054aj enumC94054aj = this.A05;
        EnumC34131dQ enumC34131dQ = this.A02;
        U9Q u9q = this.A03;
        CharSequence charSequence2 = this.A07;
        View.OnClickListener onClickListener = this.A01;
        C24750yX.A0H(c41681s6, 0, migColorScheme);
        AbstractC93754aD.A1M(enumC112645Ps, enumC94054aj);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        BZB bzbA05 = C25459Bwx.A05(c41681s6);
        bzbA05.A01.A03 = fbUserSessionA09;
        bzbA05.A02.set(1);
        if (charSequence2 == null || charSequence2.length() == 0) {
            charSequence2 = charSequence;
        }
        bzbA05.A2L(charSequence2);
        C25459Bwx c25459Bwx = bzbA05.A01;
        c25459Bwx.A0B = charSequence;
        BitSet bitSet = bzbA05.A02;
        bitSet.set(4);
        c25459Bwx.A07 = enumC112645Ps == EnumC112645Ps.A03 ? EnumC44601xd.A06 : EnumC44601xd.A02;
        bitSet.set(2);
        c25459Bwx.A08 = C29V.A0G;
        bitSet.set(3);
        c25459Bwx.A0A = migColorScheme;
        bitSet.set(0);
        bzbA05.A2M(z);
        bzbA05.A01.A09 = enumC94054aj;
        Drawable drawableA09 = enumC34131dQ != null ? AbstractC22356AkH.A09(enumC34131dQ, AbstractC93754aD.A0O(), migColorScheme) : null;
        C25459Bwx c25459Bwx2 = bzbA05.A01;
        c25459Bwx2.A01 = drawableA09;
        c25459Bwx2.A00 = i;
        c25459Bwx2.A06 = u9q;
        c25459Bwx2.A02 = onClickListener;
        C25459Bwx c25459BwxA2N = bzbA05.A2N();
        C24750yX.A0C(c25459BwxA2N);
        return c25459BwxA2N;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A01, this.A06, this.A07, Boolean.valueOf(this.A09), this.A03, this.A02, Integer.valueOf(this.A00), this.A05, this.A08};
    }
}
