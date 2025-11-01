package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;

/* renamed from: X.6br */
/* loaded from: classes4.dex */
public final class C137226br implements C4H5 {
    public C137236bs composerContext;
    public final C0K4 composerController$delegate = AnonymousClass016.A00(C0RG.A01, new C186568qF(this, 42));
    public EBB composerHooks;
    public AbstractC90674Kz composerSurface;
    public FbUserSession fbUserSession;
    public InterfaceC161447h8 hasComposerState;
    public InterfaceC161457h9 hasCurrentThread;

    @Override // p000X.C4H5
    public void ARf(ComposerEvent composerEvent) {
        C24750yX.A0G(composerEvent, 0);
        ((InterfaceC146816tC) this.composerController$delegate.getValue()).ARd(composerEvent);
    }
}
