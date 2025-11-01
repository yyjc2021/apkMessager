package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadlist.threaditemmenu.plugins.core.deletemenuitem.DeleteMenuItemImplementation;

/* loaded from: classes7.dex */
public final class GnW implements InterfaceC36376HQb {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ ThreadSummary A01;
    public final /* synthetic */ DeleteMenuItemImplementation A02;

    public GnW(FbUserSession fbUserSession, ThreadSummary threadSummary, DeleteMenuItemImplementation deleteMenuItemImplementation) {
        this.A02 = deleteMenuItemImplementation;
        this.A00 = fbUserSession;
        this.A01 = threadSummary;
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzi() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzm() {
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzo() {
        DeleteMenuItemImplementation.A00(this.A00, this.A01, false);
    }

    @Override // p000X.InterfaceC36376HQb
    public void Bzu() {
        DeleteMenuItemImplementation.A00(this.A00, this.A01, true);
    }
}
