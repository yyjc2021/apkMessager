package p000X;

import androidx.lifecycle.Lifecycle;

/* loaded from: classes8.dex */
public abstract class JBI {
    public static final L73 A00(AbstractC56363S3h abstractC56363S3h, Lifecycle lifecycle) {
        if (lifecycle.getCurrentState().compareTo(Lifecycle.State.DESTROYED) > 0) {
            C54191Qxz c54191Qxz = new C54191Qxz(abstractC56363S3h, 0);
            lifecycle.addObserver(c54191Qxz);
            return new L73(8, c54191Qxz, lifecycle);
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Cannot configure ");
        sbA0k.append(abstractC56363S3h);
        sbA0k.append(" to disposeComposition at Lifecycle ON_DESTROY: ");
        sbA0k.append(lifecycle);
        throw AnonymousClass001.A0Q("is already destroyed", sbA0k);
    }
}
