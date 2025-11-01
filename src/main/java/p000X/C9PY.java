package p000X;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9PY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9PY extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CharSequence A01;

    public C9PY() {
        super("MediaBlurTextComponent");
    }

    public static final C2IK A05(C41681s6 c41681s6, CharSequence charSequence, boolean z) {
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, charSequence, 0);
        c2imA0h.A2W();
        c2imA0h.A2f(1.0f);
        c2imA0h.A2n(c41681s6.A0C.getColor(C01872._name_removed__res_0x7f180258));
        c2imA0h.A0O();
        c2imA0h.A2q(C01872._name_removed__res_0x7f180025);
        c2imA0h.A2t(C01882._name_removed__res_0x7f190030);
        if (z) {
            c2imA0h.A0r(10.0f);
        }
        return c2imA0h.A2N();
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(131090082449123L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        CharSequence charSequence = this.A01;
        CharSequence charSequence2 = this.A00;
        C24750yX.A0G(c41681s6, 0);
        SpannableString spannableString = new SpannableString(charSequence2);
        spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A2P(A05(c41681s6, charSequence, true));
        return AbstractC165607oQ.A0X(c26uA00, A05(c41681s6, spannableString, false));
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
