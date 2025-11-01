package p000X;

import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;

/* renamed from: X.PtU, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52794PtU {
    public long A00;
    public ViewGroup A01;
    public EnumC52199Pfh A02;
    public C53900QiG A03;
    public C52789PtP A04;
    public C4D0 A05;
    public InterfaceC880948m A06;
    public boolean A07;
    public boolean A08;

    public final void A00(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        C24750yX.A0G(viewGroup, 0);
        if (C24750yX.areEqual(this.A01, viewGroup)) {
            this.A01 = null;
            C54037Qmk c54037Qmk = this.A04.A06;
            if (c54037Qmk != null) {
                FrameLayout frameLayout = c54037Qmk.A09;
                ViewParent parent = frameLayout.getParent();
                if (!(parent instanceof ViewGroup) || (viewGroup2 = (ViewGroup) parent) == null) {
                    return;
                }
                viewGroup2.removeView(frameLayout);
            }
        }
    }
}
