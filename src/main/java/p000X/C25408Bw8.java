package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

@Deprecated
/* renamed from: X.Bw8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25408Bw8 extends AbstractC63432tz {
    public static final int[][] A03 = {new int[]{R.attr.state_checked}, new int[]{-16842912}};
    public C89744Gn A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    public C25408Bw8() {
        super("FigSwitchComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        return AbstractC22364AkP.A0P(c45111yW);
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        boolean z = this.A01;
        boolean z2 = this.A02;
        C24750yX.A0G(c41681s6, 0);
        int[][] iArr = A03;
        Context context = c41681s6.A0C;
        EnumC41571rt enumC41571rt = EnumC41571rt.A02;
        C41611rx c41611rx = C41601rw.A02;
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{c41611rx.A03(context, enumC41571rt), c41611rx.A03(context, EnumC41571rt.A0f)});
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(c41611rx.A03(context, EnumC41571rt.A0c));
        C24750yX.A0C(colorStateListValueOf);
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(c41611rx.A03(context, EnumC41571rt.A08));
        C24750yX.A0C(colorStateListValueOf2);
        ColorStateList colorStateList2 = new ColorStateList(iArr, new int[]{c41611rx.A03(context, EnumC41571rt.A01), c41611rx.A01(context)});
        BWT bwtA05 = C25442Bwg.A05(c41681s6);
        if (z2) {
            colorStateListValueOf = colorStateList2;
        }
        C25442Bwg c25442Bwg = bwtA05.A00;
        c25442Bwg.A00 = colorStateListValueOf;
        if (!z2) {
            colorStateList = colorStateListValueOf2;
        }
        c25442Bwg.A01 = colorStateList;
        c25442Bwg.A05 = z;
        c25442Bwg.A06 = z2;
        C1GB c1gb = c41681s6.A02;
        c25442Bwg.A04 = c1gb == null ? null : ((C25408Bw8) c1gb).A00;
        bwtA05.A0D();
        C25442Bwg c25442Bwg2 = bwtA05.A00;
        C24750yX.A0C(c25442Bwg2);
        return c25442Bwg2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Boolean.valueOf(this.A01), Boolean.valueOf(this.A02)};
    }
}
