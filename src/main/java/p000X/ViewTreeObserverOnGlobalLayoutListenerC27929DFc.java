package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import com.facebook.media.attachment.Kaleidoscope;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DFc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC27929DFc implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ C28173DOx A00;

    public ViewTreeObserverOnGlobalLayoutListenerC27929DFc(C28173DOx c28173DOx) {
        this.A00 = c28173DOx;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        C28173DOx c28173DOx = this.A00;
        View view = (View) c28173DOx.A02.get();
        if (view != null) {
            C0M4 c0m4 = c28173DOx.A01.A00;
            ((C131596Hk) c0m4.get()).A02(view, Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING, true);
            boolean z = ((C131596Hk) c0m4.get()).A04;
            if (c28173DOx.A00 != z) {
                c28173DOx.A00 = z;
                Function1 function1 = c28173DOx.A03;
                Boolean boolValueOf = Boolean.valueOf(z);
                function1.invoke(boolValueOf);
                c28173DOx.A04.invoke(boolValueOf, Integer.valueOf(((C131596Hk) c0m4.get()).A00));
            }
        }
    }
}
