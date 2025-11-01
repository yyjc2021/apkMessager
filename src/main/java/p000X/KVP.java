package p000X;

import android.R;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.whitehatoverlay.WhitehatOverlay;

/* loaded from: classes8.dex */
public final class KVP implements Runnable {
    public static final String __redex_internal_original_name = "WhitehatOverlay$updateOverlay$1";
    public final /* synthetic */ Window A00;
    public final /* synthetic */ WhitehatOverlay A01;

    public KVP(Window window, WhitehatOverlay whitehatOverlay) {
        this.A00 = window;
        this.A01 = whitehatOverlay;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window = this.A00;
        TextView textView = (TextView) window.getDecorView().findViewWithTag(WhitehatOverlay.class);
        if (textView == null) {
            window.getDecorView().getWindowVisibleDisplayFrame(AbstractC36435HSq.A0Y());
            window.findViewById(R.id.content).getTop();
            textView = new TextView(window.getContext());
            textView.setY(0.0f);
            textView.bringToFront();
            AbstractC36439HSu.A0z(window.getContext(), textView, R.color.white);
            textView.setTextSize(8.0f);
            textView.setGravity(17);
            textView.setTag(WhitehatOverlay.class);
            window.addContentView(textView, new FrameLayout.LayoutParams(-1, -2, 1));
        }
        textView.setText("Network testing enabled - Traffic may be monitored");
        C18Q.A0L(textView.getContext(), textView, R.color.holo_red_dark);
        textView.setVisibility(this.A01.A01.A00() ? 0 : 8);
    }
}
