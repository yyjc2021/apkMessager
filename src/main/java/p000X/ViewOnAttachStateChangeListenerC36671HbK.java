package p000X;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;

/* renamed from: X.HbK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class ViewOnAttachStateChangeListenerC36671HbK implements View.OnAttachStateChangeListener {

    /* renamed from: $t */
    public final int f2166$t;
    public final Object A00;
    public final Object A01;

    public ViewOnAttachStateChangeListenerC36671HbK(Object obj, Object obj2, int i) {
        this.f2166$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        Lifecycle lifecycle;
        switch (this.f2166$t) {
            case 0:
                AbstractC56363S3h abstractC56363S3h = (AbstractC56363S3h) this.A01;
                LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(abstractC56363S3h);
                if (lifecycleOwner != null) {
                    ((C03G) this.A00).element = JBI.A00(abstractC56363S3h, lifecycleOwner.getLifecycle());
                    abstractC56363S3h.removeOnAttachStateChangeListener(this);
                    return;
                } else {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append("View tree for ");
                    sbA0k.append(abstractC56363S3h);
                    throw AnonymousClass001.A0P(AnonymousClass001.A0e(" has no ViewTreeLifecycleOwner", sbA0k));
                }
            case 1:
            default:
                return;
            case 2:
                ((C1924195i) this.A01).A0E(AbstractC93754aD.A0M((Context) this.A00));
                return;
            case 3:
                ((View) this.A00).removeOnAttachStateChangeListener(this);
                KPF kpf = (KPF) this.A01;
                LifecycleOwner lifecycleOwner2 = ViewTreeLifecycleOwner.get(view);
                LifecycleCoroutineScope lifecycleScope = lifecycleOwner2 != null ? LifecycleOwnerKt.getLifecycleScope(lifecycleOwner2) : null;
                kpf.A02 = lifecycleScope;
                kpf.A03 = lifecycleScope != null ? AbstractC42681u7.A02(null, null, new C43334Kdb(kpf, null, 23), lifecycleScope, 3) : null;
                LifecycleOwner lifecycleOwner3 = ViewTreeLifecycleOwner.get(view);
                if (lifecycleOwner3 == null || (lifecycle = lifecycleOwner3.getLifecycle()) == null) {
                    return;
                }
                lifecycle.addObserver(new C54192Qy0(kpf));
                return;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        switch (this.f2166$t) {
            case 1:
                ((View) this.A01).removeOnAttachStateChangeListener(this);
                ((Recomposer) this.A00).A0O();
                break;
            case 2:
                ((C1924195i) this.A01).A00 = -1;
                break;
            case 4:
                ((View) this.A00).removeOnAttachStateChangeListener(this);
                ((KPF) this.A01).A02 = null;
                break;
        }
    }
}
