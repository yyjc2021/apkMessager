package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.33U, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C33U extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    public C33U() {
        super("RoundRect");
        this.A02 = -1;
    }

    public static AnonymousClass332 A05(C41681s6 c41681s6) {
        C33U c33u = new C33U();
        AnonymousClass332 anonymousClass332 = new AnonymousClass332(c33u, c41681s6, 0, 0);
        anonymousClass332.A03 = new String[]{"cornerRadius", "strokeColor"};
        BitSet bitSet = new BitSet(2);
        anonymousClass332.A02 = bitSet;
        anonymousClass332.A01 = c33u;
        anonymousClass332.A00 = c41681s6;
        bitSet.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass332;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        GradientDrawable gradientDrawable = (GradientDrawable) obj;
        int i = this.A01;
        int i2 = this.A00;
        int iA00 = this.A02;
        C24750yX.A0I(c41681s6, gradientDrawable);
        gradientDrawable.setCornerRadius(i2);
        Context contextA00 = C41681s6.A00(c41681s6);
        if (iA00 == -1) {
            iA00 = C0CS.A00(contextA00, 2.0f);
        }
        gradientDrawable.setStroke(iA00, i);
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new GradientDrawable();
    }
}
