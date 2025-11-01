package p000X;

import com.facebook.orca.R$dimen.C01882;
import java.util.ArrayList;

/* renamed from: X.81O, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C81O extends C1H4 {
    public final long A00;
    public final C2ZY A01;
    public final boolean A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final CharSequence A07;
    public final boolean A08;

    public C81O(C2ZY c2zy, CharSequence charSequence, int i, int i2, int i3, int i4, long j, boolean z, boolean z2) {
        C24750yX.A0G(c2zy, 3);
        this.A08 = z;
        this.A02 = z2;
        this.A01 = c2zy;
        this.A00 = j;
        this.A07 = charSequence;
        this.A05 = i;
        this.A03 = i2;
        this.A04 = i3;
        this.A06 = i4;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C51932Rw c51932RwA01;
        C24750yX.A0G(c479229a, 0);
        if (this.A02) {
            c51932RwA01 = AbstractC165647oU.A0R();
            AbstractC165607oQ.A1R(c51932RwA01, 175);
        } else {
            c51932RwA01 = AbstractC51872Rq.A01(AbstractC51872Rq.A04, new String[0]);
        }
        C2S1.A00(c479229a, c51932RwA01);
        long jLongValue = ((Number) C2J4.A00(c479229a, new C186698qT(42, C273518x.A00(131160), this), new Object[]{this.A01})).longValue();
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C81P.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C186508q9(jLongValue, 1));
        C2JI.A00(c479229a, new C186708qU(c1075453gA00, c2jgA00, 1, jLongValue), new Object[]{Long.valueOf(jLongValue)});
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C28u c28u = C28u.CENTER;
        C29Y c29y = C29X.A02;
        C29X c29x = new C29X(new C29X(null, new C61692qy(C0RG.A0C, true, 2)), new C61692qy(C0RG.A00, this.A08 ? C28u.FLEX_END : C28u.FLEX_START, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4 = new C2H4(c41681s6, new ArrayList());
        if (((Boolean) c2jgA00.A00()).booleanValue()) {
            final CharSequence charSequence = this.A07;
            final int i = this.A05;
            final int i2 = this.A03;
            final int i3 = this.A04;
            final int i4 = this.A06;
            c2h4.A00(new C1H4(charSequence, i, i2, i3, i4) { // from class: X.81h
                public final int A00;
                public final int A01;
                public final int A02;
                public final int A03;
                public final CharSequence A04;

                {
                    this.A04 = charSequence;
                    this.A02 = i;
                    this.A00 = i2;
                    this.A01 = i3;
                    this.A03 = i4;
                }

                @Override // p000X.C1H4
                public C1GB render(C479229a c479229a2) {
                    C24750yX.A0G(c479229a2, 0);
                    C2IM c2imA05 = C2IK.A05(c479229a2.A06, 0);
                    c2imA05.A34(this.A04);
                    c2imA05.A2t(C01882._name_removed__res_0x7f190030);
                    c2imA05.A2o(this.A02);
                    if (!AnonymousClass050.isAnimationDisabled) {
                        c2imA05.A2C("send_state_text");
                        c2imA05.A1n(EnumC51922Rv.GLOBAL);
                    }
                    c2imA05.A1y(AnonymousClass277.TOP, this.A03);
                    c2imA05.A1y(AnonymousClass277.LEFT, this.A00);
                    c2imA05.A1y(AnonymousClass277.RIGHT, this.A01);
                    c2imA05.A2A("send_state_text_component");
                    return c2imA05.A2N();
                }
            });
        }
        return C2H5.A0g(c41681s6, c2h4, c29x, null, null, c28u, enumC49622Gn, null, false);
    }
}
