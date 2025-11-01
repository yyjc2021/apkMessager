package p000X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.text.Layout;
import android.util.TypedValue;
import android.view.View;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxT */
/* loaded from: classes6.dex */
public final class C25491BxT extends AbstractC63432tz {

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A00;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A05;
    public static final C2IH A07 = C2IH.A04;
    public static final C2IH A06 = C2IH.A06;

    public C25491BxT() {
        super("MigSectionHeaderCTA");
        this.A05 = true;
    }

    public static final C2IM A05(C41681s6 c41681s6, C2IH c2ih, CharSequence charSequence, int i) {
        C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s6, charSequence, 0);
        c2imA0h.A2o(i);
        c2imA0h.A2w(Layout.Alignment.ALIGN_OPPOSITE);
        c2imA0h.A31(EnumC49722Gy.A03);
        c2imA0h.A2v(AbstractC49822Hj.A04(C29T.A03).A00(C41681s6.A00(c41681s6)));
        c2imA0h.A2t(c2ih.textSizeResId);
        c2imA0h.A2l(2);
        c2imA0h.A2R();
        return c2imA0h;
    }

    public static BZM A06(C41681s6 c41681s6) {
        C25491BxT c25491BxT = new C25491BxT();
        BZM bzm = new BZM(c25491BxT, c41681s6, 0, 0);
        bzm.A03 = new String[]{"clickEventHandler", "colorScheme", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        bzm.A02 = bitSetA1D;
        bzm.A01 = c25491BxT;
        bzm.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return bzm;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0M(C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        CharSequence charSequence = this.A04;
        C89744Gn c89744Gn = this.A00;
        MigColorScheme migColorScheme = this.A02;
        boolean z = this.A05;
        C89744Gn c89744Gn2 = this.A01;
        CharSequence charSequence2 = this.A03;
        AbstractC93764aE.A0k(0, c41681s6, charSequence, c89744Gn);
        C24750yX.A0G(migColorScheme, 5);
        int size = View.MeasureSpec.getSize(i);
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        int dimensionPixelSize = size - (resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) * 2);
        C44301x5 c44301x5 = new C44301x5();
        C2IH c2ih = A06;
        A05(c41681s6, c2ih, charSequence, 0).A2N().measure(c41681s6, View.MeasureSpec.makeMeasureSpec(size, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
        int i3 = c44301x5.A01;
        if (charSequence.length() != 0 && i3 > dimensionPixelSize) {
            c2ih = A07;
        }
        C2IH c2ih2 = A07;
        boolean z2 = true;
        if (c2ih2 == c2ih) {
            int dimensionPixelSize2 = resourcesA09.getDimensionPixelSize(c2ih2.textSizeResId) * 2;
            A05(c41681s6, c2ih2, charSequence, 0).A2N().measure(c41681s6, View.MeasureSpec.makeMeasureSpec(dimensionPixelSize, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5);
            if (c44301x5.A00 >= dimensionPixelSize2) {
                z2 = false;
            }
        }
        C24750yX.A0G(c2ih, 1);
        C1282762f c1282762f = new C1282762f();
        c1282762f.A01(migColorScheme.AwF());
        c1282762f.A00.put(-16842910, migColorScheme.Ak8());
        ColorStateList colorStateListA00 = c1282762f.A00();
        int dimensionPixelSize3 = resourcesA09.getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
        int colorForState = colorStateListA00.getColorForState(z ? AbstractC26698Ci6.A01 : AbstractC26698Ci6.A00, 0);
        AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
        C2IM c2imA05 = A05(c41681s6, c2ih, charSequence, colorForState);
        c2imA05.A0G();
        c2imA05.A0L();
        c2imA05.A2H(true);
        c2imA05.A2M(z);
        int i4 = C01903.mig_button_flat_disabled_background;
        if (z) {
            i4 = C01903.mig_button_flat_background;
        }
        c2imA05.A16(i4);
        c2imA05.A0I();
        AbstractC93744aC.A1D(c2imA05, EnumC45451zD.A06);
        if (!z2) {
            dimensionPixelSize3 += (int) TypedValue.applyDimension(1, 12.0f, resourcesA09.getDisplayMetrics());
        }
        c2imA05.A19(dimensionPixelSize3);
        c2imA05.A1a(c89744Gn);
        c2imA05.A1g(c89744Gn2);
        c2imA05.A2L(charSequence2);
        AbstractC165607oQ.A1M(c2imA05);
        anonymousClass273A00.A2O(c2imA05);
        AnonymousClass271 anonymousClass271 = anonymousClass273A00.A00;
        C24750yX.A0C(anonymousClass271);
        return anonymousClass271;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A02, this.A03, Boolean.valueOf(this.A05), this.A01, this.A04, null};
    }
}
