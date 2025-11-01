package p000X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.65z, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C65z extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    public C65z() {
        super("HardwareLayer");
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        AnonymousClass662 anonymousClass662 = (AnonymousClass662) anonymousClass260A0I.A00();
        C1GB c1gb = this.A00;
        ComponentTree componentTree = anonymousClass662.A00;
        C24750yX.A0G(c49852Hm, 1);
        C24750yX.A0G(c1gb, 2);
        C24750yX.A0G(componentTree, 3);
        ComponentTree.A04(c1gb, componentTree, new C44301x5(), null, View.MeasureSpec.makeMeasureSpec(c49852Hm.A05(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(c49852Hm.A00(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), 0, -1, false);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0b() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new AnonymousClass662();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        AnonymousClass662 anonymousClass662 = (AnonymousClass662) anonymousClass260A0I.A00();
        C1GB c1gb = this.A00;
        ComponentTree componentTree = anonymousClass662.A00;
        C24750yX.A0G(c44301x5, 4);
        C24750yX.A0G(c1gb, 5);
        C24750yX.A0G(componentTree, 6);
        ComponentTree.A04(c1gb, componentTree, c44301x5, null, i, i2, 0, -1, false);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        LithoView lithoView = (LithoView) obj;
        ComponentTree componentTree = ((AnonymousClass662) anonymousClass260A0I.A00()).A00;
        C24750yX.A0G(lithoView, 1);
        C24750yX.A0G(componentTree, 2);
        lithoView.A12(componentTree);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        LithoView lithoView = (LithoView) obj;
        C24750yX.A0G(lithoView, 1);
        lithoView.A12(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C1GB c1gb = this.A00;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c1gb, 2);
        ((AnonymousClass662) abstractC64162vT).A00 = ComponentTree.A01(c1gb, C41681s6.A02(c41681s6)).A00();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C1GB c1gb2 = this.A00;
                C1GB c1gb3 = ((C65z) c1gb).A00;
                if (c1gb2 != null) {
                    if (!C82753sd.A05(c1gb2, c1gb3, z)) {
                    }
                } else if (c1gb3 != null) {
                    return false;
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
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C65z c65z = (C65z) super.makeShallowCopy();
        c65z.A00 = AbstractC93754aD.A0R(c65z.A00);
        return c65z;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        LithoView lithoView = new LithoView(context, (AttributeSet) null);
        lithoView.setLayerType(2, null);
        return lithoView;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C65z c65z = (C65z) c1gb;
        C65z c65z2 = (C65z) c1gb2;
        C1GB c1gb3 = c65z == null ? null : c65z.A00;
        C1GB c1gb4 = c65z2 != null ? c65z2.A00 : null;
        if (c1gb3 == null) {
            if (c1gb4 != null) {
                return true;
            }
        } else if (!c1gb3.isEquivalentTo(c1gb4)) {
            return true;
        }
        return false;
    }
}
