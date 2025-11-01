package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bx5 */
/* loaded from: classes6.dex */
public final class C25467Bx5 extends AbstractC63432tz {
    public static final U9Q A0D = EnumC45781zm.A0K;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C25467Bx5() {
        super("BaseMigCompoundButton");
        this.A09 = true;
        this.A06 = A0D;
    }

    public static BZK A05(C41681s6 c41681s6) {
        C25467Bx5 c25467Bx5 = new C25467Bx5();
        BZK bzk = new BZK(c25467Bx5, c41681s6, 0, 0);
        bzk.A03 = new String[]{"checkedColor", "checkedDrawable", "colorScheme", "fbUserSession", "size", "uncheckedDrawable"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        bzk.A02 = bitSetA1D;
        bzk.A01 = c25467Bx5;
        bzk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzk;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C89744Gn c89744GnA0E;
        FbUserSession fbUserSession = this.A03;
        Drawable drawable = this.A01;
        Drawable drawable2 = this.A02;
        int i = this.A00;
        U9Q u9q = this.A05;
        MigColorScheme migColorScheme = this.A07;
        Boolean bool = this.A08;
        boolean z = this.A0B;
        U9Q u9q2 = this.A06;
        boolean z2 = this.A0C;
        boolean z3 = this.A09;
        boolean z4 = this.A0A;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, drawable, drawable2);
        AbstractC93754aD.A1M(u9q, migColorScheme);
        C24750yX.A0G(u9q2, 9);
        int iAk7 = migColorScheme.Ak7();
        C23986BWi c23986BWiA05 = C25441Bwf.A05(c41681s6);
        C25441Bwf c25441Bwf = c23986BWiA05.A00;
        c25441Bwf.A0C = fbUserSession;
        BitSet bitSet = c23986BWiA05.A02;
        bitSet.set(1);
        c25441Bwf.A0G = z;
        c25441Bwf.A0E = bool;
        c25441Bwf.A08 = drawable;
        bitSet.set(0);
        c25441Bwf.A0A = drawable2;
        bitSet.set(2);
        if (z4) {
            C1GB c1gb = c41681s6.A02;
            if (c1gb == null || (c89744GnA0E = ((C25467Bx5) c1gb).A04) == null) {
                c89744GnA0E = c41681s6.A0E(C25467Bx5.class, "BaseMigCompoundButton", -952092468);
            }
        } else {
            c89744GnA0E = null;
        }
        c23986BWiA05.A00.A0D = c89744GnA0E;
        int iCsG = migColorScheme.CsG(u9q);
        C25441Bwf c25441Bwf2 = c23986BWiA05.A00;
        c25441Bwf2.A01 = iCsG;
        c25441Bwf2.A00 = iAk7;
        int iCsG2 = migColorScheme.CsG(u9q2);
        C25441Bwf c25441Bwf3 = c23986BWiA05.A00;
        c25441Bwf3.A06 = iCsG2;
        c25441Bwf3.A05 = iAk7;
        c25441Bwf3.A0H = z2;
        c25441Bwf3.A03 = i;
        c25441Bwf3.A0F = z3;
        AbstractC88894Cm.A03(c23986BWiA05.A02, c23986BWiA05.A03);
        c23986BWiA05.A0D();
        C25441Bwf c25441Bwf4 = c23986BWiA05.A00;
        C24750yX.A0C(c25441Bwf4);
        return c25441Bwf4;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A09), this.A08, this.A05, this.A01, this.A07, Boolean.valueOf(this.A0A), this.A03, Boolean.valueOf(this.A0B), Boolean.valueOf(this.A0C), Integer.valueOf(this.A00), this.A06, this.A02};
    }
}
