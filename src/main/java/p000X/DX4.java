package p000X;

import com.facebook.xapp.messaging.composer.event.ComposerEvent;

/* loaded from: classes6.dex */
public final class DX4 implements InterfaceC30134E9u {
    public final /* synthetic */ C137236bs A00;
    public final /* synthetic */ C70T A01;

    public DX4(C137236bs c137236bs, C70T c70t) {
        this.A00 = c137236bs;
        this.A01 = c70t;
    }

    @Override // p000X.InterfaceC30134E9u
    public void Buc() {
        AbstractC167517se.A02(this.A00, this.A01.A05);
    }

    @Override // p000X.InterfaceC30134E9u
    public void C95() {
        ComposerEvent composerEvent = this.A01.A06;
        if (composerEvent != null) {
            AbstractC167517se.A02(this.A00, composerEvent);
        }
    }
}
