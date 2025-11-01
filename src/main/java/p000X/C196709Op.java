package p000X;

import android.content.res.Resources;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.9Op, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196709Op extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A02;

    public C196709Op() {
        super("FacepileCount");
        this.A02 = false;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A02;
        if (i2 < 0) {
            throw AnonymousClass001.A0L("Face count should be positive");
        }
        int dimensionPixelSize = AbstractC165607oQ.A09(c41681s6).getDimensionPixelSize(C01882._name_removed__res_0x7f1900b9);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0L();
        anonymousClass273A01.A1J(i);
        anonymousClass273A01.A19(i);
        anonymousClass273A01.A2Q(C28u.FLEX_START);
        anonymousClass273A01.A2V();
        anonymousClass273A01.A2U();
        int i3 = C01903.fb_facepile_count_circle;
        if (z) {
            i3 = C01903.fb_facepile_count_square;
        }
        anonymousClass273A01.A16(i3);
        C2IM c2imA05 = C2IK.A05(c41681s6, 0);
        c2imA05.A36(false);
        c2imA05.A34(i2 > 99 ? "\u221e" : StringFormatUtil.formatStrLocaleSafe("+%d", Integer.valueOf(i2)));
        c2imA05.A2l(1);
        c2imA05.A37(true);
        c2imA05.A2o(-1);
        c2imA05.A2u(1);
        c2imA05.A2s(dimensionPixelSize);
        c2imA05.A31(EnumC49722Gy.A03);
        anonymousClass273A01.A2O(c2imA05);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), null, Boolean.valueOf(this.A02), Integer.valueOf(this.A01)};
    }
}
