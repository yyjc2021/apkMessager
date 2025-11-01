package p000X;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.TouchDelegate;
import android.widget.TextView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.wearable.mediastream.layouts.StatusIndicator;

/* renamed from: X.ROc */
/* loaded from: classes10.dex */
public final class RunnableC54810ROc implements Runnable {
    public static final String __redex_internal_original_name = "StatusIndicator$maybeSetAdditionalTextOnClickListener$1";
    public final /* synthetic */ StatusIndicator A00;

    public RunnableC54810ROc(StatusIndicator statusIndicator) {
        this.A00 = statusIndicator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Rect rectA0Y = AbstractC36435HSq.A0Y();
        StatusIndicator statusIndicator = this.A00;
        TextView textView = statusIndicator.A0P;
        textView.getHitRect(rectA0Y);
        Resources resources = statusIndicator.A0J.getResources();
        rectA0Y.inset(-resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b), -resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b));
        statusIndicator.A0C.setTouchDelegate(new TouchDelegate(rectA0Y, textView));
    }
}
