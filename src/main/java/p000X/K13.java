package p000X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.EditText;
import com.facebook.widget.listview.BetterListView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class K13 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: $t */
    public final int f2329$t;
    public final Object A00;

    public K13(Object obj, int i) {
        this.f2329$t = i;
        this.A00 = obj;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        switch (this.f2329$t) {
            case 0:
                C42019Jtv c42019Jtv = (C42019Jtv) this.A00;
                WeakReference weakReference = c42019Jtv.A0P;
                View viewA0h = weakReference == null ? null : AbstractC36435HSq.A0h(weakReference);
                if (!c42019Jtv.A0S || viewA0h == null) {
                    return true;
                }
                int i = c42019Jtv.A05;
                int i2 = c42019Jtv.A02;
                int x = ((int) viewA0h.getX()) + c42019Jtv.A03;
                int y = ((int) viewA0h.getY()) + c42019Jtv.A04;
                Rect rectA0Z = AbstractC36435HSq.A0Z(x, y, i + x, i2 + y);
                int i3 = rectA0Z.left;
                Rect rect = c42019Jtv.A0b;
                if (i3 == rect.left && rectA0Z.top == rect.top && rectA0Z.right == rect.right && rectA0Z.bottom == rect.bottom) {
                    return true;
                }
                rect.set(rectA0Z);
                c42019Jtv.A09();
                return true;
            case 1:
                EditText editText = (EditText) this.A00;
                AbstractC36436HSr.A1C(editText, this);
                editText.setSelection(editText.length());
                return true;
            case 2:
                View view = ((C37302Hmr) this.A00).A01;
                AbstractC36436HSr.A1C(view, this);
                view.setTranslationY(AbstractC36435HSq.A05(view));
                view.animate().translationY(0.0f).setInterpolator(new DecelerateInterpolator()).setListener(null).setDuration(250L).start();
                return false;
            case 3:
                BetterListView.A01((BetterListView) this.A00);
                return true;
            default:
                View view2 = null;
                if (!view2.isShown()) {
                    return true;
                }
                AbstractC36436HSr.A1C(null, this);
                view2.getHeight();
                throw new NullPointerException("clockHandView");
        }
    }
}
