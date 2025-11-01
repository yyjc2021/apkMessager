package p000X;

import android.content.Context;
import android.view.View;
import kotlin.Deprecated;

@Deprecated(message = "ViewCompatComponent is not efficient as it will do measurement of views twice.\n      Recommended way now is to use either ViewRenderInfo (which utilizes same interfaces as this\n      class: ViewCreator and ViewBinder) if the view is used with sections API or create a custom\n      MountSpec.")
/* renamed from: X.2KB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2KB extends AbstractC63432tz {
    public int A00;
    public C3CP A01;
    public InterfaceC51822Ri A02;

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        if (this.A01 == null) {
            throw AnonymousClass001.A0O();
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C24750yX.A0G(obj, 1);
        C3CP c3cp = this.A01;
        if (c3cp == null) {
            throw AnonymousClass001.A0O();
        }
        c3cp.A01((View) obj);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C24750yX.A0G(obj, 1);
        if (this.A01 == null) {
            throw AnonymousClass001.A0O();
        }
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
    public /* bridge */ /* synthetic */ Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        View viewAMD = this.A02.AMD(context);
        C24750yX.A0K(viewAMD, "null cannot be cast to non-null type V of com.facebook.litho.ViewCompatComponent");
        return viewAMD;
    }
}
