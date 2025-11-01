package p000X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;

/* renamed from: X.6aC */
/* loaded from: classes4.dex */
public final class C136306aC {
    public final WeakReference A00;

    public C136306aC(View view) {
        this.A00 = new WeakReference(view);
    }

    public void A00(S3W s3w) {
        ViewGroup viewGroup;
        View view = (View) this.A00.get();
        ViewParent parent = view != null ? view.getParent() : null;
        if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null) {
            return;
        }
        viewGroup.removeView(s3w);
    }
}
