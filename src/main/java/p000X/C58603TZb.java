package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.orca.R;
import kotlin.jvm.functions.Function2;

/* renamed from: X.TZb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58603TZb implements U96, LifecycleEventObserver {
    public U96 A00;
    public AndroidComposeView A01;
    public Lifecycle A02;
    public Function2 A03;
    public boolean A04;

    @Override // p000X.U96
    public void Cxg(Function2 function2) {
        AndroidComposeView androidComposeView = this.A01;
        C43772Kku c43772Kku = new C43772Kku(10, this, function2);
        Object value = androidComposeView.A0V.getValue();
        if (value != null) {
            c43772Kku.invoke(value);
        }
        if (androidComposeView.isAttachedToWindow()) {
            return;
        }
        androidComposeView.A08 = c43772Kku;
    }

    @Override // p000X.U96
    public void dispose() {
        if (!this.A04) {
            this.A04 = true;
            this.A01.setTag(R.id._name_removed__res_0x7f0b18b2, null);
            Lifecycle lifecycle = this.A02;
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
        }
        this.A00.dispose();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            dispose();
        } else {
            if (event != Lifecycle.Event.ON_CREATE || this.A04) {
                return;
            }
            Cxg(this.A03);
        }
    }
}
