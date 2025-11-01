package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;

/* renamed from: X.2Yo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C53132Yo extends AbstractC63432tz {
    public static final C29W A09 = C29W.A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C29W A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C29T A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53062Yh A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C53132Yo() {
        super("M4ThreadNameComponent");
        this.A07 = false;
        this.A00 = 1;
        this.A04 = A09;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A03;
        C53062Yh c53062Yh = this.A06;
        C29T c29t = this.A05;
        int i = this.A01;
        boolean z = this.A08;
        boolean z2 = this.A07;
        int i2 = this.A00;
        C29W c29w = this.A04;
        Drawable drawable = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c29t, 3);
        C24750yX.A0G(c29w, 9);
        C53672aH c53672aH = new C53672aH(c41681s6, new C53662aG());
        C53662aG c53662aG = c53672aH.A01;
        c53662aG.A07 = fbUserSession;
        BitSet bitSet = c53672aH.A02;
        bitSet.set(1);
        c53662aG.A09 = c53062Yh;
        bitSet.set(0);
        c53662aG.A0B = z;
        c53662aG.A00 = i2;
        c53662aG.A08 = c29w;
        c53662aG.A02 = ((AbstractC88894Cm) c53672aH).A02.A05(AbstractC49822Hj.A03(c29t).textSizeResId);
        bitSet.set(3);
        C2I4 c2i4A04 = AbstractC49822Hj.A04(c29t);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        c53662aG.A03 = c2i4A04.A00(context);
        c53662aG.A01 = i;
        bitSet.set(2);
        c53662aG.A0A = z2;
        c53662aG.A04 = drawable;
        return c53672aH.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A03, Boolean.valueOf(this.A07), Boolean.valueOf(this.A08), Integer.valueOf(this.A00), this.A04, Integer.valueOf(this.A01), this.A05, this.A02, null};
    }
}
