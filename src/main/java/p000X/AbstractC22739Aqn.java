package p000X;

import android.view.View;
import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.Aqn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC22739Aqn {
    public static final void A00(C36585HZv c36585HZv) {
        C24750yX.A0G(c36585HZv, 0);
        C10280Oz c10280Oz = new C10280Oz(c36585HZv);
        while (c10280Oz.hasNext()) {
            View view = (View) c10280Oz.next();
            if (view.isLayoutRequested()) {
                view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING), View.MeasureSpec.makeMeasureSpec(view.getHeight(), Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING));
                view.layout(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
            }
            if (view instanceof C36585HZv) {
                A00((C36585HZv) view);
            }
        }
    }
}
