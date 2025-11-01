package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9P9, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9P9 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    public C9P9() {
        super("GlyphComponent");
        this.A00 = -1;
        this.A01 = -1;
        this.A02 = -16777216;
        this.A03 = -1;
        this.A04 = -1;
        this.A05 = -1;
        this.A06 = -1;
        this.A08 = true;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(2698774113730146L));
        return c45111yWA00;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        Drawable drawable = this.A07;
        boolean z = this.A08;
        int i = this.A00;
        int i2 = this.A02;
        int i3 = this.A04;
        int i4 = this.A03;
        int i5 = this.A05;
        int i6 = this.A06;
        int i7 = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, drawable);
        Resources resourcesA0F = C18N.A0F(c41681s6.A0C);
        int dimensionPixelSize = resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f190009);
        int dimensionPixelSize2 = resourcesA0F.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2P(i2);
        c2ggA05.A2T(drawable);
        C26u c26uA00 = C26D.A00(c41681s6);
        C195289Jb c195289JbA05 = C197049Px.A05(c41681s6);
        c195289JbA05.A00.A01 = 0;
        c2ggA05.A0D();
        c195289JbA05.A2Q(c2ggA05.A00);
        C197049Px c197049Px = c195289JbA05.A00;
        c197049Px.A03 = dimensionPixelSize;
        c195289JbA05.A02.set(zA0Q ? 1 : 0);
        c197049Px.A00 = i;
        c195289JbA05.A0U(z ? 1.0f : 0.5f);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        int i8 = i3;
        if (i4 != -1) {
            i8 = 0;
        } else if (i3 == -1) {
            i8 = dimensionPixelSize2;
        }
        c195289JbA05.A20(anonymousClass277, i8);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.TOP;
        int i9 = i3;
        if (i6 != -1) {
            i9 = 0;
        } else if (i3 == -1) {
            i9 = dimensionPixelSize2;
        }
        c195289JbA05.A20(anonymousClass2772, i9);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.RIGHT;
        int i10 = i3;
        if (i5 != -1) {
            i10 = 0;
        } else if (i3 == -1) {
            i10 = dimensionPixelSize2;
        }
        c195289JbA05.A20(anonymousClass2773, i10);
        AnonymousClass277 anonymousClass2774 = AnonymousClass277.BOTTOM;
        if (i7 != -1) {
            i3 = 0;
        } else if (i3 == -1) {
            i3 = dimensionPixelSize2;
        }
        c195289JbA05.A20(anonymousClass2774, i3);
        return AbstractC165607oQ.A0X(c26uA00, c195289JbA05.A2N());
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), 0, 0, this.A07, Integer.valueOf(this.A01), Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A04), Integer.valueOf(this.A05), 0, Integer.valueOf(this.A06), Boolean.valueOf(this.A08)};
    }
}
