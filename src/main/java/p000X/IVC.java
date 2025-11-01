package p000X;

import android.R;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVC extends AbstractC63432tz {
    public static final int[] A06 = {R.attr.state_selected};

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Drawable A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A04;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A05;

    public IVC() {
        super("BottomNavButton");
    }

    public static C38385IJi A05(C41681s6 c41681s6) {
        IVC ivc = new IVC();
        C38385IJi c38385IJi = new C38385IJi(ivc, c41681s6, 0, 0);
        c38385IJi.A03 = new String[]{"colorScheme", "fbUserSession", "icon", "label", "selected"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(5);
        c38385IJi.A02 = bitSetA1D;
        c38385IJi.A01 = ivc;
        c38385IJi.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38385IJi;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String str = this.A04;
        Drawable drawable = this.A00;
        boolean z = this.A05;
        CharSequence charSequence = this.A03;
        MigColorScheme migColorScheme = this.A02;
        if (z && drawable != null) {
            drawable.setState(A06);
        }
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0p(72.0f);
        c26uA00.A2U();
        C26u c26uA002 = C26D.A00(c41681s6);
        c26uA002.A2R(C28u.FLEX_END);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawable, c41681s6, 0);
        c49312FhA0g.A0a(40.0f);
        c49312FhA0g.A0p(40.0f);
        c49312FhA0g.A0v(8.0f);
        c26uA002.A2O(c49312FhA0g);
        c26uA00.A2O(c26uA002);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A0K();
        c2heA05.A10(4.0f);
        c2heA05.A2Q();
        c2heA05.A2v(false);
        c2heA05.A2q(str);
        c2heA05.A2o(C29T.A0A);
        c2heA05.A2n(z ? C29V.A09 : C29V.A0B);
        c2heA05.A2p(migColorScheme);
        c26uA00.A2O(c2heA05);
        if (charSequence == null) {
            charSequence = str;
        }
        c26uA00.A2L(charSequence);
        AbstractC165607oQ.A1M(c26uA00);
        return c26uA00.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A03, this.A01, this.A00, this.A04, Boolean.valueOf(this.A05)};
    }
}
