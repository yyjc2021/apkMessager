package p000X;

import android.content.Context;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.BvX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25371BvX extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC21943Ad2 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C6Xc A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C8X8 A03;

    public C25371BvX() {
        super("ContactMerlinComponent");
    }

    @Override // p000X.AbstractC63432tz
    public void A0W(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C49852Hm c49852Hm) {
        C25527By3 c25527By3 = (C25527By3) AbstractC165617oR.A0K(c41681s6);
        C1GB c1gb = this.A00;
        ComponentTree componentTree = c25527By3.A00;
        C18Q.A0W(c49852Hm, c1gb, componentTree);
        ComponentTree.A04(c1gb, componentTree, null, null, View.MeasureSpec.makeMeasureSpec(c49852Hm.A05(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(c49852Hm.A00(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), 0, -1, false);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0b() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25527By3();
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        Display defaultDisplay;
        C1GB c1gb = this.A00;
        AbstractC22361AkM.A0y(0, c41681s6, c44301x5, c1gb);
        c1gb.measure(c41681s6, i, i2, c44301x5);
        int iA02 = c44301x5.A01;
        if (iA02 <= 0) {
            WindowManager windowManager = (WindowManager) c41681s6.A0C.getSystemService("window");
            iA02 = (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? AbstractC81593qX.A02(360.0f) : defaultDisplay.getWidth();
        }
        c44301x5.A01 = iA02;
        int iA022 = c44301x5.A00;
        if (iA022 <= 0) {
            iA022 = AbstractC81593qX.A02(56.0f);
        }
        c44301x5.A00 = iA022;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        InterfaceC21943Ad2 interfaceC21943Ad2 = this.A01;
        C8X8 c8x8 = this.A03;
        C6Xc c6Xc = this.A02;
        C24750yX.A0G(c41681s6, 0);
        AbstractC165637oT.A1P(obj, interfaceC21943Ad2, c6Xc);
        InterfaceC17960lN interfaceC17960lNA0P = C18P.A0P();
        CS7[] cs7Arr = c8x8 != null ? new CS7[]{C8X8.A00(c8x8)} : null;
        c6Xc.A05(new C28042DJn(CKK.A02, interfaceC21943Ad2.BLr(), null, C17700kr.A00, cs7Arr, 0, interfaceC17960lNA0P.now()));
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        LithoView lithoView = (LithoView) obj;
        ComponentTree componentTree = ((C25527By3) AbstractC165617oR.A0K(c41681s6)).A00;
        C18P.A1I(lithoView, componentTree);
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
        AbstractC93754aD.A1K(c41681s6, c1gb);
        ((C25527By3) abstractC64162vT).A00 = ComponentTree.A01(c1gb, c41681s6).A00();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (p000X.C82753sd.A05(r1, r0, r6) == false) goto L12;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C25371BvX c25371BvX = (C25371BvX) c1gb;
                C1GB c1gb2 = this.A00;
                C1GB c1gb3 = c25371BvX.A00;
                if (c1gb2 == null) {
                    if (c1gb3 != null) {
                        return false;
                    }
                }
                C8X8 c8x8 = this.A03;
                C8X8 c8x82 = c25371BvX.A03;
                if (c8x8 != null) {
                    if (!c8x8.equals(c8x82)) {
                        return false;
                    }
                } else if (c8x82 != null) {
                    return false;
                }
                C6Xc c6Xc = this.A02;
                C6Xc c6Xc2 = c25371BvX.A02;
                if (c6Xc != null) {
                    if (!c6Xc.equals(c6Xc2)) {
                        return false;
                    }
                } else if (c6Xc2 != null) {
                    return false;
                }
                InterfaceC21943Ad2 interfaceC21943Ad2 = this.A01;
                InterfaceC21943Ad2 interfaceC21943Ad22 = c25371BvX.A01;
                if (interfaceC21943Ad2 != null) {
                    if (!interfaceC21943Ad2.equals(interfaceC21943Ad22)) {
                        return false;
                    }
                } else if (interfaceC21943Ad22 != null) {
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
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25371BvX c25371BvX = (C25371BvX) super.makeShallowCopy();
        c25371BvX.A00 = AbstractC93754aD.A0R(c25371BvX.A00);
        return c25371BvX;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return AbstractC22356AkH.A0N(context);
    }
}
