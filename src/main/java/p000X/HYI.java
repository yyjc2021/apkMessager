package p000X;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class HYI {
    public boolean A00;
    public boolean A01;
    public final Choreographer.FrameCallback A02;
    public final Runnable A03;
    public final Function0 A06;
    public final C0K4 A05 = AnonymousClass016.A01(HYZ.A00);
    public final ArrayList A04 = AnonymousClass001.A0t();

    public HYI() {
        ChoreographerFrameCallbackC56304Rzw choreographerFrameCallbackC56304Rzw = new ChoreographerFrameCallbackC56304Rzw(this, 6);
        this.A02 = choreographerFrameCallbackC56304Rzw;
        if (C2IO.A03()) {
            Choreographer.getInstance().postFrameCallback(choreographerFrameCallbackC56304Rzw);
        } else {
            ((Handler) this.A05.getValue()).postAtTime(new RunnableC36672HbL(this), SystemClock.uptimeMillis());
        }
        this.A06 = new C50368OOe(this, 23);
        this.A03 = new RunnableC36479HUw(this);
    }
}
