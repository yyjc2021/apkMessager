package p000X;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import com.facebook.widget.splitinput.SplitFieldCodeInputView;

/* loaded from: classes8.dex */
public final class K0E implements View.OnKeyListener {
    public final /* synthetic */ SplitFieldCodeInputView A00;

    public K0E(SplitFieldCodeInputView splitFieldCodeInputView) {
        this.A00 = splitFieldCodeInputView;
    }

    @Override // android.view.View.OnKeyListener
    public boolean onKey(View view, int i, KeyEvent keyEvent) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        SplitFieldCodeInputView splitFieldCodeInputView = this.A00;
        if (jUptimeMillis - splitFieldCodeInputView.A03 >= 100) {
            splitFieldCodeInputView.A03 = SystemClock.uptimeMillis();
        }
        return false;
    }
}
