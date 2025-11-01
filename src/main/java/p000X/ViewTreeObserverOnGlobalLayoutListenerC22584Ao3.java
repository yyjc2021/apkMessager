package p000X;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.Iterator;

/* renamed from: X.Ao3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC22584Ao3 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: $t */
    public final int f976$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public ViewTreeObserverOnGlobalLayoutListenerC22584Ao3(int i, Object obj, Object obj2, Object obj3) {
        this.f976$t = i;
        this.A01 = obj;
        this.A02 = obj3;
        this.A00 = obj2;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() throws Resources.NotFoundException {
        switch (this.f976$t) {
            case 0:
                try {
                    ((Runnable) this.A00).run();
                    ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.A01;
                    if ((!viewTreeObserver.isAlive() && (viewTreeObserver = ((View) this.A02).getViewTreeObserver()) == null) || !viewTreeObserver.isAlive()) {
                        throw AnonymousClass001.A0L("Given null or dead view tree observer.");
                    }
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                    return;
                } catch (Throwable th) {
                    ViewTreeObserver viewTreeObserver2 = (ViewTreeObserver) this.A01;
                    if ((!viewTreeObserver2.isAlive() && (viewTreeObserver2 = ((View) this.A02).getViewTreeObserver()) == null) || !viewTreeObserver2.isAlive()) {
                        throw AnonymousClass001.A0L("Given null or dead view tree observer.");
                    }
                    viewTreeObserver2.removeOnGlobalLayoutListener(this);
                    throw th;
                }
            case 1:
                Resources resources = ((C27428Cuv) this.A00).A00.getResources();
                View view = (View) this.A01;
                float height = view.getHeight();
                C24750yX.A0G(resources, 0);
                int i = ((float) ((int) (height / resources.getDisplayMetrics().density))) < 500.0f ? 8 : 0;
                Iterator itA10 = AbstractC22353AkE.A10(this.A02);
                while (itA10.hasNext()) {
                    view.requireViewById(C18P.A08(itA10)).setVisibility(i);
                }
                return;
            default:
                View view2 = (View) this.A01;
                int height2 = view2.getHeight();
                if (height2 > 0) {
                    view2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                    C30229EEa.A09(view2, (View) this.A00, (C30229EEa) this.A02, height2);
                    return;
                }
                return;
        }
    }
}
