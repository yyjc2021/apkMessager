package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BuW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25308BuW extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C109255Au A01;

    public C25308BuW() {
        super("MigGlyphButtonAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i != -1351902487) {
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
            }
            return null;
        }
        C4AQ c4aq = c89744Gn.A00.A01;
        View view = ((C4b5) obj).A00;
        E8R e8r = ((C25308BuW) c4aq).A01.A04;
        Preconditions.checkNotNull(e8r);
        e8r.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C109255Au c109255Au = this.A01;
        C25328Buq c25328Buq = new C25328Buq();
        BZO bzo = new BZO(c25328Buq, c41681s6, 0, 0);
        bzo.A03 = new String[]{"delegateGlyphIcon", "expansionSize", "glyphSize"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bzo.A02 = bitSetA1D;
        bzo.A01 = c25328Buq;
        bzo.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2T(c109255Au.A03);
        c2ggA05.A2P(c109255Au.A01);
        c2ggA05.A2O();
        float f = c109255Au.A00;
        c2ggA05.A0p(f);
        c2ggA05.A0a(f);
        bzo.A01.A03 = AbstractC165627oS.A0U(AbstractC22352AkD.A0E(c2ggA05));
        bzo.A02.set(0);
        CharSequence charSequence = c109255Au.A05;
        C25328Buq c25328Buq2 = bzo.A01;
        c25328Buq2.A05 = charSequence;
        bzo.A1B(0);
        C41731sB c41731sB = ((AbstractC88894Cm) bzo).A02;
        c25328Buq2.A01 = c41731sB.A01(f);
        bzo.A02.set(2);
        bzo.A01.A00 = c41731sB.A01(c109255Au.A02);
        bzo.A02.set(1);
        bzo.A14(R.attr._name_removed__res_0x7f040bca);
        bzo.A2A("glyph_button");
        if (c109255Au.A04 != null) {
            bzo.A01.A06 = "android.widget.Button";
            bzo.A01.A04 = c41681s6.A0B(C25308BuW.class, "MigGlyphButtonAccessoryLayout");
        }
        AbstractC88894Cm.A05(bzo.A02, bzo.A03, 3);
        bzo.A0D();
        return bzo.A01;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
