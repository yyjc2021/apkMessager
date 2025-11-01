package p000X;

import androidx.viewpager2.widget.ViewPager2;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;

/* renamed from: X.2yv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C66062yv extends AbstractC52837PuG {
    public final WeakReference A00;
    public final WeakReference A01;

    @NeverInline
    public C66062yv(ViewPager2 viewPager2, ComponentTree componentTree) {
        C24750yX.A0G(viewPager2, 2);
        this.A00 = new WeakReference(componentTree);
        this.A01 = new WeakReference(viewPager2);
    }

    @Override // p000X.AbstractC52837PuG
    public void A02(int i, float f, int i2) {
        LithoView lithoView;
        ComponentTree componentTree = (ComponentTree) this.A00.get();
        if (componentTree == null || (lithoView = componentTree.A07) == null) {
            return;
        }
        lithoView.Bmq();
    }
}
