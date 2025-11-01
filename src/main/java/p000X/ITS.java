package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes8.dex */
public final class ITS extends AbstractC63432tz {
    public ITS() {
        super("HomeFloorShadowComponent");
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC49842Hl A0N() {
        return new C42486K9k();
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        C24750yX.A0G(c49852Hm, 1);
        Integer numValueOf = Integer.valueOf((c49852Hm.A05() - c49852Hm.A02()) - c49852Hm.A03());
        Integer numValueOf2 = Integer.valueOf((c49852Hm.A00() - c49852Hm.A04()) - c49852Hm.A01());
        C42486K9k c42486K9k = (C42486K9k) interfaceC49842Hl;
        c42486K9k.A01 = numValueOf;
        c42486K9k.A00 = numValueOf2;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Y(InterfaceC49842Hl interfaceC49842Hl, InterfaceC49842Hl interfaceC49842Hl2) {
        C42486K9k c42486K9k = (C42486K9k) interfaceC49842Hl;
        C42486K9k c42486K9k2 = (C42486K9k) interfaceC49842Hl2;
        c42486K9k.A00 = c42486K9k2.A00;
        c42486K9k.A01 = c42486K9k2.A01;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0f() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C42486K9k c42486K9k = (C42486K9k) interfaceC49842Hl;
        int iIntValue = c42486K9k.A01.intValue();
        int iIntValue2 = c42486K9k.A00.intValue();
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, viewGroup);
        viewGroup.removeAllViews();
        View view = new View(C41681s6.A00(c41681s6));
        int i = (int) (iIntValue * 0.4f);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{1090519039, 1090519039, 16777215});
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(zA0Q ? 1 : 0);
        gradientDrawable.setGradientRadius(i);
        view.setBackgroundDrawable(gradientDrawable);
        view.setPivotY(iIntValue2);
        view.setScaleY(0.3f);
        view.setTranslationY((-iIntValue2) * (-2.9802322E-8f));
        AbstractC22356AkH.A15(view, -1);
        viewGroup.addView(view);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        return this == c1gb || (c1gb != null && getClass() == c1gb.getClass());
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC22352AkD.A08(context);
    }
}
