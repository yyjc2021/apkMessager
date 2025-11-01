package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bwx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25459Bwx extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;
    public static final U9Q A0D = EnumC44601xd.A03;
    public static final U9Q A0E = C29V.A05;
    public static final EnumC94054aj A0H = EnumC94054aj.A02;
    public static final C29T A0G = C29T.A03;
    public static final U9Q A0F = new C2O6(EnumC45781zm.A04.Aw8(), EnumC45781zm.A0N.AiN());

    public C25459Bwx() {
        super("MigTintableFilledPrimaryButton");
        this.A04 = A0D;
        this.A05 = A0E;
        this.A0C = true;
        this.A00 = Integer.MIN_VALUE;
        this.A09 = A0H;
    }

    public static BZB A05(C41681s6 c41681s6) {
        C25459Bwx c25459Bwx = new C25459Bwx();
        BZB bzb = new BZB(c25459Bwx, c41681s6, 0, 0);
        bzb.A03 = new String[]{"colorScheme", "fbUserSession", "normalColor", "normalTextColor", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        bzb.A02 = bitSetA1D;
        bzb.A01 = c25459Bwx;
        bzb.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzb;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A03;
        CharSequence charSequence = this.A0B;
        U9Q u9q = this.A07;
        U9Q u9q2 = this.A08;
        MigColorScheme migColorScheme = this.A0A;
        EnumC94054aj enumC94054aj = this.A09;
        int i = this.A00;
        U9Q u9q3 = this.A04;
        U9Q u9q4 = this.A05;
        boolean z = this.A0C;
        Drawable drawable = this.A01;
        U9Q u9q5 = this.A06;
        View.OnClickListener onClickListener = this.A02;
        C18O.A1K(c41681s6, 0, fbUserSession);
        AbstractC22363AkO.A0u(3, u9q, u9q2, migColorScheme, enumC94054aj);
        C24750yX.A0G(u9q3, 8);
        C24750yX.A0G(u9q4, 9);
        C22768ArK c22768ArK = new C22768ArK(c41681s6, new C22769ArL());
        C22769ArL c22769ArL = c22768ArK.A01;
        c22769ArL.A05 = fbUserSession;
        BitSet bitSet = c22768ArK.A02;
        bitSet.set(2);
        c22769ArL.A00 = 10;
        bitSet.set(1);
        c22769ArL.A01 = 36;
        bitSet.set(3);
        C29T c29t = A0G;
        c22769ArL.A0F = AbstractC49822Hj.A03(c29t);
        bitSet.set(7);
        c22769ArL.A0G = AbstractC49822Hj.A04(c29t);
        bitSet.set(8);
        c22769ArL.A0H = charSequence;
        bitSet.set(6);
        c22769ArL.A09 = u9q;
        bitSet.set(4);
        c22769ArL.A0A = u9q2;
        bitSet.set(5);
        c22769ArL.A0E = migColorScheme;
        bitSet.set(0);
        c22769ArL.A06 = u9q3;
        c22769ArL.A0B = A0F;
        c22768ArK.A2M(z);
        c22769ArL.A0D = enumC94054aj;
        c22769ArL.A07 = u9q4;
        c22769ArL.A03 = drawable;
        c22769ArL.A02 = i;
        c22769ArL.A08 = u9q5;
        c22769ArL.A04 = onClickListener;
        AbstractC88894Cm.A05(bitSet, c22768ArK.A03, 9);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c22768ArK.A0D();
        }
        return c22769ArL;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0A, this.A04, this.A05, Boolean.valueOf(this.A0C), this.A03, this.A01, this.A06, Integer.valueOf(this.A00), this.A02, this.A07, this.A08, this.A09, this.A0B};
    }
}
