package p000X;

import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes10.dex */
public final class QP5 {
    public CopyOnWriteArraySet A00 = new CopyOnWriteArraySet();

    public void A00() {
        if (this.A00.isEmpty()) {
            return;
        }
        C53958Qju.A00(new RN8(this));
    }

    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("CameraLifecycleNotifier is a singleton and cannot be cloned!");
    }
}
