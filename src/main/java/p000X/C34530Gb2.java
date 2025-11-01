package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.common.base.Preconditions;

/* renamed from: X.Gb2, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34530Gb2 implements HMJ {
    public final /* synthetic */ View A00;
    public final /* synthetic */ GKU A01;

    public C34530Gb2(View view, GKU gku) {
        this.A01 = gku;
        this.A00 = view;
    }

    @Override // p000X.HMJ
    public void C14() {
        View view = this.A00;
        if (view != null) {
            ViewParent parent = view.getParent();
            Preconditions.checkNotNull(parent);
            ((ViewGroup) parent).removeView(view);
        }
    }
}
