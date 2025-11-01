package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.android.maps.StaticMapView$StaticMapOptions;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.maps.FbStaticMapView;

/* loaded from: classes8.dex */
public final class ITU extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public StaticMapView$StaticMapOptions A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A03;

    public ITU() {
        super("LightweightFbStaticMapComponent");
        this.A00 = 0;
        this.A03 = false;
        this.A01 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C42492K9q();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        ((C42492K9q) AbstractC63432tz.A0C(c41681s6)).A00 = null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        ((C42492K9q) interfaceC44101Kr7).A00 = ((C42492K9q) interfaceC44101Kr72).A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        AbstractC53732aN.A05(c44301x5, i, i2, Math.max(0, this.A01), Math.max(0, this.A00));
        c44301x5.A01 = Math.max(0, c44301x5.A01);
        c44301x5.A00 = Math.max(0, c44301x5.A00);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC37308Hn4 abstractC37308Hn4 = (AbstractC37308Hn4) obj;
        StaticMapView$StaticMapOptions staticMapView$StaticMapOptions = this.A02;
        boolean z = this.A03;
        Drawable drawable = ((C42492K9q) AbstractC63432tz.A0C(c41681s6)).A00;
        abstractC37308Hn4.A05(staticMapView$StaticMapOptions);
        int iA03 = AbstractC36437HSs.A03(z ? 1 : 0);
        abstractC37308Hn4.A00 = iA03;
        if (abstractC37308Hn4.isEnabled()) {
            abstractC37308Hn4.A0B.setVisibility(iA03);
        }
        if (drawable == null) {
            drawable = null;
        }
        float[] fArr = abstractC37308Hn4.A0J;
        fArr[0] = 0.5f;
        fArr[1] = 0.5f;
        abstractC37308Hn4.A07 = drawable;
        AbstractC37308Hn4.A04(abstractC37308Hn4);
        abstractC37308Hn4.invalidate();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r1.equals(r0) == false) goto L18;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                ITU itu = (ITU) c1gb;
                if (Float.compare(0.5f, 0.5f) == 0 && this.A00 == itu.A00 && this.A03 == itu.A03) {
                    StaticMapView$StaticMapOptions staticMapView$StaticMapOptions = this.A02;
                    StaticMapView$StaticMapOptions staticMapView$StaticMapOptions2 = itu.A02;
                    if (staticMapView$StaticMapOptions == null) {
                        if (staticMapView$StaticMapOptions2 != null) {
                            return false;
                        }
                    }
                    if (this.A01 != itu.A01) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new FbStaticMapView(context);
    }
}
