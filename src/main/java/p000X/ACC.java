package p000X;

import android.view.View;
import com.facebook.messaging.composer.OneLineComposerView;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes5.dex */
public final class ACC implements InterfaceC44573Kyt {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C6SR A01;

    @NeverInline
    public ACC(View view, C6SR c6sr) {
        this.A01 = c6sr;
        this.A00 = view;
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Boa() {
        C6SR c6sr = this.A01;
        View view = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        if (view != null) {
            view.setImportantForAccessibility(1);
        }
        C135106Vg c135106Vg = c6sr.A0q.A0G.A0F;
        if (c135106Vg.A0B) {
            c135106Vg.A0B = false;
            C135106Vg.A01(c135106Vg);
        }
        C6SR.A0d(c6sr);
    }

    @Override // p000X.InterfaceC44573Kyt
    public void Bob() {
        C6SR c6sr = this.A01;
        View view = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        if (view != null) {
            view.setImportantForAccessibility(4);
        }
        c6sr.A0a.A1d();
        ((OneLineComposerView) c6sr.A0a.A0B).A17 = false;
        c6sr.A0q.A0G.A0F.A0B = true;
    }

    @Override // p000X.InterfaceC44573Kyt
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.InterfaceC44573Kyt
    public void BrT() {
        C6SR.A0X(this.A01);
    }

    @Override // p000X.InterfaceC44573Kyt
    public void CcE() {
    }
}
