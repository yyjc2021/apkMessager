package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Arrays;

/* renamed from: X.863, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass863 extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 2)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float[] A02;

    public AnonymousClass863() {
        super("CornersOutlineComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C188638uo c188638uo = (C188638uo) obj;
        float[] fArr = this.A02;
        float f = this.A00;
        int i = this.A01;
        C24750yX.A0G(c188638uo, 1);
        C24750yX.A0G(fArr, 2);
        if (fArr.length != 8) {
            throw C18N.A0k();
        }
        c188638uo.A02 = fArr[0];
        c188638uo.A03 = fArr[2];
        c188638uo.A01 = fArr[4];
        c188638uo.A00 = fArr[6];
        C188638uo.A00(c188638uo);
        c188638uo.invalidateSelf();
        c188638uo.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        Paint paint = c188638uo.A04;
        if (f != paint.getStrokeWidth()) {
            paint.setStrokeWidth(f);
            C188638uo.A00(c188638uo);
            c188638uo.invalidateSelf();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                AnonymousClass863 anonymousClass863 = (AnonymousClass863) c1gb;
                if (this.A01 != anonymousClass863.A01 || Float.compare(this.A00, anonymousClass863.A00) != 0 || !Arrays.equals(this.A02, anonymousClass863.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new C188638uo();
    }
}
