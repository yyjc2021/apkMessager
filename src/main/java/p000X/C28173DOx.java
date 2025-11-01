package p000X;

import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DOx */
/* loaded from: classes6.dex */
public final class C28173DOx implements InterfaceC30082E7t {
    public boolean A00;
    public final C273418w A01;
    public final WeakReference A02;
    public final Function1 A03;
    public final Function2 A04;
    public final ViewTreeObserver.OnGlobalLayoutListener A05;

    public C28173DOx(View view, Function1 function1, Function2 function2) {
        this.A03 = function1;
        this.A04 = function2;
        this.A02 = AbstractC93734aB.A1C(view);
        this.A01 = C27791Ba.A00(AbstractC93734aB.A0B(view), 67679);
        ViewTreeObserverOnGlobalLayoutListenerC27929DFc viewTreeObserverOnGlobalLayoutListenerC27929DFc = new ViewTreeObserverOnGlobalLayoutListenerC27929DFc(this);
        this.A05 = viewTreeObserverOnGlobalLayoutListenerC27929DFc;
        view.getViewTreeObserver().addOnGlobalLayoutListener(viewTreeObserverOnGlobalLayoutListenerC27929DFc);
    }

    @Override // p000X.InterfaceC30082E7t
    public void destroy() {
        View view = (View) this.A02.get();
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this.A05);
        }
    }
}
