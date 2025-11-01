package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.Bv4 */
/* loaded from: classes6.dex */
public final class C25342Bv4 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A04;
    public C89744Gn A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C70K A06;

    public C25342Bv4() {
        super("AudioGlyphComponent");
        this.A00 = C01892.fb_ic_microphone_filled_24;
        this.A02 = C01903.attachments_emoji_selector;
        this.A03 = C01892.__static_fb_ic_microphone_outline_24;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC165637oT.A0W(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1351902487) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            C70K c70k = ((C25342Bv4) c4aq).A06;
            C18O.A1K(c41681s6, 0, c70k);
            C1GB c1gb = c41681s6.A02;
            if (c1gb != null && (c89744Gn2 = ((C25342Bv4) c1gb).A05) != null) {
                C170877yM.A00(c89744Gn2, C72U.A00(c70k, false));
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C70K c70k = this.A06;
        int i = this.A01;
        int i2 = this.A04;
        int i3 = this.A00;
        int i4 = this.A03;
        int i5 = this.A02;
        C24750yX.A0G(c41681s6, 0);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC165607oQ.A1M(c2ggA05);
        c2ggA05.A16(i5);
        if (c70k == null || !c70k.A05) {
            i = i2;
        }
        c2ggA05.A2P(i);
        c2ggA05.A17(2132018789);
        AbstractC165607oQ.A1N(c2ggA05, c41681s6, C25342Bv4.class, "AudioGlyphComponent");
        if (c70k == null || !c70k.A05) {
            i3 = i4;
        }
        c2ggA05.A2S(i3);
        return AbstractC165617oR.A0C(c2ggA05);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A06, Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04)};
    }
}
