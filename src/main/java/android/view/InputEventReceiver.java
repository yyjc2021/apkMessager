package android.view;

import android.os.Looper;
import p000X.C0RU;

/* loaded from: classes10.dex */
public abstract class InputEventReceiver {
    public InputEventReceiver(InputChannel inputChannel, Looper looper) {
        throw C0RU.createAndThrow();
    }

    public abstract void dispose();

    public abstract void onInputEvent(InputEvent inputEvent);
}
