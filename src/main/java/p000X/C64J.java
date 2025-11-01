package p000X;

import androidx.viewpager.widget.ViewPager;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.lang.ref.WeakReference;

/* renamed from: X.64J, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C64J extends AbstractC12390Yx {
    public final WeakReference A00;
    public final WeakReference A01;

    public C64J(ViewPager viewPager, ComponentTree componentTree) {
        C24750yX.A0G(viewPager, 2);
        this.A00 = new WeakReference(componentTree);
        this.A01 = new WeakReference(viewPager);
    }

    @Override // p000X.AbstractC12390Yx, p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
        LithoView lithoView;
        ComponentTree componentTree = (ComponentTree) this.A00.get();
        if (componentTree == null || (lithoView = componentTree.A07) == null) {
            return;
        }
        lithoView.Bmq();
    }
}
